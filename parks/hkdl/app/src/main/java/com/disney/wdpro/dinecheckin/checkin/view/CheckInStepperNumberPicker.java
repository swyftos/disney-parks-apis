package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.core.widget.i;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInStepperNumberPicker;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import gq.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H'¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H'¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInStepperNumberPicker;", "Lcom/disney/wdpro/support/widget/StepperNumberPicker;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "button", "buttonSize", "", "r", "(Landroid/view/View;I)V", "size", "setButtonsSize", "(I)V", "setDineSpecificFonts", "(Landroid/content/Context;)V", "getButtonSizeResource", "()I", "getTextStyle", "value", "setValue", "maxValueSupported", "setMaxValueSupported", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStepperNumberPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStepperNumberPicker.kt\ncom/disney/wdpro/dinecheckin/checkin/view/CheckInStepperNumberPicker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public abstract class CheckInStepperNumberPicker extends StepperNumberPicker {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInStepperNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    private final void r(View button, int buttonSize) {
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        layoutParams.width = buttonSize;
        layoutParams.height = buttonSize;
        button.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View s(Context context) {
        return b.a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setButtonsSize(int size) {
        View viewFindViewById = findViewById(d.plus_button);
        View viewFindViewById2 = findViewById(d.minus_button);
        if (viewFindViewById != null) {
            r(viewFindViewById, size);
        }
        if (viewFindViewById2 != null) {
            r(viewFindViewById2, size);
        }
        invalidate();
    }

    private final void setDineSpecificFonts(final Context context) {
        i.l(getDisplayText(), getTextStyle());
        TextSwitcher numberTextView = getNumberTextView();
        numberTextView.removeAllViews();
        numberTextView.setFactory(new ViewSwitcher.ViewFactory() { // from class: tp.i
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return CheckInStepperNumberPicker.s(context);
            }
        });
    }

    public abstract int getButtonSizeResource();

    public abstract int getTextStyle();

    public void setMaxValueSupported(int maxValueSupported) {
        super.setMaxValueSupported(maxValueSupported);
        super.p();
    }

    public void setValue(int value) {
        if (value != getValue()) {
            super.setValue(value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CheckInStepperNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        setDineSpecificFonts(context);
        setButtonsSize(getResources().getDimensionPixelSize(getButtonSizeResource()));
        super.setValue(getValue());
    }

    public /* synthetic */ CheckInStepperNumberPicker(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
