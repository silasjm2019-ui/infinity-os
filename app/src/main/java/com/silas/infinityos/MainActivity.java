
package com.silas.infinityos;
import android.app.Activity; import android.os.Bundle; import android.widget.*; import android.view.View; import android.graphics.Color;
public class MainActivity extends Activity {
 protected void onCreate(Bundle b){ super.onCreate(b);
  ScrollView scroll=new ScrollView(this); LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(36,36,36,36); root.setBackgroundColor(Color.rgb(20,16,48));
  TextView t=new TextView(this); t.setText("Infinity OS"); t.setTextSize(34); t.setTextColor(Color.rgb(255,215,0)); root.addView(t);
  TextView s=new TextView(this); s.setText("96 kinds - tap a kind to play"); s.setTextSize(18); s.setTextColor(Color.WHITE); root.addView(s);
  final TextView out=new TextView(this); out.setText("Welcome tech user support!"); out.setTextSize(19); out.setTextColor(Color.rgb(160,240,255)); root.addView(out);
  String[] kinds={"Browsers","Search Engines","Android OS Emulators","Blissrooms OS Emulators","Games","GPTs","Music","Video","Photo","Weather","Chat","Shop","Travel","Learn","Art","Food","Fitness","Pets","News","Sports","Home","Science","Dinosaurs","Ocean","Space","Robots","Magic","Zoo","Farm","Racing","Superheroes","Puzzles","Jobs","Books","Dance","Money","Holidays","Tools","Google Apps","Minecraft","Trivia","Ubuntu","Linux Distros","Windows","Game Consoles","App Stores","Coding","Transport","Garden","Pirates","Dragons","Outdoors","Castles","Circus","Snow","Time Travel","Mystery","Construction","Candy","Toys","Unicorns","Fashion","VR","Gadgets","Bugs","Birds","Fairground","Theatre","Board Games","Horses","Jungle","Volcanoes","Crystals","Countries","Aliens","Ghosts","Birthday","Feelings","Dreams","Beach","Bikes","Museums","Feel Better","LineageOS","Windows Vista","Linux Mint","Adrian","Grand Shooter","SkyG","Hydron","Christmas","Kids Edition","Split Screen","Favourites","Search","Settings"};
  for(final String k: kinds){ Button btn=new Button(this); btn.setText(k); root.addView(btn); btn.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ out.setText(k+" opened! Endless apps inside Infinity OS."); }}); }
  scroll.addView(root); setContentView(scroll); }
}
