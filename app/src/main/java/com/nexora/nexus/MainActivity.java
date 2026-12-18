package com.nexora.nexus;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.text.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private final int bg=Color.rgb(7,17,31), cyan=Color.rgb(53,223,255), white=Color.WHITE;
    private LinearLayout root, grid;
    private EditText search;
    private boolean drawer=false;
    @Override public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); showHome();}
    private GradientDrawable shape(int color,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(22));if(stroke!=0)d.setStroke(dp(1),stroke);return d;}
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    private TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER);t.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));return t;}
    private void base(){
        root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(22),dp(24),dp(22),dp(14));
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{Color.rgb(8,24,43),bg,Color.rgb(22,17,48)}));
        setContentView(root);
    }
    private void showHome(){
        drawer=false;base();
        LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand=text("NEXORA",21,cyan);brand.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);top.addView(brand,new LinearLayout.LayoutParams(0,dp(42),1));
        TextView status=text("NEXUS  •  "+new SimpleDateFormat("EEE, d MMM",Locale.getDefault()).format(new Date()),11,0xffAABBD0);top.addView(status);
        root.addView(top);
        root.addView(space(42));
        TextView clock=text(new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()),58,white);clock.setTypeface(Typeface.create("sans-serif-light",0));root.addView(clock);
        TextView date=text(new SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()),14,0xffAABBD0);root.addView(date);
        root.addView(space(28));
        TextView welcome=text("YOUR SPACE. YOUR UNIVERSE.",12,cyan);welcome.setLetterSpacing(.16f);root.addView(welcome);
        root.addView(space(18));
        search=new EditText(this);search.setSingleLine(true);search.setTextColor(white);search.setHintTextColor(0xff91A3C4);search.setHint("Search apps");search.setPadding(dp(18),0,dp(18),0);search.setTextSize(15);search.setBackground(shape(0xff14243A,0xff25445D));root.addView(search,new LinearLayout.LayoutParams(-1,dp(54)));
        search.setOnFocusChangeListener((v,f)->{if(f)showDrawer("");});
        root.addView(space(22));
        TextView label=text("QUICK ACCESS",11,0xff91A3C4);label.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);root.addView(label);
        root.addView(space(12));
        LinearLayout shortcuts=new LinearLayout(this);shortcuts.setGravity(Gravity.CENTER);
        addShortcut(shortcuts,"PHONE","☎");addShortcut(shortcuts,"MESSAGES","✉");addShortcut(shortcuts,"CAMERA","◉");addShortcut(shortcuts,"SETTINGS","⚙");
        root.addView(shortcuts);
        View spacer=new View(this);root.addView(spacer,new LinearLayout.LayoutParams(1,0,1));
        TextView all=text("⌘     ALL APPLICATIONS",13,cyan);all.setBackground(shape(0xff14243A,0xff28516A));root.addView(all,new LinearLayout.LayoutParams(-1,dp(54)));all.setOnClickListener(v->showDrawer(""));
        TextView footer=text("NEXORA  /  ANDROID LAUNCHER",9,0xff7186A5);footer.setPadding(0,dp(14),0,0);root.addView(footer);
    }
    private View space(int h){View v=new View(this);v.setLayoutParams(new LinearLayout.LayoutParams(1,dp(h)));return v;}
    private void addShortcut(LinearLayout row,String name,String glyph){
        LinearLayout item=new LinearLayout(this);item.setOrientation(LinearLayout.VERTICAL);item.setGravity(Gravity.CENTER);
        TextView icon=text(glyph,25,cyan);icon.setBackground(shape(0xff14243A,0xff25445D));item.addView(icon,new LinearLayout.LayoutParams(dp(58),dp(58)));
        TextView title=text(name,9,0xffB9C8DC);title.setPadding(0,dp(7),0,0);item.addView(title);
        row.addView(item,new LinearLayout.LayoutParams(0,dp(92),1));
        item.setOnClickListener(v->{String q=name.toLowerCase(Locale.ROOT);Intent i=new Intent();if(q.equals("phone"))i.setAction(Intent.ACTION_DIAL);else if(q.equals("messages"))i.setAction(Intent.ACTION_MAIN);else if(q.equals("camera"))i.setAction("android.media.action.IMAGE_CAPTURE");else{i=new Intent(android.provider.Settings.ACTION_SETTINGS);}try{startActivity(i);}catch(Exception e){showDrawer("");}});
    }
    private void showDrawer(String query){
        drawer=true;base();
        LinearLayout bar=new LinearLayout(this);bar.setGravity(Gravity.CENTER_VERTICAL);
        TextView back=text("‹",34,cyan);bar.addView(back,new LinearLayout.LayoutParams(dp(42),dp(48)));back.setOnClickListener(v->showHome());
        TextView title=text("APPLICATIONS",15,white);title.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);bar.addView(title);root.addView(bar);
        EditText filter=new EditText(this);filter.setSingleLine(true);filter.setTextColor(white);filter.setHintTextColor(0xff91A3C4);filter.setHint("Find an application");filter.setPadding(dp(16),0,dp(16),0);filter.setBackground(shape(0xff14243A,0xff25445D));root.addView(filter,new LinearLayout.LayoutParams(-1,dp(52)));
        ScrollView scroll=new ScrollView(this);grid=new LinearLayout(this);grid.setOrientation(LinearLayout.VERTICAL);grid.setPadding(0,dp(14),0,dp(20));scroll.addView(grid);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        filter.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){populate(s.toString());}public void afterTextChanged(Editable e){}});
        populate(query);
    }
    private void populate(String q){
        grid.removeAllViews();
        PackageManager pm=getPackageManager();Intent intent=new Intent(Intent.ACTION_MAIN);intent.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> apps=pm.queryIntentActivities(intent,0);
        Collections.sort(apps,(a,b)->String.CASE_INSENSITIVE_ORDER.compare(a.loadLabel(pm).toString(),b.loadLabel(pm).toString()));
        int shown=0;LinearLayout row=null;
        for(ResolveInfo info:apps){String name=info.loadLabel(pm).toString();if(!name.toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))continue;
            if(shown%4==0){row=new LinearLayout(this);row.setGravity(Gravity.TOP);grid.addView(row,new LinearLayout.LayoutParams(-1,dp(104)));}
            LinearLayout cell=new LinearLayout(this);cell.setOrientation(LinearLayout.VERTICAL);cell.setGravity(Gravity.CENTER);
            ImageView image=new ImageView(this);try{image.setImageDrawable(info.loadIcon(pm));}catch(Exception ignored){}
            cell.addView(image,new LinearLayout.LayoutParams(dp(44),dp(44)));
            TextView label=text(name,10,0xffD8E4F3);label.setMaxLines(2);cell.addView(label,new LinearLayout.LayoutParams(-1,dp(38)));
            ResolveInfo app=info;cell.setOnClickListener(v->{Intent launch=pm.getLaunchIntentForPackage(app.activityInfo.packageName);if(launch!=null)startActivity(launch);});
            row.addView(cell,new LinearLayout.LayoutParams(0,dp(96),1));shown++;
        }
        if(shown==0){TextView empty=text("No apps found",14,0xff91A3C4);grid.addView(empty);}
    }
    @Override public void onBackPressed(){if(drawer)showHome();else super.onBackPressed();}
    @Override protected void onResume(){super.onResume();if(!drawer&&root!=null){/* keep launcher stable */}}
}
