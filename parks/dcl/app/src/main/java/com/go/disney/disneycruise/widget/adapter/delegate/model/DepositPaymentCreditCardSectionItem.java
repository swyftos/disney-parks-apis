package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentCreditCardSectionItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCreditCardSectionItem;", "", "", "title", "imageUrl", "description", AnalyticsConstants.LINK, Constants.CARD_TYPE, "zipPlaceholder", "", "zipMaxLength", "zipError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getImageUrl", "getDescription", "getLink", "getCardType", "getZipPlaceholder", "I", "getZipMaxLength", "getZipError", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DepositPaymentCreditCardSectionItem {
    private final String cardType;
    private final String description;
    private final String imageUrl;
    private final String link;
    private final String title;
    private final String zipError;
    private final int zipMaxLength;
    private final String zipPlaceholder;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentCreditCardSectionItem)) {
            return false;
        }
        DepositPaymentCreditCardSectionItem depositPaymentCreditCardSectionItem = (DepositPaymentCreditCardSectionItem) other;
        return Intrinsics.areEqual(this.title, depositPaymentCreditCardSectionItem.title) && Intrinsics.areEqual(this.imageUrl, depositPaymentCreditCardSectionItem.imageUrl) && Intrinsics.areEqual(this.description, depositPaymentCreditCardSectionItem.description) && Intrinsics.areEqual(this.link, depositPaymentCreditCardSectionItem.link) && Intrinsics.areEqual(this.cardType, depositPaymentCreditCardSectionItem.cardType) && Intrinsics.areEqual(this.zipPlaceholder, depositPaymentCreditCardSectionItem.zipPlaceholder) && this.zipMaxLength == depositPaymentCreditCardSectionItem.zipMaxLength && Intrinsics.areEqual(this.zipError, depositPaymentCreditCardSectionItem.zipError);
    }

    public int hashCode() {
        return (((((((((((((this.title.hashCode() * 31) + this.imageUrl.hashCode()) * 31) + this.description.hashCode()) * 31) + this.link.hashCode()) * 31) + this.cardType.hashCode()) * 31) + this.zipPlaceholder.hashCode()) * 31) + Integer.hashCode(this.zipMaxLength)) * 31) + this.zipError.hashCode();
    }

    public String toString() {
        return "DepositPaymentCreditCardSectionItem(title=" + this.title + ", imageUrl=" + this.imageUrl + ", description=" + this.description + ", link=" + this.link + ", cardType=" + this.cardType + ", zipPlaceholder=" + this.zipPlaceholder + ", zipMaxLength=" + this.zipMaxLength + ", zipError=" + this.zipError + ')';
    }

    public DepositPaymentCreditCardSectionItem(String title, String imageUrl, String description, String link, String cardType, String zipPlaceholder, int i, String zipError) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(zipPlaceholder, "zipPlaceholder");
        Intrinsics.checkNotNullParameter(zipError, "zipError");
        this.title = title;
        this.imageUrl = imageUrl;
        this.description = description;
        this.link = link;
        this.cardType = cardType;
        this.zipPlaceholder = zipPlaceholder;
        this.zipMaxLength = i;
        this.zipError = zipError;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getZipMaxLength() {
        return this.zipMaxLength;
    }

    public final String getZipPlaceholder() {
        return this.zipPlaceholder;
    }
}
