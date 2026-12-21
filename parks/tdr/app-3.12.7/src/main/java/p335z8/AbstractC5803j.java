package p335z8;

import O7.WinningEntryRequest;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.q;

/* JADX INFO: renamed from: z8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestConfirmScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lz8/j;", "Lv8/a;", "<init>", "()V", "e", "b", "a", "d", "c", "Lz8/j$a;", "Lz8/j$b;", "Lz8/j$c;", "Lz8/j$d;", "Lz8/j$e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5803j implements p283v8.a {

    /* JADX INFO: renamed from: z8.j$a */
    /* JADX INFO: compiled from: EntryRequestConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\f\u0012\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bR-\u0010\u0006\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\f\u0012\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00050\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lz8/j$a;", "Lz8/j;", "Lza/q;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "entitlementIdResponse", "<init>", "(Lza/q;)V", "a", "Lza/q;", "()Lza/q;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC5803j {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final q<String, Exception> entitlementIdResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(q<String, ? extends Exception> entitlementIdResponse) {
            super(null);
            C4448t.f(entitlementIdResponse, "entitlementIdResponse");
            this.entitlementIdResponse = entitlementIdResponse;
        }

        public final q<String, Exception> a() {
            return this.entitlementIdResponse;
        }
    }

    /* JADX INFO: renamed from: z8.j$b */
    /* JADX INFO: compiled from: EntryRequestConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R-\u0010\n\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\t0\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, d2 = {"Lz8/j$b;", "Lz8/j;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "entryRequestOfferResponse", "LO7/h;", "winningEntryRequest", "Lza/q;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "entitlementIdResponse", "offerId", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;LO7/h;Lza/q;Ljava/lang/String;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "LO7/h;", "d", "()LO7/h;", "c", "Lza/q;", "()Lza/q;", "Ljava/lang/String;", "()Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC5803j {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final EntryRequestOfferResponseV2 entryRequestOfferResponse;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final WinningEntryRequest winningEntryRequest;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final q<String, Exception> entitlementIdResponse;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final String offerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(EntryRequestOfferResponseV2 entryRequestOfferResponse, WinningEntryRequest winningEntryRequest, q<String, ? extends Exception> entitlementIdResponse, String offerId) {
            super(null);
            C4448t.f(entryRequestOfferResponse, "entryRequestOfferResponse");
            C4448t.f(winningEntryRequest, "winningEntryRequest");
            C4448t.f(entitlementIdResponse, "entitlementIdResponse");
            C4448t.f(offerId, "offerId");
            this.entryRequestOfferResponse = entryRequestOfferResponse;
            this.winningEntryRequest = winningEntryRequest;
            this.entitlementIdResponse = entitlementIdResponse;
            this.offerId = offerId;
        }

        public final q<String, Exception> a() {
            return this.entitlementIdResponse;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final EntryRequestOfferResponseV2 getEntryRequestOfferResponse() {
            return this.entryRequestOfferResponse;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final WinningEntryRequest getWinningEntryRequest() {
            return this.winningEntryRequest;
        }
    }

    /* JADX INFO: renamed from: z8.j$c */
    /* JADX INFO: compiled from: EntryRequestConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/j$c;", "Lz8/j;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC5803j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f61721a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.j$d, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/j$d;", "Lz8/j;", "", "shouldDisplay", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EntryStartLoadingDisplayUpdated extends AbstractC5803j {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean shouldDisplay;

        public EntryStartLoadingDisplayUpdated(boolean z10) {
            super(null);
            this.shouldDisplay = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShouldDisplay() {
            return this.shouldDisplay;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntryStartLoadingDisplayUpdated) && this.shouldDisplay == ((EntryStartLoadingDisplayUpdated) other).shouldDisplay;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldDisplay);
        }

        public String toString() {
            return "EntryStartLoadingDisplayUpdated(shouldDisplay=" + this.shouldDisplay + ")";
        }
    }

    /* JADX INFO: renamed from: z8.j$e, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestConfirmScreenAction.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u0018\u0010#¨\u0006$"}, d2 = {"Lz8/j$e;", "Lz8/j;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "entryRequestFacilityStage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "entryRequestArea", "<init>", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Initialized extends AbstractC5803j {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<TicketGroupTicketV3> tickets;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntryRequestFacilityV2 entryRequestFacility;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntryRequestFacilityStage entryRequestFacilityStage;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntryRequestAreaInfo entryRequestArea;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Initialized(List<? extends TicketGroupTicketV3> tickets, EntryRequestFacilityV2 entryRequestFacility, EntryRequestFacilityStage entryRequestFacilityStage, EntryRequestAreaInfo entryRequestArea) {
            super(null);
            C4448t.f(tickets, "tickets");
            C4448t.f(entryRequestFacility, "entryRequestFacility");
            C4448t.f(entryRequestFacilityStage, "entryRequestFacilityStage");
            C4448t.f(entryRequestArea, "entryRequestArea");
            this.tickets = tickets;
            this.entryRequestFacility = entryRequestFacility;
            this.entryRequestFacilityStage = entryRequestFacilityStage;
            this.entryRequestArea = entryRequestArea;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestAreaInfo getEntryRequestArea() {
            return this.entryRequestArea;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final EntryRequestFacilityV2 getEntryRequestFacility() {
            return this.entryRequestFacility;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final EntryRequestFacilityStage getEntryRequestFacilityStage() {
            return this.entryRequestFacilityStage;
        }

        public final List<TicketGroupTicketV3> d() {
            return this.tickets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initialized)) {
                return false;
            }
            Initialized initialized = (Initialized) other;
            return C4448t.a(this.tickets, initialized.tickets) && C4448t.a(this.entryRequestFacility, initialized.entryRequestFacility) && C4448t.a(this.entryRequestFacilityStage, initialized.entryRequestFacilityStage) && C4448t.a(this.entryRequestArea, initialized.entryRequestArea);
        }

        public int hashCode() {
            return (((((this.tickets.hashCode() * 31) + this.entryRequestFacility.hashCode()) * 31) + this.entryRequestFacilityStage.hashCode()) * 31) + this.entryRequestArea.hashCode();
        }

        public String toString() {
            return "Initialized(tickets=" + this.tickets + ", entryRequestFacility=" + this.entryRequestFacility + ", entryRequestFacilityStage=" + this.entryRequestFacilityStage + ", entryRequestArea=" + this.entryRequestArea + ")";
        }
    }

    public /* synthetic */ AbstractC5803j(C4440k c4440k) {
        this();
    }

    private AbstractC5803j() {
    }
}
