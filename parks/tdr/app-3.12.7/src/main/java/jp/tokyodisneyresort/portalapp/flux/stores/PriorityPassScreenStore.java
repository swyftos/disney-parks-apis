package jp.tokyodisneyresort.portalapp.flux.stores;

import O8.FetchTicketGroupResult;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import p101h8.PriorityPassOffer;
import p101h8.PriorityPassTicket;
import p101h8.PriorityPassTicketingResult;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;

/* JADX INFO: compiled from: PriorityPassScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\"\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0014\u0010\u000eR&\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000eR&\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u001c\u0010\u000eR&\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000eR&\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\u0018\u0010\u000eR&\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b%\u0010\u000eR&\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b(\u0010\u000eR \u0010+\u001a\b\u0012\u0004\u0012\u00020*0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b\u001e\u0010\u000eR \u0010.\u001a\b\u0012\u0004\u0012\u00020,0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b$\u0010\u000eR&\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00160\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b\u001b\u0010\u000eR\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b\u0010\u0010\u000eR \u00106\u001a\b\u0012\u0004\u0012\u00020/0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\u000eR \u0010:\u001a\b\u0012\u0004\u0012\u0002070\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b9\u0010\u000eR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\t8\u0006¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b=\u0010\u000eR\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020,0\t8\u0006¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b@\u0010\u000eR#\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00160\t8\u0006¢\u0006\f\n\u0004\bC\u0010\f\u001a\u0004\bD\u0010\u000eR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\bF\u0010\f\u001a\u0004\bG\u0010\u000eR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0\t8\u0006¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010\u000e¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "Lv8/h;", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "", "h", "Landroidx/lifecycle/LiveData;", "isInitialized", "()Landroidx/lifecycle/LiveData;", "LL7/N;", "i", "j", "selectedPark", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "u0", "pinnedAttraction", "", "Lh8/k;", "k", "s0", "allTickets", "l", "p", "tickets", "m", "b", "selectedTickets", "n", "errorTickets", "Lsa/l;", "o", "g", "ticketDeleteTypes", "LL7/K0;", "q", "ticketSpecificCategories", "LO8/a;", "fetchTicketGroupResult", "", "r", "scannedTicketNo", "LN8/c;", "s", "facilities", "t", "pinnedFacility", "u", "e", "selectedFacility", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "v", "c", "contentCategory", "Lh8/j;", "w", "w0", "priorityPassOffer", "x", "d", "requestId", "LM7/e;", "y", "t0", "conflictedReservations", "z", "x0", "isAvailableSubmit", "Lh8/l;", "A", "v0", "priorityPassBookOffers", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityPassScreenStore extends p283v8.h implements TicketSelectScreenStore, FacilitySelectScreenStore, FacilityDetailScreenStore {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PriorityPassTicketingResult> priorityPassBookOffers;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isInitialized;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<L7.N> selectedPark;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AttractionV2> pinnedAttraction;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PriorityPassTicket>> allTickets;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PriorityPassTicket>> tickets;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PriorityPassTicket>> selectedTickets;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PriorityPassTicket>> errorTickets;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<p246sa.l>> ticketDeleteTypes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<L7.K0>> ticketSpecificCategories;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FetchTicketGroupResult> fetchTicketGroupResult;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> scannedTicketNo;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<N8.c>> facilities;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final LiveData<N8.c> pinnedFacility;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final LiveData<N8.c> selectedFacility;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> contentCategory;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PriorityPassOffer> priorityPassOffer;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> requestId;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<M7.e>> conflictedReservations;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isAvailableSubmit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriorityPassScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.isInitialized = p311xa.D.a(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42292a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42293j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42294k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42293j = obj;
                        this.f42294k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42292a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42294k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42294k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42293j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42294k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42292a;
                        if (obj instanceof p309x8.a.C0569a) {
                            anonymousClass1.f42294k = 1;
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
        }, this, Boolean.FALSE, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PriorityPassScreenStore.z0((Boolean) obj, (p309x8.a.C0569a) obj2));
            }
        });
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42257a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42258j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42259k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42258j = obj;
                        this.f42259k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42257a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42259k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42259k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42258j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42259k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42257a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f42259k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.K0(i10, (p309x8.a.Initialized) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42262a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedPark$lambda$3$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42263j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42264k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42263j = obj;
                        this.f42264k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42262a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42264k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42264k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42263j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42264k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42262a;
                        if (obj instanceof p309x8.a.ParkSelected) {
                            anonymousClass1.f42264k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.L0(i10, (p309x8.a.ParkSelected) obj);
            }
        });
        this.selectedPark = i10;
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.pinnedAttraction = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42297a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42298j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42299k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42298j = obj;
                        this.f42299k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42297a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42299k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42299k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42298j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42299k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42297a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f42299k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PriorityPassScreenStore.A0((AttractionV2) obj, (p309x8.a.Initialized) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i11 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42202a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$allTickets$lambda$6$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42203j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42204k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42203j = obj;
                        this.f42204k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42202a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42204k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42204k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42203j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42204k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42202a;
                        if (obj instanceof p309x8.a.TicketsLoaded) {
                            anonymousClass1.f42204k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.k0(i11, (p309x8.a.TicketsLoaded) obj);
            }
        });
        this.allTickets = i11;
        final jp.tokyodisneyresort.portalapp.utils.I0 i12 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i12.u(s0(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.Y0(i12, this, (List) obj);
            }
        });
        i12.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.X0(i12, this, (L7.N) obj);
            }
        });
        this.tickets = i12;
        final jp.tokyodisneyresort.portalapp.utils.I0 i13 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42267a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42268j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42269k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42268j = obj;
                        this.f42269k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42267a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42269k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42269k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42268j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42269k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42267a;
                        if (obj instanceof p309x8.a.TicketSelected) {
                            anonymousClass1.f42269k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.M0(i13, (p309x8.a.TicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42272a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42273j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42274k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42273j = obj;
                        this.f42274k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42272a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42274k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42274k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42273j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42274k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42272a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f42274k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.N0(this.f41225a, i13, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42277a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$3$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42278j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42279k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42278j = obj;
                        this.f42279k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42277a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42279k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42279k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42278j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42279k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42277a;
                        if (obj instanceof x8.a.g) {
                            anonymousClass1.f42279k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.O0(i13, this, (x8.a.g) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42282a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$4$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42283j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42284k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42283j = obj;
                        this.f42284k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42282a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42284k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42284k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42283j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42284k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42282a;
                        if (obj instanceof x8.a.f) {
                            anonymousClass1.f42284k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.P0(i13, (x8.a.f) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42287a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$selectedTickets$lambda$26$$inlined$subscribe$5$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42288j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42289k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42288j = obj;
                        this.f42289k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42287a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42289k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42289k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42288j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42289k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42287a;
                        if (obj instanceof p309x8.a.C0569a) {
                            anonymousClass1.f42289k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.Q0(i13, this, (p309x8.a.C0569a) obj);
            }
        });
        i13.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.R0(i13, (L7.N) obj);
            }
        });
        i13.u(p(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.S0(i13, this, (List) obj);
            }
        });
        this.selectedTickets = i13;
        final jp.tokyodisneyresort.portalapp.utils.I0 i14 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i14.u(p(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.o0(this.f42384a, i14, (List) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        i14.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$errorTickets$lambda$32$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$errorTickets$lambda$32$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42217a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$errorTickets$lambda$32$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$errorTickets$lambda$32$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42218j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42219k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42218j = obj;
                        this.f42219k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42217a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42219k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42219k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42218j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42219k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42217a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f42219k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.p0(this.f42629a, i14, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        this.errorTickets = i14;
        final jp.tokyodisneyresort.portalapp.utils.I0 i15 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD12 = dispatcher.d();
        i15.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42332a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42333j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42334k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42333j = obj;
                        this.f42334k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42332a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42334k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42334k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42333j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42334k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42332a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f42334k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.T0(i15, (p309x8.a.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD13 = dispatcher.d();
        i15.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42337a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketDeleteTypes$lambda$35$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42338j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42339k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42338j = obj;
                        this.f42339k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42337a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42339k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42339k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42338j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42339k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42337a;
                        if (obj instanceof x8.a.h) {
                            anonymousClass1.f42339k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.U7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.U0(i15, (x8.a.h) obj);
            }
        });
        this.ticketDeleteTypes = i15;
        final jp.tokyodisneyresort.portalapp.utils.I0 i16 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD14 = dispatcher.d();
        i16.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42342a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42343j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42344k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42343j = obj;
                        this.f42344k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42342a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42344k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42344k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42343j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42344k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42342a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f42344k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.V0(i16, (p309x8.a.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD15 = dispatcher.d();
        i16.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42347a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$ticketSpecificCategories$lambda$38$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42348j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42349k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42348j = obj;
                        this.f42349k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42347a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42349k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42349k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42348j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42349k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42347a;
                        if (obj instanceof x8.a.k) {
                            anonymousClass1.f42349k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.W0(i16, (x8.a.k) obj);
            }
        });
        this.ticketSpecificCategories = i16;
        final p012ab.t<p283v8.a> tVarD16 = dispatcher.d();
        this.fetchTicketGroupResult = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42302a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$3$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42303j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42304k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42303j = obj;
                        this.f42304k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42302a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42304k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42304k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42303j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42304k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42302a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f42304k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PriorityPassScreenStore.r0((FetchTicketGroupResult) obj, (p309x8.a.TicketsFetched) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i17 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD17 = dispatcher.d();
        i17.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42247a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42248j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42249k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42248j = obj;
                        this.f42249k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42247a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42249k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42249k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42248j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42249k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42247a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f42249k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.H0(i17, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD18 = dispatcher.d();
        i17.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42252a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$scannedTicketNo$lambda$42$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42253j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42254k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42253j = obj;
                        this.f42254k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42252a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42254k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42254k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42253j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42254k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42252a;
                        if (obj instanceof x8.a.d) {
                            anonymousClass1.f42254k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.I0(i17, (x8.a.d) obj);
            }
        });
        this.scannedTicketNo = i17;
        final jp.tokyodisneyresort.portalapp.utils.I0 i18 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD19 = dispatcher.d();
        i18.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$facilities$lambda$46$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$facilities$lambda$46$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42222a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$facilities$lambda$46$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$facilities$lambda$46$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42223j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42224k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42223j = obj;
                        this.f42224k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42222a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42224k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42224k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42223j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42224k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42222a;
                        if (obj instanceof p335z8.X.FacilitiesRequested) {
                            anonymousClass1.f42224k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.q0(i18, this, (p335z8.X.FacilitiesRequested) obj);
            }
        });
        this.facilities = i18;
        final p012ab.t<p283v8.a> tVarD20 = dispatcher.d();
        this.pinnedFacility = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42307a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$4$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42308j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42309k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42308j = obj;
                        this.f42309k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42307a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42309k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42309k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42308j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42309k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42307a;
                        if (obj instanceof p335z8.X.FacilitiesRequested) {
                            anonymousClass1.f42309k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PriorityPassScreenStore.B0(this.f43128a, (N8.c) obj, (p335z8.X.FacilitiesRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD21 = dispatcher.d();
        this.selectedFacility = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42312a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$5$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42313j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42314k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42313j = obj;
                        this.f42314k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42312a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42314k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42314k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42313j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42314k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42312a;
                        if (obj instanceof p335z8.X.FacilitySelected) {
                            anonymousClass1.f42314k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PriorityPassScreenStore.J0((N8.c) obj, (p335z8.X.FacilitySelected) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD22 = dispatcher.d();
        this.contentCategory = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42317a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$6$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42318j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42319k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42318j = obj;
                        this.f42319k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42317a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42319k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42319k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42318j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42319k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42317a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f42319k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PriorityPassScreenStore.n0((jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj, (p309x8.a.Initialized) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i19 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD23 = dispatcher.d();
        i19.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42227a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42228j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42229k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42228j = obj;
                        this.f42229k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42227a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42229k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42229k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42228j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42229k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42227a;
                        if (obj instanceof p335z8.X.PriorityPassOffered) {
                            anonymousClass1.f42229k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.D0(i19, (p335z8.X.PriorityPassOffered) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD24 = dispatcher.d();
        i19.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42232a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$priorityPassOffer$lambda$53$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42233j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42234k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42233j = obj;
                        this.f42234k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42232a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42234k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42234k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42233j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42234k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42232a;
                        if (obj instanceof z8.X.f) {
                            anonymousClass1.f42234k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.E0(i19, (z8.X.f) obj);
            }
        });
        this.priorityPassOffer = i19;
        final jp.tokyodisneyresort.portalapp.utils.I0 i20 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD25 = dispatcher.d();
        i20.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42237a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42238j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42239k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42238j = obj;
                        this.f42239k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42237a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42239k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42239k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42238j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42239k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42237a;
                        if (obj instanceof p335z8.X.FacilitiesRequested) {
                            anonymousClass1.f42239k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.F0(i20, (p335z8.X.FacilitiesRequested) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD26 = dispatcher.d();
        i20.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42242a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$requestId$lambda$56$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42243j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42244k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42243j = obj;
                        this.f42244k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42242a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42244k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42244k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42243j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42244k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42242a;
                        if (obj instanceof z8.X.f) {
                            anonymousClass1.f42244k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.G0(i20, (z8.X.f) obj);
            }
        });
        this.requestId = i20;
        final jp.tokyodisneyresort.portalapp.utils.I0 i21 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD27 = dispatcher.d();
        i21.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42207a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$1$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42208j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42209k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42208j = obj;
                        this.f42209k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42207a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42209k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42209k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42208j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42209k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42207a;
                        if (obj instanceof p335z8.X.ConflictChecked) {
                            anonymousClass1.f42209k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.l0(i21, (p335z8.X.ConflictChecked) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD28 = dispatcher.d();
        i21.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42212a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$conflictedReservations$lambda$59$$inlined$subscribe$2$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42213j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42214k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42213j = obj;
                        this.f42214k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42212a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42214k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42214k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42213j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42214k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42212a;
                        if (obj instanceof z8.X.c) {
                            anonymousClass1.f42214k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E7
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassScreenStore.m0(i21, (z8.X.c) obj);
            }
        });
        this.conflictedReservations = i21;
        final p012ab.t<p283v8.a> tVarD29 = dispatcher.d();
        this.isAvailableSubmit = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42322a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$7$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42323j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42324k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42323j = obj;
                        this.f42324k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42322a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42324k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42324k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42323j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42324k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42322a;
                        if (obj instanceof p335z8.X.AvailableSubmitUpdated) {
                            anonymousClass1.f42324k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PriorityPassScreenStore.y0((Boolean) obj, (p335z8.X.AvailableSubmitUpdated) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD30 = dispatcher.d();
        this.priorityPassBookOffers = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42327a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$special$$inlined$subscribe$8$2", f = "PriorityPassScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42328j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42329k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42328j = obj;
                        this.f42329k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42327a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42329k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42329k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42328j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42329k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42327a;
                        if (obj instanceof p335z8.X.PriorityPassTicketingConfirmed) {
                            anonymousClass1.f42329k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G7
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PriorityPassScreenStore.C0((PriorityPassTicketingResult) obj, (p335z8.X.PriorityPassTicketingConfirmed) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttractionV2 A0(AttractionV2 attractionV2, p309x8.a.Initialized action) {
        C4448t.f(action, "action");
        return action.getAttraction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N8.c B0(PriorityPassScreenStore priorityPassScreenStore, N8.c cVar, p335z8.X.FacilitiesRequested action) {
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
                strA4 = ((N8.c) next).getFacility().a4();
                attractionV2E = priorityPassScreenStore.u0().e();
            }
            return (N8.c) obj;
        } while (!C4448t.a(strA4, attractionV2E != null ? attractionV2E.a4() : null));
        obj = next;
        return (N8.c) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PriorityPassTicketingResult C0(PriorityPassTicketingResult priorityPassTicketingResult, p335z8.X.PriorityPassTicketingConfirmed action) {
        C4448t.f(action, "action");
        return new PriorityPassTicketingResult(action.getStandard(), action.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G D0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.X.PriorityPassOffered it) {
        C4448t.f(it, "it");
        i10.p(it.getOffer());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G E0(jp.tokyodisneyresort.portalapp.utils.I0 i10, z8.X.f it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G F0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.X.FacilitiesRequested it) {
        C4448t.f(it, "it");
        i10.p(it.getRequestId());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G G0(jp.tokyodisneyresort.portalapp.utils.I0 i10, z8.X.f it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G H0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected it) {
        C4448t.f(it, "it");
        i10.p(it.getEncryptTicketNo());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.d it) {
        C4448t.f(it, "it");
        i10.p("");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N8.c J0(N8.c cVar, p335z8.X.FacilitySelected action) {
        C4448t.f(action, "action");
        return action.getFacility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G K0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.Initialized it) {
        C4448t.f(it, "it");
        i10.p(it.getParkType() == L7.N.TDR ? L7.N.TDL : it.getParkType());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G L0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ParkSelected it) {
        C4448t.f(it, "it");
        if (i10.e() != it.getParkType()) {
            i10.p(it.getParkType());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G M0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketSelected it) {
        List listE1;
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list == null || (listE1 = C4423q.e1(list)) == null) {
            listE1 = null;
        } else if (it.getTicket() instanceof PriorityPassTicket) {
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
    public static final p337za.G N0(PriorityPassScreenStore priorityPassScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected action) {
        Object next;
        L7.N nE;
        C4448t.f(action, "action");
        List<PriorityPassTicket> listE = priorityPassScreenStore.p().e();
        if (listE != null) {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((PriorityPassTicket) next).getTicket().Fn(), action.getEncryptTicketNo()));
            PriorityPassTicket priorityPassTicket = (PriorityPassTicket) next;
            if (priorityPassTicket != null) {
                AttractionV2 attractionV2E = priorityPassScreenStore.u0().e();
                if (attractionV2E == null || (nE = attractionV2E.getParkType()) == null) {
                    nE = priorityPassScreenStore.j().e();
                }
                if (nE == priorityPassScreenStore.j().e()) {
                    List list = (List) i10.e();
                    List listE1 = list != null ? C4423q.e1(list) : null;
                    if (listE1 != null) {
                        listE1.add(priorityPassTicket);
                    }
                    i10.p(listE1);
                }
                return p337za.G.f62060a;
            }
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G O0(jp.tokyodisneyresort.portalapp.utils.I0 i10, PriorityPassScreenStore priorityPassScreenStore, x8.a.g it) {
        Collection collectionK;
        C4448t.f(it, "it");
        List<PriorityPassTicket> listE = priorityPassScreenStore.p().e();
        if (listE != null) {
            collectionK = new ArrayList();
            for (Object obj : listE) {
                PriorityPassTicket priorityPassTicket = (PriorityPassTicket) obj;
                List<PriorityPassTicket> listE2 = priorityPassScreenStore.k().e();
                if (listE2 != null && !listE2.contains(priorityPassTicket)) {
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
    public static final p337za.G P0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.f it) {
        C4448t.f(it, "it");
        i10.p(C4423q.k());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Q0(jp.tokyodisneyresort.portalapp.utils.I0 i10, PriorityPassScreenStore priorityPassScreenStore, p309x8.a.C0569a it) {
        ArrayList arrayList;
        TicketInfoV7 ticketInfoV7Hn;
        List<PriorityPassTicket> listE;
        C4448t.f(it, "it");
        List<String> listJ = p230r7.g.f51057a.J();
        List<PriorityPassTicket> listE2 = priorityPassScreenStore.p().e();
        if (listE2 != null) {
            arrayList = new ArrayList();
            for (Object obj : listE2) {
                PriorityPassTicket priorityPassTicket = (PriorityPassTicket) obj;
                if (listJ.contains(priorityPassTicket.getTicket().Fn()) && (ticketInfoV7Hn = priorityPassTicket.getTicket().Hn()) != null && p311xa.g1.E(ticketInfoV7Hn, priorityPassScreenStore.j().e()) && (listE = priorityPassScreenStore.k().e()) != null && !listE.contains(priorityPassTicket)) {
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
    public static final p337za.G R0(jp.tokyodisneyresort.portalapp.utils.I0 i10, L7.N it) {
        C4448t.f(it, "it");
        i10.p(C4423q.k());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G S0(jp.tokyodisneyresort.portalapp.utils.I0 i10, PriorityPassScreenStore priorityPassScreenStore, List it) {
        Collection collectionK;
        C4448t.f(it, "it");
        List<PriorityPassTicket> list = (List) i10.e();
        if (list != null) {
            collectionK = new ArrayList();
            for (PriorityPassTicket priorityPassTicket : list) {
                List<PriorityPassTicket> listE = priorityPassScreenStore.p().e();
                Object obj = null;
                if (listE != null) {
                    for (Object obj2 : listE) {
                        if (C4448t.a(priorityPassTicket.getTicket(), ((PriorityPassTicket) obj2).getTicket())) {
                            obj = obj2;
                            break;
                        }
                    }
                    obj = (PriorityPassTicket) obj;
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
    public static final p337za.G T0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsFetched it) {
        C4448t.f(it, "it");
        i10.p(it.b());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G U0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.h it) {
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list != null && (!list.isEmpty())) {
            i10.p(C4423q.k());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G V0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsFetched it) {
        C4448t.f(it, "it");
        i10.p(it.c());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G W0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.k it) {
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list != null && (!list.isEmpty())) {
            i10.p(C4423q.k());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G X0(jp.tokyodisneyresort.portalapp.utils.I0 i10, PriorityPassScreenStore priorityPassScreenStore, L7.N parkType) {
        Collection collectionK;
        C4448t.f(parkType, "parkType");
        List<PriorityPassTicket> listE = priorityPassScreenStore.s0().e();
        if (listE != null) {
            collectionK = new ArrayList();
            for (Object obj : listE) {
                TicketInfoV7 ticketInfoV7Hn = ((PriorityPassTicket) obj).getTicket().Hn();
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
    public static final p337za.G Y0(jp.tokyodisneyresort.portalapp.utils.I0 i10, PriorityPassScreenStore priorityPassScreenStore, List priorityPassTickets) {
        C4448t.f(priorityPassTickets, "priorityPassTickets");
        ArrayList arrayList = new ArrayList();
        for (Object obj : priorityPassTickets) {
            TicketInfoV7 ticketInfoV7Hn = ((PriorityPassTicket) obj).getTicket().Hn();
            if (ticketInfoV7Hn != null && p311xa.g1.E(ticketInfoV7Hn, priorityPassScreenStore.j().e())) {
                arrayList.add(obj);
            }
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G k0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsLoaded it) {
        C4448t.f(it, "it");
        List<InterfaceC4805a> listA = it.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof PriorityPassTicket) {
                arrayList.add(obj);
            }
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G l0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.X.ConflictChecked it) {
        C4448t.f(it, "it");
        i10.p(it.a());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G m0(jp.tokyodisneyresort.portalapp.utils.I0 i10, z8.X.c it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b n0(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, p309x8.a.Initialized action) {
        C4448t.f(action, "action");
        return action.getCategoryType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G o0(PriorityPassScreenStore priorityPassScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, List it) {
        L7.N nE;
        C4448t.f(it, "it");
        AttractionV2 attractionV2E = priorityPassScreenStore.u0().e();
        if (attractionV2E == null || (nE = attractionV2E.getParkType()) == null) {
            nE = priorityPassScreenStore.j().e();
        }
        if (nE == priorityPassScreenStore.j().e()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : it) {
                PriorityPassTicket priorityPassTicket = (PriorityPassTicket) obj;
                if (!priorityPassTicket.i(priorityPassScreenStore.j().e()) ? true : priorityPassTicket.c(priorityPassScreenStore.j().e())) {
                    arrayList.add(obj);
                }
            }
            it = arrayList;
        }
        i10.p(it);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G p0(PriorityPassScreenStore priorityPassScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected action) {
        Object next;
        L7.N nE;
        C4448t.f(action, "action");
        List<PriorityPassTicket> listE = priorityPassScreenStore.p().e();
        if (listE != null) {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((PriorityPassTicket) next).getTicket().Fn(), action.getEncryptTicketNo()));
            PriorityPassTicket priorityPassTicket = (PriorityPassTicket) next;
            if (priorityPassTicket != null) {
                AttractionV2 attractionV2E = priorityPassScreenStore.u0().e();
                if (attractionV2E == null || (nE = attractionV2E.getParkType()) == null) {
                    nE = priorityPassScreenStore.j().e();
                }
                if (nE != priorityPassScreenStore.j().e()) {
                    List list = (List) i10.e();
                    List listE1 = list != null ? C4423q.e1(list) : null;
                    if (listE1 != null) {
                        listE1.add(priorityPassTicket);
                    }
                    i10.p(listE1);
                }
                return p337za.G.f62060a;
            }
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G q0(jp.tokyodisneyresort.portalapp.utils.I0 i10, PriorityPassScreenStore priorityPassScreenStore, p335z8.X.FacilitiesRequested facilitiesRequested) {
        C4448t.f(facilitiesRequested, "facilitiesRequested");
        List<N8.c> listA = facilitiesRequested.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (!C4448t.a(((N8.c) obj).getFacility(), priorityPassScreenStore.u0().e())) {
                arrayList.add(obj);
            }
        }
        i10.p(C4423q.T0(arrayList, new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore$facilities$lambda$46$lambda$45$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(Long.valueOf(((N8.c) t10).getFacility().U9()), Long.valueOf(((N8.c) t11).getFacility().U9()));
            }
        }));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FetchTicketGroupResult r0(FetchTicketGroupResult fetchTicketGroupResult, p309x8.a.TicketsFetched action) {
        C4448t.f(action, "action");
        return new FetchTicketGroupResult(action.getActionErrorInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y0(Boolean bool, p335z8.X.AvailableSubmitUpdated action) {
        C4448t.f(action, "action");
        return action.getEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(Boolean bool, p309x8.a.C0569a c0569a) {
        C4448t.f(c0569a, "<unused var>");
        return true;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<PriorityPassTicket>> b() {
        return this.selectedTickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore, jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore, jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore
    public LiveData<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> c() {
        return this.contentCategory;
    }

    public final LiveData<String> d() {
        return this.requestId;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore, jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore
    public LiveData<N8.c> e() {
        return this.selectedFacility;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<p246sa.l>> g() {
        return this.ticketDeleteTypes;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore
    public LiveData<N8.c> i() {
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
    public LiveData<List<PriorityPassTicket>> k() {
        return this.errorTickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore
    public LiveData<List<N8.c>> l() {
        return this.facilities;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<FetchTicketGroupResult> m() {
        return this.fetchTicketGroupResult;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<String> o() {
        return this.scannedTicketNo;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<PriorityPassTicket>> p() {
        return this.tickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<L7.K0>> q() {
        return this.ticketSpecificCategories;
    }

    public LiveData<List<PriorityPassTicket>> s0() {
        return this.allTickets;
    }

    public final LiveData<List<M7.e>> t0() {
        return this.conflictedReservations;
    }

    public LiveData<AttractionV2> u0() {
        return this.pinnedAttraction;
    }

    public final LiveData<PriorityPassTicketingResult> v0() {
        return this.priorityPassBookOffers;
    }

    public final LiveData<PriorityPassOffer> w0() {
        return this.priorityPassOffer;
    }

    public final LiveData<Boolean> x0() {
        return this.isAvailableSubmit;
    }
}
