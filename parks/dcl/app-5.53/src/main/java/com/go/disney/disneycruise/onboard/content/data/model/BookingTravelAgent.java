package com.go.disney.disneycruise.onboard.content.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BookingTravelAgent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jy\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/data/model/BookingTravelAgent;", "", "currentStep", "", "title", "subtitle", "imageUrl", "question", "confirmCta", "cancelCta", "modalTitle", "modalDescription", "modalCta1", "modalCta2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentStep", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getImageUrl", "getQuestion", "getConfirmCta", "getCancelCta", "getModalTitle", "getModalDescription", "getModalCta1", "getModalCta2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class BookingTravelAgent {
    private final String cancelCta;
    private final String confirmCta;
    private final String currentStep;
    private final String imageUrl;
    private final String modalCta1;
    private final String modalCta2;
    private final String modalDescription;
    private final String modalTitle;
    private final String question;
    private final String subtitle;
    private final String title;

    public static /* synthetic */ BookingTravelAgent copy$default(BookingTravelAgent bookingTravelAgent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bookingTravelAgent.currentStep;
        }
        if ((i & 2) != 0) {
            str2 = bookingTravelAgent.title;
        }
        if ((i & 4) != 0) {
            str3 = bookingTravelAgent.subtitle;
        }
        if ((i & 8) != 0) {
            str4 = bookingTravelAgent.imageUrl;
        }
        if ((i & 16) != 0) {
            str5 = bookingTravelAgent.question;
        }
        if ((i & 32) != 0) {
            str6 = bookingTravelAgent.confirmCta;
        }
        if ((i & 64) != 0) {
            str7 = bookingTravelAgent.cancelCta;
        }
        if ((i & 128) != 0) {
            str8 = bookingTravelAgent.modalTitle;
        }
        if ((i & 256) != 0) {
            str9 = bookingTravelAgent.modalDescription;
        }
        if ((i & 512) != 0) {
            str10 = bookingTravelAgent.modalCta1;
        }
        if ((i & 1024) != 0) {
            str11 = bookingTravelAgent.modalCta2;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return bookingTravelAgent.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentStep() {
        return this.currentStep;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModalCta1() {
        return this.modalCta1;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getModalCta2() {
        return this.modalCta2;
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
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConfirmCta() {
        return this.confirmCta;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCancelCta() {
        return this.cancelCta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModalTitle() {
        return this.modalTitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModalDescription() {
        return this.modalDescription;
    }

    public final BookingTravelAgent copy(String currentStep, String title, String subtitle, String imageUrl, String question, String confirmCta, String cancelCta, String modalTitle, String modalDescription, String modalCta1, String modalCta2) {
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(confirmCta, "confirmCta");
        Intrinsics.checkNotNullParameter(cancelCta, "cancelCta");
        Intrinsics.checkNotNullParameter(modalDescription, "modalDescription");
        Intrinsics.checkNotNullParameter(modalCta1, "modalCta1");
        Intrinsics.checkNotNullParameter(modalCta2, "modalCta2");
        return new BookingTravelAgent(currentStep, title, subtitle, imageUrl, question, confirmCta, cancelCta, modalTitle, modalDescription, modalCta1, modalCta2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingTravelAgent)) {
            return false;
        }
        BookingTravelAgent bookingTravelAgent = (BookingTravelAgent) other;
        return Intrinsics.areEqual(this.currentStep, bookingTravelAgent.currentStep) && Intrinsics.areEqual(this.title, bookingTravelAgent.title) && Intrinsics.areEqual(this.subtitle, bookingTravelAgent.subtitle) && Intrinsics.areEqual(this.imageUrl, bookingTravelAgent.imageUrl) && Intrinsics.areEqual(this.question, bookingTravelAgent.question) && Intrinsics.areEqual(this.confirmCta, bookingTravelAgent.confirmCta) && Intrinsics.areEqual(this.cancelCta, bookingTravelAgent.cancelCta) && Intrinsics.areEqual(this.modalTitle, bookingTravelAgent.modalTitle) && Intrinsics.areEqual(this.modalDescription, bookingTravelAgent.modalDescription) && Intrinsics.areEqual(this.modalCta1, bookingTravelAgent.modalCta1) && Intrinsics.areEqual(this.modalCta2, bookingTravelAgent.modalCta2);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.currentStep.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.question.hashCode()) * 31) + this.confirmCta.hashCode()) * 31) + this.cancelCta.hashCode()) * 31;
        String str = this.modalTitle;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.modalDescription.hashCode()) * 31) + this.modalCta1.hashCode()) * 31) + this.modalCta2.hashCode();
    }

    public String toString() {
        return "BookingTravelAgent(currentStep=" + this.currentStep + ", title=" + this.title + ", subtitle=" + this.subtitle + ", imageUrl=" + this.imageUrl + ", question=" + this.question + ", confirmCta=" + this.confirmCta + ", cancelCta=" + this.cancelCta + ", modalTitle=" + this.modalTitle + ", modalDescription=" + this.modalDescription + ", modalCta1=" + this.modalCta1 + ", modalCta2=" + this.modalCta2 + ")";
    }

    public BookingTravelAgent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        Intrinsics.checkNotNullParameter(str, "currentStep");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subtitle");
        Intrinsics.checkNotNullParameter(str4, "imageUrl");
        Intrinsics.checkNotNullParameter(str5, "question");
        Intrinsics.checkNotNullParameter(str6, "confirmCta");
        Intrinsics.checkNotNullParameter(str7, "cancelCta");
        Intrinsics.checkNotNullParameter(str9, "modalDescription");
        Intrinsics.checkNotNullParameter(str10, "modalCta1");
        Intrinsics.checkNotNullParameter(str11, "modalCta2");
        this.currentStep = str;
        this.title = str2;
        this.subtitle = str3;
        this.imageUrl = str4;
        this.question = str5;
        this.confirmCta = str6;
        this.cancelCta = str7;
        this.modalTitle = str8;
        this.modalDescription = str9;
        this.modalCta1 = str10;
        this.modalCta2 = str11;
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

    public final String getQuestion() {
        return this.question;
    }

    public final String getCancelCta() {
        return this.cancelCta;
    }

    public final String getConfirmCta() {
        return this.confirmCta;
    }

    public final String getModalTitle() {
        return this.modalTitle;
    }

    public final String getModalCta1() {
        return this.modalCta1;
    }

    public final String getModalCta2() {
        return this.modalCta2;
    }

    public final String getModalDescription() {
        return this.modalDescription;
    }
}
