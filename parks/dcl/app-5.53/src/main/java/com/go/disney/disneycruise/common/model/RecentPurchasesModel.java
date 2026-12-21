package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentPurchasesViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u0017¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/common/model/RecentPurchasesModel;", "Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;", "", "transactionTitleText", "transactionAmountText", "", "transactionTitleTextAppearance", "transactionAmountTextAppearance", "itemContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTransactionTitleText", "setTransactionTitleText", "(Ljava/lang/String;)V", "getTransactionAmountText", "setTransactionAmountText", "Ljava/lang/Integer;", "getTransactionTitleTextAppearance", "()Ljava/lang/Integer;", "setTransactionTitleTextAppearance", "(Ljava/lang/Integer;)V", "getTransactionAmountTextAppearance", "setTransactionAmountTextAppearance", "getItemContentDescription", "setItemContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RecentPurchasesModel extends RecentPurchasesViewState {
    private String itemContentDescription;
    private String transactionAmountText;
    private Integer transactionAmountTextAppearance;
    private String transactionTitleText;
    private Integer transactionTitleTextAppearance;

    public RecentPurchasesModel() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentPurchasesModel)) {
            return false;
        }
        RecentPurchasesModel recentPurchasesModel = (RecentPurchasesModel) other;
        return Intrinsics.areEqual(this.transactionTitleText, recentPurchasesModel.transactionTitleText) && Intrinsics.areEqual(this.transactionAmountText, recentPurchasesModel.transactionAmountText) && Intrinsics.areEqual(this.transactionTitleTextAppearance, recentPurchasesModel.transactionTitleTextAppearance) && Intrinsics.areEqual(this.transactionAmountTextAppearance, recentPurchasesModel.transactionAmountTextAppearance) && Intrinsics.areEqual(this.itemContentDescription, recentPurchasesModel.itemContentDescription);
    }

    public int hashCode() {
        String str = this.transactionTitleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.transactionAmountText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.transactionTitleTextAppearance;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.transactionAmountTextAppearance;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.itemContentDescription;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RecentPurchasesModel(transactionTitleText=" + this.transactionTitleText + ", transactionAmountText=" + this.transactionAmountText + ", transactionTitleTextAppearance=" + this.transactionTitleTextAppearance + ", transactionAmountTextAppearance=" + this.transactionAmountTextAppearance + ", itemContentDescription=" + this.itemContentDescription + ')';
    }

    public /* synthetic */ RecentPurchasesModel(String str, String str2, Integer num, Integer num2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str3);
    }

    public final String getTransactionTitleText() {
        return this.transactionTitleText;
    }

    public final String getTransactionAmountText() {
        return this.transactionAmountText;
    }

    public final Integer getTransactionTitleTextAppearance() {
        return this.transactionTitleTextAppearance;
    }

    public final Integer getTransactionAmountTextAppearance() {
        return this.transactionAmountTextAppearance;
    }

    public final String getItemContentDescription() {
        return this.itemContentDescription;
    }

    public RecentPurchasesModel(String str, String str2, Integer num, Integer num2, String str3) {
        super(null);
        this.transactionTitleText = str;
        this.transactionAmountText = str2;
        this.transactionTitleTextAppearance = num;
        this.transactionAmountTextAppearance = num2;
        this.itemContentDescription = str3;
    }
}
