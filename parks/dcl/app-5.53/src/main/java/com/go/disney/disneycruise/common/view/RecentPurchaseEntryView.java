package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RecentPurchasesModel;
import com.go.disney.disneycruise.common.model.RecentPurchasesViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecentPurchaseEntryView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R.\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/common/view/RecentPurchaseEntryView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;", "recentPurchasesViewState", "render", "(Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;)V", "Landroid/widget/TextView;", "transaction_entry_title_tv", "Landroid/widget/TextView;", "transaction_entry_amount_tv", "", "value", "transactionTitleText", "Ljava/lang/String;", "getTransactionTitleText", "()Ljava/lang/String;", "setTransactionTitleText", "(Ljava/lang/String;)V", "transactionAmountText", "getTransactionAmountText", "setTransactionAmountText", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRecentPurchaseEntryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentPurchaseEntryView.kt\ncom/go/disney/disneycruise/common/view/RecentPurchaseEntryView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
public final class RecentPurchaseEntryView extends CardView {
    private String transactionAmountText;
    private String transactionTitleText;
    private TextView transaction_entry_amount_tv;
    private TextView transaction_entry_title_tv;

    public final String getTransactionTitleText() {
        return this.transactionTitleText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTransactionTitleText(String str) {
        int i;
        findViewById(R$id.transaction_entry_title_tv);
        this.transactionTitleText = str;
        TextView textView = this.transaction_entry_title_tv;
        if (str != null) {
            textView.setText(str);
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final String getTransactionAmountText() {
        return this.transactionAmountText;
    }

    public final void setTransactionAmountText(String str) {
        int i;
        this.transactionAmountText = str;
        TextView textView = this.transaction_entry_amount_tv;
        if (str != null) {
            textView.setText(str);
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecentPurchaseEntryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        View viewFindViewById = findViewById(R$id.transaction_entry_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.transaction_entry_title_tv = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.transaction_entry_amount_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.transaction_entry_amount_tv = (TextView) viewFindViewById2;
        LayoutInflater.from(getContext()).inflate(R$layout.view_recent_purchase_entry_item, (ViewGroup) this, true);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.RecentPurchaseEntryView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.RecentPurchaseEntryView_transactionTitleText);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.RecentPurchaseEntryView_transactionAmountText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.RecentPurchaseEntryView_transactionTitleTextAppearance, R$style.TextAvenir_B_3_N);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.RecentPurchaseEntryView_transactionAmountTextAppearance, R$style.CardPurchaseEntryAmountStyle);
        typedArrayObtainStyledAttributes.recycle();
        render(new RecentPurchasesModel(string, string2, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), null, 16, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(RecentPurchasesViewState recentPurchasesViewState) {
        Intrinsics.checkNotNullParameter(recentPurchasesViewState, "recentPurchasesViewState");
        if (recentPurchasesViewState instanceof RecentPurchasesModel) {
            RecentPurchasesModel recentPurchasesModel = (RecentPurchasesModel) recentPurchasesViewState;
            setTransactionTitleText(recentPurchasesModel.getTransactionTitleText());
            setTransactionAmountText(recentPurchasesModel.getTransactionAmountText());
            Integer transactionTitleTextAppearance = recentPurchasesModel.getTransactionTitleTextAppearance();
            if (transactionTitleTextAppearance != null) {
                this.transaction_entry_title_tv.setTextAppearance(transactionTitleTextAppearance.intValue());
            }
            Integer transactionAmountTextAppearance = recentPurchasesModel.getTransactionAmountTextAppearance();
            if (transactionAmountTextAppearance != null) {
                this.transaction_entry_amount_tv.setTextAppearance(transactionAmountTextAppearance.intValue());
            }
            String itemContentDescription = recentPurchasesModel.getItemContentDescription();
            if (itemContentDescription != null) {
                getRootView().setImportantForAccessibility(1);
                getRootView().setContentDescription(itemContentDescription);
            }
        }
    }
}
