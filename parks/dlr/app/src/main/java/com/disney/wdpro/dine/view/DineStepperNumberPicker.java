package com.disney.wdpro.dine.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0007H'J\b\u0010\u000b\u001a\u00020\u0007H'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/view/DineStepperNumberPicker;", "Lcom/disney/wdpro/support/widget/StepperNumberPicker;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getButtonSizeResource", "getTextStyle", "setValue", "", "value", "setMaxValueSupported", "maxValueSupported", "setButtonSize", "button", "Landroid/view/View;", "buttonSize", "setButtonsSize", "size", "setDineSpecificFonts", "setPlusButtonEnabled", "isEnabled", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineStepperNumberPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineStepperNumberPicker.kt\ncom/disney/wdpro/dine/view/DineStepperNumberPicker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public abstract class DineStepperNumberPicker extends StepperNumberPicker {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DineStepperNumberPicker(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setButtonSize(View button, int buttonSize) {
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        layoutParams.width = buttonSize;
        layoutParams.height = buttonSize;
        button.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setButtonsSize(int size) {
        View viewFindViewById = findViewById(R.id.plus_button);
        View viewFindViewById2 = findViewById(R.id.minus_button);
        if (viewFindViewById != null) {
            setButtonSize(viewFindViewById, size);
        }
        if (viewFindViewById2 != null) {
            setButtonSize(viewFindViewById2, size);
        }
        invalidate();
    }

    private final void setDineSpecificFonts(final Context context) {
        androidx.core.widget.i.n(getDisplayText(), getTextStyle());
        TextSwitcher numberTextView = getNumberTextView();
        numberTextView.removeAllViews();
        numberTextView.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.dine.view.d
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return DineViewUtils.createNumberStepperView(context);
            }
        });
    }

    public abstract int getButtonSizeResource();

    public abstract int getTextStyle();

    public void setMaxValueSupported(int maxValueSupported) {
        super.setMaxValueSupported(maxValueSupported);
        super.updateButtonsState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPlusButtonEnabled(boolean isEnabled) {
        View viewFindViewById = findViewById(R.id.plus_button);
        if (viewFindViewById != null) {
            viewFindViewById.setEnabled(isEnabled);
        }
    }

    public void setValue(int value) {
        if (value != getValue()) {
            super.setValue(value);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DineStepperNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DineStepperNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setDineSpecificFonts(context);
        setButtonsSize(getResources().getDimensionPixelSize(getButtonSizeResource()));
        super.setValue(getValue());
    }

    public /* synthetic */ DineStepperNumberPicker(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
