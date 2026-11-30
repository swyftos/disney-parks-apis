package com.disney.wdpro.sag.common.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.databinding.LayoutScanngoFullScreenErrorBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u0014\u0010\u0016\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0018J\u0010\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0007J\u0014\u0010\u001d\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0018J\u0010\u0010\u001e\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000fJ\u0010\u0010\"\u001a\u00020\r2\b\b\u0001\u0010#\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/sag/common/custom/FullScreenErrorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/LayoutScanngoFullScreenErrorBinding;", "setStoreInformation", "", "storeName", "", "storeLocation", "hideStoreInformation", "setMessage", "message", "setTitle", "tittle", "setSecondaryButtonBehavior", "behavior", "Lkotlin/Function0;", "setSecondaryButtonLabel", "buttonText", "setMarginTop", "marginTop", "setPrimaryButtonBehavior", "setPrimaryButtonLabel", "getTitleMessageText", "setTitleContentDescription", "contentDescription", "setErrorMessageColor", "color", "hideContainerDivider", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FullScreenErrorView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private LayoutScanngoFullScreenErrorBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FullScreenErrorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final String getTitleMessageText() {
        String str;
        TextView textView = this.binding.titleError;
        Intrinsics.checkNotNullExpressionValue(textView, "titleError");
        if (ViewExtensionsKt.isVisible(textView)) {
            str = ((Object) this.binding.titleError.getText()) + "\n";
        } else {
            str = "";
        }
        TextView textView2 = this.binding.errorMessage;
        Intrinsics.checkNotNullExpressionValue(textView2, "errorMessage");
        if (!ViewExtensionsKt.isVisible(textView2)) {
            return str;
        }
        return str + ((Object) this.binding.errorMessage.getText());
    }

    public final void hideContainerDivider() {
        View view = this.binding.containerDivider;
        Intrinsics.checkNotNullExpressionValue(view, "containerDivider");
        ViewExtensionsKt.makeGone(view);
    }

    public final void hideStoreInformation() {
        TextView textView = this.binding.storeNameTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "storeNameTextView");
        ViewExtensionsKt.makeGone(textView);
        TextView textView2 = this.binding.storeLocationTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "storeLocationTextView");
        ViewExtensionsKt.makeGone(textView2);
        View view = this.binding.containerDivider;
        Intrinsics.checkNotNullExpressionValue(view, "containerDivider");
        ViewExtensionsKt.makeGone(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setErrorMessageColor(int color) {
        this.binding.errorMessage.setTextColor(androidx.core.content.a.getColor(getContext(), color));
    }

    public final void setMarginTop(int marginTop) {
        ConstraintLayout.b layoutParams = this.binding.errorImage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        bVar.setMargins(bVar.getMarginStart(), marginTop, bVar.getMarginEnd(), ((ViewGroup.MarginLayoutParams) bVar).bottomMargin);
        this.binding.errorImage.setLayoutParams(bVar);
    }

    public final void setMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.binding.errorMessage.setText(message);
    }

    public final void setPrimaryButtonBehavior(@NotNull final Function0<Unit> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.binding.errorPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.common.custom.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                behavior.invoke();
            }
        });
    }

    public final void setPrimaryButtonLabel(@Nullable String buttonText) {
        HyperionButton hyperionButton = this.binding.errorPrimaryButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "errorPrimaryButton");
        ViewExtensionsKt.makeVisibleElseGone(hyperionButton, buttonText != null);
        if (buttonText != null) {
            this.binding.errorPrimaryButton.setText(buttonText);
        }
    }

    public final void setSecondaryButtonBehavior(@NotNull final Function0<Unit> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.binding.errorSecondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.common.custom.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                behavior.invoke();
            }
        });
    }

    public final void setSecondaryButtonLabel(@Nullable String buttonText) {
        if (buttonText != null) {
            this.binding.errorSecondaryButton.setText(buttonText);
            return;
        }
        HyperionButton hyperionButton = this.binding.errorSecondaryButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "errorSecondaryButton");
        ViewExtensionsKt.makeGone(hyperionButton);
    }

    public final void setStoreInformation(@NotNull String storeName, @NotNull String storeLocation) {
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(storeLocation, "storeLocation");
        this.binding.storeNameTextView.setText(storeName);
        this.binding.storeLocationTextView.setText(storeLocation);
    }

    public final void setTitle(@Nullable String tittle) {
        if (tittle == null) {
            TextView textView = this.binding.titleError;
            Intrinsics.checkNotNullExpressionValue(textView, "titleError");
            ViewExtensionsKt.makeGone(textView);
        } else {
            TextView textView2 = this.binding.titleError;
            Intrinsics.checkNotNullExpressionValue(textView2, "titleError");
            ViewExtensionsKt.makeVisible(textView2);
            this.binding.titleError.setText(tittle);
        }
    }

    public final void setTitleContentDescription(@NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.binding.accessibilityTitleMessageView.setContentDescription(contentDescription);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FullScreenErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FullScreenErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutScanngoFullScreenErrorBinding layoutScanngoFullScreenErrorBindingInflate = LayoutScanngoFullScreenErrorBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(layoutScanngoFullScreenErrorBindingInflate, "inflate(...)");
        this.binding = layoutScanngoFullScreenErrorBindingInflate;
    }

    public /* synthetic */ FullScreenErrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
