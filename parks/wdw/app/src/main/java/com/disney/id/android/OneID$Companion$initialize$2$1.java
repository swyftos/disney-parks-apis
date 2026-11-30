package com.disney.id.android;

import android.webkit.WebView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.lightbox.LightboxWebView;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import com.disney.id.android.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$2$1", f = "OneID.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OneID$Companion$initialize$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Config $config;
    final /* synthetic */ OneID $this_apply;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneID$Companion$initialize$2$1(Config config, OneID oneID, Continuation<? super OneID$Companion$initialize$2$1> continuation) {
        super(2, continuation);
        this.$config = config;
        this.$this_apply = oneID;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        OneID$Companion$initialize$2$1 oneID$Companion$initialize$2$1 = new OneID$Companion$initialize$2$1(this.$config, this.$this_apply, continuation);
        oneID$Companion$initialize$2$1.L$0 = obj;
        return oneID$Companion$initialize$2$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$config.getLogLevel().compareTo(OneID.LogLevel.DEBUG) >= 0 && OneID.Environment.PROD != this.$config.getEnvironment()) {
            try {
                WebView.setWebContentsDebuggingEnabled(true);
            } catch (Exception unused) {
                Logger logger$OneID_release = this.$this_apply.getLogger$OneID_release();
                String str = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.e$default(logger$OneID_release, str, "Unable to get webView", null, 4, null);
            }
        }
        OneID oneID = this.$this_apply;
        LightboxWebView lightboxWebView = null;
        LightboxWebView oneIDWebView$default = OneIDWebViewFactory.getOneIDWebView$default(oneID.getOneIDWebViewFactory$OneID_release(), null, 1, null);
        if (oneIDWebView$default == null) {
            Logger logger$OneID_release2 = this.$this_apply.getLogger$OneID_release();
            String str2 = OneID.TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
            Logger.DefaultImpls.e$default(logger$OneID_release2, str2, "Unable to get webView", null, 4, null);
        } else {
            lightboxWebView = oneIDWebView$default;
        }
        oneID.setOneIDWebView$OneID_release(lightboxWebView);
        LightboxWebView oneIDWebView = this.$this_apply.getOneIDWebView();
        if (oneIDWebView != null) {
            oneIDWebView.setOwner(this.$this_apply.webViewOwner);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
