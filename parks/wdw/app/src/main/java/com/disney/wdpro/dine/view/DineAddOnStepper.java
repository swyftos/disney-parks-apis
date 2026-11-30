package com.disney.wdpro.dine.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.r0;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.dine.mvvm.common.ext.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.ext.CurrencyExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.utils.Currency;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f*\u0003),/\u0018\u0000 H2\u00020\u0001:\u0002GHB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u00101\u001a\u00020\u0007J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007J\u000e\u00105\u001a\u0002032\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u0002032\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u0002032\u0006\u0010'\u001a\u00020\u0007J\u000e\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020\u001fJ\u000e\u0010>\u001a\u0002032\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010?\u001a\u000203H\u0002J\b\u0010@\u001a\u000203H\u0002J\b\u0010A\u001a\u000203H\u0002J\b\u0010B\u001a\u000203H\u0002J\b\u0010C\u001a\u000203H\u0002J\b\u0010D\u001a\u000203H\u0002J\u0010\u0010E\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u0007H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0015*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u0015*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u0015*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100¨\u0006I"}, d2 = {"Lcom/disney/wdpro/dine/view/DineAddOnStepper;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "listener", "Lcom/disney/wdpro/dine/view/DineAddOnStepper$Listener;", "styledAttributes", "Landroid/content/res/TypedArray;", "layout", "getLayout", "()I", "mainView", "Landroid/view/View;", "minusButton", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "plusButton", "descriptionTextView", "Landroid/widget/TextView;", "numberTextSwitcher", "Landroid/widget/TextSwitcher;", "maxQuantityGroup", "Landroidx/constraintlayout/widget/Group;", "priceTextView", "priceFormatString", "", "plusIn", "Landroid/view/animation/Animation;", "plusOut", "minusIn", "minusOut", "currentValue", "minValue", "maxValue", "textSwitcherAccessibilityDelegate", "com/disney/wdpro/dine/view/DineAddOnStepper$textSwitcherAccessibilityDelegate$1", "Lcom/disney/wdpro/dine/view/DineAddOnStepper$textSwitcherAccessibilityDelegate$1;", "minusButtonAccessibilityDelegate", "com/disney/wdpro/dine/view/DineAddOnStepper$minusButtonAccessibilityDelegate$1", "Lcom/disney/wdpro/dine/view/DineAddOnStepper$minusButtonAccessibilityDelegate$1;", "plusButtonAccessibilityDelegate", "com/disney/wdpro/dine/view/DineAddOnStepper$plusButtonAccessibilityDelegate$1", "Lcom/disney/wdpro/dine/view/DineAddOnStepper$plusButtonAccessibilityDelegate$1;", "getCurrentValue", "setInitialValue", "", "value", "setPrice", TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRICE, "Lcom/disney/wdpro/service/utils/Currency;", "setAddOnStepperPriceViewInvisible", "setInvisible", "", "setMaxValueSupported", "setDescription", "description", "setListener", "checkToShowWarning", "showMaxQuantityWarning", "hideMaxQuantityWarning", "updateButtonStates", "setPlusButtonState", "setMinusButtonState", "getString", "string", "Listener", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineAddOnStepper extends FrameLayout {
    private static final int DEFAULT_MAX_VALUE = 99;
    private static final int DEFAULT_MIN_VALUE = 0;
    private static final long SLIDE_ANIMATION_DURATION = 150;
    private int currentValue;
    private final TextView descriptionTextView;
    private final int layout;

    @Nullable
    private Listener listener;

    @NotNull
    private final View mainView;
    private final Group maxQuantityGroup;
    private int maxValue;
    private final int minValue;
    private final Button minusButton;

    @NotNull
    private final DineAddOnStepper$minusButtonAccessibilityDelegate$1 minusButtonAccessibilityDelegate;

    @NotNull
    private final Animation minusIn;

    @NotNull
    private final Animation minusOut;
    private final TextSwitcher numberTextSwitcher;
    private final Button plusButton;

    @NotNull
    private final DineAddOnStepper$plusButtonAccessibilityDelegate$1 plusButtonAccessibilityDelegate;

    @NotNull
    private final Animation plusIn;

    @NotNull
    private final Animation plusOut;

    @NotNull
    private final String priceFormatString;
    private final TextView priceTextView;

    @NotNull
    private final TypedArray styledAttributes;

    @NotNull
    private final DineAddOnStepper$textSwitcherAccessibilityDelegate$1 textSwitcherAccessibilityDelegate;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/view/DineAddOnStepper$Listener;", "", "onMinusButtonClicked", "", "currentValue", "", "onPlusButtonClicked", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onMinusButtonClicked(int currentValue);

        void onPlusButtonClicked(int currentValue);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DineAddOnStepper(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(DineAddOnStepper dineAddOnStepper, View view) {
        int i = dineAddOnStepper.currentValue;
        if (i > 0) {
            if (i == dineAddOnStepper.maxValue) {
                dineAddOnStepper.hideMaxQuantityWarning();
            }
            dineAddOnStepper.currentValue--;
            TextSwitcher textSwitcher = dineAddOnStepper.numberTextSwitcher;
            textSwitcher.setInAnimation(dineAddOnStepper.minusIn);
            textSwitcher.setOutAnimation(dineAddOnStepper.minusOut);
            textSwitcher.setText(String.valueOf(dineAddOnStepper.currentValue));
            dineAddOnStepper.updateButtonStates();
            dineAddOnStepper.announceForAccessibility(dineAddOnStepper.minusButton.getContentDescription());
            Listener listener = dineAddOnStepper.listener;
            if (listener != null) {
                listener.onMinusButtonClicked(dineAddOnStepper.currentValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(DineAddOnStepper dineAddOnStepper, View view) {
        int i = dineAddOnStepper.currentValue;
        int i2 = dineAddOnStepper.maxValue;
        if (i < i2) {
            int i3 = i + 1;
            dineAddOnStepper.currentValue = i3;
            if (i3 == i2) {
                dineAddOnStepper.showMaxQuantityWarning();
            }
            TextSwitcher textSwitcher = dineAddOnStepper.numberTextSwitcher;
            textSwitcher.setInAnimation(dineAddOnStepper.plusIn);
            textSwitcher.setOutAnimation(dineAddOnStepper.plusOut);
            textSwitcher.setText(String.valueOf(dineAddOnStepper.currentValue));
            dineAddOnStepper.updateButtonStates();
            dineAddOnStepper.announceForAccessibility(dineAddOnStepper.plusButton.getContentDescription());
            Listener listener = dineAddOnStepper.listener;
            if (listener != null) {
                listener.onPlusButtonClicked(dineAddOnStepper.currentValue);
            }
        }
    }

    public static View a(Context context, int i, DineAddOnStepper dineAddOnStepper) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        androidx.core.widget.i.n(textView, i);
        r0.n0(textView, dineAddOnStepper.textSwitcherAccessibilityDelegate);
        return textView;
    }

    private final void checkToShowWarning() {
        if (this.currentValue == this.maxValue) {
            showMaxQuantityWarning();
        } else {
            hideMaxQuantityWarning();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getString(int string) {
        String string2 = getContext().getResources().getString(string, this.descriptionTextView.getText());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final void hideMaxQuantityWarning() {
        Group group = this.maxQuantityGroup;
        Intrinsics.checkNotNullExpressionValue(group, "maxQuantityGroup");
        ViewExtensionsKt.setAsGone(group);
    }

    private final void setMinusButtonState() {
        this.minusButton.setEnabled(this.currentValue > this.minValue);
    }

    private final void setPlusButtonState() {
        this.plusButton.setEnabled(this.currentValue < this.maxValue);
    }

    private final void showMaxQuantityWarning() {
        Group group = this.maxQuantityGroup;
        Intrinsics.checkNotNullExpressionValue(group, "maxQuantityGroup");
        ViewExtensionsKt.setAsVisible(group);
    }

    private final void updateButtonStates() {
        setPlusButtonState();
        setMinusButtonState();
    }

    public final int getCurrentValue() {
        return this.currentValue;
    }

    public final int getLayout() {
        return this.layout;
    }

    public final void setAddOnStepperPriceViewInvisible(boolean setInvisible) {
        TextView textView = this.priceTextView;
        if (textView != null) {
            textView.setVisibility(setInvisible ? 8 : 0);
        }
    }

    public final void setDescription(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.descriptionTextView.setText(description);
    }

    public final void setInitialValue(int value) {
        int i = this.minValue;
        if (value > this.maxValue || i > value) {
            return;
        }
        this.numberTextSwitcher.setCurrentText(String.valueOf(value));
        this.currentValue = value;
        updateButtonStates();
    }

    public final void setListener(@NotNull Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setMaxValueSupported(int maxValue) {
        this.maxValue = maxValue;
        checkToShowWarning();
    }

    public final void setPrice(@NotNull Currency price) {
        Intrinsics.checkNotNullParameter(price, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRICE);
        TextView textView = this.priceTextView;
        String str = String.format(this.priceFormatString, Arrays.copyOf(new Object[]{CurrencyExtensionsKt.getDollarAmountString(price, false)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DineAddOnStepper(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v8, types: [androidx.core.view.a, com.disney.wdpro.dine.view.DineAddOnStepper$plusButtonAccessibilityDelegate$1] */
    /* JADX WARN: Type inference failed for: r9v19, types: [com.disney.wdpro.dine.view.DineAddOnStepper$textSwitcherAccessibilityDelegate$1] */
    /* JADX WARN: Type inference failed for: r9v20, types: [androidx.core.view.a, com.disney.wdpro.dine.view.DineAddOnStepper$minusButtonAccessibilityDelegate$1] */
    @JvmOverloads
    public DineAddOnStepper(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DineAddOnStepper, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.styledAttributes = typedArrayObtainStyledAttributes;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DineAddOnStepper_layout, R.layout.dine_ui_add_on_stepper_multi_product_view);
        this.layout = resourceId;
        View viewInflate = ViewExtensionsKt.inflate(this, resourceId, true);
        this.mainView = viewInflate;
        Button button = (Button) viewInflate.findViewById(R.id.addOnSelectionMinusButton);
        this.minusButton = button;
        Button button2 = (Button) viewInflate.findViewById(R.id.addOnSelectionPlusButton);
        this.plusButton = button2;
        this.descriptionTextView = (TextView) viewInflate.findViewById(R.id.addOnSelectionDescription);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(R.id.addOnSelectionNumber);
        this.numberTextSwitcher = textSwitcher;
        this.maxQuantityGroup = viewInflate.findViewById(R.id.addOnSelectionMaxQuantityGroup);
        this.priceTextView = (TextView) viewInflate.findViewById(R.id.addOnSelectionPrice);
        String string = context.getResources().getString(R.string.dine_add_on_price_view_dollar_amount);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.priceFormatString = string;
        int i2 = R.anim.slide_in_right;
        Long lValueOf = Long.valueOf(SLIDE_ANIMATION_DURATION);
        this.plusIn = ContextUtils.loadAnimation(context, i2, lValueOf);
        this.plusOut = ContextUtils.loadAnimation(context, R.anim.slide_out_left, lValueOf);
        this.minusIn = ContextUtils.loadAnimation(context, android.R.anim.slide_in_left, lValueOf);
        this.minusOut = ContextUtils.loadAnimation(context, android.R.anim.slide_out_right, lValueOf);
        this.maxValue = DEFAULT_MAX_VALUE;
        this.textSwitcherAccessibilityDelegate = new androidx.core.view.a() { // from class: com.disney.wdpro.dine.view.DineAddOnStepper$textSwitcherAccessibilityDelegate$1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.B0(true);
            }
        };
        ?? r9 = new androidx.core.view.a() { // from class: com.disney.wdpro.dine.view.DineAddOnStepper$minusButtonAccessibilityDelegate$1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
                dVar.f(this.getString(R.string.dine_accessibility_party_mix_size_minus_button));
                host.setContentDescription(dVar.toString());
            }
        };
        this.minusButtonAccessibilityDelegate = r9;
        ?? r3 = new androidx.core.view.a() { // from class: com.disney.wdpro.dine.view.DineAddOnStepper$plusButtonAccessibilityDelegate$1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
                dVar.f(this.getString(R.string.dine_accessibility_party_mix_size_plus_button));
                host.setContentDescription(dVar.toString());
            }
        };
        this.plusButtonAccessibilityDelegate = r3;
        try {
            final int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DineAddOnStepper_textSwitcherStyle, R.style.sb_MultiAddOnStepperNumber);
            textSwitcher.removeAllViews();
            textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.dine.view.a
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    return DineAddOnStepper.a(context, resourceId2, this);
                }
            });
            r0.n0(button, (androidx.core.view.a) r9);
            r0.n0(button2, (androidx.core.view.a) r3);
            typedArrayObtainStyledAttributes.recycle();
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.view.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DineAddOnStepper._init_$lambda$1(this.a, view);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.view.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DineAddOnStepper._init_$lambda$2(this.a, view);
                }
            });
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ DineAddOnStepper(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
