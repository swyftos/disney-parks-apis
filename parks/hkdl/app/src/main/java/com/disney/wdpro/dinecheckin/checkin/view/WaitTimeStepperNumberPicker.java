package com.disney.wdpro.dinecheckin.checkin.view;

import android.R;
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
import androidx.core.view.a;
import androidx.core.view.q0;
import androidx.core.widget.i;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import gq.m;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import op.d;
import op.e;
import op.g;
import op.h;
import u4.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0007*\u0001E\b\u0007\u0018\u0000 H2\u00020\u0001:\u0002IJB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010-\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u0010/\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u001c\u00101\u001a\n ,*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00103\u001a\n ,*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u001c\u00105\u001a\n ,*\u0004\u0018\u000104048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00107\u001a\n ,*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00102R\u001c\u00108\u001a\n ,*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00102R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010=\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R\u0014\u0010?\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010B\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010%R\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010%R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "k", "()V", "i", "h", "j", "g", "f", "value", "setInitialValue", "(I)V", "", "message", "setSubheading", "(Ljava/lang/String;)V", "setHeading", "maxValue", "setMaxValueSupported", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$b;", "listener", "setListener", "(Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$b;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$b;", "Landroid/content/res/TypedArray;", "styledAttributes", "Landroid/content/res/TypedArray;", "layout", "I", "getLayout", "()I", "Landroid/view/View;", "root", "Landroid/view/View;", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "minusButton", "Landroid/widget/Button;", "plusButton", "Landroid/widget/TextView;", "descriptionTextView", "Landroid/widget/TextView;", "subHeadingTextView", "Landroid/widget/TextSwitcher;", "numberTextSwitcher", "Landroid/widget/TextSwitcher;", "warningIcon", "warningTextView", "Landroid/view/animation/Animation;", "plusIn", "Landroid/view/animation/Animation;", "plusOut", "minusIn", "minusOut", "incrementString", "Ljava/lang/String;", "decrementString", "buttonString", "currentValue", "minValue", "com/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$c", "textSwitcherAccessibilityDelegate", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$c;", "Companion", "b", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeStepperNumberPicker extends FrameLayout {
    private final String buttonString;
    private int currentValue;
    private final String decrementString;
    private final TextView descriptionTextView;
    private final String incrementString;
    private final int layout;
    private b listener;
    private int maxValue;
    private final int minValue;
    private final Button minusButton;
    private final Animation minusIn;
    private final Animation minusOut;
    private final TextSwitcher numberTextSwitcher;
    private final Button plusButton;
    private final Animation plusIn;
    private final Animation plusOut;
    private final View root;
    private final TypedArray styledAttributes;
    private final TextView subHeadingTextView;
    private final c textSwitcherAccessibilityDelegate;
    private final TextView warningIcon;
    private final TextView warningTextView;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$b;", "", "", "currentValue", "", "C", "(I)V", "f", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void C(int currentValue);

        void f(int currentValue);
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$c", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Lu4/j;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Lu4/j;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends a {
        c() {
        }

        public void onInitializeAccessibilityNodeInfo(View host, j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.z0(true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WaitTimeStepperNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    public static View c(Context context, WaitTimeStepperNumberPicker waitTimeStepperNumberPicker) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        i.l(textView, h.DineWaitTimeStepperStyle);
        q0.l0(textView, waitTimeStepperNumberPicker.textSwitcherAccessibilityDelegate);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(WaitTimeStepperNumberPicker waitTimeStepperNumberPicker, View view) {
        int i = waitTimeStepperNumberPicker.currentValue;
        if (i > 0) {
            if (i == waitTimeStepperNumberPicker.maxValue) {
                waitTimeStepperNumberPicker.g();
            }
            waitTimeStepperNumberPicker.currentValue--;
            TextSwitcher textSwitcher = waitTimeStepperNumberPicker.numberTextSwitcher;
            textSwitcher.setInAnimation(waitTimeStepperNumberPicker.minusIn);
            textSwitcher.setOutAnimation(waitTimeStepperNumberPicker.minusOut);
            textSwitcher.setText(String.valueOf(waitTimeStepperNumberPicker.currentValue));
            waitTimeStepperNumberPicker.k();
            waitTimeStepperNumberPicker.announceForAccessibility(waitTimeStepperNumberPicker.currentValue + ", " + waitTimeStepperNumberPicker.decrementString + ", " + waitTimeStepperNumberPicker.buttonString);
            b bVar = waitTimeStepperNumberPicker.listener;
            if (bVar != null) {
                bVar.C(waitTimeStepperNumberPicker.currentValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(WaitTimeStepperNumberPicker waitTimeStepperNumberPicker, View view) {
        int i = waitTimeStepperNumberPicker.currentValue;
        int i2 = waitTimeStepperNumberPicker.maxValue;
        if (i < i2) {
            int i3 = i + 1;
            waitTimeStepperNumberPicker.currentValue = i3;
            if (i3 == i2) {
                waitTimeStepperNumberPicker.j();
            }
            TextSwitcher textSwitcher = waitTimeStepperNumberPicker.numberTextSwitcher;
            textSwitcher.setInAnimation(waitTimeStepperNumberPicker.plusIn);
            textSwitcher.setOutAnimation(waitTimeStepperNumberPicker.plusOut);
            textSwitcher.setText(String.valueOf(waitTimeStepperNumberPicker.currentValue));
            waitTimeStepperNumberPicker.k();
            waitTimeStepperNumberPicker.announceForAccessibility(waitTimeStepperNumberPicker.currentValue + ", " + waitTimeStepperNumberPicker.incrementString + ", " + waitTimeStepperNumberPicker.buttonString);
            b bVar = waitTimeStepperNumberPicker.listener;
            if (bVar != null) {
                bVar.f(waitTimeStepperNumberPicker.currentValue);
            }
        }
    }

    private final void f() {
        if (this.currentValue == this.maxValue) {
            j();
        } else {
            g();
        }
    }

    private final void g() {
        TextView textView = this.warningIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "warningIcon");
        m.p(textView);
        TextView textView2 = this.warningTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "warningTextView");
        m.p(textView2);
    }

    private final void h() {
        this.minusButton.setEnabled(this.currentValue > this.minValue);
    }

    private final void i() {
        this.plusButton.setEnabled(this.currentValue < this.maxValue);
    }

    private final void j() {
        TextView textView = this.warningIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "warningIcon");
        m.r(textView);
        TextView textView2 = this.warningTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "warningTextView");
        m.r(textView2);
    }

    private final void k() {
        i();
        h();
    }

    public final int getLayout() {
        return this.layout;
    }

    public final void setHeading(String message) {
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
        k();
    }

    public final void setListener(b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setMaxValueSupported(int maxValue) {
        this.maxValue = maxValue;
        f();
    }

    public final void setSubheading(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.subHeadingTextView.setText(message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WaitTimeStepperNumberPicker(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, op.i.DineWaitTimeStepperNumberPicker, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.styledAttributes = typedArrayObtainStyledAttributes;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(op.i.DineWaitTimeStepperNumberPicker_custom_layout, e.dine_check_in_wait_time_stepper_layout);
        this.layout = resourceId;
        View viewI = m.i(this, resourceId, true);
        this.root = viewI;
        Button button = (Button) viewI.findViewById(d.minus_button);
        this.minusButton = button;
        Button button2 = (Button) viewI.findViewById(d.plus_button);
        this.plusButton = button2;
        this.descriptionTextView = (TextView) viewI.findViewById(d.display_text);
        this.subHeadingTextView = (TextView) viewI.findViewById(d.subheading_text);
        TextSwitcher textSwitcher = (TextSwitcher) viewI.findViewById(d.content_text_view);
        this.numberTextSwitcher = textSwitcher;
        this.warningIcon = (TextView) viewI.findViewById(d.warning_far_icon);
        this.warningTextView = (TextView) viewI.findViewById(d.warning_text);
        this.plusIn = gq.b.c(context, op.a.slide_in_right, 150L);
        this.plusOut = gq.b.c(context, op.a.slide_out_left, 150L);
        this.minusIn = gq.b.c(context, R.anim.slide_in_left, 150L);
        this.minusOut = gq.b.c(context, R.anim.slide_out_right, 150L);
        String string = context.getString(g.dine_accessibility_add_on_stepper_increment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.incrementString = string;
        String string2 = context.getString(g.dine_accessibility_add_on_stepper_decrement);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.decrementString = string2;
        String string3 = context.getString(g.accessibility_button_suffix);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.buttonString = string3;
        this.currentValue = 1;
        this.minValue = 1;
        this.maxValue = 20;
        this.textSwitcherAccessibilityDelegate = new c();
        try {
            textSwitcher.removeAllViews();
            textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: tp.o
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    return WaitTimeStepperNumberPicker.c(context, this);
                }
            });
            typedArrayObtainStyledAttributes.recycle();
            button.setContentDescription(string2);
            button2.setContentDescription(string);
            button.setOnClickListener(new View.OnClickListener() { // from class: tp.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitTimeStepperNumberPicker.d(this.a, view);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: tp.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WaitTimeStepperNumberPicker.e(this.a, view);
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
