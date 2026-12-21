package com.braze.ui.inappmessage;

import Ca.e;
import Da.b;
import Ka.p;
import Xa.L;
import android.app.Activity;
import android.view.View;
import com.braze.models.inappmessage.IInAppMessage;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: BrazeInAppMessageManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@f(c = "com.braze.ui.inappmessage.BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1", f = "BrazeInAppMessageManager.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Landroid/view/View;", "<anonymous>", "(LXa/L;)Landroid/view/View;"}, k = 3, mv = {2, 0, 0})
final class BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1 extends l implements p<L, e<? super View>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ IInAppMessage $inAppMessage;
    final /* synthetic */ IInAppMessageViewFactory $inAppMessageViewFactory;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1(IInAppMessageViewFactory iInAppMessageViewFactory, Activity activity, IInAppMessage iInAppMessage, e<? super BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1> eVar) {
        super(2, eVar);
        this.$inAppMessageViewFactory = iInAppMessageViewFactory;
        this.$activity = activity;
        this.$inAppMessage = iInAppMessage;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final e<G> create(Object obj, e<?> eVar) {
        return new BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1(this.$inAppMessageViewFactory, this.$activity, this.$inAppMessage, eVar);
    }

    @Override // Ka.p
    public final Object invoke(L l10, e<? super View> eVar) {
        return ((BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1) create(l10, eVar)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        b.f();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s.b(obj);
        return this.$inAppMessageViewFactory.createInAppMessageView(this.$activity, this.$inAppMessage);
    }
}
