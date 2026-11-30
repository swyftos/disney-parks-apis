package com.disney.wdpro.opp.dine.animations;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rx.f;
import rx.h;
import ud.j;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/animations/MobileOrderProgressBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "progressBarView", "Lcom/airbnb/lottie/LottieAnimationView;", "Lud/j;", "placedToPreparing", "Lud/j;", "preparingToReady", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderProgressBar extends FrameLayout {
    private final j placedToPreparing;
    private final j preparingToReady;
    private final LottieAnimationView progressBarView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileOrderProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.placedToPreparing = (j) v.r(context, "lottie_anim/opp_order_progress_bar_one_to_two.json").b();
        this.preparingToReady = (j) v.r(context, "lottie_anim/opp_order_progress_bar_two_to_three.json").b();
        LottieAnimationView lottieAnimationViewFindViewById = LayoutInflater.from(context).inflate(h.opp_dine_progress_bar, (ViewGroup) this, true).findViewById(f.opp_dine_order_status_progress_bar_lottie_view);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.progressBarView = lottieAnimationViewFindViewById;
    }
}
