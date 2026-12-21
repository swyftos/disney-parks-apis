package jp.tokyodisneyresort.portalapp.flux.stores;

import O8.FetchTicketGroupResult;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import p009a8.MobileOrderTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;

/* JADX INFO: compiled from: MobileOrderTicketSelectScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR&\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0013\u0010\fR&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR&\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\fR&\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0015\u0010\fR&\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00110\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001f\u0010\fR&\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00110\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\fR \u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u001b\u0010\fR \u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b\"\u0010\f¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderTicketSelectScreenStore;", "Lv8/h;", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "", "h", "Landroidx/lifecycle/LiveData;", "isInitialized", "()Landroidx/lifecycle/LiveData;", "LL7/N;", "i", "j", "selectedPark", "", "La8/j;", "Y", "allTickets", "k", "p", "tickets", "l", "b", "selectedTickets", "m", "errorTickets", "Lsa/l;", "n", "g", "ticketDeleteTypes", "LL7/K0;", "o", "q", "ticketSpecificCategories", "LO8/a;", "fetchTicketGroupResult", "", "scannedTicketNo", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MobileOrderTicketSelectScreenStore extends p283v8.h implements TicketSelectScreenStore {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isInitialized;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<L7.N> selectedPark;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<MobileOrderTicket>> allTickets;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<MobileOrderTicket>> tickets;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<MobileOrderTicket>> selectedTickets;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<MobileOrderTicket>> errorTickets;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<p246sa.l>> ticketDeleteTypes;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<L7.K0>> ticketSpecificCategories;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FetchTicketGroupResult> fetchTicketGroupResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> scannedTicketNo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileOrderTicketSelectScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.isInitialized = p311xa.D.a(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41183a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$1$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41184j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41185k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41184j = obj;
                        this.f41185k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41183a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41185k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41185k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41184j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41185k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41183a;
                        if (obj instanceof p309x8.a.C0569a) {
                            anonymousClass1.f41185k = 1;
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
        }, this, Boolean.FALSE, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J2
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(MobileOrderTicketSelectScreenStore.Z((Boolean) obj, (p309x8.a.C0569a) obj2));
            }
        });
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedPark$lambda$2$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedPark$lambda$2$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41153a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedPark$lambda$2$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedPark$lambda$2$$inlined$subscribe$1$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41154j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41155k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41154j = obj;
                        this.f41155k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41153a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41155k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41155k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41154j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41155k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41153a;
                        if (obj instanceof p309x8.a.Initialized) {
                            anonymousClass1.f41155k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.c0(i10, (p309x8.a.Initialized) obj);
            }
        });
        this.selectedPark = i10;
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.allTickets = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41188a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$2$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41189j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41190k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41189j = obj;
                        this.f41190k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41188a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41190k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41190k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41189j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41190k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41188a;
                        if (obj instanceof p309x8.a.TicketsLoaded) {
                            anonymousClass1.f41190k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M2
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderTicketSelectScreenStore.V((List) obj, (p309x8.a.TicketsLoaded) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i11 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i11.u(Y(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.o0(i11, this, (List) obj);
            }
        });
        i11.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.p0(i11, this, (L7.N) obj);
            }
        });
        this.tickets = i11;
        final jp.tokyodisneyresort.portalapp.utils.I0 i12 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41158a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$1$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41159j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41160k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41159j = obj;
                        this.f41160k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41158a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41160k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41160k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41159j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41160k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41158a;
                        if (obj instanceof p309x8.a.TicketSelected) {
                            anonymousClass1.f41160k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.d0(i12, (p309x8.a.TicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41163a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$2$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41164j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41165k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41164j = obj;
                        this.f41165k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41163a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41165k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41165k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41164j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41165k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41163a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f41165k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.e0(this.f42370a, i12, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41168a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$3$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41169j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41170k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41169j = obj;
                        this.f41170k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41168a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41170k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41170k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41169j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41170k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41168a;
                        if (obj instanceof x8.a.g) {
                            anonymousClass1.f41170k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.f0(i12, this, (x8.a.g) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41173a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$4$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41174j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41175k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41174j = obj;
                        this.f41175k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41173a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41175k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41175k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41174j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41175k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41173a;
                        if (obj instanceof x8.a.f) {
                            anonymousClass1.f41175k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.g0(i12, (x8.a.f) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41178a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$selectedTickets$lambda$23$$inlined$subscribe$5$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41179j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41180k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41179j = obj;
                        this.f41180k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41178a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41180k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41180k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41179j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41180k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41178a;
                        if (obj instanceof p309x8.a.C0569a) {
                            anonymousClass1.f41180k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.h0(i12, this, (p309x8.a.C0569a) obj);
            }
        });
        i12.u(j(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.U2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.i0(i12, (L7.N) obj);
            }
        });
        i12.u(p(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.j0(i12, this, (List) obj);
            }
        });
        this.selectedTickets = i12;
        final jp.tokyodisneyresort.portalapp.utils.I0 i13 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i13.u(p(), new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.W2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.W(i13, (List) obj);
            }
        });
        this.errorTickets = i13;
        final jp.tokyodisneyresort.portalapp.utils.I0 i14 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        i14.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41198a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$1$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41199j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41200k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41199j = obj;
                        this.f41200k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41198a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41200k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41200k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41199j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41200k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41198a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f41200k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.X2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.k0(i14, (p309x8.a.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        i14.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41203a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketDeleteTypes$lambda$29$$inlined$subscribe$2$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41204j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41205k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41204j = obj;
                        this.f41205k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41203a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41205k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41205k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41204j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41205k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41203a;
                        if (obj instanceof x8.a.h) {
                            anonymousClass1.f41205k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Y2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.l0(i14, (x8.a.h) obj);
            }
        });
        this.ticketDeleteTypes = i14;
        final jp.tokyodisneyresort.portalapp.utils.I0 i15 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        i15.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41208a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$1$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41209j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41210k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41209j = obj;
                        this.f41210k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41208a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41210k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41210k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41209j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41210k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41208a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f41210k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Z2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.m0(i15, (p309x8.a.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD12 = dispatcher.d();
        i15.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41213a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$ticketSpecificCategories$lambda$32$$inlined$subscribe$2$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41214j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41215k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41214j = obj;
                        this.f41215k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41213a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41215k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41215k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41214j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41215k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41213a;
                        if (obj instanceof x8.a.k) {
                            anonymousClass1.f41215k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.a3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.n0(i15, (x8.a.k) obj);
            }
        });
        this.ticketSpecificCategories = i15;
        final p012ab.t<p283v8.a> tVarD13 = dispatcher.d();
        this.fetchTicketGroupResult = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41193a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$special$$inlined$subscribe$3$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41194j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41195k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41194j = obj;
                        this.f41195k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41193a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41195k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41195k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41194j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41195k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41193a;
                        if (obj instanceof p309x8.a.TicketsFetched) {
                            anonymousClass1.f41195k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderTicketSelectScreenStore.X((FetchTicketGroupResult) obj, (p309x8.a.TicketsFetched) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i16 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD14 = dispatcher.d();
        i16.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41143a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$1$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41144j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41145k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41144j = obj;
                        this.f41145k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41143a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41145k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41145k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41144j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41145k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41143a;
                        if (obj instanceof p309x8.a.ScannedTicketSelected) {
                            anonymousClass1.f41145k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.a0(i16, (p309x8.a.ScannedTicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD15 = dispatcher.d();
        i16.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41148a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore$scannedTicketNo$lambda$36$$inlined$subscribe$2$2", f = "MobileOrderTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41149j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41150k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41149j = obj;
                        this.f41150k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41148a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41150k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41150k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41149j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41150k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41148a;
                        if (obj instanceof x8.a.d) {
                            anonymousClass1.f41150k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K2
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderTicketSelectScreenStore.b0(i16, (x8.a.d) obj);
            }
        });
        this.scannedTicketNo = i16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List V(List list, p309x8.a.TicketsLoaded action) {
        C4448t.f(action, "action");
        List<InterfaceC4805a> listA = action.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof MobileOrderTicket) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G W(jp.tokyodisneyresort.portalapp.utils.I0 i10, List mobileOrderTicket) {
        C4448t.f(mobileOrderTicket, "mobileOrderTicket");
        ArrayList arrayList = new ArrayList();
        for (Object obj : mobileOrderTicket) {
            if (!((MobileOrderTicket) obj).getCanIssue()) {
                arrayList.add(obj);
            }
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FetchTicketGroupResult X(FetchTicketGroupResult fetchTicketGroupResult, p309x8.a.TicketsFetched action) {
        C4448t.f(action, "action");
        return new FetchTicketGroupResult(action.getActionErrorInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z(Boolean bool, p309x8.a.C0569a c0569a) {
        C4448t.f(c0569a, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G a0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected it) {
        C4448t.f(it, "it");
        i10.p(it.getEncryptTicketNo());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G b0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.d it) {
        C4448t.f(it, "it");
        i10.p("");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G c0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.Initialized it) {
        C4448t.f(it, "it");
        i10.p(it.getParkType() == L7.N.TDR ? L7.N.TDL : it.getParkType());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketSelected it) {
        List listE1;
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list == null || (listE1 = C4423q.e1(list)) == null) {
            listE1 = null;
        } else if (it.getTicket() instanceof MobileOrderTicket) {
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
    public static final p337za.G e0(MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore, jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.ScannedTicketSelected action) {
        Object next;
        C4448t.f(action, "action");
        List<MobileOrderTicket> listE = mobileOrderTicketSelectScreenStore.p().e();
        if (listE != null) {
            Iterator<T> it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C4448t.a(((MobileOrderTicket) next).getTicket().Fn(), action.getEncryptTicketNo()));
            MobileOrderTicket mobileOrderTicket = (MobileOrderTicket) next;
            if (mobileOrderTicket != null) {
                List list = (List) i10.e();
                List listE1 = list != null ? C4423q.e1(list) : null;
                if (listE1 != null) {
                    listE1.add(mobileOrderTicket);
                }
                i10.p(listE1);
                return p337za.G.f62060a;
            }
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G f0(jp.tokyodisneyresort.portalapp.utils.I0 i10, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore, x8.a.g it) {
        Collection collectionK;
        C4448t.f(it, "it");
        List<MobileOrderTicket> listE = mobileOrderTicketSelectScreenStore.p().e();
        if (listE != null) {
            collectionK = new ArrayList();
            for (Object obj : listE) {
                MobileOrderTicket mobileOrderTicket = (MobileOrderTicket) obj;
                List<MobileOrderTicket> listE2 = mobileOrderTicketSelectScreenStore.k().e();
                if (listE2 != null && !listE2.contains(mobileOrderTicket)) {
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
    public static final p337za.G g0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.f it) {
        C4448t.f(it, "it");
        i10.p(C4423q.k());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G h0(jp.tokyodisneyresort.portalapp.utils.I0 i10, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore, p309x8.a.C0569a it) {
        ArrayList arrayList;
        TicketInfoV7 ticketInfoV7Hn;
        List<MobileOrderTicket> listE;
        C4448t.f(it, "it");
        List<String> listV = p230r7.g.f51057a.v();
        List<MobileOrderTicket> listE2 = mobileOrderTicketSelectScreenStore.p().e();
        if (listE2 != null) {
            arrayList = new ArrayList();
            for (Object obj : listE2) {
                MobileOrderTicket mobileOrderTicket = (MobileOrderTicket) obj;
                if (listV.contains(mobileOrderTicket.getTicket().Fn()) && (ticketInfoV7Hn = mobileOrderTicket.getTicket().Hn()) != null && p311xa.g1.E(ticketInfoV7Hn, mobileOrderTicketSelectScreenStore.j().e()) && (listE = mobileOrderTicketSelectScreenStore.k().e()) != null && !listE.contains(mobileOrderTicket)) {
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
    public static final p337za.G i0(jp.tokyodisneyresort.portalapp.utils.I0 i10, L7.N it) {
        C4448t.f(it, "it");
        i10.p(C4423q.k());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G j0(jp.tokyodisneyresort.portalapp.utils.I0 i10, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore, List it) {
        Collection collectionK;
        C4448t.f(it, "it");
        List<MobileOrderTicket> list = (List) i10.e();
        if (list != null) {
            collectionK = new ArrayList();
            for (MobileOrderTicket mobileOrderTicket : list) {
                List<MobileOrderTicket> listE = mobileOrderTicketSelectScreenStore.p().e();
                Object obj = null;
                if (listE != null) {
                    for (Object obj2 : listE) {
                        if (C4448t.a(mobileOrderTicket.getTicket(), ((MobileOrderTicket) obj2).getTicket())) {
                            obj = obj2;
                            break;
                        }
                    }
                    obj = (MobileOrderTicket) obj;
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
    public static final p337za.G k0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsFetched it) {
        C4448t.f(it, "it");
        i10.p(it.b());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G l0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.h it) {
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list != null && (!list.isEmpty())) {
            i10.p(C4423q.k());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G m0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p309x8.a.TicketsFetched it) {
        C4448t.f(it, "it");
        i10.p(it.c());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G n0(jp.tokyodisneyresort.portalapp.utils.I0 i10, x8.a.k it) {
        C4448t.f(it, "it");
        List list = (List) i10.e();
        if (list != null && (!list.isEmpty())) {
            i10.p(C4423q.k());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G o0(jp.tokyodisneyresort.portalapp.utils.I0 i10, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore, List it) {
        C4448t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            TicketInfoV7 ticketInfoV7Hn = ((MobileOrderTicket) obj).getTicket().Hn();
            if (ticketInfoV7Hn != null && p311xa.g1.E(ticketInfoV7Hn, mobileOrderTicketSelectScreenStore.j().e())) {
                arrayList.add(obj);
            }
        }
        i10.p(arrayList);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G p0(jp.tokyodisneyresort.portalapp.utils.I0 i10, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore, L7.N parkType) {
        Collection collectionK;
        C4448t.f(parkType, "parkType");
        List<MobileOrderTicket> listE = mobileOrderTicketSelectScreenStore.Y().e();
        if (listE != null) {
            collectionK = new ArrayList();
            for (Object obj : listE) {
                TicketInfoV7 ticketInfoV7Hn = ((MobileOrderTicket) obj).getTicket().Hn();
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

    public LiveData<List<MobileOrderTicket>> Y() {
        return this.allTickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<MobileOrderTicket>> b() {
        return this.selectedTickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<p246sa.l>> g() {
        return this.ticketDeleteTypes;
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
    public LiveData<List<MobileOrderTicket>> k() {
        return this.errorTickets;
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
    public LiveData<List<MobileOrderTicket>> p() {
        return this.tickets;
    }

    @Override // jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore
    public LiveData<List<L7.K0>> q() {
        return this.ticketSpecificCategories;
    }
}
