package jp.tokyodisneyresort.portalapp.flux.stores;

import K8.C0989u;
import O8.FetchTicketGroupResult;
import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import P8.ContentTimeSelectInfo;
import R7.FastPassTicket;
import R7.StandbyPassAttraction;
import R7.StandbyPassBookOffer;
import R7.StandbyPassOffer;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassAvailableSlot;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassHourlyAvailability;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p335z8.AbstractC5815t;

/* JADX INFO: compiled from: RefactoredFastPassScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\"\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R&\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015R&\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015R&\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015R&\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015R&\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010\u0015R&\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b/\u0010\u0015R \u00102\u001a\b\u0012\u0004\u0012\u0002010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010\u0013\u001a\u0004\b%\u0010\u0015R \u00105\u001a\b\u0012\u0004\u0012\u0002030\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010\u0013\u001a\u0004\b+\u0010\u0015R&\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u001d0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010\u0013\u001a\u0004\b\"\u0010\u0015R\"\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\"\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010\u0013\u001a\u0004\b<\u0010\u0015R \u0010@\u001a\b\u0012\u0004\u0012\u0002060\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010\u0013\u001a\u0004\b?\u0010\u0015R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u00108\u0006¢\u0006\f\n\u0004\bB\u0010\u0013\u001a\u0004\bC\u0010\u0015R#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u001d0\u00108\u0006¢\u0006\f\n\u0004\bE\u0010\u0013\u001a\u0004\bF\u0010\u0015R#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u001d0\u00108\u0006¢\u0006\f\n\u0004\bI\u0010\u0013\u001a\u0004\bJ\u0010\u0015R\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\bL\u0010\u0013\u001a\u0004\bM\u0010\u0015R\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020O0\u00108\u0006¢\u0006\f\n\u0004\bP\u0010\u0013\u001a\u0004\bQ\u0010\u0015R\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020S0\u00108\u0006¢\u0006\f\n\u0004\bT\u0010\u0013\u001a\u0004\bU\u0010\u0015R\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020W0\u00108\u0006¢\u0006\f\n\u0004\bX\u0010\u0013\u001a\u0004\bY\u0010\u0015R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020[0\u00108\u0006¢\u0006\f\n\u0004\b\\\u0010\u0013\u001a\u0004\b]\u0010\u0015R.\u0010a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020_0\f0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010\u0013\u001a\u0004\b(\u0010\u0015R \u0010e\u001a\b\u0012\u0004\u0012\u00020b0\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010\u0013\u001a\u0004\bd\u0010\u0015R\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020f0\u00108\u0006¢\u0006\f\n\u0004\bg\u0010\u0013\u001a\u0004\bh\u0010\u0015R#\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00108\u0006¢\u0006\f\n\u0004\bj\u0010\u0013\u001a\u0004\bk\u0010\u0015R%\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u00108\u0006¢\u0006\f\n\u0004\bm\u0010\u0013\u001a\u0004\bn\u0010\u0015R\u001f\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0\u00108\u0006¢\u0006\f\n\u0004\bq\u0010\u0013\u001a\u0004\br\u0010\u0015¨\u0006t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "Lv8/h;", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "LK8/u$b;", "contentType", "Lza/q;", "Ljava/util/Date;", "M0", "(LK8/u$b;)Lza/q;", "Landroidx/lifecycle/LiveData;", "", "h", "Landroidx/lifecycle/LiveData;", "isInitialized", "()Landroidx/lifecycle/LiveData;", "LL7/N;", "i", "j", "selectedPark", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "O0", "pinnedAttraction", "", "LR7/r;", "k", "I0", "allTickets", "l", "p", "tickets", "m", "b", "selectedTickets", "n", "errorTickets", "Lsa/l;", "o", "g", "ticketDeleteTypes", "LL7/K0;", "q", "ticketSpecificCategories", "LO8/a;", "fetchTicketGroupResult", "", "r", "scannedTicketNo", "LR7/v;", "s", "facilities", "t", "pinnedFacility", "u", "d", "requestId", "v", "e", "selectedFacility", "LR7/w;", "w", "Q0", "standbyPassOffer", "x", "J0", "attractionConflicts", "LM7/e;", "y", "L0", "conflictedReservations", "z", "R0", "isAvailableSubmit", "LR7/u;", "A", "P0", "standbyPassBookOffers", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "B", "getReservationResponse", "reservationResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "C", "getFastPassEntitlementResponse", "fastPassEntitlementResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "D", "getPhotoNewImageResponse", "photoNewImageResponse", "LP8/u;", "E", "contentTimeSelectInfo", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "F", "c", "contentCategory", "Ld9/e0;", "G", "getReselectRequestMode", "reselectRequestMode", "H", "K0", "conflictTicketList", "I", "N0", "fixedSelectTickets", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "J", "getParkCondition", "parkCondition", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefactoredFastPassScreenStore extends p283v8.h implements TicketSelectScreenStore, FacilitySelectScreenStore, FacilityDetailScreenStore, ContentTimeSelectScreenShareStore {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final LiveData<R7.u> standbyPassBookOffers;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ReservationHistoriesResponseV2> reservationResponse;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FastPassEntitlementResponseV6> fastPassEntitlementResponse;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PhotoNewImageResponse> photoNewImageResponse;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p337za.q<Date, ContentTimeSelectInfo>> contentTimeSelectInfo;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final LiveData<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> contentCategory;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p050d9.e0> reselectRequestMode;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FastPassTicket>> conflictTicketList;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FastPassTicket>> fixedSelectTickets;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ParkConditionResponseV3> parkCondition;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isInitialized;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<L7.N> selectedPark;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AttractionV2> pinnedAttraction;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FastPassTicket>> allTickets;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FastPassTicket>> tickets;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FastPassTicket>> selectedTickets;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<FastPassTicket>> errorTickets;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<p246sa.l>> ticketDeleteTypes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<L7.K0>> ticketSpecificCategories;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FetchTicketGroupResult> fetchTicketGroupResult;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> scannedTicketNo;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<R7.v>> facilities;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final LiveData<R7.v> pinnedFacility;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> requestId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<R7.v> selectedFacility;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<StandbyPassOffer> standbyPassOffer;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<String>> attractionConflicts;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<M7.e>> conflictedReservations;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isAvailableSubmit;

    /* JADX INFO: compiled from: RefactoredFastPassScreenStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42430a;

        static {
            int[] iArr = new int[C0989u.b.values().length];
            try {
                iArr[C0989u.b.STANDBY_PASS_ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C0989u.b.FAST_PASS_TICKET_CONFIRM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C0989u.b.STANDBY_PASS_TICKET_CONFIRM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f42430a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefactoredFastPassScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.isInitialized = p311xa.D.a(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42517a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42518j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42519k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42518j = obj;
                        this.f42519k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42517a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42519k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42519k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42518j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42519k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42517a;
                        if (obj instanceof p309x8.a.C0569a) {
                            anonymousClass1.f42519k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, Boolean.FALSE, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(RefactoredFastPassScreenStore.T0((Boolean) obj, (p309x8.a.C0569a) obj2));
            }
        });
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42482a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42483j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42484k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42483j = obj;
                        this.f42484k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42482a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42484k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42484k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42483j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42484k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42482a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f42484k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.d8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.g1(i10, (p309x8.a.Initialized) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42487a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42488j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42489k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42488j = obj;
                        this.f42489k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42487a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42489k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42489k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42488j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42489k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42487a;
                        if (obj instanceof p309x8.a.ParkSelected) {
                            anonymousClass1.f42489k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.h1(i10, (p309x8.a.ParkSelected) obj);
            }
        });
        this.selectedPark = i10;
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.pinnedAttraction = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42562a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42563j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42564k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42563j = obj;
                        this.f42564k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42562a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42564k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42564k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42563j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42564k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42562a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f42564k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.W0((AttractionV2) obj, (p309x8.a.Initialized) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i11 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42432a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42433j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42434k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42433j = obj;
                        this.f42434k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42432a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42434k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42434k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42433j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42434k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42432a;
                        if (obj instanceof p309x8.a.TicketsLoaded) {
                            anonymousClass1.f42434k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD5.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.u0(i11, (p309x8.a.TicketsLoaded) obj);
            }
        });
        this.allTickets = i11;
        final jp.tokyodisneyresort.portalapp.utils.I0 i12 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i12.u(I0(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.w1(i12, this, (List) obj);
            }
        });
        i12.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.v1(i12, this, (L7.N) obj);
            }
        });
        this.tickets = i12;
        final jp.tokyodisneyresort.portalapp.utils.I0 i13 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42492a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42493j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42494k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42493j = obj;
                        this.f42494k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42492a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42494k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42494k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42493j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42494k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42492a;
                        if (obj instanceof p309x8.a.TicketSelected) {
                            anonymousClass1.f42494k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD6.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.i1(i13, (p309x8.a.TicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42497a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42498j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42499k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42498j = obj;
                        this.f42499k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42497a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42499k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42499k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42498j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42499k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42497a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f42499k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD7.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.j1(this.f40894a, i13, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42502a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42503j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42504k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42503j = obj;
                        this.f42504k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42502a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42504k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42504k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42503j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42504k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42502a;
                        if (obj instanceof x8.a.g) {
                            anonymousClass1.f42504k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD8.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.k1(i13, this, (x8.a.g) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42507a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42508j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42509k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42508j = obj;
                        this.f42509k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42507a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42509k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42509k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42508j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42509k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42507a;
                        if (obj instanceof x8.a.f) {
                            anonymousClass1.f42509k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD9.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.l1(i13, (x8.a.f) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42512a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42513j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42514k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42513j = obj;
                        this.f42514k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42512a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42514k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42514k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42513j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42514k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42512a;
                        if (obj instanceof p309x8.a.C0569a) {
                            anonymousClass1.f42514k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD10.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.m1(i13, this, (p309x8.a.C0569a) obj);
            }
        });
        i13.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.n1(i13, (L7.N) obj);
            }
        });
        i13.u(p(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.o1(i13, this, (List) obj);
            }
        });
        this.selectedTickets = i13;
        final jp.tokyodisneyresort.portalapp.utils.I0 i14 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i14.u(p(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.B0(this.f41362a, i14, (List) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        i14.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$errorTickets$lambda$34$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$errorTickets$lambda$34$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42447a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$errorTickets$lambda$34$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$errorTickets$lambda$34$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42448j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42449k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42448j = obj;
                        this.f42449k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42447a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42449k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42449k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42448j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42449k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42447a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f42449k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD11.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.C0(this.f42377a, i14, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        i14.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.D0(i14, this, (L7.N) obj);
            }
        });
        this.errorTickets = i14;
        final jp.tokyodisneyresort.portalapp.utils.I0 i15 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD12 = dispatcher.d();
        i15.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42602a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42603j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42604k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42603j = obj;
                        this.f42604k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42602a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42604k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42604k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42603j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42604k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42602a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f42604k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD12.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.r1(i15, (p309x8.a.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD13 = dispatcher.d();
        i15.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42607a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketDeleteTypes$lambda$37$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42608j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42609k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42608j = obj;
                        this.f42609k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42607a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42609k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42609k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42608j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42609k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42607a;
                        if (obj instanceof x8.a.h) {
                            anonymousClass1.f42609k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD13.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.s1(i15, (x8.a.h) obj);
            }
        });
        this.ticketDeleteTypes = i15;
        final jp.tokyodisneyresort.portalapp.utils.I0 i16 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD14 = dispatcher.d();
        i16.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42612a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42613j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42614k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42613j = obj;
                        this.f42614k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42612a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42614k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42614k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42613j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42614k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42612a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f42614k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD14.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.t1(i16, (p309x8.a.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD15 = dispatcher.d();
        i16.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42617a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$ticketSpecificCategories$lambda$40$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42618j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42619k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42618j = obj;
                        this.f42619k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42617a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42619k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42619k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42618j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42619k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42617a;
                        if (obj instanceof x8.a.k) {
                            anonymousClass1.f42619k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD15.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.e8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.u1(i16, (x8.a.k) obj);
            }
        });
        this.ticketSpecificCategories = i16;
        final p012ab.t<p283v8.a> tVarD16 = dispatcher.d();
        this.fetchTicketGroupResult = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42567a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$3$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42568j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42569k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42568j = obj;
                        this.f42569k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42567a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42569k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42569k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42568j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42569k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42567a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f42569k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD16.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.f8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.G0((FetchTicketGroupResult) obj, (p309x8.a.TicketsFetched) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i17 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD17 = dispatcher.d();
        i17.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42472a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42473j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42474k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42473j = obj;
                        this.f42474k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42472a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42474k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42474k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42473j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42474k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42472a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f42474k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD17.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.g8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.d1(i17, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD18 = dispatcher.d();
        i17.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42477a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$scannedTicketNo$lambda$44$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42478j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42479k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42478j = obj;
                        this.f42479k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42477a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42479k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42479k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42478j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42479k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42477a;
                        if (obj instanceof x8.a.d) {
                            anonymousClass1.f42479k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD18.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.h8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.e1(i17, (x8.a.d) obj);
            }
        });
        this.scannedTicketNo = i17;
        final jp.tokyodisneyresort.portalapp.utils.I0 i18 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD19 = dispatcher.d();
        i18.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$facilities$lambda$48$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$facilities$lambda$48$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42452a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$facilities$lambda$48$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$facilities$lambda$48$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42453j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42454k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42453j = obj;
                        this.f42454k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42452a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42454k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42454k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42453j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42454k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42452a;
                        if (obj instanceof AbstractC5815t.FacilitiesRequested) {
                            anonymousClass1.f42454k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD19.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.i8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.E0(i18, this, (AbstractC5815t.FacilitiesRequested) obj);
            }
        });
        this.facilities = i18;
        final p012ab.t<p283v8.a> tVarD20 = dispatcher.d();
        this.pinnedFacility = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42572a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$4$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42573j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42574k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42573j = obj;
                        this.f42574k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42572a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42574k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42574k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42573j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42574k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42572a;
                        if (obj instanceof AbstractC5815t.FacilitiesRequested) {
                            anonymousClass1.f42574k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD20.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.j8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.X0(this.f43037a, (R7.v) obj, (AbstractC5815t.FacilitiesRequested) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i19 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD21 = dispatcher.d();
        i19.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42457a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42458j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42459k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42458j = obj;
                        this.f42459k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42457a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42459k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42459k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42458j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42459k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42457a;
                        if (obj instanceof AbstractC5815t.FacilitiesRequested) {
                            anonymousClass1.f42459k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD21.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.Y0(i19, (AbstractC5815t.FacilitiesRequested) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD22 = dispatcher.d();
        i19.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42462a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42463j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42464k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42463j = obj;
                        this.f42464k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42462a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42464k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42464k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42463j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42464k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42462a;
                        if (obj instanceof AbstractC5815t.StandbyPassOffered) {
                            anonymousClass1.f42464k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD22.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.Z0(i19, (AbstractC5815t.StandbyPassOffered) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD23 = dispatcher.d();
        i19.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42467a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$requestId$lambda$54$$inlined$subscribe$3$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42468j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42469k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42468j = obj;
                        this.f42469k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42467a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42469k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42469k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42468j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42469k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42467a;
                        if (obj instanceof AbstractC5815t.h) {
                            anonymousClass1.f42469k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD23.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.a1(i19, (AbstractC5815t.h) obj);
            }
        });
        this.requestId = i19;
        final p012ab.t<p283v8.a> tVarD24 = dispatcher.d();
        this.selectedFacility = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42577a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$5$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42578j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42579k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42578j = obj;
                        this.f42579k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42577a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42579k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42579k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42578j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42579k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42577a;
                        if (obj instanceof AbstractC5815t.FacilitySelected) {
                            anonymousClass1.f42579k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD24.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.f1((R7.v) obj, (AbstractC5815t.FacilitySelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD25 = dispatcher.d();
        this.standbyPassOffer = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42582a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$6$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42583j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42584k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42583j = obj;
                        this.f42584k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42582a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42584k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42584k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42583j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42584k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42582a;
                        if (obj instanceof AbstractC5815t.StandbyPassOffered) {
                            anonymousClass1.f42584k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD25.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.q1((StandbyPassOffer) obj, (AbstractC5815t.StandbyPassOffered) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD26 = dispatcher.d();
        this.attractionConflicts = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42587a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$7$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42588j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42589k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42588j = obj;
                        this.f42589k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42587a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42589k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42589k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42588j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42589k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42587a;
                        if (obj instanceof AbstractC5815t.FacilitySelected) {
                            anonymousClass1.f42589k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD26.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.v0((List) obj, (AbstractC5815t.FacilitySelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD27 = dispatcher.d();
        this.conflictedReservations = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42592a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$8$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42593j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42594k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42593j = obj;
                        this.f42594k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42592a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42594k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42594k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42593j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42594k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42592a;
                        if (obj instanceof AbstractC5815t.ConflictChecked) {
                            anonymousClass1.f42594k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD27.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.x0((List) obj, (AbstractC5815t.ConflictChecked) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD28 = dispatcher.d();
        this.isAvailableSubmit = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42597a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$9$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42598j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42599k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42598j = obj;
                        this.f42599k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42597a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42599k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42599k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42598j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42599k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42597a;
                        if (obj instanceof AbstractC5815t.AvailableSubmitUpdated) {
                            anonymousClass1.f42599k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD28.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(RefactoredFastPassScreenStore.S0((Boolean) obj, (AbstractC5815t.AvailableSubmitUpdated) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD29 = dispatcher.d();
        this.standbyPassBookOffers = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42522a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$10$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42523j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42524k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42523j = obj;
                        this.f42524k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42522a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42524k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42524k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42523j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42524k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42522a;
                        if (obj instanceof AbstractC5815t.StandbyPassTicketingConfirmed) {
                            anonymousClass1.f42524k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD29.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.p1((R7.u) obj, (AbstractC5815t.StandbyPassTicketingConfirmed) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD30 = dispatcher.d();
        this.reservationResponse = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$11

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$11$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42527a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$11$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$11$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42528j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42529k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42528j = obj;
                        this.f42529k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42527a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42529k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42529k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42528j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42529k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42527a;
                        if (obj instanceof AbstractC5815t.ReservationHistories) {
                            anonymousClass1.f42529k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD30.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.c1((ReservationHistoriesResponseV2) obj, (AbstractC5815t.ReservationHistories) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD31 = dispatcher.d();
        this.fastPassEntitlementResponse = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$12

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$12$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42532a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$12$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$12$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42533j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42534k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42533j = obj;
                        this.f42534k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42532a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42534k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42534k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42533j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42534k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42532a;
                        if (obj instanceof AbstractC5815t.FastPassEntitlement) {
                            anonymousClass1.f42534k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD31.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.F0((FastPassEntitlementResponseV6) obj, (AbstractC5815t.FastPassEntitlement) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD32 = dispatcher.d();
        this.photoNewImageResponse = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$13

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$13$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42537a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$13$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$13$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42538j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42539k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42538j = obj;
                        this.f42539k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42537a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42539k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42539k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42538j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42539k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42537a;
                        if (obj instanceof AbstractC5815t.PhotoNewImage) {
                            anonymousClass1.f42539k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD32.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.V0((PhotoNewImageResponse) obj, (AbstractC5815t.PhotoNewImage) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i20 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD33 = dispatcher.d();
        i20.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42437a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$1$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42438j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42439k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42438j = obj;
                        this.f42439k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42437a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42439k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42439k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42438j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42439k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42437a;
                        if (obj instanceof AbstractC5815t.StandbyPassAvailableTimeAndOfferRequested) {
                            anonymousClass1.f42439k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD33.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.z0(i20, (AbstractC5815t.StandbyPassAvailableTimeAndOfferRequested) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD34 = dispatcher.d();
        i20.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42442a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$$inlined$subscribe$2$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42443j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42444k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42443j = obj;
                        this.f42444k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42442a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42444k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42444k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42443j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42444k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42442a;
                        if (obj instanceof AbstractC5815t.l) {
                            anonymousClass1.f42444k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD34.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.A0(i20, (AbstractC5815t.l) obj);
            }
        });
        this.contentTimeSelectInfo = i20;
        final p012ab.t<p283v8.a> tVarD35 = dispatcher.d();
        this.contentCategory = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$14

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$14$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42542a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$14$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$14$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42543j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42544k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42543j = obj;
                        this.f42544k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42542a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42544k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42544k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42543j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42544k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42542a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f42544k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD35.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.y0((jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj, (p309x8.a.Initialized) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD36 = dispatcher.d();
        this.reselectRequestMode = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$15

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$15$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42547a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$15$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$15$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42548j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42549k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42548j = obj;
                        this.f42549k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42547a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42549k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42549k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42548j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42549k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42547a;
                        if (obj instanceof AbstractC5815t.StandbyPassRequestModeUpdated) {
                            anonymousClass1.f42549k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD36.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.b1((p050d9.e0) obj, (AbstractC5815t.StandbyPassRequestModeUpdated) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD37 = dispatcher.d();
        LiveData<List<FastPassTicket>> liveDataB = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$16

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$16$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42552a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$16$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$16$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42553j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42554k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42553j = obj;
                        this.f42554k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42552a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42554k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42554k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42553j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42554k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42552a;
                        if (obj instanceof AbstractC5815t.ConflictTicketListGot) {
                            anonymousClass1.f42554k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD37.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.w0((List) obj, (AbstractC5815t.ConflictTicketListGot) obj2);
            }
        }, 2, null);
        this.conflictTicketList = liveDataB;
        this.fixedSelectTickets = androidx.p013lifecycle.H.b(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F8
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassScreenStore.H0(this.f40736a, (List) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD38 = dispatcher.d();
        this.parkCondition = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$17

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$17$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42557a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$17$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$special$$inlined$subscribe$17$2", f = "RefactoredFastPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42558j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42559k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42558j = obj;
                        this.f42559k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42557a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42559k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42559k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42558j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42559k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42557a;
                        if (obj instanceof AbstractC5815t.ParkConditionGot) {
                            anonymousClass1.f42559k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p337za.s.b(obj2);
                    }
                    return p337za.G.f62060a;
                }
            }

            @Override // p012ab.d
            public Object collect(p012ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD38.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p337za.G.f62060a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G8
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return RefactoredFastPassScreenStore.U0((ParkConditionResponseV3) obj, (AbstractC5815t.ParkConditionGot) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G A0(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5815t.l it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G B0(RefactoredFastPassScreenStore refactoredFastPassScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, List it) {
        L7.N nE;
        C4448t.f(it, "it");
        AttractionV2 attractionV2E = refactoredFastPassScreenStore.O0().e();
        if (attractionV2E == null || (nE = attractionV2E.getParkType()) == null) {
            nE = refactoredFastPassScreenStore.j().e();
        }
        if (nE != refactoredFastPassScreenStore.j().e()) {
            i10.p(it);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : it) {
                FastPassTicket fastPassTicket = (FastPassTicket) obj;
                if (!fastPassTicket.j(refactoredFastPassScreenStore.j().e()) ? true : fastPassTicket.c(refactoredFastPassScreenStore.j().e())) {
                    arrayList.add(obj);
                }
            }
            i10.p(arrayList);
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G C0(RefactoredFastPassScreenStore refactoredFastPassScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected action) {
        Object next;
        L7.N nE;
        C4448t.f(action, "action");
        List<FastPassTicket> listE = refactoredFastPassScreenStore.p().e();
        if (listE != null) {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((FastPassTicket) next).getTicket().Fn(), action.getEncryptTicketNo()));
            FastPassTicket fastPassTicket = (FastPassTicket) next;
            if (fastPassTicket != null) {
                AttractionV2 attractionV2E = refactoredFastPassScreenStore.O0().e();
                if (attractionV2E == null || (nE = attractionV2E.getParkType()) == null) {
                    nE = refactoredFastPassScreenStore.j().e();
                }
                if (nE != refactoredFastPassScreenStore.j().e()) {
                    List list = (List) i10.e();
                    List listE1 = list != null ? C4423q.e1(list) : null;
                    if (listE1 != null) {
                        listE1.add(fastPassTicket);
                    }
                    i10.p(listE1);
                }
                return p337za.G.f62060a;
            }
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G D0(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, L7.N parkType) {
        ArrayList arrayList;
        C4448t.f(parkType, "parkType");
        List<FastPassTicket> listE = refactoredFastPassScreenStore.p().e();
        if (listE != null) {
            arrayList = new ArrayList();
            for (Object obj : listE) {
                FastPassTicket fastPassTicket = (FastPassTicket) obj;
                if (!fastPassTicket.j(parkType) ? true : fastPassTicket.c(parkType)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G E0(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, AbstractC5815t.FacilitiesRequested it) {
        C4448t.f(it, "it");
        List<R7.v> listA = it.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (!C4448t.a(((R7.v) obj).getFacility(), refactoredFastPassScreenStore.O0().e())) {
                arrayList.add(obj);
            }
        }
        i10.p(C4423q.T0(arrayList, new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$facilities$lambda$48$lambda$47$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(Long.valueOf(((R7.v) t10).getFacility().U9()), Long.valueOf(((R7.v) t11).getFacility().U9()));
            }
        }));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FastPassEntitlementResponseV6 F0(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, AbstractC5815t.FastPassEntitlement action) {
        C4448t.f(action, "action");
        return action.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FetchTicketGroupResult G0(FetchTicketGroupResult fetchTicketGroupResult, p309x8.a.TicketsFetched action) {
        C4448t.f(action, "action");
        return new FetchTicketGroupResult(action.getActionErrorInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List H0(RefactoredFastPassScreenStore refactoredFastPassScreenStore, List conflictTickets) {
        C4448t.f(conflictTickets, "conflictTickets");
        List<FastPassTicket> listE = refactoredFastPassScreenStore.b().e();
        if (listE == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (!conflictTickets.contains((FastPassTicket) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S0(Boolean bool, AbstractC5815t.AvailableSubmitUpdated action) {
        C4448t.f(action, "action");
        return action.getEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T0(Boolean bool, p309x8.a.C0569a c0569a) {
        C4448t.f(c0569a, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParkConditionResponseV3 U0(ParkConditionResponseV3 parkConditionResponseV3, AbstractC5815t.ParkConditionGot action) {
        C4448t.f(action, "action");
        return action.getParkCondition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoNewImageResponse V0(PhotoNewImageResponse photoNewImageResponse, AbstractC5815t.PhotoNewImage action) {
        C4448t.f(action, "action");
        return action.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttractionV2 W0(AttractionV2 attractionV2, p309x8.a.Initialized action) {
        C4448t.f(action, "action");
        return action.getAttraction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R7.v X0(RefactoredFastPassScreenStore refactoredFastPassScreenStore, R7.v vVar, AbstractC5815t.FacilitiesRequested action) {
        Object obj;
        Object next;
        String strA4;
        AttractionV2 attractionV2E;
        C4448t.f(action, "action");
        Iterator<T> it = action.a().iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                strA4 = ((R7.v) next).getFacility().a4();
                attractionV2E = refactoredFastPassScreenStore.O0().e();
            }
            return (R7.v) obj;
        } while (!C4448t.a(strA4, attractionV2E != null ? attractionV2E.a4() : null));
        obj = next;
        return (R7.v) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Y0(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5815t.FacilitiesRequested it) {
        C4448t.f(it, "it");
        i10.p(it.getRequestId());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Z0(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5815t.StandbyPassOffered it) {
        C4448t.f(it, "it");
        i10.p(it.getOffer().getRequestId());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G a1(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5815t.h it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p050d9.e0 b1(p050d9.e0 e0Var, AbstractC5815t.StandbyPassRequestModeUpdated action) {
        C4448t.f(action, "action");
        return action.getMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationHistoriesResponseV2 c1(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, AbstractC5815t.ReservationHistories action) {
        C4448t.f(action, "action");
        return action.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d1(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected it) {
        C4448t.f(it, "it");
        i10.p(it.getEncryptTicketNo());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e1(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.d it) {
        C4448t.f(it, "it");
        i10.p("");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R7.v f1(R7.v vVar, AbstractC5815t.FacilitySelected action) {
        C4448t.f(action, "action");
        return action.getFacility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G g1(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.Initialized it) {
        C4448t.f(it, "it");
        i10.p(it.getParkType() == L7.N.TDR ? L7.N.TDL : it.getParkType());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G h1(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ParkSelected it) {
        C4448t.f(it, "it");
        if (i10.e() != it.getParkType()) {
            i10.p(it.getParkType());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G i1(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketSelected it) {
        List listE1;
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list == null || (listE1 = C4423q.e1(list)) == null) {
            listE1 = null;
        } else if (it.getTicket() instanceof FastPassTicket) {
            boolean zContains = listE1.contains(it.getTicket());
            InterfaceC4805a interfaceC4805aA = it.getTicket();
            if (zContains) {
                listE1.remove(interfaceC4805aA);
            } else {
                listE1.add(interfaceC4805aA);
            }
        }
        i10.p(listE1);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G j1(RefactoredFastPassScreenStore refactoredFastPassScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected action) {
        Object next;
        L7.N nE;
        C4448t.f(action, "action");
        List<FastPassTicket> listE = refactoredFastPassScreenStore.p().e();
        if (listE != null) {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((FastPassTicket) next).getTicket().Fn(), action.getEncryptTicketNo()));
            FastPassTicket fastPassTicket = (FastPassTicket) next;
            if (fastPassTicket != null) {
                AttractionV2 attractionV2E = refactoredFastPassScreenStore.O0().e();
                if (attractionV2E == null || (nE = attractionV2E.getParkType()) == null) {
                    nE = refactoredFastPassScreenStore.j().e();
                }
                if (nE == refactoredFastPassScreenStore.j().e()) {
                    List list = (List) i10.e();
                    List listE1 = list != null ? C4423q.e1(list) : null;
                    if (listE1 != null) {
                        listE1.add(fastPassTicket);
                    }
                    i10.p(listE1);
                }
                return p337za.G.f62060a;
            }
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G k1(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, x8.a.g it) {
        Collection collectionK;
        C4448t.f(it, "it");
        List<FastPassTicket> listE = refactoredFastPassScreenStore.p().e();
        if (listE != null) {
            collectionK = new ArrayList();
            for (Object obj : listE) {
                FastPassTicket fastPassTicket = (FastPassTicket) obj;
                List<FastPassTicket> listE2 = refactoredFastPassScreenStore.k().e();
                if (listE2 != null && !listE2.contains(fastPassTicket)) {
                    collectionK.add(obj);
                }
            }
        } else {
            collectionK = C4423q.k();
        }
        i10.p(collectionK);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G l1(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.f it) {
        C4448t.f(it, "it");
        i10.p(C4423q.k());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G m1(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p309x8.a.C0569a it) {
        ArrayList arrayList;
        TicketInfoV7 ticketInfoV7Hn;
        List<FastPassTicket> listE;
        C4448t.f(it, "it");
        List<String> listO = p230r7.g.f51057a.o();
        List<FastPassTicket> listE2 = refactoredFastPassScreenStore.p().e();
        if (listE2 != null) {
            arrayList = new ArrayList();
            for (Object obj : listE2) {
                FastPassTicket fastPassTicket = (FastPassTicket) obj;
                if (listO.contains(fastPassTicket.getTicket().Fn()) && (ticketInfoV7Hn = fastPassTicket.getTicket().Hn()) != null && p311xa.g1.E(ticketInfoV7Hn, refactoredFastPassScreenStore.j().e()) && (listE = refactoredFastPassScreenStore.k().e()) != null && !listE.contains(fastPassTicket)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G n1(jp.tokyodisneyresort.portalapp.utils.I0 i10, L7.N it) {
        C4448t.f(it, "it");
        i10.p(C4423q.k());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G o1(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, List it) {
        Collection collectionK;
        C4448t.f(it, "it");
        List<FastPassTicket> list = (List) i10.e();
        if (list != null) {
            collectionK = new ArrayList();
            for (FastPassTicket fastPassTicket : list) {
                List<FastPassTicket> listE = refactoredFastPassScreenStore.p().e();
                Object obj = null;
                if (listE != null) {
                    for (Object obj2 : listE) {
                        if (C4448t.a(fastPassTicket.getTicket(), ((FastPassTicket) obj2).getTicket())) {
                            obj = obj2;
                            break;
                        }
                    }
                    obj = (FastPassTicket) obj;
                }
                if (obj != null) {
                    collectionK.add(obj);
                }
            }
        } else {
            collectionK = C4423q.k();
        }
        i10.p(collectionK);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R7.u p1(R7.u uVar, AbstractC5815t.StandbyPassTicketingConfirmed action) {
        C4448t.f(action, "action");
        return new StandbyPassBookOffer(action.getStandard(), action.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StandbyPassOffer q1(StandbyPassOffer wVar, AbstractC5815t.StandbyPassOffered action) {
        C4448t.f(action, "action");
        return action.getOffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G r1(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsFetched it) {
        C4448t.f(it, "it");
        i10.p(it.b());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G s1(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.h it) {
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list != null && (!list.isEmpty())) {
            i10.p(C4423q.k());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G t1(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsFetched it) {
        C4448t.f(it, "it");
        i10.p(it.c());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G u0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsLoaded it) {
        C4448t.f(it, "it");
        List<InterfaceC4805a> listA = it.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof FastPassTicket) {
                arrayList.add(obj);
            }
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G u1(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.k it) {
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list != null && (!list.isEmpty())) {
            i10.p(C4423q.k());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v0(List list, AbstractC5815t.FacilitySelected action) {
        List<String> listA;
        C4448t.f(action, "action");
        R7.v vVarA = action.getFacility();
        StandbyPassAttraction standbyPassAttraction = vVarA instanceof StandbyPassAttraction ? (StandbyPassAttraction) vVarA : null;
        if (standbyPassAttraction == null || (listA = standbyPassAttraction.a()) == null) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList(C4423q.v(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G v1(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, L7.N parkType) {
        Collection collectionK;
        C4448t.f(parkType, "parkType");
        List<FastPassTicket> listE = refactoredFastPassScreenStore.I0().e();
        if (listE != null) {
            collectionK = new ArrayList();
            for (Object obj : listE) {
                TicketInfoV7 ticketInfoV7Hn = ((FastPassTicket) obj).getTicket().Hn();
                if (ticketInfoV7Hn != null && p311xa.g1.E(ticketInfoV7Hn, parkType)) {
                    collectionK.add(obj);
                }
            }
        } else {
            collectionK = C4423q.k();
        }
        i10.p(collectionK);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w0(List list, AbstractC5815t.ConflictTicketListGot action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G w1(jp.tokyodisneyresort.portalapp.utils.I0 i10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, List it) {
        C4448t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            TicketInfoV7 ticketInfoV7Hn = ((FastPassTicket) obj).getTicket().Hn();
            if (ticketInfoV7Hn != null && p311xa.g1.E(ticketInfoV7Hn, refactoredFastPassScreenStore.j().e())) {
                arrayList.add(obj);
            }
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List x0(List list, AbstractC5815t.ConflictChecked action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b y0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, p309x8.a.Initialized action) {
        C4448t.f(action, "action");
        return action.getCategoryType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G z0(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5815t.StandbyPassAvailableTimeAndOfferRequested requestedInfo) {
        C4448t.f(requestedInfo, "requestedInfo");
        Date dateB = requestedInfo.getTargetTime();
        List<StandbyPassHourlyAvailability> listT0 = C4423q.T0(requestedInfo.getHourlyAndSlotsAvailabilityResponse().a(), new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$lambda$69$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(((StandbyPassHourlyAvailability) t10).Gn(), ((StandbyPassHourlyAvailability) t11).Gn());
            }
        });
        ArrayList arrayList = new ArrayList(C4423q.v(listT0, 10));
        for (StandbyPassHourlyAvailability standbyPassHourlyAvailability : listT0) {
            arrayList.add(new ContentTimeAvailableEntry(standbyPassHourlyAvailability.Gn(), standbyPassHourlyAvailability.Fn()));
        }
        List<StandbyPassAvailableSlot> listT1 = C4423q.T0(requestedInfo.getHourlyAndSlotsAvailabilityResponse().b(), new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore$contentTimeSelectInfo$lambda$71$lambda$69$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(((StandbyPassAvailableSlot) t10).Gn(), ((StandbyPassAvailableSlot) t11).Gn());
            }
        });
        ArrayList arrayList2 = new ArrayList(C4423q.v(listT1, 10));
        for (StandbyPassAvailableSlot standbyPassAvailableSlot : listT1) {
            arrayList2.add(new ContentTimeRangeEntry(standbyPassAvailableSlot.Gn(), standbyPassAvailableSlot.Fn()));
        }
        i10.p(new p337za.q(dateB, new ContentTimeSelectInfo(arrayList, arrayList2)));
        return p337za.G.f62060a;
    }

    public LiveData<List<FastPassTicket>> I0() {
        return this.allTickets;
    }

    public final LiveData<List<String>> J0() {
        return this.attractionConflicts;
    }

    public final LiveData<List<FastPassTicket>> K0() {
        return this.conflictTicketList;
    }

    public final LiveData<List<M7.e>> L0() {
        return this.conflictedReservations;
    }

    public final p337za.q<Date, Date> M0(C0989u.b contentType) {
        StandbyPassOffer wVarE;
        C4448t.f(contentType, "contentType");
        int i10 = WhenMappings.f42430a[contentType.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && (wVarE = this.standbyPassOffer.e()) != null) {
                return new p337za.q<>(wVarE.getStartAt(), wVarE.getEndAt());
            }
            return null;
        }
        R7.v vVarE = e().e();
        StandbyPassAttraction standbyPassAttraction = vVarE instanceof StandbyPassAttraction ? (StandbyPassAttraction) vVarE : null;
        if (standbyPassAttraction == null) {
            return null;
        }
        return new p337za.q<>(standbyPassAttraction.getStartAt(), standbyPassAttraction.getEndAt());
    }

    public final LiveData<List<FastPassTicket>> N0() {
        return this.fixedSelectTickets;
    }

    public LiveData<AttractionV2> O0() {
        return this.pinnedAttraction;
    }

    public final LiveData<R7.u> P0() {
        return this.standbyPassBookOffers;
    }

    public final LiveData<StandbyPassOffer> Q0() {
        return this.standbyPassOffer;
    }

    public final LiveData<Boolean> R0() {
        return this.isAvailableSubmit;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<FastPassTicket>> b() {
        return this.selectedTickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore, jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore, jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore
    public LiveData<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> c() {
        return this.contentCategory;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore
    public LiveData<String> d() {
        return this.requestId;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore, jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore
    public LiveData<R7.v> e() {
        return this.selectedFacility;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<p246sa.l>> g() {
        return this.ticketDeleteTypes;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore
    public LiveData<R7.v> i() {
        return this.pinnedFacility;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<Boolean> isInitialized() {
        return this.isInitialized;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<L7.N> j() {
        return this.selectedPark;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<FastPassTicket>> k() {
        return this.errorTickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore
    public LiveData<List<R7.v>> l() {
        return this.facilities;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<FetchTicketGroupResult> m() {
        return this.fetchTicketGroupResult;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore
    public LiveData<p337za.q<Date, ContentTimeSelectInfo>> n() {
        return this.contentTimeSelectInfo;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<String> o() {
        return this.scannedTicketNo;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<FastPassTicket>> p() {
        return this.tickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<L7.K0>> q() {
        return this.ticketSpecificCategories;
    }
}
