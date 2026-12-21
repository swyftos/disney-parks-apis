package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.FixedTipViewState;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FixedTipAreaView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/view/FixedTipAreaView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/FixedTipViewState;", "fixedTipViewState", "render", "(Lcom/go/disney/disneycruise/common/model/FixedTipViewState;)V", "Landroid/widget/TextView;", "tip_fixed_value", "Landroid/widget/TextView;", "Landroid/view/View;", "selectIndicator", "Landroid/view/View;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFixedTipAreaView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixedTipAreaView.kt\ncom/go/disney/disneycruise/common/view/FixedTipAreaView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class FixedTipAreaView extends ConstraintLayout {
    private final View selectIndicator;
    private final TextView tip_fixed_value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FixedTipAreaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_fixed_tip_area, (ViewGroup) this, true);
        this.tip_fixed_value = (TextView) findViewById(R$id.tip_fixed_value);
        this.selectIndicator = findViewById(R$id.selectIndicator);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(FixedTipViewState fixedTipViewState) {
        Intrinsics.checkNotNullParameter(fixedTipViewState, "fixedTipViewState");
        String fixedTipText = fixedTipViewState.getFixedTipText();
        if (fixedTipText != null) {
            this.tip_fixed_value.setText(fixedTipText);
        }
        Integer selectedStateIndicatorColor = fixedTipViewState.getSelectedStateIndicatorColor();
        if (selectedStateIndicatorColor != null) {
            this.selectIndicator.setBackgroundResource(selectedStateIndicatorColor.intValue());
        }
        setContentDescription(fixedTipViewState.getContentDescription());
        if (fixedTipViewState.getIsSelected()) {
            Integer selectedTextAppearance = fixedTipViewState.getSelectedTextAppearance();
            if (selectedTextAppearance != null) {
                this.tip_fixed_value.setTextAppearance(selectedTextAppearance.intValue());
            }
            Integer selectedStateBackgroundColor = fixedTipViewState.getSelectedStateBackgroundColor();
            if (selectedStateBackgroundColor != null) {
                setBackgroundResource(selectedStateBackgroundColor.intValue());
            }
            this.selectIndicator.setVisibility(0);
        } else {
            Integer textAppearance = fixedTipViewState.getTextAppearance();
            if (textAppearance != null) {
                this.tip_fixed_value.setTextAppearance(textAppearance.intValue());
            }
            setBackgroundResource(R.color.white);
            this.selectIndicator.setVisibility(8);
        }
        if (fixedTipViewState.getIsAccessibilityFocused() && AccessibilityUtil.getInstance(getContext()).isScreenReaderEnabled()) {
            AccessibilityUtils.setAccessibilityFocus$default(AccessibilityUtils.INSTANCE, this, 500L, false, 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.FixedTipAreaView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.FixedTipAreaView_tipSelectorValue);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FixedTipAreaView_textAppearance, R$style.Polaris_TextAvenir_B_3_P);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FixedTipAreaView_selectedTextAppearance, R$style.Polaris_TextAvenir_B_3_P);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FixedTipAreaView_selectedStateBackgroundColor, R$color.luxlite_background_teal);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FixedTipAreaView_selectedStateIndicatorColor, R$color.polaris_active_teal);
        typedArrayObtainStyledAttributes.recycle();
        render(new FixedTipViewState(string, FolioConstants.AMOUNT_ZERO, false, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), Integer.valueOf(resourceId3), Integer.valueOf(resourceId4), null, false, 390, null));
    }
}
