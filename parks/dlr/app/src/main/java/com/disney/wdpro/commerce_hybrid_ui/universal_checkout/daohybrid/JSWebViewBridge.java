package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid;

import android.webkit.JavascriptInterface;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\u0006J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001R\u001e\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/JSWebViewBridge;", "", "<init>", "()V", "registeredMethods", "", "", "generateApiFromRegisteredMethods", "buildJavaScriptMethod", "jsFunctionName", "nativeMethodName", "registerFunctionWithNativeMethod", "", "jsFunction", "nativeMethod", "buildJSBridge", "jsInterfaceObj", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JSWebViewBridge {

    @NotNull
    private final Map<String, String> registeredMethods = new HashMap();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String APP_JS_BRIDGE = "JPKJSBridgeHandler";

    @NotNull
    private static String JS_VAR_NAME_FOR_BRIDGE = "JPKJavaScriptBridgeHandler";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002¢\u0006\u0002\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/JSWebViewBridge$Companion;", "", "<init>", "()V", "APP_JS_BRIDGE", "", "getAPP_JS_BRIDGE", "()Ljava/lang/String;", "setAPP_JS_BRIDGE", "(Ljava/lang/String;)V", "JS_VAR_NAME_FOR_BRIDGE", "getJS_VAR_NAME_FOR_BRIDGE", "setJS_VAR_NAME_FOR_BRIDGE", "getJsInterfaceMethods", "", "Ljava/lang/reflect/Method;", "jsInterfaceClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)[Ljava/lang/reflect/Method;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJSWebViewBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSWebViewBridge.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/JSWebViewBridge$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,93:1\n37#2,2:94\n*S KotlinDebug\n*F\n+ 1 JSWebViewBridge.kt\ncom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/JSWebViewBridge$Companion\n*L\n89#1:94,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method[] getJsInterfaceMethods(Class<?> jsInterfaceClass) {
            ArrayList arrayList = new ArrayList();
            Method[] methods = jsInterfaceClass.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                if (method.isAnnotationPresent(JavascriptInterface.class)) {
                    arrayList.add(method);
                }
            }
            return (Method[]) arrayList.toArray(new Method[0]);
        }

        @NotNull
        public final String getAPP_JS_BRIDGE() {
            return JSWebViewBridge.APP_JS_BRIDGE;
        }

        @NotNull
        public final String getJS_VAR_NAME_FOR_BRIDGE() {
            return JSWebViewBridge.JS_VAR_NAME_FOR_BRIDGE;
        }

        public final void setAPP_JS_BRIDGE(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            JSWebViewBridge.APP_JS_BRIDGE = str;
        }

        public final void setJS_VAR_NAME_FOR_BRIDGE(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            JSWebViewBridge.JS_VAR_NAME_FOR_BRIDGE = str;
        }

        private Companion() {
        }
    }

    private final String buildJavaScriptMethod(String jsFunctionName, String nativeMethodName) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s : function(params) {%s.%s(this.createArguments(params));}", Arrays.copyOf(new Object[]{jsFunctionName, APP_JS_BRIDGE, nativeMethodName}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void buildJSBridge(@Nullable Object jsInterfaceObj) {
        if (jsInterfaceObj == null) {
            return;
        }
        for (Method method : INSTANCE.getJsInterfaceMethods(jsInterfaceObj.getClass())) {
            JSWebViewBridgeMapping jSWebViewBridgeMapping = (JSWebViewBridgeMapping) method.getAnnotation(JSWebViewBridgeMapping.class);
            String strValue = jSWebViewBridgeMapping != null ? jSWebViewBridgeMapping.value() : "";
            if (strValue.length() == 0) {
                strValue = method.getName();
                Intrinsics.checkNotNullExpressionValue(strValue, "getName(...)");
            }
            registerFunctionWithNativeMethod(strValue, method.getName());
        }
    }

    @NotNull
    public final String generateApiFromRegisteredMethods() {
        StringBuilder sb = new StringBuilder();
        sb.append("var " + JS_VAR_NAME_FOR_BRIDGE + " = {");
        sb.append("createArguments : function(params) {var args;if (params !== undefined && params !== null) {args = Object.keys(params).map(function(key){return encodeURIComponent(key) + '=' + encodeURIComponent(params[key]);}).join('&');}return args;}");
        for (Map.Entry<String, String> entry : this.registeredMethods.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNull(key);
            String value = entry.getValue();
            sb.append(CheckoutConstants.PRODUCT_STRING_JOINER_COMMA);
            sb.append(buildJavaScriptMethod(key, value));
        }
        sb.append("};");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void registerFunctionWithNativeMethod(@Nullable String jsFunction, @Nullable String nativeMethod) {
        this.registeredMethods.put(jsFunction, nativeMethod);
    }
}
