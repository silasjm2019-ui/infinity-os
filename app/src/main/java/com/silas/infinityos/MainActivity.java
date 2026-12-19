package com.silas.infinityos;
import android.app.Activity; import android.os.Bundle; import android.widget.*; import android.view.View; import android.graphics.Color;
public class MainActivity extends Activity {


 static final int BLUE=0xFF4285F4, RED=0xFFEA4335, YELLOW=0xFFFBBC05, GREEN=0xFF34A853, INK=0xFF202124, GREY=0xFF5F6368, LINE=0xFFDADCE0, SOFT=0xFFF8F9FA;
 android.graphics.drawable.GradientDrawable round(int c,int r,int stroke){ android.graphics.drawable.GradientDrawable d=new android.graphics.drawable.GradientDrawable(); d.setColor(c); d.setCornerRadius(r); if(stroke!=0)d.setStroke(3,stroke); return d; }
 TextView title(String text){ TextView t=new TextView(this); t.setTextSize(42); t.setGravity(android.view.Gravity.CENTER); t.setTypeface(android.graphics.Typeface.create("sans-serif-medium",android.graphics.Typeface.NORMAL));
  android.text.SpannableString s=new android.text.SpannableString(text); int[] cols={BLUE,RED,YELLOW,GREEN}; int ci=0;
  for(int i=0;i<text.length();i++){ if(text.charAt(i)!=' '){ s.setSpan(new android.text.style.ForegroundColorSpan(cols[ci%4]),i,i+1,0); ci++; } }
  t.setText(s); t.setPadding(0,48,0,8); return t; }
 TextView sub(String text){ TextView t=new TextView(this); t.setText(text); t.setTextSize(17); t.setTextColor(GREY); t.setGravity(android.view.Gravity.CENTER); t.setPadding(24,0,24,36); return t; }
 TextView card(String text){ TextView t=new TextView(this); t.setText(text); t.setTextSize(19); t.setTextColor(INK); t.setLineSpacing(0,1.35f); t.setPadding(44,40,44,40); t.setBackground(round(SOFT,36,LINE));
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,12,0,28); t.setLayoutParams(p); return t; }
 EditText searchBox(String hint){ EditText e=new EditText(this); e.setHint(hint); e.setTextSize(18); e.setTextColor(INK); e.setHintTextColor(GREY); e.setSingleLine(false); e.setPadding(48,36,48,36); e.setBackground(round(0xFFFFFFFF,90,LINE));
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,12,0,20); e.setLayoutParams(p); return e; }
 Button pill(String text,int colour,boolean filled){ Button b=new Button(this); b.setText(text); b.setTextSize(16); b.setAllCaps(false); b.setPadding(44,28,44,28);
  b.setTextColor(filled?0xFFFFFFFF:BLUE); b.setBackground(round(filled?colour:0xFFFFFFFF,90,filled?0:LINE));
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-2,-2); p.setMargins(8,10,8,10); b.setLayoutParams(p); return b; }
 Button wide(String text,int colour){ Button b=pill(text,colour,true); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.setMargins(0,10,0,10); b.setLayoutParams(p); return b; }
 LinearLayout page(){ LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(56,40,56,64); root.setBackgroundColor(0xFFFFFFFF); return root; }


 protected void onCreate(Bundle b){ super.onCreate(b);
  ScrollView scroll=new ScrollView(this); scroll.setBackgroundColor(0xFFFFFFFF);
  LinearLayout root=page(); scroll.addView(root);
  root.addView(title("Infinity OS"));
  root.addView(sub("96 kinds - tap a kind to play"));
  final TextView out=card("Welcome tech user support!"); root.addView(out);
  String[] kinds={"Browsers","Search Engines","Android OS Emulators","Blissrooms OS Emulators","Games","GPTs","Music","Video","Photo","Weather","Chat","Shop","Travel","Learn","Art","Food","Fitness","Pets","News","Sports","Home","Science","Dinosaurs","Ocean","Space","Robots","Magic","Zoo","Farm","Racing","Superheroes","Puzzles","Jobs","Books","Dance","Money","Holidays","Tools","Google Apps","Minecraft","Trivia","Ubuntu","Linux Distros","Windows","Game Consoles","App Stores","Coding","Transport","Garden","Pirates","Dragons","Outdoors","Castles","Circus","Snow","Time Travel","Mystery","Construction","Candy","Toys","Unicorns","Fashion","VR","Gadgets","Bugs","Birds","Fairground","Theatre","Board Games","Horses","Jungle","Volcanoes","Crystals","Countries","Aliens","Ghosts","Birthday","Feelings","Dreams","Beach","Bikes","Museums","Feel Better","LineageOS","Windows Vista","Linux Mint","Adrian","Grand Shooter","SkyG","Hydron","Christmas","Kids Edition","Split Screen","Favourites","Search","Settings"};
  int[] cols={BLUE,RED,YELLOW,GREEN};
  for(int i=0;i<kinds.length;i++){ final String k=kinds[i]; Button btn=wide(k,cols[i%4]); root.addView(btn);
   btn.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ out.setText(k+" opened! Endless apps inside Infinity OS."); }}); }
  setContentView(scroll); }

}
