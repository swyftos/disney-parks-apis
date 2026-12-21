package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.LabelWithIcon;
import com.go.disney.disneycruise.common.model.LabelWithIconViewState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LabelWithIconView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/common/view/LabelWithIconView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/LabelWithIconViewState;", "labelWithIconViewState", "render", "(Lcom/go/disney/disneycruise/common/model/LabelWithIconViewState;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nLabelWithIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelWithIconView.kt\ncom/go/disney/disneycruise/common/view/LabelWithIconView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class LabelWithIconView extends LinearLayout {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public LabelWithIconView(Context context, AttributeSet attributeSet) throws NoWhenBranchMatchedException {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R$layout.label_with_icon_view, (ViewGroup) this, true);
        readAttributes(attributeSet, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void readAttributes(AttributeSet attrs, int defStyleAttr) throws NoWhenBranchMatchedException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.LabelWithIconView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.LabelWithIconView_labelIconView);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LabelWithIconView_labelIconText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LabelWithIconView_labelTextViewAppearance, R$style.TextAvenir_C_4);
        typedArrayObtainStyledAttributes.recycle();
        render(new LabelWithIcon(string, string2, Integer.valueOf(resourceId)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(LabelWithIconViewState labelWithIconViewState) throws NoWhenBranchMatchedException {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(labelWithIconViewState, "labelWithIconViewState");
        if (!(labelWithIconViewState instanceof LabelWithIcon)) {
            throw new NoWhenBranchMatchedException();
        }
        LabelWithIcon labelWithIcon = (LabelWithIcon) labelWithIconViewState;
        String iconText = labelWithIcon.getIconText();
        if (iconText != null && (textView2 = (TextView) findViewById(R$id.label_icon)) != null) {
            textView2.setText(iconText);
        }
        String labelText = labelWithIcon.getLabelText();
        if (labelText != null && (textView = (TextView) findViewById(R$id.label_text)) != null) {
            textView.setText(labelText);
        }
        Integer labelTextAppearance = labelWithIcon.getLabelTextAppearance();
        if (labelTextAppearance != null) {
            int iIntValue = labelTextAppearance.intValue();
            TextView textView3 = (TextView) findViewById(R$id.label_text);
            if (textView3 != null) {
                textView3.setTextAppearance(iIntValue);
            }
        }
    }
}
