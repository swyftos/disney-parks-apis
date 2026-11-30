package vd;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.adobe.marketing.mobile.AdobeCallback;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0002\u000e\u0012B%\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R4\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00168A@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lvd/a;", "Lvd/d;", "", "", "Lvd/a$b;", "scriptHandlers", "Lkotlinx/coroutines/p0;", "mainScope", "<init>", "(Ljava/util/Map;Lkotlinx/coroutines/p0;)V", "jsContent", "Lcom/adobe/marketing/mobile/AdobeCallback;", "callback", "", "a", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "Landroid/webkit/WebView;", "webView", "b", "(Landroid/webkit/WebView;)V", "Ljava/util/Map;", "Lkotlinx/coroutines/p0;", "Ljava/lang/ref/WeakReference;", "<set-?>", "c", "Ljava/lang/ref/WeakReference;", "getWebView$core_phoneRelease", "()Ljava/lang/ref/WeakReference;", "d", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultInAppMessageEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultInAppMessageEventHandler.kt\ncom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,147:1\n215#2,2:148\n*S KotlinDebug\n*F\n+ 1 DefaultInAppMessageEventHandler.kt\ncom/adobe/marketing/mobile/services/ui/message/DefaultInAppMessageEventHandler\n*L\n126#1:148,2\n*E\n"})
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, b> scriptHandlers;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final p0 mainScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private WeakReference<WebView> webView;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lvd/a$b;", "", "Lkotlin/Function1;", "", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "js", "run", "(Ljava/lang/String;)V", "a", "Lkotlin/jvm/functions/Function1;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Function1<String, Unit> callback;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "callback");
            this.callback = function1;
        }

        @JavascriptInterface
        public final void run(@NotNull String js) {
            Intrinsics.checkNotNullParameter(js, "js");
            this.callback.invoke(js);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler$evaluateJavascript$1", f = "DefaultInAppMessageEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ WebView p;
        final /* synthetic */ String q;
        final /* synthetic */ AdobeCallback<String> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(WebView webView, String str, AdobeCallback<String> adobeCallback, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = webView;
            this.q = str;
            this.r = adobeCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(AdobeCallback adobeCallback, String str) {
            t.e("Services", "DefaultInAppMessageEventHandler", "Invoking callback with result: " + str, new Object[0]);
            adobeCallback.b(str);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.p, this.q, this.r, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView webView = this.p;
            String str = this.q;
            final AdobeCallback<String> adobeCallback = this.r;
            webView.evaluateJavascript(str, new ValueCallback() { // from class: vd.b
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    a.c.c(adobeCallback, (String) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull Map<String, b> map, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(map, "scriptHandlers");
        Intrinsics.checkNotNullParameter(p0Var, "mainScope");
        this.scriptHandlers = map;
        this.mainScope = p0Var;
        this.webView = new WeakReference<>(null);
    }

    @Override // vd.d
    public void a(@NotNull String jsContent, @NotNull AdobeCallback<String> callback) {
        Intrinsics.checkNotNullParameter(jsContent, "jsContent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (jsContent.length() == 0) {
            t.a("Services", "DefaultInAppMessageEventHandler", "Javascript content is empty. Cannot evaluate javascript.", new Object[0]);
            return;
        }
        WebView webView = this.webView.get();
        if (webView == null) {
            t.a("Services", "DefaultInAppMessageEventHandler", "Web view is null. Cannot evaluate javascript.", new Object[0]);
            return;
        }
        try {
            i.d(this.mainScope, (CoroutineContext) null, (r0) null, new c(webView, URLDecoder.decode(jsContent, "UTF-8"), callback, null), 3, (Object) null);
        } catch (UnsupportedEncodingException e) {
            t.f("Services", "DefaultInAppMessageEventHandler", "Unsupported encoding exception while decoding javascript content. " + e.getMessage(), new Object[0]);
        }
    }

    public final void b(@Nullable WebView webView) {
        t.a("Services", "DefaultInAppMessageEventHandler", "Internal web view was reset.", new Object[0]);
        if (webView != null) {
            this.webView = new WeakReference<>(webView);
            for (Map.Entry<String, b> entry : this.scriptHandlers.entrySet()) {
                String key = entry.getKey();
                b value = entry.getValue();
                t.a("Services", "DefaultInAppMessageEventHandler", "Re-adding javascript interface for handler: " + key, new Object[0]);
                webView.addJavascriptInterface(value, key);
            }
        }
    }
}
