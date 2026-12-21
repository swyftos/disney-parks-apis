package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.GenericPageModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResponsePaymentMethodModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ResponsePaymentMethodModel;", "", "paymentMethodScreen", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;", "modifyPaymentScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;", "chargingPrivilegesScreen", "faqScreen", "payForScreen", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;Lcom/go/disney/disneycruise/common/model/GenericPageModel;Lcom/go/disney/disneycruise/common/model/GenericPageModel;Lcom/go/disney/disneycruise/common/model/GenericPageModel;Lcom/go/disney/disneycruise/common/model/GenericPageModel;)V", "getPaymentMethodScreen", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;", "getModifyPaymentScreen", "()Lcom/go/disney/disneycruise/common/model/GenericPageModel;", "getChargingPrivilegesScreen", "getFaqScreen", "getPayForScreen", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ResponsePaymentMethodModel {
    private final GenericPageModel chargingPrivilegesScreen;
    private final GenericPageModel faqScreen;
    private final GenericPageModel modifyPaymentScreen;
    private final GenericPageModel payForScreen;
    private final PaymentMethodScreenModel paymentMethodScreen;

    public ResponsePaymentMethodModel() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ResponsePaymentMethodModel copy$default(ResponsePaymentMethodModel responsePaymentMethodModel, PaymentMethodScreenModel paymentMethodScreenModel, GenericPageModel genericPageModel, GenericPageModel genericPageModel2, GenericPageModel genericPageModel3, GenericPageModel genericPageModel4, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentMethodScreenModel = responsePaymentMethodModel.paymentMethodScreen;
        }
        if ((i & 2) != 0) {
            genericPageModel = responsePaymentMethodModel.modifyPaymentScreen;
        }
        if ((i & 4) != 0) {
            genericPageModel2 = responsePaymentMethodModel.chargingPrivilegesScreen;
        }
        if ((i & 8) != 0) {
            genericPageModel3 = responsePaymentMethodModel.faqScreen;
        }
        if ((i & 16) != 0) {
            genericPageModel4 = responsePaymentMethodModel.payForScreen;
        }
        GenericPageModel genericPageModel5 = genericPageModel4;
        GenericPageModel genericPageModel6 = genericPageModel2;
        return responsePaymentMethodModel.copy(paymentMethodScreenModel, genericPageModel, genericPageModel6, genericPageModel3, genericPageModel5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentMethodScreenModel getPaymentMethodScreen() {
        return this.paymentMethodScreen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenericPageModel getModifyPaymentScreen() {
        return this.modifyPaymentScreen;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GenericPageModel getChargingPrivilegesScreen() {
        return this.chargingPrivilegesScreen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GenericPageModel getFaqScreen() {
        return this.faqScreen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GenericPageModel getPayForScreen() {
        return this.payForScreen;
    }

    public final ResponsePaymentMethodModel copy(PaymentMethodScreenModel paymentMethodScreen, GenericPageModel modifyPaymentScreen, GenericPageModel chargingPrivilegesScreen, GenericPageModel faqScreen, GenericPageModel payForScreen) {
        return new ResponsePaymentMethodModel(paymentMethodScreen, modifyPaymentScreen, chargingPrivilegesScreen, faqScreen, payForScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponsePaymentMethodModel)) {
            return false;
        }
        ResponsePaymentMethodModel responsePaymentMethodModel = (ResponsePaymentMethodModel) other;
        return Intrinsics.areEqual(this.paymentMethodScreen, responsePaymentMethodModel.paymentMethodScreen) && Intrinsics.areEqual(this.modifyPaymentScreen, responsePaymentMethodModel.modifyPaymentScreen) && Intrinsics.areEqual(this.chargingPrivilegesScreen, responsePaymentMethodModel.chargingPrivilegesScreen) && Intrinsics.areEqual(this.faqScreen, responsePaymentMethodModel.faqScreen) && Intrinsics.areEqual(this.payForScreen, responsePaymentMethodModel.payForScreen);
    }

    public int hashCode() {
        PaymentMethodScreenModel paymentMethodScreenModel = this.paymentMethodScreen;
        int iHashCode = (paymentMethodScreenModel == null ? 0 : paymentMethodScreenModel.hashCode()) * 31;
        GenericPageModel genericPageModel = this.modifyPaymentScreen;
        int iHashCode2 = (iHashCode + (genericPageModel == null ? 0 : genericPageModel.hashCode())) * 31;
        GenericPageModel genericPageModel2 = this.chargingPrivilegesScreen;
        int iHashCode3 = (iHashCode2 + (genericPageModel2 == null ? 0 : genericPageModel2.hashCode())) * 31;
        GenericPageModel genericPageModel3 = this.faqScreen;
        int iHashCode4 = (iHashCode3 + (genericPageModel3 == null ? 0 : genericPageModel3.hashCode())) * 31;
        GenericPageModel genericPageModel4 = this.payForScreen;
        return iHashCode4 + (genericPageModel4 != null ? genericPageModel4.hashCode() : 0);
    }

    public String toString() {
        return "ResponsePaymentMethodModel(paymentMethodScreen=" + this.paymentMethodScreen + ", modifyPaymentScreen=" + this.modifyPaymentScreen + ", chargingPrivilegesScreen=" + this.chargingPrivilegesScreen + ", faqScreen=" + this.faqScreen + ", payForScreen=" + this.payForScreen + ")";
    }

    public ResponsePaymentMethodModel(PaymentMethodScreenModel paymentMethodScreenModel, GenericPageModel genericPageModel, GenericPageModel genericPageModel2, GenericPageModel genericPageModel3, GenericPageModel genericPageModel4) {
        this.paymentMethodScreen = paymentMethodScreenModel;
        this.modifyPaymentScreen = genericPageModel;
        this.chargingPrivilegesScreen = genericPageModel2;
        this.faqScreen = genericPageModel3;
        this.payForScreen = genericPageModel4;
    }

    public /* synthetic */ ResponsePaymentMethodModel(PaymentMethodScreenModel paymentMethodScreenModel, GenericPageModel genericPageModel, GenericPageModel genericPageModel2, GenericPageModel genericPageModel3, GenericPageModel genericPageModel4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : paymentMethodScreenModel, (i & 2) != 0 ? null : genericPageModel, (i & 4) != 0 ? null : genericPageModel2, (i & 8) != 0 ? null : genericPageModel3, (i & 16) != 0 ? null : genericPageModel4);
    }

    public final PaymentMethodScreenModel getPaymentMethodScreen() {
        return this.paymentMethodScreen;
    }

    public final GenericPageModel getModifyPaymentScreen() {
        return this.modifyPaymentScreen;
    }

    public final GenericPageModel getChargingPrivilegesScreen() {
        return this.chargingPrivilegesScreen;
    }

    public final GenericPageModel getFaqScreen() {
        return this.faqScreen;
    }

    public final GenericPageModel getPayForScreen() {
        return this.payForScreen;
    }
}
