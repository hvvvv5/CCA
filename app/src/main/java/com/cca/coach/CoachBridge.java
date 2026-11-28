package com.cca.coach;
import android.content.*;import android.webkit.*;import android.os.*;import android.app.*;import android.net.Uri;import android.provider.Settings;
class CoachBridge {
 final Context c;final CoachEngine engine; final Handler main=new Handler(Looper.getMainLooper());final WebView web;
 CoachBridge(Context c,WebView w){this.c=c;web=w;engine=new CoachEngine(c,w);}
 @JavascriptInterface public void analyse(String fen,int elo,int millis){engine.analyse(fen,elo,millis);}
 @JavascriptInterface public void cancel(){engine.cancel();}
 @JavascriptInterface public String read(String key){return c.getSharedPreferences("cca_v2",0).getString(key,"");}
 @JavascriptInterface public void write(String key,String value){if(key.length()<40&&value.length()<3000000)c.getSharedPreferences("cca_v2",0).edit().putString(key,value).apply();}
 @JavascriptInterface public void share(String text){main.post(()->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,text);Intent chooser=Intent.createChooser(i,"CCA");chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(chooser);});}
 @JavascriptInterface public void start(){main.post(()->{if(!Settings.canDrawOverlays(c)){Intent i=new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+c.getPackageName()));i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(i);return;}c.startForegroundService(new Intent(c,CoachService.class));if(c instanceof Activity)((Activity)c).moveTaskToBack(true);});}
 @JavascriptInterface public void stop(){main.post(()->c.stopService(new Intent(c,CoachService.class)));}
 @JavascriptInterface public void openApp(){main.post(()->{Intent i=new Intent(c,MainActivity.class);i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(i);});}
 @JavascriptInterface public void importFile(){main.post(()->{if(c instanceof MainActivity)((MainActivity)c).pickFile();else openApp();});}
 @JavascriptInterface public void exportFile(String data,String name){main.post(()->{if(c instanceof MainActivity)((MainActivity)c).saveFile(data,name);else share(data);});}
 static void configure(WebView w,CoachBridge b){w.setBackgroundColor(android.graphics.Color.TRANSPARENT);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.getSettings().setAllowFileAccess(false);w.getSettings().setAllowContentAccess(false);w.addJavascriptInterface(b,"Coach");w.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}});}
}
