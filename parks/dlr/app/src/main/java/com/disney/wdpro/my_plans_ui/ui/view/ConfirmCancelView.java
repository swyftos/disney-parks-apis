package com.disney.wdpro.my_plans_ui.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.databinding.ButtonCancelReservationBinding;
import com.disney.wdpro.my_plans_ui.databinding.ViewConfirmCancelBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u000e\u0010 \u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0015J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010$\u001a\u00020\u0019J\u0006\u0010%\u001a\u00020\u0019J&\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/view/ConfirmCancelView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "accessibilityDelay", "", "viewVisible", "", "viewInvisible", "viewConfirmCancelBinding", "Lcom/disney/wdpro/my_plans_ui/databinding/ViewConfirmCancelBinding;", "buttonCancelReservationBinding", "Lcom/disney/wdpro/my_plans_ui/databinding/ButtonCancelReservationBinding;", "onConfirmClickListener", "Landroid/view/View$OnClickListener;", "onCancelClickListener", "onCTAButtonClickListener", "init", "", "requestFocus", "view", "Landroid/view/View;", "toggleViews", "viewToHide", "viewToShow", "setConfirmClickListener", "setCancelClickListener", "onCancelListener", "setCTAButtonClickListener", "showButtonView", "showConfirmCancelView", "setLocalizedTexts", "cancelButtonText", "", "confirmTitle", "noGoBackText", "yesCancelText", "toggleProgressView", "showProgress", "", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConfirmCancelView extends RelativeLayout {
    private final long accessibilityDelay;
    private ButtonCancelReservationBinding buttonCancelReservationBinding;

    @Nullable
    private View.OnClickListener onCTAButtonClickListener;

    @Nullable
    private View.OnClickListener onCancelClickListener;

    @Nullable
    private View.OnClickListener onConfirmClickListener;
    private ViewConfirmCancelBinding viewConfirmCancelBinding;
    private final float viewInvisible;
    private final float viewVisible;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmCancelView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(ConfirmCancelView confirmCancelView, View view) {
        View.OnClickListener onClickListener = confirmCancelView.onConfirmClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(ConfirmCancelView confirmCancelView, View view) {
        View.OnClickListener onClickListener = confirmCancelView.onCancelClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        } else {
            confirmCancelView.showConfirmCancelView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2(ConfirmCancelView confirmCancelView, View view) {
        View.OnClickListener onClickListener = confirmCancelView.onCTAButtonClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ButtonCancelReservationBinding buttonCancelReservationBinding = confirmCancelView.buttonCancelReservationBinding;
        ViewConfirmCancelBinding viewConfirmCancelBinding = null;
        if (buttonCancelReservationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonCancelReservationBinding");
            buttonCancelReservationBinding = null;
        }
        RelativeLayout relativeLayout = buttonCancelReservationBinding.myPlansActionContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "myPlansActionContainer");
        ViewConfirmCancelBinding viewConfirmCancelBinding2 = confirmCancelView.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
        } else {
            viewConfirmCancelBinding = viewConfirmCancelBinding2;
        }
        RelativeLayout relativeLayout2 = viewConfirmCancelBinding.myPlansConfirmViewContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout2, "myPlansConfirmViewContainer");
        confirmCancelView.toggleViews(relativeLayout, relativeLayout2);
    }

    private final void requestFocus(final View view) {
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.view.a
            @Override // java.lang.Runnable
            public final void run() {
                view.sendAccessibilityEvent(8);
            }
        }, this.accessibilityDelay);
    }

    private final void toggleViews(final View viewToHide, final View viewToShow) {
        viewToHide.animate().alpha(this.viewInvisible).withEndAction(new Runnable() { // from class: com.disney.wdpro.my_plans_ui.ui.view.e
            @Override // java.lang.Runnable
            public final void run() {
                ConfirmCancelView.toggleViews$lambda$0(viewToShow, this, viewToHide);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleViews$lambda$0(View view, ConfirmCancelView confirmCancelView, View view2) {
        view.setVisibility(0);
        view.animate().alpha(confirmCancelView.viewVisible);
        view2.setVisibility(8);
        ViewConfirmCancelBinding viewConfirmCancelBinding = confirmCancelView.viewConfirmCancelBinding;
        ViewConfirmCancelBinding viewConfirmCancelBinding2 = null;
        if (viewConfirmCancelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding = null;
        }
        if (viewConfirmCancelBinding.confirmViewTitleText.getVisibility() != 8) {
            ViewConfirmCancelBinding viewConfirmCancelBinding3 = confirmCancelView.viewConfirmCancelBinding;
            if (viewConfirmCancelBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            } else {
                viewConfirmCancelBinding2 = viewConfirmCancelBinding3;
            }
            TextView textView = viewConfirmCancelBinding2.confirmViewTitleText;
            Intrinsics.checkNotNullExpressionValue(textView, "confirmViewTitleText");
            confirmCancelView.requestFocus(textView);
            return;
        }
        ViewConfirmCancelBinding viewConfirmCancelBinding4 = confirmCancelView.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
        } else {
            viewConfirmCancelBinding2 = viewConfirmCancelBinding4;
        }
        RelativeLayout relativeLayout = viewConfirmCancelBinding2.myPlansConfirmViewContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "myPlansConfirmViewContainer");
        confirmCancelView.requestFocus(relativeLayout);
    }

    public final void init(@NotNull Context context, @Nullable AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfirmCancelBinding viewConfirmCancelBindingInflate = ViewConfirmCancelBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewConfirmCancelBindingInflate, "inflate(...)");
        this.viewConfirmCancelBinding = viewConfirmCancelBindingInflate;
        ButtonCancelReservationBinding buttonCancelReservationBindingInflate = ButtonCancelReservationBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(buttonCancelReservationBindingInflate, "inflate(...)");
        this.buttonCancelReservationBinding = buttonCancelReservationBindingInflate;
        ViewConfirmCancelBinding viewConfirmCancelBinding = this.viewConfirmCancelBinding;
        ButtonCancelReservationBinding buttonCancelReservationBinding = null;
        if (viewConfirmCancelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding = null;
        }
        viewConfirmCancelBinding.myPlansConfirmViewContainer.setAlpha(this.viewInvisible);
        ViewConfirmCancelBinding viewConfirmCancelBinding2 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding2 = null;
        }
        viewConfirmCancelBinding2.myPlansConfirmViewContainer.setVisibility(8);
        ViewConfirmCancelBinding viewConfirmCancelBinding3 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding3 = null;
        }
        viewConfirmCancelBinding3.confirmButtonYes.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmCancelView.init$lambda$0(this.a, view);
            }
        });
        ViewConfirmCancelBinding viewConfirmCancelBinding4 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding4 = null;
        }
        viewConfirmCancelBinding4.confirmButtonNo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmCancelView.init$lambda$1(this.a, view);
            }
        });
        ButtonCancelReservationBinding buttonCancelReservationBinding2 = this.buttonCancelReservationBinding;
        if (buttonCancelReservationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonCancelReservationBinding");
        } else {
            buttonCancelReservationBinding = buttonCancelReservationBinding2;
        }
        buttonCancelReservationBinding.myPlansActionContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmCancelView.init$lambda$2(this.a, view);
            }
        });
    }

    public final void setCTAButtonClickListener(@NotNull View.OnClickListener onCTAButtonClickListener) {
        Intrinsics.checkNotNullParameter(onCTAButtonClickListener, "onCTAButtonClickListener");
        this.onCTAButtonClickListener = onCTAButtonClickListener;
    }

    public final void setCancelClickListener(@NotNull View.OnClickListener onCancelListener) {
        Intrinsics.checkNotNullParameter(onCancelListener, "onCancelListener");
        this.onCancelClickListener = onCancelListener;
    }

    public final void setConfirmClickListener(@NotNull View.OnClickListener onConfirmClickListener) {
        Intrinsics.checkNotNullParameter(onConfirmClickListener, "onConfirmClickListener");
        this.onConfirmClickListener = onConfirmClickListener;
    }

    public final void setLocalizedTexts(@NotNull String cancelButtonText, @NotNull String confirmTitle, @NotNull String noGoBackText, @NotNull String yesCancelText) {
        Intrinsics.checkNotNullParameter(cancelButtonText, "cancelButtonText");
        Intrinsics.checkNotNullParameter(confirmTitle, "confirmTitle");
        Intrinsics.checkNotNullParameter(noGoBackText, "noGoBackText");
        Intrinsics.checkNotNullParameter(yesCancelText, "yesCancelText");
        ButtonCancelReservationBinding buttonCancelReservationBinding = this.buttonCancelReservationBinding;
        ViewConfirmCancelBinding viewConfirmCancelBinding = null;
        if (buttonCancelReservationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonCancelReservationBinding");
            buttonCancelReservationBinding = null;
        }
        buttonCancelReservationBinding.txtDetailRemoveNot.setText(cancelButtonText);
        ViewConfirmCancelBinding viewConfirmCancelBinding2 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding2 = null;
        }
        viewConfirmCancelBinding2.confirmViewTitleText.setText(confirmTitle);
        ViewConfirmCancelBinding viewConfirmCancelBinding3 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding3 = null;
        }
        viewConfirmCancelBinding3.confirmButtonNo.setText(noGoBackText);
        ViewConfirmCancelBinding viewConfirmCancelBinding4 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
        } else {
            viewConfirmCancelBinding = viewConfirmCancelBinding4;
        }
        viewConfirmCancelBinding.confirmButtonYes.setText(yesCancelText);
    }

    public final void showButtonView() {
        ButtonCancelReservationBinding buttonCancelReservationBinding = this.buttonCancelReservationBinding;
        ViewConfirmCancelBinding viewConfirmCancelBinding = null;
        if (buttonCancelReservationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonCancelReservationBinding");
            buttonCancelReservationBinding = null;
        }
        RelativeLayout relativeLayout = buttonCancelReservationBinding.myPlansActionContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "myPlansActionContainer");
        ViewConfirmCancelBinding viewConfirmCancelBinding2 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
        } else {
            viewConfirmCancelBinding = viewConfirmCancelBinding2;
        }
        RelativeLayout relativeLayout2 = viewConfirmCancelBinding.myPlansConfirmViewContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout2, "myPlansConfirmViewContainer");
        toggleViews(relativeLayout, relativeLayout2);
    }

    public final void showConfirmCancelView() {
        ViewConfirmCancelBinding viewConfirmCancelBinding = this.viewConfirmCancelBinding;
        ButtonCancelReservationBinding buttonCancelReservationBinding = null;
        if (viewConfirmCancelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding = null;
        }
        RelativeLayout relativeLayout = viewConfirmCancelBinding.myPlansConfirmViewContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "myPlansConfirmViewContainer");
        ButtonCancelReservationBinding buttonCancelReservationBinding2 = this.buttonCancelReservationBinding;
        if (buttonCancelReservationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonCancelReservationBinding");
        } else {
            buttonCancelReservationBinding = buttonCancelReservationBinding2;
        }
        RelativeLayout relativeLayout2 = buttonCancelReservationBinding.myPlansActionContainer;
        Intrinsics.checkNotNullExpressionValue(relativeLayout2, "myPlansActionContainer");
        toggleViews(relativeLayout, relativeLayout2);
    }

    public final void toggleProgressView(boolean showProgress) {
        View view;
        String str;
        ViewConfirmCancelBinding viewConfirmCancelBinding = this.viewConfirmCancelBinding;
        ViewConfirmCancelBinding viewConfirmCancelBinding2 = null;
        if (viewConfirmCancelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding = null;
        }
        viewConfirmCancelBinding.confirmViewTitleText.setVisibility(showProgress ? 4 : 0);
        ViewConfirmCancelBinding viewConfirmCancelBinding3 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding3 = null;
        }
        viewConfirmCancelBinding3.linearLayoutButtonsContainer.setVisibility(showProgress ? 4 : 0);
        ViewConfirmCancelBinding viewConfirmCancelBinding4 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding4 = null;
        }
        viewConfirmCancelBinding4.confirmButtonYes.setClickable(!showProgress);
        ViewConfirmCancelBinding viewConfirmCancelBinding5 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding5 = null;
        }
        viewConfirmCancelBinding5.confirmButtonNo.setClickable(!showProgress);
        ViewConfirmCancelBinding viewConfirmCancelBinding6 = this.viewConfirmCancelBinding;
        if (viewConfirmCancelBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            viewConfirmCancelBinding6 = null;
        }
        viewConfirmCancelBinding6.loaderMyPlans.setVisibility(showProgress ? 0 : 4);
        if (showProgress) {
            ViewConfirmCancelBinding viewConfirmCancelBinding7 = this.viewConfirmCancelBinding;
            if (viewConfirmCancelBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            } else {
                viewConfirmCancelBinding2 = viewConfirmCancelBinding7;
            }
            view = viewConfirmCancelBinding2.loaderMyPlans;
            str = "loaderMyPlans";
        } else {
            ViewConfirmCancelBinding viewConfirmCancelBinding8 = this.viewConfirmCancelBinding;
            if (viewConfirmCancelBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewConfirmCancelBinding");
            } else {
                viewConfirmCancelBinding2 = viewConfirmCancelBinding8;
            }
            view = viewConfirmCancelBinding2.confirmViewTitleText;
            str = "confirmViewTitleText";
        }
        Intrinsics.checkNotNullExpressionValue(view, str);
        requestFocus(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmCancelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmCancelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmCancelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.accessibilityDelay = 700L;
        this.viewVisible = 1.0f;
        init(context, attributeSet);
    }

    public /* synthetic */ ConfirmCancelView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
