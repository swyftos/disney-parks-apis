package V7;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.K, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0005\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001f\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, d2 = {"LV7/K;", "LW7/c;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "entryRequestException", "standbyPassException", "mobileOrderException", "onlinePhotoException", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "<init>", "(Ljava/lang/Exception;Ljava/lang/Exception;Ljava/lang/Exception;Ljava/lang/Exception;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "c", "d", "e", "f", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupLoggedInAccountAdditionalInformationResult extends W7.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception entryRequestException;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception standbyPassException;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception mobileOrderException;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception onlinePhotoException;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    public StartupLoggedInAccountAdditionalInformationResult() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Exception getEntryRequestException() {
        return this.entryRequestException;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Exception getMobileOrderException() {
        return this.mobileOrderException;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Exception getOnlinePhotoException() {
        return this.onlinePhotoException;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Exception getStandbyPassException() {
        return this.standbyPassException;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final GetEntryRequestOfferHistoriesResponseV2 getTicketEntryHistories() {
        return this.ticketEntryHistories;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupLoggedInAccountAdditionalInformationResult)) {
            return false;
        }
        StartupLoggedInAccountAdditionalInformationResult startupLoggedInAccountAdditionalInformationResult = (StartupLoggedInAccountAdditionalInformationResult) other;
        return C4448t.a(this.entryRequestException, startupLoggedInAccountAdditionalInformationResult.entryRequestException) && C4448t.a(this.standbyPassException, startupLoggedInAccountAdditionalInformationResult.standbyPassException) && C4448t.a(this.mobileOrderException, startupLoggedInAccountAdditionalInformationResult.mobileOrderException) && C4448t.a(this.onlinePhotoException, startupLoggedInAccountAdditionalInformationResult.onlinePhotoException) && C4448t.a(this.ticketEntryHistories, startupLoggedInAccountAdditionalInformationResult.ticketEntryHistories);
    }

    public int hashCode() {
        Exception exc = this.entryRequestException;
        int iHashCode = (exc == null ? 0 : exc.hashCode()) * 31;
        Exception exc2 = this.standbyPassException;
        int iHashCode2 = (iHashCode + (exc2 == null ? 0 : exc2.hashCode())) * 31;
        Exception exc3 = this.mobileOrderException;
        int iHashCode3 = (iHashCode2 + (exc3 == null ? 0 : exc3.hashCode())) * 31;
        Exception exc4 = this.onlinePhotoException;
        int iHashCode4 = (iHashCode3 + (exc4 == null ? 0 : exc4.hashCode())) * 31;
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = this.ticketEntryHistories;
        return iHashCode4 + (getEntryRequestOfferHistoriesResponseV2 != null ? getEntryRequestOfferHistoriesResponseV2.hashCode() : 0);
    }

    public String toString() {
        return "StartupLoggedInAccountAdditionalInformationResult(entryRequestException=" + this.entryRequestException + ", standbyPassException=" + this.standbyPassException + ", mobileOrderException=" + this.mobileOrderException + ", onlinePhotoException=" + this.onlinePhotoException + ", ticketEntryHistories=" + this.ticketEntryHistories + ")";
    }

    public /* synthetic */ StartupLoggedInAccountAdditionalInformationResult(Exception exc, Exception exc2, Exception exc3, Exception exc4, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : exc, (i10 & 2) != 0 ? null : exc2, (i10 & 4) != 0 ? null : exc3, (i10 & 8) != 0 ? null : exc4, (i10 & 16) != 0 ? null : getEntryRequestOfferHistoriesResponseV2);
    }

    public StartupLoggedInAccountAdditionalInformationResult(Exception exc, Exception exc2, Exception exc3, Exception exc4, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2) {
        super(C4423q.n(exc, exc2, exc3, exc4));
        this.entryRequestException = exc;
        this.standbyPassException = exc2;
        this.mobileOrderException = exc3;
        this.onlinePhotoException = exc4;
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
    }
}
