package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0019\u001a\u00020\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInStepperNumberPicker;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getButtonSizeResource", "getTextStyle", "increaseContentDescriptionFormat", "", "decreaseContentDescriptionFormat", "initialize", "", CheckInServiceConstantsKt.PROPERTY_SECTION, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "stepperOption", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "updateValues", "updateQuantityAndMaxValue", "getQuantity", "Listener", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireStepperNumberPicker extends CheckInStepperNumberPicker {
    public static final int $stable = 8;

    @NotNull
    private final String decreaseContentDescriptionFormat;

    @NotNull
    private final String increaseContentDescriptionFormat;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "", "onStepperQuantityChanged", "", "sectionId", "", "optionId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onStepperQuantityChanged(@NotNull String sectionId, @NotNull String optionId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QuestionnaireStepperNumberPicker(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(StepperOptionWrapper stepperOptionWrapper, Listener listener, Section section) {
        stepperOptionWrapper.setQuantity(stepperOptionWrapper.getQuantity() + 1);
        listener.onStepperQuantityChanged(section.getId(), stepperOptionWrapper.getOption().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1(StepperOptionWrapper stepperOptionWrapper, Listener listener, Section section) {
        stepperOptionWrapper.setQuantity(stepperOptionWrapper.getQuantity() - 1);
        listener.onStepperQuantityChanged(section.getId(), stepperOptionWrapper.getOption().getValue());
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInStepperNumberPicker
    public int getButtonSizeResource() {
        return R.dimen.dine_check_in_stepper_button_size;
    }

    public final int getQuantity() {
        return getValue();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInStepperNumberPicker
    public int getTextStyle() {
        return R.style.CheckInStepperLabel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initialize(@NotNull final Section section, @NotNull final StepperOptionWrapper stepperOption, @NotNull final Listener listener) {
        Intrinsics.checkNotNullParameter(section, CheckInServiceConstantsKt.PROPERTY_SECTION);
        Intrinsics.checkNotNullParameter(stepperOption, "stepperOption");
        Intrinsics.checkNotNullParameter(listener, "listener");
        setValue(stepperOption.getQuantity());
        setMinValueSupported(stepperOption.getMinQuantity());
        setMaxValueSupported(stepperOption.getMaxQuantity());
        setDisplayText(stepperOption.getOption().getText());
        getDisplayText().setTextAlignment(2);
        Button button = (Button) findViewById(R.id.plus_button);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.increaseContentDescriptionFormat, Arrays.copyOf(new Object[]{stepperOption.getOption().getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        button.setContentDescription(str);
        setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: com.disney.wdpro.dinecheckin.checkin.view.l
            public final void onPlusButtonClicked() {
                QuestionnaireStepperNumberPicker.initialize$lambda$0(stepperOption, listener, section);
            }
        });
        Button button2 = (Button) findViewById(R.id.minus_button);
        String str2 = String.format(this.decreaseContentDescriptionFormat, Arrays.copyOf(new Object[]{stepperOption.getOption().getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        button2.setContentDescription(str2);
        setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: com.disney.wdpro.dinecheckin.checkin.view.m
            public final void onMinusButtonClicked() {
                QuestionnaireStepperNumberPicker.initialize$lambda$1(stepperOption, listener, section);
            }
        });
    }

    public final void updateQuantityAndMaxValue(@NotNull StepperOptionWrapper stepperOption) {
        Intrinsics.checkNotNullParameter(stepperOption, "stepperOption");
        setValue(stepperOption.getQuantity());
        setMaxValueSupported(stepperOption.getMaxQuantity());
    }

    public final void updateValues(@NotNull StepperOptionWrapper stepperOption) {
        Intrinsics.checkNotNullParameter(stepperOption, "stepperOption");
        setMaxValueSupported(stepperOption.getMaxQuantity());
        setValue(stepperOption.getQuantity());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QuestionnaireStepperNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QuestionnaireStepperNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.check_in_accessibility_increase_ada_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.increaseContentDescriptionFormat = string;
        String string2 = context.getString(R.string.check_in_accessibility_decrease_ada_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.decreaseContentDescriptionFormat = string2;
    }

    public /* synthetic */ QuestionnaireStepperNumberPicker(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
