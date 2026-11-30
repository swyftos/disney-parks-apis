package com.disney.wdpro.dinecheckin.checkin.view;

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
import androidx.core.view.r0;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011*\u0001+\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002=>B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0007J\u0016\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020$J\u000e\u00103\u001a\u00020.2\u0006\u00101\u001a\u00020$J\u000e\u00104\u001a\u00020.2\u0006\u00101\u001a\u00020$J\u000e\u00105\u001a\u00020.2\u0006\u0010)\u001a\u00020\u0007J\u000e\u00106\u001a\u00020.2\u0006\u0010\n\u001a\u00020\u000bJ\b\u00107\u001a\u00020.H\u0002J\b\u00108\u001a\u00020.H\u0002J\b\u00109\u001a\u00020.H\u0002J\b\u0010:\u001a\u00020.H\u0002J\b\u0010;\u001a\u00020.H\u0002J\b\u0010<\u001a\u00020.H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0015*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\u001b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \u0015*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u0015*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0004\n\u0002\u0010,¨\u0006?"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;", "styledAttributes", "Landroid/content/res/TypedArray;", "layout", "getLayout", "()I", "root", "Landroid/view/View;", "minusButton", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "plusButton", "descriptionTextView", "Landroid/widget/TextView;", "subHeadingTextView", "numberTextSwitcher", "Landroid/widget/TextSwitcher;", "warningIcon", "warningTextView", "plusIn", "Landroid/view/animation/Animation;", "plusOut", "minusIn", "minusOut", "incrementString", "", "decrementString", "buttonString", "currentValue", "minValue", "maxValue", "textSwitcherAccessibilityDelegate", "com/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$textSwitcherAccessibilityDelegate$1", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$textSwitcherAccessibilityDelegate$1;", "setInitialValue", "", "value", "setWarningText", "message", "messageAccessibility", "setSubheading", "setHeading", "setMaxValueSupported", "setListener", "updateButtonStates", "setPlusButtonState", "setMinusButtonState", "showMaxQuantityWarning", "hideMaxQuantityWarning", "checkToShowWarning", "Listener", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeStepperNumberPicker extends FrameLayout {
    private static final int DEFAULT_MAX_VALUE = 20;
    private static final int DEFAULT_MIN_VALUE = 1;
    private static final long SLIDE_ANIMATION_DURATION = 150;

    @NotNull
    private final String buttonString;
    private int currentValue;

    @NotNull
    private final String decrementString;
    private final TextView descriptionTextView;

    @NotNull
    private final String incrementString;
    private final int layout;

    @Nullable
    private Listener listener;
    private int maxValue;
    private final int minValue;
    private final Button minusButton;

    @NotNull
    private final Animation minusIn;

    @NotNull
    private final Animation minusOut;
    private final TextSwitcher numberTextSwitcher;
    private final Button plusButton;

    @NotNull
    private final Animation plusIn;

    @NotNull
    private final Animation plusOut;

    @NotNull
    private final View root;

    @NotNull
    private final TypedArray styledAttributes;
    private final TextView subHeadingTextView;

    @NotNull
    private final WaitTimeStepperNumberPicker$textSwitcherAccessibilityDelegate$1 textSwitcherAccessibilityDelegate;
    private final TextView warningIcon;
    private final TextView warningTextView;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;", "", "onMinusButtonClicked", "", "currentValue", "", "onPlusButtonClicked", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onMinusButtonClicked(int currentValue);

        void onPlusButtonClicked(int currentValue);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WaitTimeStepperNumberPicker(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(WaitTimeStepperNumberPicker waitTimeStepperNumberPicker, View view) {
        int i = waitTimeStepperNumberPicker.currentValue;
        if (i > 0) {
            if (i == waitTimeStepperNumberPicker.maxValue) {
                waitTimeStepperNumberPicker.hideMaxQuantityWarning();
            }
            waitTimeStepperNumberPicker.currentValue--;
            TextSwitcher textSwitcher = waitTimeStepperNumberPicker.numberTextSwitcher;
            textSwitcher.setInAnimation(waitTimeStepperNumberPicker.minusIn);
            textSwitcher.setOutAnimation(waitTimeStepperNumberPicker.minusOut);
            textSwitcher.setText(String.valueOf(waitTimeStepperNumberPicker.currentValue));
            waitTimeStepperNumberPicker.updateButtonStates();
            waitTimeStepperNumberPicker.announceForAccessibility(waitTimeStepperNumberPicker.currentValue + ", " + waitTimeStepperNumberPicker.decrementString + ", " + waitTimeStepperNumberPicker.buttonString);
            Listener listener = waitTimeStepperNumberPicker.listener;
            if (listener != null) {
                listener.onMinusButtonClicked(waitTimeStepperNumberPicker.currentValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(WaitTimeStepperNumberPicker waitTimeStepperNumberPicker, View view) {
        int i = waitTimeStepperNumberPicker.currentValue;
        int i2 = waitTimeStepperNumberPicker.maxValue;
        if (i < i2) {
            int i3 = i + 1;
            waitTimeStepperNumberPicker.currentValue = i3;
            if (i3 == i2) {
                waitTimeStepperNumberPicker.showMaxQuantityWarning();
            }
            TextSwitcher textSwitcher = waitTimeStepperNumberPicker.numberTextSwitcher;
            textSwitcher.setInAnimation(waitTimeStepperNumberPicker.plusIn);
            textSwitcher.setOutAnimation(waitTimeStepperNumberPicker.plusOut);
            textSwitcher.setText(String.valueOf(waitTimeStepperNumberPicker.currentValue));
            waitTimeStepperNumberPicker.updateButtonStates();
            waitTimeStepperNumberPicker.announceForAccessibility(waitTimeStepperNumberPicker.currentValue + ", " + waitTimeStepperNumberPicker.incrementString + ", " + waitTimeStepperNumberPicker.buttonString);
            Listener listener = waitTimeStepperNumberPicker.listener;
            if (listener != null) {
                listener.onPlusButtonClicked(waitTimeStepperNumberPicker.currentValue);
            }
        }
    }

    public static View c(Context context, WaitTimeStepperNumberPicker waitTimeStepperNumberPicker) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        androidx.core.widget.i.n(textView, R.style.DineWaitTimeStepperStyle);
        r0.n0(textView, waitTimeStepperNumberPicker.textSwitcherAccessibilityDelegate);
        return textView;
    }

    private final void checkToShowWarning() {
        if (this.currentValue == this.maxValue) {
            showMaxQuantityWarning();
        } else {
            hideMaxQuantityWarning();
        }
    }

    private final void hideMaxQuantityWarning() {
        TextView textView = this.warningIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "warningIcon");
        ViewExtKt.setAsGone(textView);
        TextView textView2 = this.warningTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "warningTextView");
        ViewExtKt.setAsGone(textView2);
    }

    private final void setMinusButtonState() {
        this.minusButton.setEnabled(this.currentValue > this.minValue);
    }

    private final void setPlusButtonState() {
        this.plusButton.setEnabled(this.currentValue < this.maxValue);
    }

    private final void showMaxQuantityWarning() {
        TextView textView = this.warningIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "warningIcon");
        ViewExtKt.setAsVisible(textView);
        TextView textView2 = this.warningTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "warningTextView");
        ViewExtKt.setAsVisible(textView2);
    }

    private final void updateButtonStates() {
        setPlusButtonState();
        setMinusButtonState();
    }

    public final int getLayout() {
        return this.layout;
    }

    public final void setHeading(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.descriptionTextView.setText(message);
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

    public final void setSubheading(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.subHeadingTextView.setText(message);
    }

    public final void setWarningText(@NotNull String message, @NotNull String messageAccessibility) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageAccessibility, "messageAccessibility");
        this.warningTextView.setText(message);
        this.warningTextView.setContentDescription(messageAccessibility);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WaitTimeStepperNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker$textSwitcherAccessibilityDelegate$1] */
    @JvmOverloads
    public WaitTimeStepperNumberPicker(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DineWaitTimeStepperNumberPicker, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.styledAttributes = typedArrayObtainStyledAttributes;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DineWaitTimeStepperNumberPicker_custom_layout, R.layout.dine_check_in_wait_time_stepper_layout);
        this.layout = resourceId;
        View viewInflate = ViewExtKt.inflate(this, resourceId, true);
        this.root = viewInflate;
        Button button = (Button) viewInflate.findViewById(R.id.minus_button);
        this.minusButton = button;
        Button button2 = (Button) viewInflate.findViewById(R.id.plus_button);
        this.plusButton = button2;
        this.descriptionTextView = (TextView) viewInflate.findViewById(R.id.display_text);
        this.subHeadingTextView = (TextView) viewInflate.findViewById(R.id.subheading_text);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(R.id.content_text_view);
        this.numberTextSwitcher = textSwitcher;
        this.warningIcon = (TextView) viewInflate.findViewById(R.id.warning_far_icon);
        this.warningTextView = (TextView) viewInflate.findViewById(R.id.warning_text);
        int i2 = R.anim.slide_in_right;
        Long lValueOf = Long.valueOf(SLIDE_ANIMATION_DURATION);
        this.plusIn = ContextExtKt.loadAnimation(context, i2, lValueOf);
        this.plusOut = ContextExtKt.loadAnimation(context, R.anim.slide_out_left, lValueOf);
        this.minusIn = ContextExtKt.loadAnimation(context, android.R.anim.slide_in_left, lValueOf);
        this.minusOut = ContextExtKt.loadAnimation(context, android.R.anim.slide_out_right, lValueOf);
        String string = context.getString(R.string.dine_accessibility_add_on_stepper_increment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.incrementString = string;
        String string2 = context.getString(R.string.dine_accessibility_add_on_stepper_decrement);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.decrementString = string2;
        String string3 = context.getString(R.string.accessibility_button_suffix);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.buttonString = string3;
        this.currentValue = 1;
        this.minValue = 1;
        this.maxValue = DEFAULT_MAX_VALUE;
        this.textSwitcherAccessibilityDelegate = new androidx.core.view.a() { // from class: com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker$textSwitcherAccessibilityDelegate$1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.B0(true);
            }
        };
        try {
            textSwitcher.removeAllViews();
            textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.dinecheckin.checkin.view.n
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    return WaitTimeStepperNumberPicker.c(context, this);
                }
            });
            typedArrayObtainStyledAttributes.recycle();
            button.setContentDescription(string2);
            button2.setContentDescription(string);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitTimeStepperNumberPicker._init_$lambda$1(this.a, view);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitTimeStepperNumberPicker._init_$lambda$2(this.a, view);
                }
            });
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ WaitTimeStepperNumberPicker(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
