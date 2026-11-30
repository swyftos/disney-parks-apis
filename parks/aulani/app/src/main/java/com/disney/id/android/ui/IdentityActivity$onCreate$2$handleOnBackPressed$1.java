package com.disney.id.android.ui;

import android.webkit.WebView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.FlowResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IdentityActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.ui.IdentityActivity$onCreate$2$handleOnBackPressed$1", f = "IdentityActivity.kt", i = {0, 1}, l = {183, 184}, m = "invokeSuspend", n = {"webView", "webView"}, s = {"L$0", "L$0"})
final class IdentityActivity$onCreate$2$handleOnBackPressed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ IdentityActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityActivity$onCreate$2$handleOnBackPressed$1(IdentityActivity identityActivity, Continuation<? super IdentityActivity$onCreate$2$handleOnBackPressed$1> continuation) {
        super(2, continuation);
        this.this$0 = identityActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityActivity$onCreate$2$handleOnBackPressed$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        if (r7.this$0.getViewModel().complete((kotlin.coroutines.Continuation) r7) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.shouldPreventBack) {
                webView = (WebView) this.this$0.getWindow().getDecorView().findViewWithTag(IdentityActivity.WEB_VIEW_TAG);
                if (webView == null || !webView.canGoBackOrForward(-2)) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(webView);
                    this.label = 1;
                    if (Identity.INSTANCE.setFlowResult$IdentitySDK_release(new FlowResult.UserCancelled(this.this$0.getFlow()), (Continuation) this) != coroutine_suspended) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(webView);
                        this.label = 2;
                    }
                    return coroutine_suspended;
                }
                webView.goBack();
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            webView = (WebView) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(webView);
            this.label = 2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
