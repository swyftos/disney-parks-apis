package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.widget.Button;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.SelectedAddOnBottomSheetRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.AnimationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\"\u0010\f\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"SHOW_CANCEL_BUTTON_ANIMATION_DURATION", "", "HIDE_CANCEL_BUTTON_ANIMATION_DURATION", "showCancelButtonAnimation", "", "Landroid/widget/Button;", "addOnInfo", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;", "cancelButtonHeight", "", "bottomSheetHandler", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler;", "hideCancelButtonAnimation", "onAnimationEndBlock", "Lkotlin/Function0;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AddOnFragmentExtKt {
    private static final long HIDE_CANCEL_BUTTON_ANIMATION_DURATION = 100;
    private static final long SHOW_CANCEL_BUTTON_ANIMATION_DURATION = 100;

    public static final void hideCancelButtonAnimation(@NotNull final Button button, int i, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onAnimationEndBlock");
        ValueAnimator valueAnimatorAnimatorHeight = AnimationKt.animatorHeight(button, i, 0);
        valueAnimatorAnimatorHeight.setDuration(100L);
        valueAnimatorAnimatorHeight.addListener(new com.disney.wdpro.facilityui.activities.a() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragmentExtKt$hideCancelButtonAnimation$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ViewExtensionsKt.setAsGone(button);
                function0.invoke();
            }
        });
        valueAnimatorAnimatorHeight.start();
    }

    public static final void showCancelButtonAnimation(@NotNull final Button button, @NotNull final SelectedAddOnBottomSheetRecyclerModel selectedAddOnBottomSheetRecyclerModel, int i, @NotNull final AddOnBottomSheetHandler addOnBottomSheetHandler) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(selectedAddOnBottomSheetRecyclerModel, "addOnInfo");
        Intrinsics.checkNotNullParameter(addOnBottomSheetHandler, "bottomSheetHandler");
        ValueAnimator valueAnimatorAnimatorHeight = AnimationKt.animatorHeight(button, 0, i);
        valueAnimatorAnimatorHeight.setDuration(100L);
        valueAnimatorAnimatorHeight.addListener(new com.disney.wdpro.facilityui.activities.a() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragmentExtKt$showCancelButtonAnimation$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                addOnBottomSheetHandler.showAddOnSelection(selectedAddOnBottomSheetRecyclerModel);
            }

            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                ViewExtensionsKt.setAsVisible(button);
            }
        });
        valueAnimatorAnimatorHeight.start();
    }
}
