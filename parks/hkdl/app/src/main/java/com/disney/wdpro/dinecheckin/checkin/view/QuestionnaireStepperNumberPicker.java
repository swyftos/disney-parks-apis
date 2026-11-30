package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import op.b;
import op.d;
import op.g;
import op.h;
import xq.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInStepperNumberPicker;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getButtonSizeResource", "()I", "getTextStyle", "Lxq/f;", "section", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "stepperOption", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;", "listener", "", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Lxq/f;Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;)V", "y", "(Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;)V", "getQuantity", "", "increaseContentDescriptionFormat", "Ljava/lang/String;", "decreaseContentDescriptionFormat", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireStepperNumberPicker extends CheckInStepperNumberPicker {
    private final String decreaseContentDescriptionFormat;
    private final String increaseContentDescriptionFormat;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;", "", "", "sectionId", "optionId", "", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void j(String sectionId, String optionId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QuestionnaireStepperNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(StepperOptionWrapper stepperOptionWrapper, a aVar, f fVar) {
        stepperOptionWrapper.h(stepperOptionWrapper.getQuantity() + 1);
        aVar.j(fVar.getId(), stepperOptionWrapper.getOption().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(StepperOptionWrapper stepperOptionWrapper, a aVar, f fVar) {
        stepperOptionWrapper.h(stepperOptionWrapper.getQuantity() - 1);
        aVar.j(fVar.getId(), stepperOptionWrapper.getOption().getValue());
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInStepperNumberPicker
    public int getButtonSizeResource() {
        return b.dine_check_in_stepper_button_size;
    }

    public final int getQuantity() {
        return getValue();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInStepperNumberPicker
    public int getTextStyle() {
        return h.CheckInStepperLabel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(final f section, final StepperOptionWrapper stepperOption, final a listener) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(stepperOption, "stepperOption");
        Intrinsics.checkNotNullParameter(listener, "listener");
        setValue(stepperOption.getQuantity());
        setMinValueSupported(stepperOption.getMinQuantity());
        setMaxValueSupported(stepperOption.getMaxQuantity());
        setDisplayText(stepperOption.getOption().getText());
        getDisplayText().setTextAlignment(2);
        Button button = (Button) findViewById(d.plus_button);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.increaseContentDescriptionFormat, Arrays.copyOf(new Object[]{stepperOption.getOption().getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        button.setContentDescription(str);
        setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: tp.m
            public final void a() {
                QuestionnaireStepperNumberPicker.w(stepperOption, listener, section);
            }
        });
        Button button2 = (Button) findViewById(d.minus_button);
        String str2 = String.format(this.decreaseContentDescriptionFormat, Arrays.copyOf(new Object[]{stepperOption.getOption().getText()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        button2.setContentDescription(str2);
        setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: tp.n
            public final void a() {
                QuestionnaireStepperNumberPicker.x(stepperOption, listener, section);
            }
        });
    }

    public final void y(StepperOptionWrapper stepperOption) {
        Intrinsics.checkNotNullParameter(stepperOption, "stepperOption");
        setMaxValueSupported(stepperOption.getMaxQuantity());
        setValue(stepperOption.getQuantity());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QuestionnaireStepperNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        String string = context.getString(g.check_in_accessibility_increase_ada_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.increaseContentDescriptionFormat = string;
        String string2 = context.getString(g.check_in_accessibility_decrease_ada_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.decreaseContentDescriptionFormat = string2;
    }

    public /* synthetic */ QuestionnaireStepperNumberPicker(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
