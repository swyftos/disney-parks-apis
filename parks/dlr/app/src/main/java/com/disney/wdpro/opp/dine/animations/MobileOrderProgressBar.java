package com.disney.wdpro.opp.dine.animations;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import be.j;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/animations/MobileOrderProgressBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbe/j;", "composition", "", "shouldAnimate", "", "progress", "", "setComposition", "(Lbe/j;ZF)V", "", "orderState", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "arrivalWindowModel", "setToState", "(ILcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;)V", "animate", "(I)V", "hide", "()V", "Lcom/airbnb/lottie/LottieAnimationView;", "progressBarView", "Lcom/airbnb/lottie/LottieAnimationView;", "placedToPreparing", "Lbe/j;", "preparingToReady", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderProgressBar extends FrameLayout {
    public static final int $stable = 8;

    @Nullable
    private final j placedToPreparing;

    @Nullable
    private final j preparingToReady;

    @NotNull
    private final LottieAnimationView progressBarView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileOrderProgressBar(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.placedToPreparing = (j) v.r(context, "lottie_anim/opp_order_progress_bar_one_to_two.json").b();
        this.preparingToReady = (j) v.r(context, "lottie_anim/opp_order_progress_bar_two_to_three.json").b();
        LottieAnimationView lottieAnimationViewFindViewById = LayoutInflater.from(context).inflate(R.layout.opp_dine_progress_bar, (ViewGroup) this, true).findViewById(R.id.opp_dine_order_status_progress_bar_lottie_view);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.progressBarView = lottieAnimationViewFindViewById;
    }

    private final void setComposition(j composition, boolean shouldAnimate, float progress) {
        if (composition != null) {
            LottieAnimationView lottieAnimationView = this.progressBarView;
            ViewExtensionKt.setAsVisible(lottieAnimationView);
            lottieAnimationView.setComposition(composition);
            lottieAnimationView.setMinProgress(progress);
            if (shouldAnimate) {
                lottieAnimationView.u();
            }
        }
    }

    static /* synthetic */ void setComposition$default(MobileOrderProgressBar mobileOrderProgressBar, j jVar, boolean z, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mobileOrderProgressBar.setComposition(jVar, z, f);
    }

    public final void animate(int orderState) {
        if (orderState == 2) {
            setComposition$default(this, this.placedToPreparing, true, 0.0f, 4, null);
        } else if (orderState != 3) {
            hide();
        } else {
            setComposition$default(this, this.preparingToReady, true, 0.0f, 4, null);
        }
    }

    public final void hide() {
        ViewExtensionKt.setAsGone(this.progressBarView);
    }

    public final void setToState(int orderState, @Nullable OrderArrivalWindowModel arrivalWindowModel) {
        if (orderState == 1) {
            if (arrivalWindowModel == null || arrivalWindowModel.isActive()) {
                setComposition$default(this, this.placedToPreparing, false, 0.0f, 6, null);
                return;
            } else {
                hide();
                return;
            }
        }
        if (orderState == 2) {
            setComposition$default(this, this.preparingToReady, false, 0.0f, 6, null);
        } else if (orderState != 3) {
            hide();
        } else {
            setComposition$default(this, this.preparingToReady, false, 1.0f, 2, null);
        }
    }
}
