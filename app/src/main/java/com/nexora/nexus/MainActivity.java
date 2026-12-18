package com.nexora.nexus;

import android.app.*;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.app.role.RoleManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.media.AudioManager;
import org.json.JSONArray;
import org.json.JSONObject;
import android.text.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private final int bg=0xff07111f, cyan=0xff35dfff, white=0xfff4f8ff, muted=0xffa9bad0, violet=0xff9b7cff;
    private LinearLayout root, grid;
    private boolean drawer=false;
    private final Handler handler=new Handler(Looper.getMainLooper());
    private int introSeconds=20, setupSeconds=20;
    private Runnable introTick, setupTick, clockTick;
    private final String[] setupSteps={"Initializing NEXORA interface","Preparing your app library","Configuring glass visual system","Checking Android home-screen access","Finalizing your personal space"};

    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(bg);getWindow().setNavigationBarColor(bg);getWindow().getDecorView().setSystemUiVisibility(0);if(getPreferences(0).getBoolean("onboarding_done",false))showHome();else showIntro();}
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    private GradientDrawable panel(int color,int stroke,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));if(stroke!=0)d.setStroke(dp(1),stroke);return d;}
    private TextView txt(String s,int size,int color,int gravity){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(gravity);t.setTypeface(Typeface.create("sans-serif-medium",0));return t;}
    private LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private void base(){root=vertical();root.setPadding(dp(22),dp(20),dp(22),dp(16));root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff0b2340,bg,0xff21183d}));setContentView(root);}
    private View gap(int h){View v=new View(this);v.setLayoutParams(new LinearLayout.LayoutParams(1,dp(h)));return v;}
    private TextView button(String s){TextView b=txt(s,14,white,Gravity.CENTER);b.setBackground(panel(0xdd16334b,0xff35dfff,18));b.setPadding(dp(16),0,dp(16),0);b.setElevation(dp(5));return b;}
    private void showIntro(){
        drawer=false;base();root.setGravity(Gravity.CENTER);
        TextView orb=txt("N",76,cyan,Gravity.CENTER);GradientDrawable glow=panel(0x5535dfff,0xff35dfff,34);orb.setBackground(glow);orb.setElevation(dp(18));ObjectAnimator spin=ObjectAnimator.ofFloat(orb,"rotation",0f,360f);spin.setDuration(18000);spin.setRepeatCount(ValueAnimator.INFINITE);spin.start();LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(dp(126),dp(126));op.gravity=Gravity.CENTER;root.addView(orb,op);
        root.addView(gap(28));TextView name=txt("N E X O R A",27,white,Gravity.CENTER);root.addView(name);
        TextView sub=txt("N E X U S   //   NEXT-GEN ANDROID INTERFACE",10,cyan,Gravity.CENTER);root.addView(sub);
        root.addView(gap(12));root.addView(txt("SYSTEM ONLINE  •  VISUAL ENGINE  •  NEXORA CORE",9,0xff91a3c4,Gravity.CENTER));root.addView(gap(26));
        TextView desc=txt("A new dimension for your everyday.",15,muted,Gravity.CENTER);root.addView(desc);
        root.addView(gap(38));TextView status=txt("SYSTEM INTRODUCTION",11,0xff91a3c4,Gravity.CENTER);root.addView(status);
        TextView timer=txt("20",34,white,Gravity.CENTER);root.addView(timer);
        TextView seconds=txt("SECONDS TO INITIALIZE",9,muted,Gravity.CENTER);root.addView(seconds);root.addView(gap(24));
        TextView start=button("GET STARTED  →");start.setAlpha(.48f);start.setEnabled(false);root.addView(start,new LinearLayout.LayoutParams(-1,dp(56)));
        TextView foot=txt("DESIGNED FOR YOUR DEVICE  •  NEXORA LABS",9,0xff7186a5,Gravity.CENTER);root.addView(gap(24));root.addView(foot);
        if(introTick!=null)handler.removeCallbacks(introTick);introSeconds=20;
        introTick=new Runnable(){public void run(){introSeconds--;timer.setText(String.valueOf(Math.max(0,introSeconds)));if(introSeconds<=0){status.setText("INTRODUCTION COMPLETE");start.setAlpha(1f);start.setEnabled(true);start.setOnClickListener(v->showSetup());}else handler.postDelayed(this,1000);}};
        handler.postDelayed(introTick,1000);
    }
    private void showSetup(){
        if(introTick!=null)handler.removeCallbacks(introTick);
        base();root.setGravity(Gravity.CENTER_VERTICAL);
        TextView tag=txt("NEXORA  /  FIRST-RUN CONFIGURATION",10,cyan,Gravity.CENTER);root.addView(tag);
        root.addView(gap(24));TextView title=txt("Preparing your\nNEXUS experience",28,white,Gravity.CENTER);root.addView(title);
        root.addView(gap(12));TextView explain=txt("A short guided setup. Keep this screen open while we prepare your launcher.",13,muted,Gravity.CENTER);root.addView(explain);
        root.addView(gap(34));
        LinearLayout glass=vertical();glass.setPadding(dp(20),dp(22),dp(20),dp(22));glass.setBackground(panel(0x331b4564,0x6653dfff,24));root.addView(glass,new LinearLayout.LayoutParams(-1,-2));
        TextView phase=txt(setupSteps[0],14,white,Gravity.CENTER);glass.addView(phase);glass.addView(gap(18));
        ProgressBar progress=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);progress.setMax(20);progress.setProgress(0);if(Build.VERSION.SDK_INT>=21){progress.setProgressTintList(android.content.res.ColorStateList.valueOf(cyan));progress.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xff263b52));}glass.addView(progress,new LinearLayout.LayoutParams(-1,dp(6)));
        TextView count=txt("20 seconds remaining",11,muted,Gravity.CENTER);glass.addView(gap(14));glass.addView(count);
        root.addView(gap(26));TextView note=txt("20-SECOND SYSTEM PREPARATION  •  DEFAULT HOME IS OPTIONAL",10,0xffb5c6dc,Gravity.CENTER);root.addView(note);
        root.addView(gap(22));TextView done=button("PLEASE WAIT…");done.setAlpha(.5f);root.addView(done,new LinearLayout.LayoutParams(-1,dp(54)));done.setEnabled(false);
        if(setupTick!=null)handler.removeCallbacks(setupTick);setupSeconds=20;
        setupTick=new Runnable(){public void run(){setupSeconds--;int elapsed=20-setupSeconds;progress.setProgress(elapsed);count.setText(Math.max(0,setupSeconds)+" seconds remaining");phase.setText(setupSteps[Math.min(setupSteps.length-1,elapsed/4)]);if(setupSeconds<=0){done.setText("CONTINUE TO HOME SETUP  →");done.setAlpha(1f);done.setEnabled(true);done.setOnClickListener(v->{getPreferences(0).edit().putBoolean("onboarding_done",true).apply();showHome();});}else handler.postDelayed(this,1000);}};
        handler.postDelayed(setupTick,1000);
    }
    private void requestDefaultLauncher(){
        try{
            if(Build.VERSION.SDK_INT>=29){RoleManager rm=(RoleManager)getSystemService(ROLE_SERVICE);if(rm!=null&&rm.isRoleAvailable(RoleManager.ROLE_HOME)&&!rm.isRoleHeld(RoleManager.ROLE_HOME)){startActivityForResult(rm.createRequestRoleIntent(RoleManager.ROLE_HOME),701);return;}}
            Intent i=new Intent("android.settings.HOME_SETTINGS");startActivity(i);
        }catch(Exception e){try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception ignored){}}
        getPreferences(0).edit().putBoolean("onboarding_done",true).apply();showHome();
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){super.onActivityResult(requestCode,resultCode,data);if(requestCode==701){getPreferences(0).edit().putBoolean("onboarding_done",true).apply();showHome();}}
    private void showHome(){
        drawer=false;base();
        LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand=txt("NEXORA",20,cyan,Gravity.CENTER_VERTICAL|Gravity.LEFT);top.addView(brand,new LinearLayout.LayoutParams(0,dp(42),1));
        TextView chip=txt("NEXUS  •  ONLINE",9,0xffb6c9df,Gravity.CENTER);chip.setPadding(dp(10),dp(7),dp(10),dp(7));chip.setBackground(panel(0x332c7894,0x6635dfff,20));top.addView(chip);root.addView(top);
        TextView system=txt("●  LAUNCHER CORE ACTIVE     ◈ "+getBatteryInfo(),9,0xff91a3c4,Gravity.CENTER);system.setPadding(0,dp(8),0,0);root.addView(system);
        TextView panelBtn=txt("⌄  NOTIFICATION & QUICK PANEL",10,cyan,Gravity.CENTER);panelBtn.setPadding(0,dp(10),0,dp(4));root.addView(panelBtn);panelBtn.setOnClickListener(v->showNotificationPanel());
        root.addView(gap(40));
        TextView clock=txt(new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()),58,white,Gravity.CENTER);clock.setTypeface(Typeface.create("sans-serif-light",0));root.addView(clock);
        TextView date=txt(new SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()),13,muted,Gravity.CENTER);root.addView(date);
        if(clockTick!=null)handler.removeCallbacks(clockTick);clockTick=new Runnable(){public void run(){clock.setText(new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()));date.setText(new SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()));handler.postDelayed(this,1000);}};handler.post(clockTick);
        root.addView(gap(30));
        LinearLayout searchCard=vertical();searchCard.setPadding(dp(16),dp(13),dp(16),dp(13));searchCard.setBackground(panel(0x55254a65,0x664b91b1,20));
        TextView search=txt("⌕     Search your apps",14,0xffc5d7e9,Gravity.CENTER_VERTICAL);searchCard.addView(search,new LinearLayout.LayoutParams(-1,dp(30)));searchCard.setOnClickListener(v->showDrawer(""));root.addView(searchCard);
        root.addView(gap(24));TextView quick=txt("QUICK ACCESS",10,0xff91a3c4,Gravity.LEFT);root.addView(quick);root.addView(gap(12));
        LinearLayout shortcuts=new LinearLayout(this);shortcuts.setGravity(Gravity.CENTER);addShortcut(shortcuts,"Phone","☎");addShortcut(shortcuts,"Camera","◉");addShortcut(shortcuts,"Settings","⚙");addShortcut(shortcuts,"Apps","▦");root.addView(shortcuts);
        View spacer=new View(this);root.addView(spacer,new LinearLayout.LayoutParams(1,0,1));
        LinearLayout bottom=vertical();bottom.setPadding(dp(16),dp(14),dp(16),dp(14));bottom.setBackground(panel(0x44234b68,0x5553b5d5,22));
        TextView all=txt("⌘     OPEN APP LIBRARY",13,cyan,Gravity.CENTER);bottom.addView(all,new LinearLayout.LayoutParams(-1,dp(32)));all.setOnClickListener(v->showDrawer(""));
        TextView settings=txt("⚙  NEXORA SETTINGS",11,white,Gravity.CENTER);bottom.addView(settings,new LinearLayout.LayoutParams(-1,dp(34)));settings.setOnClickListener(v->showSettings());
        TextView footer=txt("NEXORA NEXUS  /  YOUR DIGITAL SPACE",9,0xff8198b6,Gravity.CENTER);bottom.addView(footer);root.addView(bottom);
    }
    private String getBatteryInfo(){try{Intent i=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));if(i!=null){int level=i.getIntExtra("level",-1),scale=i.getIntExtra("scale",100);int pct=level>=0?Math.round(level*100f/scale):-1;int status=i.getIntExtra("status",-1);return (pct>=0?pct+"%":"Battery")+" "+(status==android.os.BatteryManager.BATTERY_STATUS_CHARGING?"CHARGING":"");}}catch(Exception ignored){}return "DEVICE READY";}
    private void showSettings(){
        base();TextView back=txt("‹   NEXORA SETTINGS",18,cyan,Gravity.LEFT);root.addView(back);back.setOnClickListener(v->showHome());
        root.addView(gap(18));root.addView(txt("PERSONALIZE YOUR EXPERIENCE",11,muted,Gravity.LEFT));root.addView(gap(12));
        settingRow("Default Home app","Choose NEXORA as your device launcher",()->requestDefaultLauncher());
        settingRow("Notification access","Allow NEXORA to display your notifications",()->openSetting("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
        settingRow("Wallpaper & display","Open Android display and wallpaper settings",()->openSetting(android.provider.Settings.ACTION_DISPLAY_SETTINGS));
        settingRow("Sound & vibration","Manage device sound and vibration",()->openSetting(android.provider.Settings.ACTION_SOUND_SETTINGS));
        settingRow("Network & connectivity","Manage Wi-Fi and mobile network",()->openSetting(android.provider.Settings.ACTION_WIRELESS_SETTINGS));
        settingRow("Device settings","Open full Android settings",()->openSetting(android.provider.Settings.ACTION_SETTINGS));
        root.addView(gap(18));root.addView(txt("NEXORA CORE  •  VERSION 1.0",10,0xff91a3c4,Gravity.CENTER));
    }
    private void settingRow(String title,String detail,Runnable action){
        LinearLayout card=vertical();card.setPadding(dp(16),dp(14),dp(16),dp(14));card.setBackground(panel(0x44234b68,0x5553b5d5,18));
        TextView a=txt(title,14,white,Gravity.LEFT);card.addView(a);TextView b=txt(detail,10,muted,Gravity.LEFT);card.addView(b);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(10);root.addView(card,p);card.setOnClickListener(v->action.run());
    }
    private void openSetting(String action){try{startActivity(new Intent(action));}catch(Exception e){try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception ignored){}}}
    private void showNotificationPanel(){
        base();ScrollView scroll=new ScrollView(this);LinearLayout content=vertical();scroll.addView(content);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        TextView back=txt("⌃   CLOSE CONTROL CENTER",13,cyan,Gravity.CENTER);content.addView(back);back.setOnClickListener(v->showHome());
        content.addView(gap(18));content.addView(txt("NEXORA CONTROL CENTER",22,white,Gravity.CENTER));content.addView(gap(6));
        content.addView(txt(new SimpleDateFormat("EEEE, d MMMM  •  HH:mm",Locale.getDefault()).format(new Date()),12,muted,Gravity.CENTER));content.addView(gap(20));
        content.addView(txt("QUICK CONTROLS",10,cyan,Gravity.LEFT));content.addView(gap(10));
        quickTile(content,"INTERNET & WI-FI", "android.settings.panel.action.INTERNET_CONNECTIVITY");
        quickTile(content,"BLUETOOTH", "android.settings.panel.action.BLUETOOTH");
        quickTile(content,"AIRPLANE MODE", android.provider.Settings.ACTION_AIRPLANE_MODE_SETTINGS);
        quickTile(content,"DO NOT DISTURB", "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
        content.addView(gap(16));content.addView(txt("DISPLAY BRIGHTNESS  •  THIS APP",10,cyan,Gravity.LEFT));
        SeekBar bright=new SeekBar(this);bright.setMax(100);bright.setProgress(75);content.addView(bright);
        bright.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar b,int value,boolean user){if(user){WindowManager.LayoutParams lp=getWindow().getAttributes();lp.screenBrightness=Math.max(.05f,value/100f);getWindow().setAttributes(lp);}}public void onStartTrackingTouch(SeekBar b){}public void onStopTrackingTouch(SeekBar b){}});
        content.addView(gap(10));content.addView(txt("MEDIA VOLUME",10,cyan,Gravity.LEFT));
        AudioManager audio=(AudioManager)getSystemService(AUDIO_SERVICE);SeekBar vol=new SeekBar(this);int max=audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC);vol.setMax(max);vol.setProgress(audio.getStreamVolume(AudioManager.STREAM_MUSIC));content.addView(vol);
        vol.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar b,int value,boolean user){if(user)audio.setStreamVolume(AudioManager.STREAM_MUSIC,value,0);}public void onStartTrackingTouch(SeekBar b){}public void onStopTrackingTouch(SeekBar b){}});
        content.addView(gap(18));content.addView(txt("RECENT NOTIFICATIONS",10,cyan,Gravity.LEFT));content.addView(gap(8));
        try{JSONArray items=new JSONArray(getSharedPreferences("nexora", MODE_PRIVATE).getString("nexora_notifications","[]"));if(items.length()==0)content.addView(txt("No notifications captured yet. Enable Notification Access in NEXORA Settings.",11,muted,Gravity.CENTER));for(int i=0;i<items.length();i++){JSONObject item=items.getJSONObject(i);LinearLayout card=vertical();card.setPadding(dp(13),dp(11),dp(13),dp(11));card.setBackground(panel(0x44234b68,0x5553b5d5,16));card.addView(txt(item.optString("app","Notification"),12,cyan,Gravity.LEFT));card.addView(txt(item.optString("title",""),13,white,Gravity.LEFT));card.addView(txt(item.optString("text",""),11,muted,Gravity.LEFT));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(8);content.addView(card,p);}}catch(Exception ignored){content.addView(txt("Notification list unavailable.",11,muted,Gravity.CENTER));}
        content.addView(gap(16));TextView settings=button("OPEN ANDROID NOTIFICATION SETTINGS");content.addView(settings,new LinearLayout.LayoutParams(-1,dp(50)));settings.setOnClickListener(v->openSetting("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
        content.addView(gap(22));
    }
    private void quickTile(LinearLayout parent,String label,String action){
        TextView tile=button(label+"    ↗");LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(48));p.bottomMargin=dp(8);parent.addView(tile,p);
        tile.setOnClickListener(v->{try{Intent i=new Intent(action);if(Build.VERSION.SDK_INT>=29&&action.startsWith("android.settings.panel"))startActivity(i);else startActivity(i);}catch(Exception e){openSetting(android.provider.Settings.ACTION_SETTINGS);}});
    }
    private void addShortcut(LinearLayout row,String name,String glyph){
        LinearLayout item=vertical();item.setGravity(Gravity.CENTER);TextView icon=txt(glyph,24,cyan,Gravity.CENTER);icon.setBackground(panel(0x55304f6b,0x6653b5d5,19));item.addView(icon,new LinearLayout.LayoutParams(dp(58),dp(58)));
        TextView label=txt(name.toUpperCase(Locale.ROOT),9,0xffc4d2e3,Gravity.CENTER);label.setPadding(0,dp(7),0,0);item.addView(label);
        row.addView(item,new LinearLayout.LayoutParams(0,dp(92),1));item.setOnClickListener(v->{if(name.equals("Apps")){showDrawer("");return;}Intent i;if(name.equals("Phone"))i=new Intent(Intent.ACTION_DIAL);else if(name.equals("Camera"))i=new Intent("android.media.action.IMAGE_CAPTURE");else i=new Intent(android.provider.Settings.ACTION_SETTINGS);try{startActivity(i);}catch(Exception e){showDrawer("");}});
    }
    private void showDrawer(String query){
        drawer=true;base();LinearLayout bar=new LinearLayout(this);bar.setGravity(Gravity.CENTER_VERTICAL);
        TextView back=txt("‹",34,cyan,Gravity.CENTER);bar.addView(back,new LinearLayout.LayoutParams(dp(44),dp(48)));back.setOnClickListener(v->showHome());
        TextView title=txt("APP LIBRARY",15,white,Gravity.LEFT|Gravity.CENTER_VERTICAL);bar.addView(title);root.addView(bar);
        EditText filter=new EditText(this);filter.setSingleLine(true);filter.setTextColor(white);filter.setHintTextColor(muted);filter.setHint("Search installed applications");filter.setPadding(dp(16),0,dp(16),0);filter.setBackground(panel(0x55254a65,0x664b91b1,18));root.addView(filter,new LinearLayout.LayoutParams(-1,dp(52)));
        ScrollView scroll=new ScrollView(this);grid=vertical();grid.setPadding(0,dp(14),0,dp(20));scroll.addView(grid);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        filter.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){populate(s.toString());}public void afterTextChanged(Editable e){}});
        filter.setText(query);populate(query);
    }
    private void populate(String q){
        grid.removeAllViews();PackageManager pm=getPackageManager();Intent intent=new Intent(Intent.ACTION_MAIN);intent.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> apps=pm.queryIntentActivities(intent,0);Collections.sort(apps,(a,b)->String.CASE_INSENSITIVE_ORDER.compare(a.loadLabel(pm).toString(),b.loadLabel(pm).toString()));
        int shown=0;LinearLayout row=null;
        for(ResolveInfo info:apps){String name=info.loadLabel(pm).toString();if(!name.toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT)))continue;
            if(shown%4==0){row=new LinearLayout(this);row.setGravity(Gravity.TOP);grid.addView(row,new LinearLayout.LayoutParams(-1,dp(108)));}
            LinearLayout cell=vertical();cell.setGravity(Gravity.CENTER);ImageView image=new ImageView(this);try{image.setImageDrawable(info.loadIcon(pm));}catch(Exception ignored){}
            cell.addView(image,new LinearLayout.LayoutParams(dp(46),dp(46)));TextView label=txt(name,10,0xffe0eafa,Gravity.CENTER);label.setMaxLines(2);cell.addView(label,new LinearLayout.LayoutParams(-1,dp(42)));
            ResolveInfo app=info;cell.setOnClickListener(v->{Intent launch=pm.getLaunchIntentForPackage(app.activityInfo.packageName);if(launch!=null)try{startActivity(launch);}catch(Exception ignored){}});
            row.addView(cell,new LinearLayout.LayoutParams(0,dp(102),1));shown++;
        }
        if(shown==0)grid.addView(txt("No matching applications",14,muted,Gravity.CENTER));
    }
    @Override public void onBackPressed(){if(drawer)showHome();else if(getPreferences(0).getBoolean("onboarding_done",false))super.onBackPressed();else showIntro();}
    @Override protected void onDestroy(){super.onDestroy();if(introTick!=null)handler.removeCallbacks(introTick);if(setupTick!=null)handler.removeCallbacks(setupTick);if(clockTick!=null)handler.removeCallbacks(clockTick);}
}