package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.LabelModel;
import com.go.disney.disneycruise.common.model.LabelViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LabelView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R(\u0010\u001c\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0018R.\u0010\u001e\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R.\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0012\u001a\u0004\u0018\u00010!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/common/view/LabelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/LabelViewState;", "labelViewState", "render", "(Lcom/go/disney/disneycruise/common/model/LabelViewState;)V", "", "value", "transactionTitleText", "Ljava/lang/String;", "getTransactionTitleText", "()Ljava/lang/String;", "setTransactionTitleText", "(Ljava/lang/String;)V", "transactionAmountText", "getTransactionAmountText", "setTransactionAmountText", "transactionTitleContentDescription", "setTransactionTitleContentDescription", "transactionAmountTextContentDescription", "getTransactionAmountTextContentDescription", "setTransactionAmountTextContentDescription", "", "splitViewForAccessibility", "Ljava/lang/Boolean;", "getSplitViewForAccessibility", "()Ljava/lang/Boolean;", "setSplitViewForAccessibility", "(Ljava/lang/Boolean;)V", "Landroid/widget/TextView;", "transaction_title_tv", "Landroid/widget/TextView;", "transaction_amount_tv", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nLabelView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelView.kt\ncom/go/disney/disneycruise/common/view/LabelView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class LabelView extends ConstraintLayout {
    private Boolean splitViewForAccessibility;
    private String transactionAmountText;
    private String transactionAmountTextContentDescription;
    private String transactionTitleContentDescription;
    private String transactionTitleText;
    private final TextView transaction_amount_tv;
    private final TextView transaction_title_tv;

    public final String getTransactionTitleText() {
        return this.transactionTitleText;
    }

    public final void setTransactionTitleText(String str) {
        int i;
        this.transactionTitleText = str;
        TextView textView = this.transaction_title_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getTransactionAmountText() {
        return this.transactionAmountText;
    }

    public final void setTransactionAmountText(String str) {
        int i;
        this.transactionAmountText = str;
        TextView textView = this.transaction_amount_tv;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private final void setTransactionTitleContentDescription(String str) {
        this.transactionTitleContentDescription = str;
        TextView textView = this.transaction_title_tv;
        if (textView != null) {
            if (str == null) {
                str = this.transactionTitleText;
            }
            textView.setContentDescription(str);
        }
    }

    public final String getTransactionAmountTextContentDescription() {
        return this.transactionAmountTextContentDescription;
    }

    public final void setTransactionAmountTextContentDescription(String str) {
        TextView textView;
        this.transactionAmountTextContentDescription = str;
        if (str == null || (textView = this.transaction_amount_tv) == null) {
            return;
        }
        textView.setContentDescription(str);
    }

    public final Boolean getSplitViewForAccessibility() {
        return this.splitViewForAccessibility;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSplitViewForAccessibility(Boolean bool) {
        this.splitViewForAccessibility = bool;
        if (bool != null) {
            if (bool.booleanValue()) {
                getRootView().setImportantForAccessibility(2);
                getRootView().setFocusable(false);
            } else {
                getRootView().setImportantForAccessibility(1);
                getRootView().setFocusable(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_label_view, (ViewGroup) this, true);
        this.transaction_title_tv = (TextView) findViewById(R$id.transaction_title_tv);
        this.transaction_amount_tv = (TextView) findViewById(R$id.transaction_amount_tv);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.LabelView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.LabelView_labelTitleText);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LabelView_labelAmountText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LabelView_labelTitleTextAppearance, R$style.TextAvenir_B_3_N);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LabelView_labelAmountTextAppearance, R$style.TextAvenir_B_3_N);
        typedArrayObtainStyledAttributes.recycle();
        render(new LabelModel(string, string2, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), null, null, null, null, null, null, null, null, null, null, null, 32752, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(LabelViewState labelViewState) {
        Intrinsics.checkNotNullParameter(labelViewState, "labelViewState");
        if (labelViewState instanceof LabelModel) {
            LabelModel labelModel = (LabelModel) labelViewState;
            setTransactionTitleText(labelModel.getTitleText());
            setTransactionAmountText(labelModel.getAmountText());
            setSplitViewForAccessibility(labelModel.getSplitViewForAccessibility());
            setTransactionAmountTextContentDescription(labelModel.getAmountTextContentDescription());
            setTransactionTitleContentDescription(labelModel.getTitleContentDescription());
            Integer titleTextAppearance = labelModel.getTitleTextAppearance();
            if (titleTextAppearance != null) {
                int iIntValue = titleTextAppearance.intValue();
                TextView textView = this.transaction_title_tv;
                if (textView != null) {
                    textView.setTextAppearance(iIntValue);
                }
            }
            Integer amountTextAppearance = labelModel.getAmountTextAppearance();
            if (amountTextAppearance != null) {
                int iIntValue2 = amountTextAppearance.intValue();
                TextView textView2 = this.transaction_amount_tv;
                if (textView2 != null) {
                    textView2.setTextAppearance(iIntValue2);
                }
            }
            Integer topMargin = labelModel.getTopMargin();
            if (topMargin != null) {
                int iIntValue3 = topMargin.intValue();
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getContext().getResources().getDimensionPixelSize(iIntValue3);
            }
            Integer bottomMargin = labelModel.getBottomMargin();
            if (bottomMargin != null) {
                int iIntValue4 = bottomMargin.intValue();
                ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getContext().getResources().getDimensionPixelSize(iIntValue4);
            }
            Integer marginEnd = labelModel.getMarginEnd();
            if (marginEnd != null) {
                int iIntValue5 = marginEnd.intValue();
                ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).setMarginEnd(getContext().getResources().getDimensionPixelSize(iIntValue5));
            }
            Integer transactionTitleViewId = labelModel.getTransactionTitleViewId();
            if (transactionTitleViewId != null) {
                int iIntValue6 = transactionTitleViewId.intValue();
                TextView textView3 = this.transaction_title_tv;
                if (textView3 != null) {
                    textView3.setId(iIntValue6);
                }
            }
            Integer transactionAmountViewId = labelModel.getTransactionAmountViewId();
            if (transactionAmountViewId != null) {
                int iIntValue7 = transactionAmountViewId.intValue();
                TextView textView4 = this.transaction_amount_tv;
                if (textView4 != null) {
                    textView4.setId(iIntValue7);
                }
            }
            Integer lines = labelModel.getLines();
            if (lines != null) {
                int iIntValue8 = lines.intValue();
                TextView textView5 = this.transaction_title_tv;
                if (textView5 != null) {
                    textView5.setMaxLines(iIntValue8);
                }
            }
            Integer gravity = labelModel.getGravity();
            if (gravity != null) {
                int iIntValue9 = gravity.intValue();
                TextView textView6 = this.transaction_title_tv;
                if (textView6 != null) {
                    textView6.setGravity(iIntValue9);
                }
            }
        }
    }
}
