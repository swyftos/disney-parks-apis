package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OneClickErrorsRawData;", "", "applePayPaymentError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;", "cardPaymentError", "didNotLogInWhenRequested", "generalPaymentError", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;)V", "getApplePayPaymentError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;", "getCardPaymentError", "getDidNotLogInWhenRequested", "getGeneralPaymentError", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneClickErrorsRawData {

    @Nullable
    private final ErrorRawData applePayPaymentError;

    @Nullable
    private final ErrorRawData cardPaymentError;

    @Nullable
    private final ErrorRawData didNotLogInWhenRequested;

    @Nullable
    private final ErrorRawData generalPaymentError;

    public OneClickErrorsRawData(@Nullable ErrorRawData errorRawData, @Nullable ErrorRawData errorRawData2, @Nullable ErrorRawData errorRawData3, @Nullable ErrorRawData errorRawData4) {
        this.applePayPaymentError = errorRawData;
        this.cardPaymentError = errorRawData2;
        this.didNotLogInWhenRequested = errorRawData3;
        this.generalPaymentError = errorRawData4;
    }

    public static /* synthetic */ OneClickErrorsRawData copy$default(OneClickErrorsRawData oneClickErrorsRawData, ErrorRawData errorRawData, ErrorRawData errorRawData2, ErrorRawData errorRawData3, ErrorRawData errorRawData4, int i, Object obj) {
        if ((i & 1) != 0) {
            errorRawData = oneClickErrorsRawData.applePayPaymentError;
        }
        if ((i & 2) != 0) {
            errorRawData2 = oneClickErrorsRawData.cardPaymentError;
        }
        if ((i & 4) != 0) {
            errorRawData3 = oneClickErrorsRawData.didNotLogInWhenRequested;
        }
        if ((i & 8) != 0) {
            errorRawData4 = oneClickErrorsRawData.generalPaymentError;
        }
        return oneClickErrorsRawData.copy(errorRawData, errorRawData2, errorRawData3, errorRawData4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorRawData getApplePayPaymentError() {
        return this.applePayPaymentError;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorRawData getCardPaymentError() {
        return this.cardPaymentError;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorRawData getDidNotLogInWhenRequested() {
        return this.didNotLogInWhenRequested;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ErrorRawData getGeneralPaymentError() {
        return this.generalPaymentError;
    }

    @NotNull
    public final OneClickErrorsRawData copy(@Nullable ErrorRawData applePayPaymentError, @Nullable ErrorRawData cardPaymentError, @Nullable ErrorRawData didNotLogInWhenRequested, @Nullable ErrorRawData generalPaymentError) {
        return new OneClickErrorsRawData(applePayPaymentError, cardPaymentError, didNotLogInWhenRequested, generalPaymentError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickErrorsRawData)) {
            return false;
        }
        OneClickErrorsRawData oneClickErrorsRawData = (OneClickErrorsRawData) other;
        return Intrinsics.areEqual(this.applePayPaymentError, oneClickErrorsRawData.applePayPaymentError) && Intrinsics.areEqual(this.cardPaymentError, oneClickErrorsRawData.cardPaymentError) && Intrinsics.areEqual(this.didNotLogInWhenRequested, oneClickErrorsRawData.didNotLogInWhenRequested) && Intrinsics.areEqual(this.generalPaymentError, oneClickErrorsRawData.generalPaymentError);
    }

    @Nullable
    public final ErrorRawData getApplePayPaymentError() {
        return this.applePayPaymentError;
    }

    @Nullable
    public final ErrorRawData getCardPaymentError() {
        return this.cardPaymentError;
    }

    @Nullable
    public final ErrorRawData getDidNotLogInWhenRequested() {
        return this.didNotLogInWhenRequested;
    }

    @Nullable
    public final ErrorRawData getGeneralPaymentError() {
        return this.generalPaymentError;
    }

    public int hashCode() {
        ErrorRawData errorRawData = this.applePayPaymentError;
        int iHashCode = (errorRawData == null ? 0 : errorRawData.hashCode()) * 31;
        ErrorRawData errorRawData2 = this.cardPaymentError;
        int iHashCode2 = (iHashCode + (errorRawData2 == null ? 0 : errorRawData2.hashCode())) * 31;
        ErrorRawData errorRawData3 = this.didNotLogInWhenRequested;
        int iHashCode3 = (iHashCode2 + (errorRawData3 == null ? 0 : errorRawData3.hashCode())) * 31;
        ErrorRawData errorRawData4 = this.generalPaymentError;
        return iHashCode3 + (errorRawData4 != null ? errorRawData4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneClickErrorsRawData(applePayPaymentError=" + this.applePayPaymentError + ", cardPaymentError=" + this.cardPaymentError + ", didNotLogInWhenRequested=" + this.didNotLogInWhenRequested + ", generalPaymentError=" + this.generalPaymentError + ")";
    }
}
