package com.go.disney.disneycruise.onboard.content.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BookingRoomsSelection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/data/model/BookingRoomsSelection;", "", "currentStep", "", "title", "subtitle", "imageUrl", "whatIsLink", "selectRoomTitle", "oneRoomCta", "twoRoomsCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentStep", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getImageUrl", "getWhatIsLink", "getSelectRoomTitle", "getOneRoomCta", "getTwoRoomsCta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class BookingRoomsSelection {
    private final String currentStep;
    private final String imageUrl;
    private final String oneRoomCta;
    private final String selectRoomTitle;
    private final String subtitle;
    private final String title;
    private final String twoRoomsCta;
    private final String whatIsLink;

    public static /* synthetic */ BookingRoomsSelection copy$default(BookingRoomsSelection bookingRoomsSelection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bookingRoomsSelection.currentStep;
        }
        if ((i & 2) != 0) {
            str2 = bookingRoomsSelection.title;
        }
        if ((i & 4) != 0) {
            str3 = bookingRoomsSelection.subtitle;
        }
        if ((i & 8) != 0) {
            str4 = bookingRoomsSelection.imageUrl;
        }
        if ((i & 16) != 0) {
            str5 = bookingRoomsSelection.whatIsLink;
        }
        if ((i & 32) != 0) {
            str6 = bookingRoomsSelection.selectRoomTitle;
        }
        if ((i & 64) != 0) {
            str7 = bookingRoomsSelection.oneRoomCta;
        }
        if ((i & 128) != 0) {
            str8 = bookingRoomsSelection.twoRoomsCta;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return bookingRoomsSelection.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentStep() {
        return this.currentStep;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWhatIsLink() {
        return this.whatIsLink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectRoomTitle() {
        return this.selectRoomTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOneRoomCta() {
        return this.oneRoomCta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTwoRoomsCta() {
        return this.twoRoomsCta;
    }

    public final BookingRoomsSelection copy(String currentStep, String title, String subtitle, String imageUrl, String whatIsLink, String selectRoomTitle, String oneRoomCta, String twoRoomsCta) {
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(whatIsLink, "whatIsLink");
        Intrinsics.checkNotNullParameter(selectRoomTitle, "selectRoomTitle");
        Intrinsics.checkNotNullParameter(oneRoomCta, "oneRoomCta");
        Intrinsics.checkNotNullParameter(twoRoomsCta, "twoRoomsCta");
        return new BookingRoomsSelection(currentStep, title, subtitle, imageUrl, whatIsLink, selectRoomTitle, oneRoomCta, twoRoomsCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingRoomsSelection)) {
            return false;
        }
        BookingRoomsSelection bookingRoomsSelection = (BookingRoomsSelection) other;
        return Intrinsics.areEqual(this.currentStep, bookingRoomsSelection.currentStep) && Intrinsics.areEqual(this.title, bookingRoomsSelection.title) && Intrinsics.areEqual(this.subtitle, bookingRoomsSelection.subtitle) && Intrinsics.areEqual(this.imageUrl, bookingRoomsSelection.imageUrl) && Intrinsics.areEqual(this.whatIsLink, bookingRoomsSelection.whatIsLink) && Intrinsics.areEqual(this.selectRoomTitle, bookingRoomsSelection.selectRoomTitle) && Intrinsics.areEqual(this.oneRoomCta, bookingRoomsSelection.oneRoomCta) && Intrinsics.areEqual(this.twoRoomsCta, bookingRoomsSelection.twoRoomsCta);
    }

    public int hashCode() {
        int iHashCode = ((((this.currentStep.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
        String str = this.imageUrl;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.whatIsLink.hashCode()) * 31) + this.selectRoomTitle.hashCode()) * 31) + this.oneRoomCta.hashCode()) * 31) + this.twoRoomsCta.hashCode();
    }

    public String toString() {
        return "BookingRoomsSelection(currentStep=" + this.currentStep + ", title=" + this.title + ", subtitle=" + this.subtitle + ", imageUrl=" + this.imageUrl + ", whatIsLink=" + this.whatIsLink + ", selectRoomTitle=" + this.selectRoomTitle + ", oneRoomCta=" + this.oneRoomCta + ", twoRoomsCta=" + this.twoRoomsCta + ")";
    }

    public BookingRoomsSelection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "currentStep");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subtitle");
        Intrinsics.checkNotNullParameter(str5, "whatIsLink");
        Intrinsics.checkNotNullParameter(str6, "selectRoomTitle");
        Intrinsics.checkNotNullParameter(str7, "oneRoomCta");
        Intrinsics.checkNotNullParameter(str8, "twoRoomsCta");
        this.currentStep = str;
        this.title = str2;
        this.subtitle = str3;
        this.imageUrl = str4;
        this.whatIsLink = str5;
        this.selectRoomTitle = str6;
        this.oneRoomCta = str7;
        this.twoRoomsCta = str8;
    }

    public final String getCurrentStep() {
        return this.currentStep;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSelectRoomTitle() {
        return this.selectRoomTitle;
    }

    public final String getWhatIsLink() {
        return this.whatIsLink;
    }

    public final String getOneRoomCta() {
        return this.oneRoomCta;
    }

    public final String getTwoRoomsCta() {
        return this.twoRoomsCta;
    }
}
