package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u008b\u0001\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\t\u0010W\u001a\u00020XHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R \u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006Y"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "", "details", "Lcom/go/disney/disneycruise/onboard/model/folio/Details;", "modals", "Lcom/go/disney/disneycruise/onboard/model/folio/Modals;", "overview", "Lcom/go/disney/disneycruise/onboard/model/folio/Overview;", "recent", "Lcom/go/disney/disneycruise/onboard/model/folio/Recent;", AnalyticsConstants.EVENT_ID, "", "recentAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/RecentAccessibility;", "detailsAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/DetailsAccessibility;", "overviewAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/OverviewAccessibility;", "pinScreen", "Lcom/go/disney/disneycruise/onboard/model/folio/PinScreen;", "pinScreenAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenAccessibility;", "modalsAccessibility", "Lcom/go/disney/disneycruise/onboard/model/folio/ModalsAccessibility;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/Details;Lcom/go/disney/disneycruise/onboard/model/folio/Modals;Lcom/go/disney/disneycruise/onboard/model/folio/Overview;Lcom/go/disney/disneycruise/onboard/model/folio/Recent;JLcom/go/disney/disneycruise/onboard/model/folio/RecentAccessibility;Lcom/go/disney/disneycruise/onboard/model/folio/DetailsAccessibility;Lcom/go/disney/disneycruise/onboard/model/folio/OverviewAccessibility;Lcom/go/disney/disneycruise/onboard/model/folio/PinScreen;Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenAccessibility;Lcom/go/disney/disneycruise/onboard/model/folio/ModalsAccessibility;)V", "getDetails", "()Lcom/go/disney/disneycruise/onboard/model/folio/Details;", "setDetails", "(Lcom/go/disney/disneycruise/onboard/model/folio/Details;)V", "getModals", "()Lcom/go/disney/disneycruise/onboard/model/folio/Modals;", "setModals", "(Lcom/go/disney/disneycruise/onboard/model/folio/Modals;)V", "getOverview", "()Lcom/go/disney/disneycruise/onboard/model/folio/Overview;", "setOverview", "(Lcom/go/disney/disneycruise/onboard/model/folio/Overview;)V", "getRecent", "()Lcom/go/disney/disneycruise/onboard/model/folio/Recent;", "setRecent", "(Lcom/go/disney/disneycruise/onboard/model/folio/Recent;)V", "getId", "()J", "setId", "(J)V", "getRecentAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/folio/RecentAccessibility;", "setRecentAccessibility", "(Lcom/go/disney/disneycruise/onboard/model/folio/RecentAccessibility;)V", "getDetailsAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/folio/DetailsAccessibility;", "setDetailsAccessibility", "(Lcom/go/disney/disneycruise/onboard/model/folio/DetailsAccessibility;)V", "getOverviewAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/folio/OverviewAccessibility;", "setOverviewAccessibility", "(Lcom/go/disney/disneycruise/onboard/model/folio/OverviewAccessibility;)V", "getPinScreen", "()Lcom/go/disney/disneycruise/onboard/model/folio/PinScreen;", "setPinScreen", "(Lcom/go/disney/disneycruise/onboard/model/folio/PinScreen;)V", "getPinScreenAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenAccessibility;", "setPinScreenAccessibility", "(Lcom/go/disney/disneycruise/onboard/model/folio/PinScreenAccessibility;)V", "getModalsAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/folio/ModalsAccessibility;", "setModalsAccessibility", "(Lcom/go/disney/disneycruise/onboard/model/folio/ModalsAccessibility;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioContent {
    private Details details;
    private DetailsAccessibility detailsAccessibility;
    private long id;
    private Modals modals;
    private ModalsAccessibility modalsAccessibility;
    private Overview overview;
    private OverviewAccessibility overviewAccessibility;
    private PinScreen pinScreen;
    private PinScreenAccessibility pinScreenAccessibility;
    private Recent recent;
    private RecentAccessibility recentAccessibility;

    public FolioContent() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ FolioContent copy$default(FolioContent folioContent, Details details, Modals modals, Overview overview, Recent recent, long j, RecentAccessibility recentAccessibility, DetailsAccessibility detailsAccessibility, OverviewAccessibility overviewAccessibility, PinScreen pinScreen, PinScreenAccessibility pinScreenAccessibility, ModalsAccessibility modalsAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            details = folioContent.details;
        }
        if ((i & 2) != 0) {
            modals = folioContent.modals;
        }
        if ((i & 4) != 0) {
            overview = folioContent.overview;
        }
        if ((i & 8) != 0) {
            recent = folioContent.recent;
        }
        if ((i & 16) != 0) {
            j = folioContent.id;
        }
        if ((i & 32) != 0) {
            recentAccessibility = folioContent.recentAccessibility;
        }
        if ((i & 64) != 0) {
            detailsAccessibility = folioContent.detailsAccessibility;
        }
        if ((i & 128) != 0) {
            overviewAccessibility = folioContent.overviewAccessibility;
        }
        if ((i & 256) != 0) {
            pinScreen = folioContent.pinScreen;
        }
        if ((i & 512) != 0) {
            pinScreenAccessibility = folioContent.pinScreenAccessibility;
        }
        if ((i & 1024) != 0) {
            modalsAccessibility = folioContent.modalsAccessibility;
        }
        PinScreenAccessibility pinScreenAccessibility2 = pinScreenAccessibility;
        ModalsAccessibility modalsAccessibility2 = modalsAccessibility;
        long j2 = j;
        Overview overview2 = overview;
        Recent recent2 = recent;
        return folioContent.copy(details, modals, overview2, recent2, j2, recentAccessibility, detailsAccessibility, overviewAccessibility, pinScreen, pinScreenAccessibility2, modalsAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PinScreenAccessibility getPinScreenAccessibility() {
        return this.pinScreenAccessibility;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ModalsAccessibility getModalsAccessibility() {
        return this.modalsAccessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Modals getModals() {
        return this.modals;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Overview getOverview() {
        return this.overview;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Recent getRecent() {
        return this.recent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RecentAccessibility getRecentAccessibility() {
        return this.recentAccessibility;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DetailsAccessibility getDetailsAccessibility() {
        return this.detailsAccessibility;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OverviewAccessibility getOverviewAccessibility() {
        return this.overviewAccessibility;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PinScreen getPinScreen() {
        return this.pinScreen;
    }

    public final FolioContent copy(Details details, Modals modals, Overview overview, Recent recent, long id, RecentAccessibility recentAccessibility, DetailsAccessibility detailsAccessibility, OverviewAccessibility overviewAccessibility, PinScreen pinScreen, PinScreenAccessibility pinScreenAccessibility, ModalsAccessibility modalsAccessibility) {
        return new FolioContent(details, modals, overview, recent, id, recentAccessibility, detailsAccessibility, overviewAccessibility, pinScreen, pinScreenAccessibility, modalsAccessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioContent)) {
            return false;
        }
        FolioContent folioContent = (FolioContent) other;
        return Intrinsics.areEqual(this.details, folioContent.details) && Intrinsics.areEqual(this.modals, folioContent.modals) && Intrinsics.areEqual(this.overview, folioContent.overview) && Intrinsics.areEqual(this.recent, folioContent.recent) && this.id == folioContent.id && Intrinsics.areEqual(this.recentAccessibility, folioContent.recentAccessibility) && Intrinsics.areEqual(this.detailsAccessibility, folioContent.detailsAccessibility) && Intrinsics.areEqual(this.overviewAccessibility, folioContent.overviewAccessibility) && Intrinsics.areEqual(this.pinScreen, folioContent.pinScreen) && Intrinsics.areEqual(this.pinScreenAccessibility, folioContent.pinScreenAccessibility) && Intrinsics.areEqual(this.modalsAccessibility, folioContent.modalsAccessibility);
    }

    public int hashCode() {
        Details details = this.details;
        int iHashCode = (details == null ? 0 : details.hashCode()) * 31;
        Modals modals = this.modals;
        int iHashCode2 = (iHashCode + (modals == null ? 0 : modals.hashCode())) * 31;
        Overview overview = this.overview;
        int iHashCode3 = (iHashCode2 + (overview == null ? 0 : overview.hashCode())) * 31;
        Recent recent = this.recent;
        int iHashCode4 = (((iHashCode3 + (recent == null ? 0 : recent.hashCode())) * 31) + Long.hashCode(this.id)) * 31;
        RecentAccessibility recentAccessibility = this.recentAccessibility;
        int iHashCode5 = (iHashCode4 + (recentAccessibility == null ? 0 : recentAccessibility.hashCode())) * 31;
        DetailsAccessibility detailsAccessibility = this.detailsAccessibility;
        int iHashCode6 = (iHashCode5 + (detailsAccessibility == null ? 0 : detailsAccessibility.hashCode())) * 31;
        OverviewAccessibility overviewAccessibility = this.overviewAccessibility;
        int iHashCode7 = (iHashCode6 + (overviewAccessibility == null ? 0 : overviewAccessibility.hashCode())) * 31;
        PinScreen pinScreen = this.pinScreen;
        int iHashCode8 = (iHashCode7 + (pinScreen == null ? 0 : pinScreen.hashCode())) * 31;
        PinScreenAccessibility pinScreenAccessibility = this.pinScreenAccessibility;
        int iHashCode9 = (iHashCode8 + (pinScreenAccessibility == null ? 0 : pinScreenAccessibility.hashCode())) * 31;
        ModalsAccessibility modalsAccessibility = this.modalsAccessibility;
        return iHashCode9 + (modalsAccessibility != null ? modalsAccessibility.hashCode() : 0);
    }

    public String toString() {
        return "FolioContent(details=" + this.details + ", modals=" + this.modals + ", overview=" + this.overview + ", recent=" + this.recent + ", id=" + this.id + ", recentAccessibility=" + this.recentAccessibility + ", detailsAccessibility=" + this.detailsAccessibility + ", overviewAccessibility=" + this.overviewAccessibility + ", pinScreen=" + this.pinScreen + ", pinScreenAccessibility=" + this.pinScreenAccessibility + ", modalsAccessibility=" + this.modalsAccessibility + ")";
    }

    public FolioContent(Details details, Modals modals, Overview overview, Recent recent, long j, RecentAccessibility recentAccessibility, DetailsAccessibility detailsAccessibility, OverviewAccessibility overviewAccessibility, PinScreen pinScreen, PinScreenAccessibility pinScreenAccessibility, ModalsAccessibility modalsAccessibility) {
        this.details = details;
        this.modals = modals;
        this.overview = overview;
        this.recent = recent;
        this.id = j;
        this.recentAccessibility = recentAccessibility;
        this.detailsAccessibility = detailsAccessibility;
        this.overviewAccessibility = overviewAccessibility;
        this.pinScreen = pinScreen;
        this.pinScreenAccessibility = pinScreenAccessibility;
        this.modalsAccessibility = modalsAccessibility;
    }

    public /* synthetic */ FolioContent(Details details, Modals modals, Overview overview, Recent recent, long j, RecentAccessibility recentAccessibility, DetailsAccessibility detailsAccessibility, OverviewAccessibility overviewAccessibility, PinScreen pinScreen, PinScreenAccessibility pinScreenAccessibility, ModalsAccessibility modalsAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : details, (i & 2) != 0 ? null : modals, (i & 4) != 0 ? null : overview, (i & 8) != 0 ? null : recent, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? null : recentAccessibility, (i & 64) != 0 ? null : detailsAccessibility, (i & 128) != 0 ? null : overviewAccessibility, (i & 256) != 0 ? null : pinScreen, (i & 512) != 0 ? null : pinScreenAccessibility, (i & 1024) != 0 ? null : modalsAccessibility);
    }

    public final Details getDetails() {
        return this.details;
    }

    public final void setDetails(Details details) {
        this.details = details;
    }

    public final Modals getModals() {
        return this.modals;
    }

    public final void setModals(Modals modals) {
        this.modals = modals;
    }

    public final Overview getOverview() {
        return this.overview;
    }

    public final void setOverview(Overview overview) {
        this.overview = overview;
    }

    public final Recent getRecent() {
        return this.recent;
    }

    public final void setRecent(Recent recent) {
        this.recent = recent;
    }

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final RecentAccessibility getRecentAccessibility() {
        return this.recentAccessibility;
    }

    public final void setRecentAccessibility(RecentAccessibility recentAccessibility) {
        this.recentAccessibility = recentAccessibility;
    }

    public final DetailsAccessibility getDetailsAccessibility() {
        return this.detailsAccessibility;
    }

    public final void setDetailsAccessibility(DetailsAccessibility detailsAccessibility) {
        this.detailsAccessibility = detailsAccessibility;
    }

    public final OverviewAccessibility getOverviewAccessibility() {
        return this.overviewAccessibility;
    }

    public final void setOverviewAccessibility(OverviewAccessibility overviewAccessibility) {
        this.overviewAccessibility = overviewAccessibility;
    }

    public final PinScreen getPinScreen() {
        return this.pinScreen;
    }

    public final void setPinScreen(PinScreen pinScreen) {
        this.pinScreen = pinScreen;
    }

    public final PinScreenAccessibility getPinScreenAccessibility() {
        return this.pinScreenAccessibility;
    }

    public final void setPinScreenAccessibility(PinScreenAccessibility pinScreenAccessibility) {
        this.pinScreenAccessibility = pinScreenAccessibility;
    }

    public final ModalsAccessibility getModalsAccessibility() {
        return this.modalsAccessibility;
    }

    public final void setModalsAccessibility(ModalsAccessibility modalsAccessibility) {
        this.modalsAccessibility = modalsAccessibility;
    }
}
