package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentCoverageModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentCoverageModel;", "", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", "chargingPrivileges", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ChargingPrivilegesModel;", "payFor", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PayForModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ChargingPrivilegesModel;Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PayForModel;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getChargingPrivileges", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ChargingPrivilegesModel;", "getPayFor", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PayForModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PaymentCoverageModel {
    private final ChargingPrivilegesModel chargingPrivileges;
    private final ContentModel content;
    private final ContentModel contentAccessibility;
    private final PayForModel payFor;

    public PaymentCoverageModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PaymentCoverageModel copy$default(PaymentCoverageModel paymentCoverageModel, ContentModel contentModel, ContentModel contentModel2, ChargingPrivilegesModel chargingPrivilegesModel, PayForModel payForModel, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = paymentCoverageModel.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = paymentCoverageModel.contentAccessibility;
        }
        if ((i & 4) != 0) {
            chargingPrivilegesModel = paymentCoverageModel.chargingPrivileges;
        }
        if ((i & 8) != 0) {
            payForModel = paymentCoverageModel.payFor;
        }
        return paymentCoverageModel.copy(contentModel, contentModel2, chargingPrivilegesModel, payForModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChargingPrivilegesModel getChargingPrivileges() {
        return this.chargingPrivileges;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PayForModel getPayFor() {
        return this.payFor;
    }

    public final PaymentCoverageModel copy(ContentModel content, ContentModel contentAccessibility, ChargingPrivilegesModel chargingPrivileges, PayForModel payFor) {
        return new PaymentCoverageModel(content, contentAccessibility, chargingPrivileges, payFor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCoverageModel)) {
            return false;
        }
        PaymentCoverageModel paymentCoverageModel = (PaymentCoverageModel) other;
        return Intrinsics.areEqual(this.content, paymentCoverageModel.content) && Intrinsics.areEqual(this.contentAccessibility, paymentCoverageModel.contentAccessibility) && Intrinsics.areEqual(this.chargingPrivileges, paymentCoverageModel.chargingPrivileges) && Intrinsics.areEqual(this.payFor, paymentCoverageModel.payFor);
    }

    public int hashCode() {
        ContentModel contentModel = this.content;
        int iHashCode = (contentModel == null ? 0 : contentModel.hashCode()) * 31;
        ContentModel contentModel2 = this.contentAccessibility;
        int iHashCode2 = (iHashCode + (contentModel2 == null ? 0 : contentModel2.hashCode())) * 31;
        ChargingPrivilegesModel chargingPrivilegesModel = this.chargingPrivileges;
        int iHashCode3 = (iHashCode2 + (chargingPrivilegesModel == null ? 0 : chargingPrivilegesModel.hashCode())) * 31;
        PayForModel payForModel = this.payFor;
        return iHashCode3 + (payForModel != null ? payForModel.hashCode() : 0);
    }

    public String toString() {
        return "PaymentCoverageModel(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", chargingPrivileges=" + this.chargingPrivileges + ", payFor=" + this.payFor + ")";
    }

    public PaymentCoverageModel(ContentModel contentModel, ContentModel contentModel2, ChargingPrivilegesModel chargingPrivilegesModel, PayForModel payForModel) {
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.chargingPrivileges = chargingPrivilegesModel;
        this.payFor = payForModel;
    }

    public /* synthetic */ PaymentCoverageModel(ContentModel contentModel, ContentModel contentModel2, ChargingPrivilegesModel chargingPrivilegesModel, PayForModel payForModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : contentModel, (i & 2) != 0 ? null : contentModel2, (i & 4) != 0 ? null : chargingPrivilegesModel, (i & 8) != 0 ? null : payForModel);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final ChargingPrivilegesModel getChargingPrivileges() {
        return this.chargingPrivileges;
    }

    public final PayForModel getPayFor() {
        return this.payFor;
    }
}
