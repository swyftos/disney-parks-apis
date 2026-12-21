package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentHeaderSectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentHeaderSectionItem;", "", "", "currentStep", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCurrentStep", "getTitle", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentHeaderSectionItem {
    private final String currentStep;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentHeaderSectionItem)) {
            return false;
        }
        DepositPaymentHeaderSectionItem depositPaymentHeaderSectionItem = (DepositPaymentHeaderSectionItem) other;
        return Intrinsics.areEqual(this.currentStep, depositPaymentHeaderSectionItem.currentStep) && Intrinsics.areEqual(this.title, depositPaymentHeaderSectionItem.title);
    }

    public int hashCode() {
        return (this.currentStep.hashCode() * 31) + this.title.hashCode();
    }

    public String toString() {
        return "DepositPaymentHeaderSectionItem(currentStep=" + this.currentStep + ", title=" + this.title + ')';
    }

    public DepositPaymentHeaderSectionItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "currentStep");
        Intrinsics.checkNotNullParameter(str2, "title");
        this.currentStep = str;
        this.title = str2;
    }

    public final String getCurrentStep() {
        return this.currentStep;
    }

    public final String getTitle() {
        return this.title;
    }
}
