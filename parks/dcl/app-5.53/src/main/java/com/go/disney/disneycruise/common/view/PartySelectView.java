package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.PartySelectModel;
import com.go.disney.disneycruise.common.model.PartySelectStepperResult;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PartySelectView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u000fR\"\u0010\u001e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u000fR$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010)\u001a\u0004\u0018\u00010\u00102\b\u0010(\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0013R$\u0010.\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b.\u0010\u001a\"\u0004\b/\u0010\u000fR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00102¨\u00067"}, d2 = {"Lcom/go/disney/disneycruise/common/view/PartySelectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "incrementValue", "modifyStepperValue", "(I)V", "", "contentDescription", "setStepUpContentDescription", "(Ljava/lang/String;)V", "setStepDownContentDescription", "Lcom/go/disney/disneycruise/common/model/PartySelectModel;", "partySelectModel", "render", "(Lcom/go/disney/disneycruise/common/model/PartySelectModel;)V", "minimumValue", "I", "getMinimumValue", "()I", "setMinimumValue", "maximumValue", "getMaximumValue", "setMaximumValue", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ljava/lang/Object;", "getListener", "()Ljava/lang/Object;", "setListener", "(Ljava/lang/Object;)V", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "stepperValue", "setStepperValue", "Landroid/widget/TextView;", "labelText", "Landroid/widget/TextView;", "stepDownCta", "stepUpCta", "stepperValueText", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPartySelectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartySelectView.kt\ncom/go/disney/disneycruise/common/view/PartySelectView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class PartySelectView extends ConstraintLayout {
    private String label;
    private final TextView labelText;
    private Object listener;
    private int maximumValue;
    private int minimumValue;
    private final TextView stepDownCta;
    private final TextView stepUpCta;
    private int stepperValue;
    private final TextView stepperValueText;
    public static final int $stable = 8;

    public final int getMinimumValue() {
        return this.minimumValue;
    }

    public final void setMinimumValue(int i) {
        this.minimumValue = i;
    }

    public final int getMaximumValue() {
        return this.maximumValue;
    }

    public final void setMaximumValue(int i) {
        this.maximumValue = i;
    }

    public final Object getListener() {
        return this.listener;
    }

    public final void setListener(Object obj) {
        this.listener = obj;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        int i;
        this.label = str;
        TextView textView = this.labelText;
        if (str != null) {
            textView.setText(str);
            i = 0;
        } else {
            i = 4;
        }
        textView.setVisibility(i);
    }

    private final void setStepperValue(int i) {
        this.stepperValue = i;
        this.stepperValueText.setText(String.valueOf(i));
        TextView textView = this.stepDownCta;
        textView.setEnabled(this.minimumValue != i);
        textView.setTextAppearance(this.minimumValue != i ? R$style.PartySelectStepUpEnabledTextAppearance : R$style.PartySelectStepUpDisabledTextAppearance);
        TextView textView2 = this.stepUpCta;
        textView2.setEnabled(this.maximumValue != i);
        textView2.setTextAppearance(this.maximumValue != i ? R$style.PartySelectStepUpEnabledTextAppearance : R$style.PartySelectStepUpDisabledTextAppearance);
        Object obj = this.listener;
        if (obj == null || !(obj instanceof HalfStackListener)) {
            return;
        }
        ((HalfStackListener) obj).onItemClicked(new PartySelectStepperResult(i, this));
    }

    public final void setStepUpContentDescription(String contentDescription) {
        this.stepUpCta.setContentDescription(contentDescription);
    }

    public final void setStepDownContentDescription(String contentDescription) {
        this.stepDownCta.setContentDescription(contentDescription);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PartySelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.minimumValue = 1;
        this.maximumValue = 1;
        this.stepperValue = 1;
        LayoutInflater.from(getContext()).inflate(R$layout.view_party_select_view, (ViewGroup) this, true);
        this.labelText = (TextView) findViewById(R$id.labelText);
        TextView textView = (TextView) findViewById(R$id.stepDownCta);
        this.stepDownCta = textView;
        TextView textView2 = (TextView) findViewById(R$id.stepUpCta);
        this.stepUpCta = textView2;
        this.stepperValueText = (TextView) findViewById(R$id.stepperValueText);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.PartySelectView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.modifyStepperValue(-1);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.PartySelectView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.modifyStepperValue(1);
            }
        });
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.PartySelectView);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.PartySelectView_label);
        int i = typedArrayObtainStyledAttributes.getInt(R$styleable.PartySelectView_minimumValue, 1);
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.PartySelectView_maximumValue, this.minimumValue);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PartySelectView_labelTextAppearance, R$style.TextAvenir_B_3_N);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PartySelectView_stepperValueTextAppearance, R$style.PartySelectTextStyle);
        typedArrayObtainStyledAttributes.recycle();
        render(new PartySelectModel(string, i, i2, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), null, null, 96, null));
    }

    public final void render(PartySelectModel partySelectModel) {
        Intrinsics.checkNotNullParameter(partySelectModel, "partySelectModel");
        setLabel(partySelectModel.getLabel());
        this.minimumValue = partySelectModel.getMinimumValue();
        this.maximumValue = partySelectModel.getMaximumValue();
        setStepperValue(partySelectModel.getMinimumValue());
        Integer labelTextAppearance = partySelectModel.getLabelTextAppearance();
        if (labelTextAppearance != null) {
            this.labelText.setTextAppearance(labelTextAppearance.intValue());
        }
        Integer stepperValueTextAppearance = partySelectModel.getStepperValueTextAppearance();
        if (stepperValueTextAppearance != null) {
            this.stepperValueText.setTextAppearance(stepperValueTextAppearance.intValue());
        }
        String stepDownCtaContentDescription = partySelectModel.getStepDownCtaContentDescription();
        if (stepDownCtaContentDescription != null) {
            setStepDownContentDescription(stepDownCtaContentDescription);
        }
        String stepUpCtaContentDescription = partySelectModel.getStepUpCtaContentDescription();
        if (stepUpCtaContentDescription != null) {
            setStepUpContentDescription(stepUpCtaContentDescription);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void modifyStepperValue(int incrementValue) {
        int i = this.minimumValue;
        int i2 = this.maximumValue;
        int i3 = this.stepperValue;
        if (i > i3 || i3 > i2) {
            return;
        }
        setStepperValue(i3 + incrementValue);
    }
}
