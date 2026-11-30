package com.adobe.marketing.mobile.services.ui.message;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DefaultInAppMessageEventHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B#\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0016J\u0017\u0010\u0016\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0002\b\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8A@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler;", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageEventHandler;", "scriptHandlers", "", "", "Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler$WebViewJavascriptInterface;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "(Ljava/util/Map;Lkotlinx/coroutines/CoroutineScope;)V", "<set-?>", "Ljava/lang/ref/WeakReference;", "Landroid/webkit/WebView;", "webView", "getWebView$core_phoneRelease", "()Ljava/lang/ref/WeakReference;", "evaluateJavascript", "", "jsContent", "callback", "Lcom/adobe/marketing/mobile/AdobeCallback;", "handleJavascriptMessage", "handlerName", "onNewWebView", "onNewWebView$core_phoneRelease", "Companion", "WebViewJavascriptInterface", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultInAppMessageEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultInAppMessageEventHandler.kt\ncom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,147:1\n215#2,2:148\n*S KotlinDebug\n*F\n+ 1 DefaultInAppMessageEventHandler.kt\ncom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler\n*L\n126#1:148,2\n*E\n"})
public final class DefaultInAppMessageEventHandler implements InAppMessageEventHandler {
    private static final String LOG_SOURCE = "DefaultInAppMessageEventHandler";
    private final CoroutineScope mainScope;
    private final Map<String, WebViewJavascriptInterface> scriptHandlers;
    private WeakReference<WebView> webView;

    public DefaultInAppMessageEventHandler(Map<String, WebViewJavascriptInterface> scriptHandlers, CoroutineScope mainScope) {
        Intrinsics.checkNotNullParameter(scriptHandlers, "scriptHandlers");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        this.scriptHandlers = scriptHandlers;
        this.mainScope = mainScope;
        this.webView = new WeakReference<>(null);
    }

    public final WeakReference<WebView> getWebView$core_phoneRelease() {
        return this.webView;
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventHandler
    public void handleJavascriptMessage(String handlerName, final AdobeCallback<String> callback) {
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        WebViewJavascriptInterface webViewJavascriptInterface = new WebViewJavascriptInterface(new Function1<String, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$handleJavascriptMessage$javascriptInterface$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String js) {
                Intrinsics.checkNotNullParameter(js, "js");
                callback.call(js);
            }
        });
        this.scriptHandlers.put(handlerName, webViewJavascriptInterface);
        Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Adding javascript interface for handler: " + handlerName, new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new C09281(webViewJavascriptInterface, handlerName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$handleJavascriptMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DefaultInAppMessageEventHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$handleJavascriptMessage$1", f = "DefaultInAppMessageEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $handlerName;
        final /* synthetic */ WebViewJavascriptInterface $javascriptInterface;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09281(WebViewJavascriptInterface webViewJavascriptInterface, String str, Continuation<? super C09281> continuation) {
            super(2, continuation);
            this.$javascriptInterface = webViewJavascriptInterface;
            this.$handlerName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultInAppMessageEventHandler.this.new C09281(this.$javascriptInterface, this.$handlerName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView webView = DefaultInAppMessageEventHandler.this.getWebView$core_phoneRelease().get();
            if (webView == null) {
                Log.warning(ServiceConstants.LOG_TAG, DefaultInAppMessageEventHandler.LOG_SOURCE, "Web view is null. Cannot add javascript interface.", new Object[0]);
                return Unit.INSTANCE;
            }
            webView.addJavascriptInterface(this.$javascriptInterface, this.$handlerName);
            return Unit.INSTANCE;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.message.InAppMessageEventHandler
    public void evaluateJavascript(String jsContent, AdobeCallback<String> callback) {
        Intrinsics.checkNotNullParameter(jsContent, "jsContent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (jsContent.length() == 0) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Javascript content is empty. Cannot evaluate javascript.", new Object[0]);
            return;
        }
        WebView webView = this.webView.get();
        if (webView == null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Web view is null. Cannot evaluate javascript.", new Object[0]);
            return;
        }
        try {
            BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new AnonymousClass1(webView, URLDecoder.decode(jsContent, "UTF-8"), callback, null), 3, null);
        } catch (UnsupportedEncodingException e) {
            Log.warning(ServiceConstants.LOG_TAG, LOG_SOURCE, "Unsupported encoding exception while decoding javascript content. " + e.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultInAppMessageEventHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1", f = "DefaultInAppMessageEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebView $activeWebView;
        final /* synthetic */ AdobeCallback<String> $callback;
        final /* synthetic */ String $urlDecodedString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WebView webView, String str, AdobeCallback<String> adobeCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activeWebView = webView;
            this.$urlDecodedString = str;
            this.$callback = adobeCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activeWebView, this.$urlDecodedString, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView webView = this.$activeWebView;
            String str = this.$urlDecodedString;
            final AdobeCallback<String> adobeCallback = this.$callback;
            webView.evaluateJavascript(str, new ValueCallback() { // from class: com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    DefaultInAppMessageEventHandler.AnonymousClass1.invokeSuspend$lambda$0(adobeCallback, (String) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AdobeCallback adobeCallback, String str) {
            Log.trace(ServiceConstants.LOG_TAG, DefaultInAppMessageEventHandler.LOG_SOURCE, "Invoking callback with result: " + str, new Object[0]);
            adobeCallback.call(str);
        }
    }

    public final void onNewWebView$core_phoneRelease(WebView webView) {
        Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Internal web view was reset.", new Object[0]);
        if (webView != null) {
            this.webView = new WeakReference<>(webView);
            for (Map.Entry<String, WebViewJavascriptInterface> entry : this.scriptHandlers.entrySet()) {
                String key = entry.getKey();
                WebViewJavascriptInterface value = entry.getValue();
                Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Re-adding javascript interface for handler: " + key, new Object[0]);
                webView.addJavascriptInterface(value, key);
            }
        }
    }

    /* JADX INFO: compiled from: DefaultInAppMessageEventHandler.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0004H\u0007R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler$WebViewJavascriptInterface;", "", "callback", "Lkotlin/Function1;", "", "", "(Lkotlin/jvm/functions/Function1;)V", "run", "js", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class WebViewJavascriptInterface {
        private final Function1<String, Unit> callback;

        /* JADX WARN: Multi-variable type inference failed */
        public WebViewJavascriptInterface(Function1<? super String, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
        }

        @JavascriptInterface
        public final void run(String js) {
            Intrinsics.checkNotNullParameter(js, "js");
            this.callback.invoke(js);
        }
    }
}
