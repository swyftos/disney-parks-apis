package com.disney.wdpro.opp.dine.animations;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.f;
import rx.h;
import ud.j;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/opp/dine/animations/LottieAnimationQueueView;", "lottieAnimationQueueView", "Lcom/disney/wdpro/opp/dine/animations/LottieAnimationQueueView;", "Lud/j;", "inactive", "Lud/j;", "active", "preparing", "ready", "activeToPreparing", "preparingToReady", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderStatusIllustration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderStatusIllustration.kt\ncom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class MobileOrderStatusIllustration extends FrameLayout {
    private final j active;
    private final j activeToPreparing;
    private final j inactive;
    private final LottieAnimationQueueView lottieAnimationQueueView;
    private final j preparing;
    private final j preparingToReady;
    private final j ready;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileOrderStatusIllustration(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.inactive = (j) v.r(context, "lottie_anim/opp_order_state_inactive.json").b();
        this.active = (j) v.r(context, "lottie_anim/opp_order_state_active.json").b();
        this.preparing = (j) v.r(context, "lottie_anim/opp_order_state_being_prepared.json").b();
        this.ready = (j) v.r(context, "lottie_anim/opp_order_state_ready.json").b();
        this.activeToPreparing = (j) v.r(context, "lottie_anim/opp_order_state_active_transition.json").b();
        this.preparingToReady = (j) v.r(context, "lottie_anim/opp_order_state_being_prepared_transition.json").b();
        View viewFindViewById = LayoutInflater.from(context).inflate(h.opp_dine_order_status_illustration_layout, (ViewGroup) this, true).findViewById(f.opp_dine_order_status_lottie_queue_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.lottieAnimationQueueView = (LottieAnimationQueueView) viewFindViewById;
    }
}
