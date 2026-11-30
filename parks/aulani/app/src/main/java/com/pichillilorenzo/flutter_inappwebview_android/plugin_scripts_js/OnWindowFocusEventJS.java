package com.pichillilorenzo.flutter_inappwebview_android.plugin_scripts_js;

import com.pichillilorenzo.flutter_inappwebview_android.types.PluginScript;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserScriptInjectionTime;

/* JADX INFO: compiled from: r8-map-id-3be4532bace7c55c13e5318bfcf038bc87d143fe8a84a129e2905f9840de62f8 */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OnWindowFocusEventJS {
    public static final String ON_WINDOW_FOCUS_EVENT_JS_PLUGIN_SCRIPT_GROUP_NAME = "IN_APP_WEBVIEW_ON_WINDOW_FOCUS_EVENT_JS_PLUGIN_SCRIPT";
    public static final String ON_WINDOW_FOCUS_EVENT_JS_SOURCE = "(function(){  window.addEventListener('focus', function(e) {    window.flutter_inappwebview.callHandler('onWindowFocus');  });})();";
    public static final PluginScript ON_WINDOW_FOCUS_EVENT_JS_PLUGIN_SCRIPT = new PluginScript(ON_WINDOW_FOCUS_EVENT_JS_PLUGIN_SCRIPT_GROUP_NAME, ON_WINDOW_FOCUS_EVENT_JS_SOURCE, UserScriptInjectionTime.AT_DOCUMENT_START, null, false, null);
}
