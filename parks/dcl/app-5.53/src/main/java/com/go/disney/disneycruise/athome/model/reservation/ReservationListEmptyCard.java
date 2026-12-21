package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReservationListEmptyCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "Ljava/io/Serializable;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/athome/model/reservation/MediaListEmpty;", "accessibility", "", "content", "", "Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/MediaListEmpty;Ljava/lang/String;[Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;)V", "getMedia", "()Lcom/go/disney/disneycruise/athome/model/reservation/MediaListEmpty;", "getAccessibility", "()Ljava/lang/String;", "getContent", "()[Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;", "[Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;", "component1", "component2", "component3", "copy", "(Lcom/go/disney/disneycruise/athome/model/reservation/MediaListEmpty;Ljava/lang/String;[Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;)Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "equals", "", "other", "", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ReservationListEmptyCard implements Serializable {
    public static final int $stable = 8;
    private final String accessibility;
    private final EmptyCardContentElement[] content;
    private final MediaListEmpty media;

    public ReservationListEmptyCard() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ReservationListEmptyCard copy$default(ReservationListEmptyCard reservationListEmptyCard, MediaListEmpty mediaListEmpty, String str, EmptyCardContentElement[] emptyCardContentElementArr, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaListEmpty = reservationListEmptyCard.media;
        }
        if ((i & 2) != 0) {
            str = reservationListEmptyCard.accessibility;
        }
        if ((i & 4) != 0) {
            emptyCardContentElementArr = reservationListEmptyCard.content;
        }
        return reservationListEmptyCard.copy(mediaListEmpty, str, emptyCardContentElementArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaListEmpty getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EmptyCardContentElement[] getContent() {
        return this.content;
    }

    public final ReservationListEmptyCard copy(MediaListEmpty media, String accessibility, EmptyCardContentElement[] content) {
        return new ReservationListEmptyCard(media, accessibility, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationListEmptyCard)) {
            return false;
        }
        ReservationListEmptyCard reservationListEmptyCard = (ReservationListEmptyCard) other;
        return Intrinsics.areEqual(this.media, reservationListEmptyCard.media) && Intrinsics.areEqual(this.accessibility, reservationListEmptyCard.accessibility) && Intrinsics.areEqual(this.content, reservationListEmptyCard.content);
    }

    public int hashCode() {
        MediaListEmpty mediaListEmpty = this.media;
        int iHashCode = (mediaListEmpty == null ? 0 : mediaListEmpty.hashCode()) * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EmptyCardContentElement[] emptyCardContentElementArr = this.content;
        return iHashCode2 + (emptyCardContentElementArr != null ? Arrays.hashCode(emptyCardContentElementArr) : 0);
    }

    public String toString() {
        return "ReservationListEmptyCard(media=" + this.media + ", accessibility=" + this.accessibility + ", content=" + Arrays.toString(this.content) + ")";
    }

    public ReservationListEmptyCard(MediaListEmpty mediaListEmpty, String str, EmptyCardContentElement[] emptyCardContentElementArr) {
        this.media = mediaListEmpty;
        this.accessibility = str;
        this.content = emptyCardContentElementArr;
    }

    public final MediaListEmpty getMedia() {
        return this.media;
    }

    public /* synthetic */ ReservationListEmptyCard(MediaListEmpty mediaListEmpty, String str, EmptyCardContentElement[] emptyCardContentElementArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mediaListEmpty, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? new EmptyCardContentElement[0] : emptyCardContentElementArr);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final EmptyCardContentElement[] getContent() {
        return this.content;
    }
}
