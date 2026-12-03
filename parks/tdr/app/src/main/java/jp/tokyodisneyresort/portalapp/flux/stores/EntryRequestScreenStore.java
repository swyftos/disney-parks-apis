package jp.tokyodisneyresort.portalapp.flux.stores;

import A8.AbstractC0277l;
import A8.AbstractC0278m;
import P8.FetchTicketGroupResult;
import U7.C1960z0;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EntryRequestScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 w2\u00020\u0001:\u0001xB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000fR#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000fR#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u000fR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\n8\u0006¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u000fR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190\n8\u0006¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u000fR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190\n8\u0006¢\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u000fR\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\n8\u0006¢\u0006\f\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u000fR\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\rR\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140\n8\u0006¢\u0006\f\n\u0004\b2\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002040\n8\u0006¢\u0006\f\n\u0004\b5\u0010\r\u001a\u0004\b6\u0010\u000fR#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u00180\n8\u0006¢\u0006\f\n\u0004\b9\u0010\r\u001a\u0004\b:\u0010\u000fR#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00180\n8\u0006¢\u0006\f\n\u0004\b=\u0010\r\u001a\u0004\b)\u0010\u000fR\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\n8\u0006¢\u0006\f\n\u0004\b@\u0010\r\u001a\u0004\b\u001d\u0010\u000fR#\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00180\n8\u0006¢\u0006\f\n\u0004\bC\u0010\r\u001a\u0004\bD\u0010\u000fR#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00180\n8\u0006¢\u0006\f\n\u0004\bF\u0010\r\u001a\u0004\b&\u0010\u000fR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00180\n8\u0006¢\u0006\f\n\u0004\bH\u0010\r\u001a\u0004\bI\u0010\u000fR#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00180\n8\u0006¢\u0006\f\n\u0004\bK\u0010\r\u001a\u0004\bL\u0010\u000fR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00190\n8\u0006¢\u0006\f\n\u0004\bN\u0010\r\u001a\u0004\b#\u0010\u000fR\u001f\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0\n8\u0006¢\u0006\f\n\u0004\bQ\u0010\r\u001a\u0004\bR\u0010\u000fR#\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0\u00180\n8\u0006¢\u0006\f\n\u0004\bT\u0010\r\u001a\u0004\bU\u0010\u000fR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020P0\n8\u0006¢\u0006\f\n\u0004\bW\u0010\r\u001a\u0004\bX\u0010\u000fR\u001f\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0\n8\u0006¢\u0006\f\n\u0004\b[\u0010\r\u001a\u0004\b\\\u0010\u000fR#\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00180\n8\u0006¢\u0006\f\n\u0004\b^\u0010\r\u001a\u0004\b\u0015\u0010\u000fR#\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0\u00180\n8\u0006¢\u0006\f\n\u0004\ba\u0010\r\u001a\u0004\bb\u0010\u000fR#\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00180\n8\u0006¢\u0006\f\n\u0004\bd\u0010\r\u001a\u0004\be\u0010\u000fR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020g0\n8\u0006¢\u0006\f\n\u0004\bh\u0010\r\u001a\u0004\bi\u0010\u000fR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020k0\n8\u0006¢\u0006\f\n\u0004\bl\u0010\r\u001a\u0004\bm\u0010\u000fR\u001f\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010o0\n8\u0006¢\u0006\f\n\u0004\bp\u0010\r\u001a\u0004\bq\u0010\u000fR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020s0\n8\u0006¢\u0006\f\n\u0004\bt\u0010\r\u001a\u0004\bu\u0010\u000f¨\u0006y"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/A;", "savedStateHandle", "<init>", "(Lw8/d;Landroidx/lifecycle/A;)V", "h", "Landroidx/lifecycle/A;", "Landroidx/lifecycle/LiveData;", "", "i", "Landroidx/lifecycle/LiveData;", "isInitialized", "()Landroidx/lifecycle/LiveData;", "", "j", "getEntertainmentIdFromDetail", "entertainmentIdFromDetail", "LO7/N;", "k", "getSelectedParkType", "selectedParkType", "", "", "l", "getSelectedTicketEncryptNos", "selectedTicketEncryptNos", "m", "l1", "fixedTicketEncryptNos", "n", "s1", "selectedShowId", "o", "u1", "selectedStageId", "p", "n1", "selectedAreaId", "q", "v1", "winningEntryRequestGroupId", "r", "getEntryRequestResponseEntitlementId", "entryRequestResponseEntitlementId", "LP7/a;", "s", "showFromEntertainmentDetail", "t", "selectedPark", "LO7/l;", "u", "q1", "selectedFacilityCategory", "Lta/l;", "v", "g", "ticketDeleteTypes", "LO7/K0;", "w", "ticketSpecificCategories", "LP8/a;", "x", "fetchTicketGroupResult", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "y", "getAllTickets", "allTickets", "z", "tickets", "A", "b", "selectedTickets", "B", "m1", "invalidTickets", "C", "scannedTicketNo", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "D", "j1", "entryRequestFacilityFromEntertainmentDetail", "E", "i1", "entryRequestFacilities", "F", "p1", "selectedEntryRequestFacility", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "G", "t1", "selectedShowStageTime", "H", "errorTickets", "LP7/e;", "I", "h1", "conflictedReservations", "J", "k1", "fixedSelectTickets", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "K", "o1", "selectedEntryRequestArea", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "L", "r1", "selectedSeatTypeInfo", "LR7/a;", "M", "g1", "conflictType", "", "N", "f1", "additionalSeatNum", "O", "Companion", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> selectedTickets;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> invalidTickets;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final LiveData<String> scannedTicketNo;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final LiveData<EntryRequestFacilityV2> entryRequestFacilityFromEntertainmentDetail;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final LiveData<List<EntryRequestFacilityV2>> entryRequestFacilities;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final LiveData<EntryRequestFacilityV2> selectedEntryRequestFacility;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final LiveData<jp.tokyodisneyresort.portalapp.ui.entryrequest.a> selectedShowStageTime;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> errorTickets;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final LiveData<List<P7.e>> conflictedReservations;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> fixedSelectTickets;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final LiveData<EntryRequestAreaInfo> selectedEntryRequestArea;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<EntryRequestSeatTypeInfo> selectedSeatTypeInfo;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<R7.a> conflictType;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final LiveData<Integer> additionalSeatNum;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final androidx.lifecycle.A savedStateHandle;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<Boolean> isInitialized;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<Long> entertainmentIdFromDetail;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LiveData<O7.N> selectedParkType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LiveData<List<String>> selectedTicketEncryptNos;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final LiveData<List<String>> fixedTicketEncryptNos;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final LiveData<Long> selectedShowId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final LiveData<String> selectedStageId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LiveData<String> selectedAreaId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LiveData<String> winningEntryRequestGroupId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final LiveData<String> entryRequestResponseEntitlementId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final LiveData<P7.a> showFromEntertainmentDetail;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final LiveData<O7.N> selectedPark;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final LiveData<O7.l> selectedFacilityCategory;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final LiveData<List<p058ta.l>> ticketDeleteTypes;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final LiveData<List<O7.K0>> ticketSpecificCategories;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final LiveData<FetchTicketGroupResult> fetchTicketGroupResult;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> allTickets;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> tickets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestScreenStore(p066w8.d dispatcher, androidx.lifecycle.A savedStateHandle) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        C1346t.f(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        final p002ab.t<p066w8.a> tVarD = dispatcher.d();
        this.isInitialized = U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.Initialized) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, Boolean.FALSE, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.a0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(EntryRequestScreenStore.y1((Boolean) obj, (AbstractC0278m.Initialized) obj2));
            }
        });
        final jp.tokyodisneyresort.portalapp.utils.G0 g0 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g0.u(savedStateHandle.e("key_entertainment_id"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.T0(g0, (Long) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD2 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entertainmentIdFromDetail$lambda$3$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entertainmentIdFromDetail$lambda$3$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entertainmentIdFromDetail$lambda$3$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entertainmentIdFromDetail$lambda$3$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.EntertainmentIdFromDetailUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.U0(g0, this, (AbstractC0278m.EntertainmentIdFromDetailUpdated) obj);
            }
        });
        p079za.G g = p079za.G.a;
        this.entertainmentIdFromDetail = g0;
        final jp.tokyodisneyresort.portalapp.utils.G0 g1 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g1.u(savedStateHandle.e("key_selected_park_type"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.K1(g1, (String) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD3 = dispatcher.d();
        g1.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedParkType$lambda$7$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedParkType$lambda$7$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedParkType$lambda$7$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedParkType$lambda$7$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.SelectedParkTypeUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.L1(g1, this, (AbstractC0278m.SelectedParkTypeUpdated) obj);
            }
        });
        this.selectedParkType = g1;
        final jp.tokyodisneyresort.portalapp.utils.G0 g2 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g2.u(savedStateHandle.e("key_selected_ticket_encrypt_nos"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.T1(g2, (String[]) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD4 = dispatcher.d();
        g2.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTicketEncryptNos$lambda$10$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTicketEncryptNos$lambda$10$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTicketEncryptNos$lambda$10$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTicketEncryptNos$lambda$10$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.SelectedTicketEncryptNosUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.e1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.U1(g2, this, (AbstractC0278m.SelectedTicketEncryptNosUpdated) obj);
            }
        });
        this.selectedTicketEncryptNos = g2;
        final jp.tokyodisneyresort.portalapp.utils.G0 g3 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g3.u(savedStateHandle.e("key_fixed_ticket_encrypt_nos"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.f1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.d1(g3, (String[]) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD5 = dispatcher.d();
        g3.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedTicketEncryptNos$lambda$13$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedTicketEncryptNos$lambda$13$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedTicketEncryptNos$lambda$13$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedTicketEncryptNos$lambda$13$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.FixedTicketEncryptNosUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD5.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.g1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.e1(g3, this, (AbstractC0278m.FixedTicketEncryptNosUpdated) obj);
            }
        });
        this.fixedTicketEncryptNos = g3;
        final jp.tokyodisneyresort.portalapp.utils.G0 g4 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g4.u(savedStateHandle.e("key_selected_show_id"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.h1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.N1(g4, (Long) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD6 = dispatcher.d();
        g4.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowId$lambda$16$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowId$lambda$16$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowId$lambda$16$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowId$lambda$16$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.SelectedShowIdUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD6.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.O1(g4, this, (AbstractC0278m.SelectedShowIdUpdated) obj);
            }
        });
        this.selectedShowId = g4;
        final jp.tokyodisneyresort.portalapp.utils.G0 g5 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g5.u(savedStateHandle.e("key_selected_stage_id"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.R1(g5, (String) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD7 = dispatcher.d();
        g5.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedStageId$lambda$19$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedStageId$lambda$19$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedStageId$lambda$19$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedStageId$lambda$19$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.SelectedStageIdUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD7.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.S1(g5, this, (AbstractC0278m.SelectedStageIdUpdated) obj);
            }
        });
        this.selectedStageId = g5;
        final jp.tokyodisneyresort.portalapp.utils.G0 g6 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g6.u(savedStateHandle.e("key_selected_area_id"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.A1(g6, (String) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD8 = dispatcher.d();
        g6.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedAreaId$lambda$22$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedAreaId$lambda$22$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedAreaId$lambda$22$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedAreaId$lambda$22$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.SelectedAreaIdUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD8.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.d1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.B1(g6, this, (AbstractC0278m.SelectedAreaIdUpdated) obj);
            }
        });
        this.selectedAreaId = g6;
        final jp.tokyodisneyresort.portalapp.utils.G0 g7 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g7.u(savedStateHandle.e("key_winning_entry_request_group_id"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.i1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.o2(g7, (String) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD9 = dispatcher.d();
        g7.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$winningEntryRequestGroupId$lambda$25$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$winningEntryRequestGroupId$lambda$25$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$winningEntryRequestGroupId$lambda$25$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$winningEntryRequestGroupId$lambda$25$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.WinningEntryRequestGroupIdUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD9.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.j1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.p2(g7, this, (AbstractC0278m.WinningEntryRequestGroupIdUpdated) obj);
            }
        });
        this.winningEntryRequestGroupId = g7;
        final jp.tokyodisneyresort.portalapp.utils.G0 g8 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        g8.u(savedStateHandle.e("key_entry_request_response_entitlement_id"), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.X0(g8, (String) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD10 = dispatcher.d();
        g8.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entryRequestResponseEntitlementId$lambda$28$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entryRequestResponseEntitlementId$lambda$28$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entryRequestResponseEntitlementId$lambda$28$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$entryRequestResponseEntitlementId$lambda$28$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.WinningEntryEntitlementIdUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD10.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.Y0(g8, this, (AbstractC0278m.WinningEntryEntitlementIdUpdated) obj);
            }
        });
        this.entryRequestResponseEntitlementId = g8;
        final p002ab.t<p066w8.a> tVarD11 = dispatcher.d();
        this.showFromEntertainmentDetail = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$2$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.Initialized) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD11.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.h2((P7.a) obj, (AbstractC0278m.Initialized) obj2);
            }
        }, 2, null);
        final androidx.lifecycle.r rVar = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD12 = dispatcher.d();
        rVar.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.Initialized) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD12.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.d0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.G1((O7.N) obj, (AbstractC0278m.Initialized) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.H1(rVar, (O7.N) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD13 = dispatcher.d();
        rVar.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedPark$lambda$34$$inlined$subscribe$2$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ParkSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD13.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.f0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.I1((O7.N) obj, (AbstractC0278m.ParkSelected) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.J1(rVar, (O7.N) obj);
            }
        }));
        this.selectedPark = rVar;
        final p002ab.t<p066w8.a> tVarD14 = dispatcher.d();
        this.selectedFacilityCategory = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$3$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.FacilityCategorySelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD14.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.h0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.F1((O7.l) obj, (AbstractC0278m.FacilityCategorySelected) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD15 = dispatcher.d();
        this.ticketDeleteTypes = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$4$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketGroupFetched) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD15.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.i0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.i2((List) obj, (AbstractC0278m.TicketGroupFetched) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD16 = dispatcher.d();
        this.ticketSpecificCategories = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$5$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketGroupFetched) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD16.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.j0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.j2((List) obj, (AbstractC0278m.TicketGroupFetched) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD17 = dispatcher.d();
        this.fetchTicketGroupResult = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$6$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketGroupFetched) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD17.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.a1((FetchTicketGroupResult) obj, (AbstractC0278m.TicketGroupFetched) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD18 = dispatcher.d();
        LiveData<List<TicketGroupTicketV3>> liveDataB = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$7$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketsLoaded) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD18.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.Q0((List) obj, (AbstractC0278m.TicketsLoaded) obj2);
            }
        }, 2, null);
        this.allTickets = liveDataB;
        final androidx.lifecycle.r rVar2 = new androidx.lifecycle.r();
        rVar2.q(androidx.lifecycle.H.b(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.k2(this.a, (List) obj);
            }
        }), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.l2(rVar2, (List) obj);
            }
        }));
        rVar2.q(androidx.lifecycle.H.b(rVar, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.m2(this.a, (O7.N) obj);
            }
        }), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.n2(rVar2, (List) obj);
            }
        }));
        this.tickets = rVar2;
        final androidx.lifecycle.r rVar3 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD19 = dispatcher.d();
        rVar3.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD19.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.V1((TicketGroupTicketV3) obj, (AbstractC0278m.TicketSelected) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.W1(rVar3, (TicketGroupTicketV3) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD20 = dispatcher.d();
        rVar3.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$2$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ScannedTicketSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD20.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.X1((String) obj, (AbstractC0278m.ScannedTicketSelected) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.Y1(this.a, rVar3, (String) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD21 = dispatcher.d();
        rVar3.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$3$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.w) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD21.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.Z1((p079za.G) obj, (AbstractC0278m.w) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.a2(rVar3, this, (p079za.G) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD22 = dispatcher.d();
        rVar3.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$4$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.v) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD22.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.b2((p079za.G) obj, (AbstractC0278m.v) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.c2(rVar3, (p079za.G) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD23 = dispatcher.d();
        rVar3.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$5$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.C0279a) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD23.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.d2((p079za.G) obj, (AbstractC0278m.C0279a) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.e2(rVar3, this, (p079za.G) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD24 = dispatcher.d();
        rVar3.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedTickets$lambda$65$$inlined$subscribe$6$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ParkSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD24.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.f2((p079za.G) obj, (AbstractC0278m.ParkSelected) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.g2(rVar3, (p079za.G) obj);
            }
        }));
        this.selectedTickets = rVar3;
        final androidx.lifecycle.r rVar4 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD25 = dispatcher.d();
        rVar4.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$invalidTickets$lambda$68$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$invalidTickets$lambda$68$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$invalidTickets$lambda$68$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$invalidTickets$lambda$68$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ParkSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD25.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.w1((O7.N) obj, (AbstractC0278m.ParkSelected) obj2);
            }
        }, 2, null), new EntryRequestScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.x1(this.a, rVar4, (O7.N) obj);
            }
        }));
        this.invalidTickets = rVar4;
        final p002ab.t<p066w8.a> tVarD26 = dispatcher.d();
        this.scannedTicketNo = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$8$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ScannedTicketNoUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD26.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.z1((String) obj, (AbstractC0278m.ScannedTicketNoUpdated) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD27 = dispatcher.d();
        this.entryRequestFacilityFromEntertainmentDetail = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$9$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.FacilitiesGotten) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD27.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.W0(this.a, (EntryRequestFacilityV2) obj, (AbstractC0278m.FacilitiesGotten) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD28 = dispatcher.d();
        this.entryRequestFacilities = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$10$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.FacilitiesGotten) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD28.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.V0(this.a, (List) obj, (AbstractC0278m.FacilitiesGotten) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.G0 g10 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD29 = dispatcher.d();
        g10.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.FacilitySelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD29.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.D1(g10, (AbstractC0278m.FacilitySelected) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD30 = dispatcher.d();
        g10.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedEntryRequestFacility$lambda$76$$inlined$subscribe$2$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.n) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD30.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.E1(g10, (AbstractC0278m.n) obj);
            }
        });
        this.selectedEntryRequestFacility = g10;
        final jp.tokyodisneyresort.portalapp.utils.G0 g11 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD31 = dispatcher.d();
        g11.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ShowStageTimeSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD31.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.P1(g11, (AbstractC0278m.ShowStageTimeSelected) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD32 = dispatcher.d();
        g11.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$selectedShowStageTime$lambda$79$$inlined$subscribe$2$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.r) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD32.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.Q1(g11, (AbstractC0278m.r) obj);
            }
        });
        this.selectedShowStageTime = g11;
        final p002ab.t<p066w8.a> tVarD33 = dispatcher.d();
        LiveData<List<TicketGroupTicketV3>> liveDataB2 = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$11

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$11$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$11$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$11$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketValidated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD33.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.Z0((List) obj, (AbstractC0278m.TicketValidated) obj2);
            }
        }, 2, null);
        this.errorTickets = liveDataB2;
        final p002ab.t<p066w8.a> tVarD34 = dispatcher.d();
        LiveData<List<P7.e>> liveDataB3 = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$12

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$12$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$12$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$12$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.ConflictChecked) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD34.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.S0((List) obj, (AbstractC0278m.ConflictChecked) obj2);
            }
        }, 2, null);
        this.conflictedReservations = liveDataB3;
        final jp.tokyodisneyresort.portalapp.utils.G0 g12 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD35 = dispatcher.d();
        g12.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedSelectTickets$lambda$86$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedSelectTickets$lambda$86$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedSelectTickets$lambda$86$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$fixedSelectTickets$lambda$86$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.TicketValidated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD35.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.U0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.b1(g12, this, (AbstractC0278m.TicketValidated) obj);
            }
        });
        g12.u(liveDataB2, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.c1(g12, this, (List) obj);
            }
        });
        this.fixedSelectTickets = g12;
        final p002ab.t<p066w8.a> tVarD36 = dispatcher.d();
        this.selectedEntryRequestArea = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$13

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$13$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$13$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$13$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.d) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD36.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.W0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.C1((EntryRequestAreaInfo) obj, (AbstractC0278m.d) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD37 = dispatcher.d();
        this.selectedSeatTypeInfo = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$14

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$14$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$14$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$special$$inlined$subscribe$14$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0278m.SelectedSeatTypeInfoUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD37.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.X0
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestScreenStore.M1((EntryRequestSeatTypeInfo) obj, (AbstractC0278m.SelectedSeatTypeInfoUpdated) obj2);
            }
        }, 2, null);
        this.conflictType = androidx.lifecycle.H.b(C1960z0.y(liveDataB3), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Z0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.R0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        final jp.tokyodisneyresort.portalapp.utils.G0 g13 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD38 = dispatcher.d();
        g13.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$1$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0277l.b) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD38.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.a1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.N0(g13, (AbstractC0277l.b) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD39 = dispatcher.d();
        g13.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$2$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0277l.a) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD39.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.O0(g13, (AbstractC0277l.a) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD40 = dispatcher.d();
        g13.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore$additionalSeatNum$lambda$94$$inlined$subscribe$3$2", f = "EntryRequestScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof AbstractC0277l.AdditionalSeatSet) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD40.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestScreenStore.P0(g13, (AbstractC0277l.AdditionalSeatSet) obj);
            }
        });
        this.additionalSeatNum = g13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G A1(jp.tokyodisneyresort.portalapp.utils.G0 g0, String str) {
        g0.p(str);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G B1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.SelectedAreaIdUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.getId());
        entryRequestScreenStore.savedStateHandle.i("key_selected_area_id", it.getId());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestAreaInfo C1(EntryRequestAreaInfo entryRequestAreaInfo, AbstractC0278m.d action) {
        C1346t.f(action, "action");
        return action.getEntryRequestAreaInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G D1(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0278m.FacilitySelected it) {
        C1346t.f(it, "it");
        g0.p(it.getEntryRequestFacility());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G E1(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0278m.n it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O7.l F1(O7.l lVar, AbstractC0278m.FacilityCategorySelected action) {
        C1346t.f(action, "action");
        return action.getFacilityCategory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O7.N G1(O7.N n, AbstractC0278m.Initialized action) {
        C1346t.f(action, "action");
        return action.getSelectedPark();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H1(androidx.lifecycle.r rVar, O7.N n) {
        rVar.p(n);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O7.N I1(O7.N n, AbstractC0278m.ParkSelected action) {
        C1346t.f(action, "action");
        return action.getParkType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J1(androidx.lifecycle.r rVar, O7.N n) {
        rVar.p(n);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K1(jp.tokyodisneyresort.portalapp.utils.G0 g0, String str) {
        for (O7.N n : O7.N.values()) {
            if (C1346t.a(n.b(), str)) {
                g0.p(n);
                return p079za.G.a;
            }
        }
        n = null;
        g0.p(n);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.SelectedParkTypeUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.getParkType());
        androidx.lifecycle.A a = entryRequestScreenStore.savedStateHandle;
        O7.N parkType = it.getParkType();
        a.i("key_selected_park_type", parkType != null ? parkType.b() : null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestSeatTypeInfo M1(EntryRequestSeatTypeInfo entryRequestSeatTypeInfo, AbstractC0278m.SelectedSeatTypeInfoUpdated action) {
        C1346t.f(action, "action");
        return action.getSeatTypeInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N0(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0277l.b it) {
        C1346t.f(it, "it");
        Integer num = (Integer) g0.e();
        g0.p(num != null ? Integer.valueOf(num.intValue() + 1) : null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N1(jp.tokyodisneyresort.portalapp.utils.G0 g0, Long l) {
        g0.p(l);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G O0(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0277l.a it) {
        C1346t.f(it, "it");
        Integer num = (Integer) g0.e();
        g0.p(num != null ? Integer.valueOf(num.intValue() - 1) : null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G O1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.SelectedShowIdUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.getId());
        entryRequestScreenStore.savedStateHandle.i("key_selected_show_id", it.getId());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P0(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0277l.AdditionalSeatSet it) {
        C1346t.f(it, "it");
        g0.p(it.getAdditionalSeat());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P1(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0278m.ShowStageTimeSelected it) {
        C1346t.f(it, "it");
        g0.p(it.getItem());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Q0(List list, AbstractC0278m.TicketsLoaded action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q1(jp.tokyodisneyresort.portalapp.utils.G0 g0, AbstractC0278m.r it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R7.a R0(EntryRequestScreenStore entryRequestScreenStore, boolean z) {
        if (!z) {
            return null;
        }
        List listK = (List) entryRequestScreenStore.conflictedReservations.e();
        if (listK == null) {
            listK = C1321q.k();
        }
        if (!listK.isEmpty()) {
            return R7.a.c.a;
        }
        Object objE = entryRequestScreenStore.selectedShowStageTime.e();
        jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = objE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) objE : null;
        if (timeRow == null) {
            return null;
        }
        EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
        if (entryRequestFacilityStage.bn().size() > 1 && entryRequestScreenStore.selectedFacilityCategory.e() == O7.l.c) {
            return new R7.a.a(entryRequestFacilityStage.bn());
        }
        EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) entryRequestFacilityStage.bn().first();
        if (entryRequestAreaInfo != null) {
            return new R7.a.b(entryRequestAreaInfo);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R1(jp.tokyodisneyresort.portalapp.utils.G0 g0, String str) {
        g0.p(str);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List S0(List list, AbstractC0278m.ConflictChecked action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G S1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.SelectedStageIdUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.getId());
        entryRequestScreenStore.savedStateHandle.i("key_selected_stage_id", it.getId());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T0(jp.tokyodisneyresort.portalapp.utils.G0 g0, Long l) {
        g0.p(l);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T1(jp.tokyodisneyresort.portalapp.utils.G0 g0, String[] strArr) {
        C1346t.c(strArr);
        g0.p(C1314j.l0(strArr));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U0(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.EntertainmentIdFromDetailUpdated it) {
        C1346t.f(it, "it");
        g0.p(Long.valueOf(it.getId()));
        entryRequestScreenStore.savedStateHandle.i("key_entertainment_id", Long.valueOf(it.getId()));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.SelectedTicketEncryptNosUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.a());
        entryRequestScreenStore.savedStateHandle.i("key_selected_ticket_encrypt_nos", it.a().toArray(new String[0]));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List V0(EntryRequestScreenStore entryRequestScreenStore, List list, AbstractC0278m.FacilitiesGotten action) {
        C1346t.f(action, "action");
        P7.a aVar = (P7.a) entryRequestScreenStore.showFromEntertainmentDetail.e();
        Long lValueOf = aVar != null ? Long.valueOf(aVar.getId()) : null;
        List<EntryRequestFacilityV2> listA = action.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            long jMn = ((EntryRequestFacilityV2) obj).mn();
            if (lValueOf == null || jMn != lValueOf.longValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TicketGroupTicketV3 V1(TicketGroupTicketV3 ticketGroupTicketV3, AbstractC0278m.TicketSelected action) {
        C1346t.f(action, "action");
        return action.getSelectedTicket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestFacilityV2 W0(EntryRequestScreenStore entryRequestScreenStore, EntryRequestFacilityV2 entryRequestFacilityV2, AbstractC0278m.FacilitiesGotten action) {
        C1346t.f(action, "action");
        P7.a aVar = (P7.a) entryRequestScreenStore.showFromEntertainmentDetail.e();
        Object obj = null;
        Long lValueOf = aVar != null ? Long.valueOf(aVar.getId()) : null;
        for (Object obj2 : action.a()) {
            long jMn = ((EntryRequestFacilityV2) obj2).mn();
            if (lValueOf != null && jMn == lValueOf.longValue()) {
                obj = obj2;
                break;
            }
        }
        return (EntryRequestFacilityV2) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G W1(androidx.lifecycle.r rVar, TicketGroupTicketV3 ticketGroupTicketV3) {
        List listE1;
        List list = (List) rVar.e();
        if (list == null || (listE1 = C1321q.e1(list)) == null) {
            listE1 = null;
        } else if (ticketGroupTicketV3 != null) {
            if (listE1.contains(ticketGroupTicketV3)) {
                listE1.remove(ticketGroupTicketV3);
            } else {
                listE1.add(ticketGroupTicketV3);
            }
        }
        rVar.p(listE1);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X0(jp.tokyodisneyresort.portalapp.utils.G0 g0, String str) {
        g0.p(str);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String X1(String str, AbstractC0278m.ScannedTicketSelected action) {
        C1346t.f(action, "action");
        return action.getEncryptTicketNo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y0(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.WinningEntryEntitlementIdUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.getId());
        entryRequestScreenStore.savedStateHandle.i("key_entry_request_response_entitlement_id", it.getId());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y1(EntryRequestScreenStore entryRequestScreenStore, androidx.lifecycle.r rVar, String str) {
        Object next;
        List list = (List) entryRequestScreenStore.tickets.e();
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C1346t.a(((TicketGroupTicketV3) next).Zm(), str));
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) next;
            if (ticketGroupTicketV3 != null) {
                List list2 = (List) rVar.e();
                List listE1 = list2 != null ? C1321q.e1(list2) : null;
                if (listE1 != null) {
                    listE1.add(ticketGroupTicketV3);
                }
                rVar.p(listE1);
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Z0(List list, AbstractC0278m.TicketValidated action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z1(p079za.G g, AbstractC0278m.w wVar) {
        C1346t.f(wVar, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FetchTicketGroupResult a1(FetchTicketGroupResult fetchTicketGroupResult, AbstractC0278m.TicketGroupFetched action) {
        C1346t.f(action, "action");
        return new FetchTicketGroupResult(action.getActionErrorInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a2(androidx.lifecycle.r rVar, EntryRequestScreenStore entryRequestScreenStore, p079za.G g) {
        rVar.p(entryRequestScreenStore.tickets.e());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.TicketValidated actionData) {
        ArrayList arrayList;
        C1346t.f(actionData, "actionData");
        List list = (List) entryRequestScreenStore.selectedTickets.e();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!actionData.a().contains((TicketGroupTicketV3) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        g0.p(arrayList);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b2(p079za.G g, AbstractC0278m.v vVar) {
        C1346t.f(vVar, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, List errorTicketList) {
        ArrayList arrayList;
        C1346t.f(errorTicketList, "errorTicketList");
        List list = (List) entryRequestScreenStore.selectedTickets.e();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!errorTicketList.contains((TicketGroupTicketV3) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        g0.p(arrayList);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c2(androidx.lifecycle.r rVar, p079za.G g) {
        rVar.p(C1321q.k());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d1(jp.tokyodisneyresort.portalapp.utils.G0 g0, String[] strArr) {
        C1346t.c(strArr);
        g0.p(C1314j.l0(strArr));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d2(p079za.G g, AbstractC0278m.C0279a c0279a) {
        C1346t.f(c0279a, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e1(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.FixedTicketEncryptNosUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.a());
        entryRequestScreenStore.savedStateHandle.i("key_fixed_ticket_encrypt_nos", it.a().toArray(new String[0]));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G e2(androidx.lifecycle.r rVar, EntryRequestScreenStore entryRequestScreenStore, p079za.G g) {
        ArrayList arrayList;
        TicketInfoV7 ticketInfoV7Bn;
        List listM = v7.f.a.m();
        List list = (List) entryRequestScreenStore.allTickets.e();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) obj;
                if (listM.contains(ticketGroupTicketV3.Zm()) && (ticketInfoV7Bn = ticketGroupTicketV3.bn()) != null && U7.e1.E(ticketInfoV7Bn, (O7.N) entryRequestScreenStore.selectedPark.e())) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        rVar.p(arrayList);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f2(p079za.G g, AbstractC0278m.ParkSelected parkSelected) {
        C1346t.f(parkSelected, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G g2(androidx.lifecycle.r rVar, p079za.G g) {
        rVar.p(C1321q.k());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final P7.a h2(P7.a aVar, AbstractC0278m.Initialized action) {
        C1346t.f(action, "action");
        return action.getShow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i2(List list, AbstractC0278m.TicketGroupFetched action) {
        C1346t.f(action, "action");
        return action.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j2(List list, AbstractC0278m.TicketGroupFetched action) {
        C1346t.f(action, "action");
        return action.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k2(EntryRequestScreenStore entryRequestScreenStore, List it) {
        C1346t.f(it, "it");
        List list = (List) entryRequestScreenStore.allTickets.e();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) obj).bn();
            if (ticketInfoV7Bn != null && U7.e1.E(ticketInfoV7Bn, (O7.N) entryRequestScreenStore.selectedPark.e())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G l2(androidx.lifecycle.r rVar, List list) {
        rVar.p(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m2(EntryRequestScreenStore entryRequestScreenStore, O7.N it) {
        C1346t.f(it, "it");
        List list = (List) entryRequestScreenStore.allTickets.e();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) obj).bn();
            if (ticketInfoV7Bn != null && U7.e1.E(ticketInfoV7Bn, (O7.N) entryRequestScreenStore.selectedPark.e())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n2(androidx.lifecycle.r rVar, List list) {
        rVar.p(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G o2(jp.tokyodisneyresort.portalapp.utils.G0 g0, String str) {
        g0.p(str);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G p2(jp.tokyodisneyresort.portalapp.utils.G0 g0, EntryRequestScreenStore entryRequestScreenStore, AbstractC0278m.WinningEntryRequestGroupIdUpdated it) {
        C1346t.f(it, "it");
        g0.p(it.getId());
        entryRequestScreenStore.savedStateHandle.i("key_winning_entry_request_group_id", it.getId());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O7.N w1(O7.N n, AbstractC0278m.ParkSelected action) {
        C1346t.f(action, "action");
        return action.getParkType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x1(EntryRequestScreenStore entryRequestScreenStore, androidx.lifecycle.r rVar, O7.N n) {
        O7.N nK6;
        P7.a aVar = (P7.a) entryRequestScreenStore.showFromEntertainmentDetail.e();
        if (aVar == null || (nK6 = aVar.K6()) == null) {
            return p079za.G.a;
        }
        rVar.p(n != nK6 ? (List) entryRequestScreenStore.tickets.e() : C1321q.k());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y1(Boolean bool, AbstractC0278m.Initialized initialized) {
        C1346t.f(initialized, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String z1(String str, AbstractC0278m.ScannedTicketNoUpdated action) {
        C1346t.f(action, "action");
        return action.getEncryptTicketNo();
    }

    public final LiveData<List<TicketGroupTicketV3>> b() {
        return this.selectedTickets;
    }

    public final LiveData<Integer> f1() {
        return this.additionalSeatNum;
    }

    public final LiveData<List<p058ta.l>> g() {
        return this.ticketDeleteTypes;
    }

    public final LiveData<R7.a> g1() {
        return this.conflictType;
    }

    public final LiveData<List<P7.e>> h1() {
        return this.conflictedReservations;
    }

    public final LiveData<List<EntryRequestFacilityV2>> i1() {
        return this.entryRequestFacilities;
    }

    public final LiveData<Boolean> isInitialized() {
        return this.isInitialized;
    }

    public final LiveData<O7.N> j() {
        return this.selectedPark;
    }

    public final LiveData<EntryRequestFacilityV2> j1() {
        return this.entryRequestFacilityFromEntertainmentDetail;
    }

    public final LiveData<List<TicketGroupTicketV3>> k() {
        return this.errorTickets;
    }

    public final LiveData<List<TicketGroupTicketV3>> k1() {
        return this.fixedSelectTickets;
    }

    public final LiveData<List<String>> l1() {
        return this.fixedTicketEncryptNos;
    }

    public final LiveData<FetchTicketGroupResult> m() {
        return this.fetchTicketGroupResult;
    }

    public final LiveData<List<TicketGroupTicketV3>> m1() {
        return this.invalidTickets;
    }

    public final LiveData<String> n1() {
        return this.selectedAreaId;
    }

    public final LiveData<String> o() {
        return this.scannedTicketNo;
    }

    public final LiveData<EntryRequestAreaInfo> o1() {
        return this.selectedEntryRequestArea;
    }

    public final LiveData<List<TicketGroupTicketV3>> p() {
        return this.tickets;
    }

    public final LiveData<EntryRequestFacilityV2> p1() {
        return this.selectedEntryRequestFacility;
    }

    public final LiveData<List<O7.K0>> q() {
        return this.ticketSpecificCategories;
    }

    public final LiveData<O7.l> q1() {
        return this.selectedFacilityCategory;
    }

    public final LiveData<EntryRequestSeatTypeInfo> r1() {
        return this.selectedSeatTypeInfo;
    }

    public final LiveData<Long> s1() {
        return this.selectedShowId;
    }

    public final LiveData<jp.tokyodisneyresort.portalapp.ui.entryrequest.a> t1() {
        return this.selectedShowStageTime;
    }

    public final LiveData<String> u1() {
        return this.selectedStageId;
    }

    public final LiveData<String> v1() {
        return this.winningEntryRequestGroupId;
    }
}
