package p070x8;

import A8.AbstractC0275j;
import R7.h;
import U7.W0;
import U7.l;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferPreparationResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.exceptions.IllegalEntryRequestParamsException;
import jp.tokyodisneyresort.portalapp.utils.C1293o;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.N;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.s;
import p079za.w;
import p8.q;
import u8.b;

/* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 82\u00020\u0001:\u000202B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\f\u0012\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00110\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010&\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lx8/H;", "", "LU7/l;", "fastPassLogic", "LR7/e;", "entryRequestLogic", "Lp8/q;", "ticketLogic", "Lu8/b;", "videoDownloadLogic", "<init>", "(LU7/l;LR7/e;Lp8/q;Lu8/b;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "entryRequestOfferResponse", "Lza/q;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "g", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;)Lza/q;", "Lx8/H$b;", "initializeParams", "Lw8/b;", "i", "(Lx8/H$b;)Lw8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "area", "", "additionalSeatAmount", "LO7/l;", "facilityCategory", "k", "(Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;Ljava/lang/Integer;LO7/l;)Lw8/b;", "j", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;)Lw8/b;", "", "shouldDisplay", "l", "(Z)Lw8/b;", "f", "()Lw8/b;", "a", "LU7/l;", "b", "LR7/e;", "c", "Lp8/q;", "d", "Lu8/b;", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class H {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final R7.e entryRequestLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final b videoDownloadLogic;

    /* JADX INFO: renamed from: x8.H$b, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u001aB-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lx8/H$b;", "", "", "", "fixedTicketEncryptNos", "", "selectedShowId", "selectedShowStageId", "selectedShowAreaId", "<init>", "(Ljava/util/List;JLjava/lang/String;Ljava/lang/String;)V", "b", "()Ljava/util/List;", "c", "()J", "d", "()Ljava/lang/String;", "e", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getFixedTicketEncryptNos", "J", "getSelectedShowId", "Ljava/lang/String;", "getSelectedShowStageId", "getSelectedShowAreaId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class InitializeParams {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InitializeParams f = new InitializeParams(C1321q.k(), -1, "", "");

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<String> fixedTicketEncryptNos;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final long selectedShowId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String selectedShowStageId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String selectedShowAreaId;

        /* JADX INFO: renamed from: x8.H$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx8/H$b$a;", "", "<init>", "()V", "Lx8/H$b;", "EMPTY", "Lx8/H$b;", "a", "()Lx8/H$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final InitializeParams a() {
                return InitializeParams.f;
            }

            private Companion() {
            }
        }

        public InitializeParams(List<String> fixedTicketEncryptNos, long j, String selectedShowStageId, String selectedShowAreaId) {
            C1346t.f(fixedTicketEncryptNos, "fixedTicketEncryptNos");
            C1346t.f(selectedShowStageId, "selectedShowStageId");
            C1346t.f(selectedShowAreaId, "selectedShowAreaId");
            this.fixedTicketEncryptNos = fixedTicketEncryptNos;
            this.selectedShowId = j;
            this.selectedShowStageId = selectedShowStageId;
            this.selectedShowAreaId = selectedShowAreaId;
        }

        public final List<String> b() {
            return this.fixedTicketEncryptNos;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getSelectedShowId() {
            return this.selectedShowId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSelectedShowStageId() {
            return this.selectedShowStageId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSelectedShowAreaId() {
            return this.selectedShowAreaId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitializeParams)) {
                return false;
            }
            InitializeParams initializeParams = (InitializeParams) other;
            return C1346t.a(this.fixedTicketEncryptNos, initializeParams.fixedTicketEncryptNos) && this.selectedShowId == initializeParams.selectedShowId && C1346t.a(this.selectedShowStageId, initializeParams.selectedShowStageId) && C1346t.a(this.selectedShowAreaId, initializeParams.selectedShowAreaId);
        }

        public int hashCode() {
            return (((((this.fixedTicketEncryptNos.hashCode() * 31) + Long.hashCode(this.selectedShowId)) * 31) + this.selectedShowStageId.hashCode()) * 31) + this.selectedShowAreaId.hashCode();
        }

        public String toString() {
            return "InitializeParams(fixedTicketEncryptNos=" + this.fixedTicketEncryptNos + ", selectedShowId=" + this.selectedShowId + ", selectedShowStageId=" + this.selectedShowStageId + ", selectedShowAreaId=" + this.selectedShowAreaId + ")";
        }
    }

    /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestConfirmScreenActionCreator$clearEntryStartLoadingDisplay$1", f = "EntryRequestConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC0275j.c.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestConfirmScreenActionCreator$initialize$1", f = "EntryRequestConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ InitializeParams k;
        final /* synthetic */ H l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InitializeParams initializeParams, H h, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.k = initializeParams;
            this.l = h;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            EntryRequestFacilityStage entryRequestFacilityStage;
            W wBn;
            W wPn;
            Object next;
            W wAn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            InitializeParams initializeParams = this.k;
            List<String> listB = initializeParams.b();
            long selectedShowId = initializeParams.getSelectedShowId();
            String selectedShowStageId = initializeParams.getSelectedShowStageId();
            String selectedShowAreaId = initializeParams.getSelectedShowAreaId();
            TicketGroupV3 ticketGroupV3K = this.l.ticketLogic.K(C1294p.b());
            if (ticketGroupV3K == null || (wAn = ticketGroupV3K.an()) == null) {
                listK = C1321q.k();
            } else {
                listK = new ArrayList();
                for (Object obj2 : wAn) {
                    if (listB.contains(((TicketGroupTicketV3) obj2).Zm())) {
                        listK.add(obj2);
                    }
                }
            }
            EntryRequestFacilityV2 entryRequestFacilityV2G = this.l.entryRequestLogic.g(selectedShowId);
            EntryRequestAreaInfo entryRequestAreaInfo = null;
            Object obj3 = null;
            entryRequestAreaInfo = null;
            if (entryRequestFacilityV2G == null || (wPn = entryRequestFacilityV2G.pn()) == null) {
                entryRequestFacilityStage = null;
            } else {
                Iterator it = wPn.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C1346t.a(((EntryRequestFacilityStage) next).in(), selectedShowStageId));
                entryRequestFacilityStage = (EntryRequestFacilityStage) next;
            }
            if (entryRequestFacilityStage != null && (wBn = entryRequestFacilityStage.bn()) != null) {
                for (Object obj4 : wBn) {
                    if (C1346t.a(((EntryRequestAreaInfo) obj4).getId(), selectedShowAreaId)) {
                        obj3 = obj4;
                        break;
                    }
                }
                entryRequestAreaInfo = (EntryRequestAreaInfo) obj3;
            }
            if (listK.isEmpty() || entryRequestFacilityV2G == null || entryRequestFacilityStage == null || entryRequestAreaInfo == null) {
                throw new IllegalStateException();
            }
            return new AbstractC0275j.Initialized(listK, entryRequestFacilityV2G, entryRequestFacilityStage, entryRequestAreaInfo);
        }
    }

    /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestConfirmScreenActionCreator$requestEntitlementId$1", f = "EntryRequestConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestOfferResponseV2 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(EntryRequestOfferResponseV2 entryRequestOfferResponseV2, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.l = entryRequestOfferResponseV2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return H.this.new e(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0275j.a(H.this.g(this.l));
        }
    }

    /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestConfirmScreenActionCreator$startEntryRequest$1", f = "EntryRequestConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ EntryRequestFacilityV2 k;
        final /* synthetic */ EntryRequestFacilityStage l;
        final /* synthetic */ EntryRequestAreaInfo m;
        final /* synthetic */ List<TicketGroupTicketV3> n;
        final /* synthetic */ Integer o;
        final /* synthetic */ H p;
        final /* synthetic */ O7.l q;

        /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;
            public static final /* synthetic */ int[] b;

            static {
                int[] iArr = new int[O7.l.values().length];
                try {
                    iArr[O7.l.c.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
                int[] iArr2 = new int[R7.g.values().length];
                try {
                    iArr2[R7.g.c.ordinal()] = 1;
                } catch (NoSuchFieldError unused2) {
                }
                b = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(EntryRequestFacilityV2 entryRequestFacilityV2, EntryRequestFacilityStage entryRequestFacilityStage, EntryRequestAreaInfo entryRequestAreaInfo, List<? extends TicketGroupTicketV3> list, Integer num, H h, O7.l lVar, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = entryRequestFacilityV2;
            this.l = entryRequestFacilityStage;
            this.m = entryRequestAreaInfo;
            this.n = list;
            this.o = num;
            this.p = h;
            this.q = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(H h) {
            h.ticketLogic.u0();
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G j(H h) {
            h.videoDownloadLogic.g();
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G k(H h) {
            h.videoDownloadLogic.f();
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.k, this.l, this.m, this.n, this.o, this.p, this.q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.IllegalEntryRequestParamsException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IllegalEntryRequestParamsException, IOException {
            String id;
            Object next;
            h hVar;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (this.k.mn() == 0 || Ua.s.i0(this.l.in()) || (id = this.m.getId()) == null || Ua.s.i0(id)) {
                C1293o.a.b(this.k, this.l, this.m);
                throw new IllegalEntryRequestParamsException();
            }
            List<TicketGroupTicketV3> list = this.n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
                String strFn = ticketInfoV7Bn != null ? ticketInfoV7Bn.fn() : null;
                if (strFn != null) {
                    arrayList.add(strFn);
                }
            }
            EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse = (EntryRequestOfferPreparationResponse) this.p.entryRequestLogic.i().post(new D7.f(C1321q.v0(arrayList, ",", null, null, 0, null, null, 62, null), this.l.in(), this.o)).execute().body();
            if (entryRequestOfferPreparationResponse == null) {
                throw new ServerErrorException();
            }
            this.p.entryRequestLogic.l(entryRequestOfferPreparationResponse);
            try {
                EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) this.p.entryRequestLogic.j().post(entryRequestOfferPreparationResponse.Zm(), new D7.g(String.valueOf(this.m.getId()), this.l.in())).execute().body();
                if (entryRequestOfferResponseV2 == null) {
                    throw new ServerErrorException();
                }
                this.p.entryRequestLogic.k().delete(entryRequestOfferPreparationResponse.Zm()).execute();
                this.p.entryRequestLogic.d(entryRequestOfferPreparationResponse);
                if (this.q == O7.l.c) {
                    final H h = this.p;
                    O.d("EntryRequestConfirmScreenActionCreator", new Ka.a() { // from class: x8.I
                        @Override // Ka.a
                        public final Object invoke() {
                            return H.f.i(h);
                        }
                    });
                }
                R7.g gVarB = W0.b(entryRequestOfferResponseV2);
                if ((gVarB == null ? -1 : a.b[gVarB.ordinal()]) != 1) {
                    final H h2 = this.p;
                    O.d("EntryRequestConfirmScreenActionCreator", new Ka.a() { // from class: x8.K
                        @Override // Ka.a
                        public final Object invoke() {
                            return H.f.k(h2);
                        }
                    });
                    return new AbstractC0275j.b(entryRequestOfferResponseV2, new h(0L, (String) null, (String) null, (String) null, (Entertainment) null, (String) null, (Date) null, (Date) null, (String) null, 0, 0, 0, (String) null, (List) null, (String) null, (String) null, (List) null, (String) null, (EntryRequestFacilityMaster) null, 524287, (C1338k) null), new p079za.q(null, null), entryRequestOfferPreparationResponse.Zm());
                }
                final H h3 = this.p;
                O.d("EntryRequestConfirmScreenActionCreator", new Ka.a() { // from class: x8.J
                    @Override // Ka.a
                    public final Object invoke() {
                        return H.f.j(h3);
                    }
                });
                List listR = this.p.ticketLogic.R();
                EntryRequestFacilityV2 entryRequestFacilityV2 = this.k;
                EntryRequestFacilityStage entryRequestFacilityStage = this.l;
                EntryRequestAreaInfo entryRequestAreaInfo = this.m;
                Iterator it2 = listR.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    hVar = (h) next;
                } while (!(hVar.l() == entryRequestFacilityV2.mn() && C1346t.a(hVar.n(), entryRequestFacilityStage.in()) && C1346t.a(hVar.b(), entryRequestAreaInfo.getId()) && C1346t.a(hVar.e(), entryRequestOfferPreparationResponse.Zm())));
                h hVar2 = (h) next;
                if (hVar2 == null) {
                    hVar2 = new h(0L, (String) null, (String) null, (String) null, (Entertainment) null, (String) null, (Date) null, (Date) null, (String) null, 0, 0, 0, (String) null, (List) null, (String) null, (String) null, (List) null, (String) null, (EntryRequestFacilityMaster) null, 524287, (C1338k) null);
                }
                O7.l lVar = this.q;
                return new AbstractC0275j.b(entryRequestOfferResponseV2, hVar2, (lVar != null ? a.a[lVar.ordinal()] : -1) == 1 ? w.a(null, null) : this.p.g(entryRequestOfferResponseV2), entryRequestOfferPreparationResponse.Zm());
            } catch (Throwable th) {
                this.p.entryRequestLogic.k().delete(entryRequestOfferPreparationResponse.Zm()).execute();
                this.p.entryRequestLogic.d(entryRequestOfferPreparationResponse);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: EntryRequestConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestConfirmScreenActionCreator$updateEntryStartLoadingDisplay$1", f = "EntryRequestConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(boolean z, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0275j.EntryStartLoadingDisplayUpdated(this.k);
        }
    }

    @o7.a
    public H(l fastPassLogic, R7.e entryRequestLogic, q ticketLogic, b videoDownloadLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(entryRequestLogic, "entryRequestLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(videoDownloadLogic, "videoDownloadLogic");
        this.fastPassLogic = fastPassLogic;
        this.entryRequestLogic = entryRequestLogic;
        this.ticketLogic = ticketLogic;
        this.videoDownloadLogic = videoDownloadLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p079za.q<String, Exception> g(final EntryRequestOfferResponseV2 entryRequestOfferResponse) {
        final N n = new N();
        return new p079za.q<>(n.a, O.c("EntryRequestConfirmScreenActionCreator", new Ka.a() { // from class: x8.G
            @Override // Ka.a
            public final Object invoke() {
                return H.h(this.a, entryRequestOfferResponse, n);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static final G h(H h, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, N n) {
        ArrayList arrayList;
        Set setR0;
        W wZm;
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6Z = h.fastPassLogic.z();
        h.fastPassLogic.O(fastPassEntitlementResponseV6Z);
        EntryRequestOfferFastPass entryRequestOfferFastPassAn = entryRequestOfferResponseV2.an();
        T t = 0;
        t = 0;
        if (entryRequestOfferFastPassAn == null || (wZm = entryRequestOfferFastPassAn.Zm()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(C1321q.v(wZm, 10));
            Iterator it = wZm.iterator();
            while (it.hasNext()) {
                arrayList.add(((RealmString) it.next()).Zm());
            }
        }
        W wAn = fastPassEntitlementResponseV6Z.an();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = wAn.iterator();
        while (it2.hasNext()) {
            FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) C1321q.n0(((FastPassNonStandardV3) it2.next()).cn());
            String strRl = fastPassNonStandardEntitlementV3 != null ? fastPassNonStandardEntitlementV3.rl() : null;
            if (strRl != null) {
                arrayList2.add(strRl);
            }
        }
        if (arrayList != null && (setR0 = C1321q.r0(arrayList, arrayList2)) != null) {
            t = (String) C1321q.m0(setR0);
        }
        n.a = t;
        return G.a;
    }

    public final ActionCreate f() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate i(InitializeParams initializeParams) {
        C1346t.f(initializeParams, "initializeParams");
        return new ActionCreate(new d(initializeParams, this, null));
    }

    public final ActionCreate j(EntryRequestOfferResponseV2 entryRequestOfferResponse) {
        C1346t.f(entryRequestOfferResponse, "entryRequestOfferResponse");
        return new ActionCreate(new e(entryRequestOfferResponse, null));
    }

    public final ActionCreate k(List<? extends TicketGroupTicketV3> tickets, EntryRequestFacilityV2 entryRequestFacility, EntryRequestFacilityStage stage, EntryRequestAreaInfo area, Integer additionalSeatAmount, O7.l facilityCategory) {
        C1346t.f(tickets, "tickets");
        C1346t.f(entryRequestFacility, "entryRequestFacility");
        C1346t.f(stage, "stage");
        C1346t.f(area, "area");
        return new ActionCreate(new f(entryRequestFacility, stage, area, tickets, additionalSeatAmount, this, facilityCategory, null));
    }

    public final ActionCreate l(boolean shouldDisplay) {
        return new ActionCreate(new g(shouldDisplay, null));
    }
}
