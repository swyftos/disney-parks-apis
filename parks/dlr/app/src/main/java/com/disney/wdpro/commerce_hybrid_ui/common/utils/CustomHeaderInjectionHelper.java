package com.disney.wdpro.commerce_hybrid_ui.common.utils;

import android.webkit.WebView;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.models.CommerceHybridCustomHeader;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.CustomHeaderInjectionHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J:\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/utils/CustomHeaderInjectionHelper;", "", "<init>", "()V", "getInjectionScript", "", "headers", "", "webBaseUrl", "inject", "", "isCustomHeaderEnabled", "", "webView", "Landroid/webkit/WebView;", "getHeaders", "", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomHeaderInjectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomHeaderInjectionHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/CustomHeaderInjectionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1869#2,2:111\n*S KotlinDebug\n*F\n+ 1 CustomHeaderInjectionHelper.kt\ncom/disney/wdpro/commerce_hybrid_ui/common/utils/CustomHeaderInjectionHelper\n*L\n103#1:111,2\n*E\n"})
public final class CustomHeaderInjectionHelper {

    @NotNull
    public static final CustomHeaderInjectionHelper INSTANCE = new CustomHeaderInjectionHelper();

    private CustomHeaderInjectionHelper() {
    }

    public static /* synthetic */ String getInjectionScript$default(CustomHeaderInjectionHelper customHeaderInjectionHelper, Map map, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return customHeaderInjectionHelper.getInjectionScript(map, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getInjectionScript$lambda$0(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return "config.headers['" + ((String) entry.getKey()) + "'] = '" + ((String) entry.getValue()) + "';";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getInjectionScript$lambda$1(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return "this.setRequestHeader('" + ((String) entry.getKey()) + "', '" + ((String) entry.getValue()) + "');";
    }

    public static /* synthetic */ void inject$default(CustomHeaderInjectionHelper customHeaderInjectionHelper, boolean z, WebView webView, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        customHeaderInjectionHelper.inject(z, webView, map, str);
    }

    @NotNull
    public final Map<String, String> getHeaders(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "commerceHybridSecretConfig");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (commerceHybridSecretConfig.getCustomHeaderEnabled()) {
            for (CommerceHybridCustomHeader commerceHybridCustomHeader : commerceHybridSecretConfig.getCommerceHybridCustomHeaders()) {
                linkedHashMap.put(commerceHybridCustomHeader.getKey(), commerceHybridCustomHeader.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final String getInjectionScript(@NotNull Map<String, String> headers, @Nullable String webBaseUrl) {
        String str;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(headers, "headers");
        String strReplace$default2 = (webBaseUrl == null || (strReplace$default = StringsKt.replace$default(webBaseUrl, "https:", "", false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default, CommerceHybridConstants.TRAILING_SLASH, "", false, 4, (Object) null);
        String strJoinToString$default = CollectionsKt.joinToString$default(headers.entrySet(), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: vl.a
            public final Object invoke(Object obj) {
                return CustomHeaderInjectionHelper.getInjectionScript$lambda$0((Map.Entry) obj);
            }
        }, 30, (Object) null);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(headers.entrySet(), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: vl.b
            public final Object invoke(Object obj) {
                return CustomHeaderInjectionHelper.getInjectionScript$lambda$1((Map.Entry) obj);
            }
        }, 30, (Object) null);
        if (strReplace$default2 != null) {
            str = "if (!window.location.hostname.endsWith('" + strReplace$default2 + "')) return;";
        } else {
            str = "";
        }
        return StringsKt.trimIndent("\n           (function() {\n               " + str + "\n               if (window.__headersApplied) return;\n               // 1. Overwrite Fetch\n               const orgFetch = window.fetch;\n               window.fetch = function() {\n                   var args = Array.prototype.slice.call(arguments);\n                   var requestUrl = args[0];\n               \n                   var urlString = null;\n               \n                   if (typeof requestUrl === 'string') {\n                       urlString = requestUrl;\n                   } else if (requestUrl && requestUrl.url) {\n                       urlString = requestUrl.url;\n                   }\n                   if (urlString) {\n                       try {\n                           var parsedUrl = new URL(urlString, window.location.origin);\n                           if (parsedUrl.hostname.endsWith('" + strReplace$default2 + "')) {\n                               if (args.length < 2 || typeof args[1] !== 'object') {\n                                   args[1] = {};\n                               }\n                               if (!args[1].headers) {\n                                   args[1].headers = {};\n                               }\n                               " + strJoinToString$default + "\n                           }\n                       } catch (e) {\n                           console.warn('Header injection skipped: invalid URL', e);\n                       }\n                   }\n                   return orgFetch.apply(this, args);\n               };\n               // 2. Overwrite XHR\n               const orgOpen = XMLHttpRequest.prototype.open;\n               XMLHttpRequest.prototype.open = function(method, url) {\n                   this.__requestUrl = url;\n                   return orgOpen.apply(this, arguments);\n               };\n               \n               const orgSend = XMLHttpRequest.prototype.send;\n               XMLHttpRequest.prototype.send = function() {\n                   try {\n                       if (this.__requestUrl) {\n                           var parsedUrl = new URL(this.__requestUrl, window.location.origin);\n              \n                           if (parsedUrl.hostname.endsWith('" + strReplace$default2 + "')) {\n                               " + strJoinToString$default2 + "\n                           }\n                       }\n                   } catch (e) {\n                       console.warn('XHR header injection skipped', e);\n                   }\n                   return orgSend.apply(this, arguments);\n               };\n               window.__headersApplied = true;\n           })();\n           ");
    }

    public final void inject(boolean isCustomHeaderEnabled, @Nullable WebView webView, @NotNull Map<String, String> headers, @Nullable String webBaseUrl) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (!isCustomHeaderEnabled || headers.isEmpty()) {
            return;
        }
        String injectionScript = getInjectionScript(headers, webBaseUrl);
        if (webView != null) {
            webView.evaluateJavascript(injectionScript, null);
        }
    }
}
