package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentPinSectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u000bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentPinSectionItem;", "", "", "title", "description", "fieldText", AnalyticsConstants.LINK, "pinField", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getDescription", "getFieldText", "getLink", "getPinField", "setPinField", "(Ljava/lang/String;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentPinSectionItem {
    private final String description;
    private final String fieldText;
    private final String link;
    private String pinField;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentPinSectionItem)) {
            return false;
        }
        DepositPaymentPinSectionItem depositPaymentPinSectionItem = (DepositPaymentPinSectionItem) other;
        return Intrinsics.areEqual(this.title, depositPaymentPinSectionItem.title) && Intrinsics.areEqual(this.description, depositPaymentPinSectionItem.description) && Intrinsics.areEqual(this.fieldText, depositPaymentPinSectionItem.fieldText) && Intrinsics.areEqual(this.link, depositPaymentPinSectionItem.link) && Intrinsics.areEqual(this.pinField, depositPaymentPinSectionItem.pinField);
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.fieldText.hashCode()) * 31) + this.link.hashCode()) * 31;
        String str = this.pinField;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "DepositPaymentPinSectionItem(title=" + this.title + ", description=" + this.description + ", fieldText=" + this.fieldText + ", link=" + this.link + ", pinField=" + this.pinField + ')';
    }

    public DepositPaymentPinSectionItem(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "fieldText");
        Intrinsics.checkNotNullParameter(str4, AnalyticsConstants.LINK);
        this.title = str;
        this.description = str2;
        this.fieldText = str3;
        this.link = str4;
        this.pinField = str5;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFieldText() {
        return this.fieldText;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }
}
