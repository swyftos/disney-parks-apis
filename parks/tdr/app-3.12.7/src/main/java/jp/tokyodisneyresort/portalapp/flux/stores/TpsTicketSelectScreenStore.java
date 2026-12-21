package jp.tokyodisneyresort.portalapp.flux.stores;

import O8.FetchTicketGroupResult;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TpsTicketSelectScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00060\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00060\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\r8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001c\u0010\u0011R#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001f\u0010\u0011R#\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b!\u0010\u0011R\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\r8\u0006¢\u0006\f\n\u0004\b\"\u0010\u000f\u001a\u0004\b#\u0010\u0011R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\r8\u0006¢\u0006\f\n\u0004\b&\u0010\u000f\u001a\u0004\b&\u0010\u0011R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\r8\u0006¢\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b)\u0010\u0011¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/TpsTicketSelectScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "LL7/N;", "parkType", "U", "(Ljava/util/List;LL7/N;)Ljava/util/List;", "Landroidx/lifecycle/LiveData;", "h", "Landroidx/lifecycle/LiveData;", "j", "()Landroidx/lifecycle/LiveData;", "selectedPark", "LL7/K0;", "i", "q", "ticketSpecificCategories", "Lsa/l;", "g", "ticketDeleteTypes", "LO8/a;", "k", "m", "fetchTicketGroupResult", "l", "getAllTickets", "allTickets", "p", "n", "T", "selectedTicket", "", "o", "scannedTicketNo", "", "V", "isReloading", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TpsTicketSelectScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<L7.N> selectedPark;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<L7.K0>> ticketSpecificCategories;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<p246sa.l>> ticketDeleteTypes;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FetchTicketGroupResult> fetchTicketGroupResult;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> allTickets;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> tickets;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TicketGroupTicketV3> selectedTicket;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> scannedTicketNo;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isReloading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TpsTicketSelectScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42776a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$1$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42777j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42778k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42777j = obj;
                        this.f42778k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42776a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42778k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42778k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42777j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42778k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42776a;
                        if (obj instanceof p335z8.f0.ParkSelected) {
                            anonymousClass1.f42778k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.a0(i10, (p335z8.f0.ParkSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42781a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$2$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42782j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42783k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42782j = obj;
                        this.f42783k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42781a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42783k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42783k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42782j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42783k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42781a;
                        if (obj instanceof p335z8.f0.TicketsFetched) {
                            anonymousClass1.f42783k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.b0(i10, (p335z8.f0.TicketsFetched) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42786a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedPark$lambda$5$$inlined$subscribe$3$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42787j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42788k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42787j = obj;
                        this.f42788k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42786a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42788k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42788k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42787j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42788k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42786a;
                        if (obj instanceof z8.f0.e) {
                            anonymousClass1.f42788k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.c0(i10, this, (z8.f0.e) obj);
            }
        });
        this.selectedPark = i10;
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.ticketSpecificCategories = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42806a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$1$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42807j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42808k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42807j = obj;
                        this.f42808k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42806a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42808k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42808k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42807j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42808k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42806a;
                        if (obj instanceof p335z8.f0.TicketsFetched) {
                            anonymousClass1.f42808k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsTicketSelectScreenStore.h0((List) obj, (p335z8.f0.TicketsFetched) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.ticketDeleteTypes = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42811a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$2$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42812j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42813k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42812j = obj;
                        this.f42813k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42811a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42813k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42813k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42812j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42813k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42811a;
                        if (obj instanceof p335z8.f0.TicketsFetched) {
                            anonymousClass1.f42813k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsTicketSelectScreenStore.g0((List) obj, (p335z8.f0.TicketsFetched) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.fetchTicketGroupResult = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42816a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$3$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42817j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42818k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42817j = obj;
                        this.f42818k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42816a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42818k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42818k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42817j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42818k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42816a;
                        if (obj instanceof p335z8.f0.TicketsFetched) {
                            anonymousClass1.f42818k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsTicketSelectScreenStore.S((FetchTicketGroupResult) obj, (p335z8.f0.TicketsFetched) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        LiveData<List<TicketGroupTicketV3>> liveDataB = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42821a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$4$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42822j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42823k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42822j = obj;
                        this.f42823k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42821a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42823k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42823k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42822j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42823k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42821a;
                        if (obj instanceof p335z8.f0.TicketsLoaded) {
                            anonymousClass1.f42823k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsTicketSelectScreenStore.R((List) obj, (p335z8.f0.TicketsLoaded) obj2);
            }
        }, 2, null);
        this.allTickets = liveDataB;
        final jp.tokyodisneyresort.portalapp.utils.I0 i11 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i11.u(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.i0(i11, this, (List) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        i11.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$tickets$lambda$12$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$tickets$lambda$12$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42831a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$tickets$lambda$12$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$tickets$lambda$12$$inlined$subscribe$1$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42832j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42833k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42832j = obj;
                        this.f42833k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42831a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42833k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42833k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42832j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42833k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42831a;
                        if (obj instanceof p335z8.f0.ParkSelected) {
                            anonymousClass1.f42833k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.j0(i11, this, (p335z8.f0.ParkSelected) obj);
            }
        });
        this.tickets = i11;
        final jp.tokyodisneyresort.portalapp.utils.I0 i12 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42791a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$1$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42792j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42793k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42792j = obj;
                        this.f42793k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42791a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42793k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42793k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42792j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42793k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42791a;
                        if (obj instanceof p335z8.f0.TicketSelected) {
                            anonymousClass1.f42793k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.d0(i12, (p335z8.f0.TicketSelected) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42796a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$2$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42797j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42798k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42797j = obj;
                        this.f42798k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42796a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42798k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42798k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42797j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42798k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42796a;
                        if (obj instanceof z8.f0.a) {
                            anonymousClass1.f42798k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.e0(i12, this, (z8.f0.a) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        i12.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42801a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$selectedTicket$lambda$18$$inlined$subscribe$3$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42802j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42803k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42802j = obj;
                        this.f42803k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42801a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42803k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42803k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42802j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42803k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42801a;
                        if (obj instanceof z8.f0.e) {
                            anonymousClass1.f42803k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.f0(i12, this, (z8.f0.e) obj);
            }
        });
        this.selectedTicket = i12;
        final p012ab.t<p283v8.a> tVarD12 = dispatcher.d();
        this.scannedTicketNo = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42826a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$special$$inlined$subscribe$5$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42827j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42828k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42827j = obj;
                        this.f42828k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42826a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42828k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42828k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42827j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42828k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42826a;
                        if (obj instanceof p335z8.f0.ScannedTicketNumberUpdated) {
                            anonymousClass1.f42828k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C9
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TpsTicketSelectScreenStore.Z((String) obj, (p335z8.f0.ScannedTicketNumberUpdated) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i13 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        i13.u(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.W(i13, (List) obj);
            }
        });
        i13.u(i11, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.X(i13, (List) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD13 = dispatcher.d();
        i13.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$isReloading$lambda$23$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$isReloading$lambda$23$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f42771a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$isReloading$lambda$23$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore$isReloading$lambda$23$$inlined$subscribe$1$2", f = "TpsTicketSelectScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f42772j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f42773k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f42772j = obj;
                        this.f42773k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f42771a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f42773k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f42773k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f42772j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f42773k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f42771a;
                        if (obj instanceof p335z8.f0.Reloaded) {
                            anonymousClass1.f42773k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F9
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TpsTicketSelectScreenStore.Y(i13, (p335z8.f0.Reloaded) obj);
            }
        });
        this.isReloading = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List R(List list, p335z8.f0.TicketsLoaded action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FetchTicketGroupResult S(FetchTicketGroupResult fetchTicketGroupResult, p335z8.f0.TicketsFetched action) {
        C4448t.f(action, "action");
        return new FetchTicketGroupResult(action.getActionErrorInfo());
    }

    private final List<TicketGroupTicketV3> U(List<? extends TicketGroupTicketV3> tickets, L7.N parkType) {
        if (tickets == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : tickets) {
            TicketInfoV7 ticketInfoV7Hn = ((TicketGroupTicketV3) obj).Hn();
            if (ticketInfoV7Hn != null && p311xa.g1.E(ticketInfoV7Hn, parkType)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G W(jp.tokyodisneyresort.portalapp.utils.I0 i10, List it) {
        C4448t.f(it, "it");
        i10.p(Boolean.FALSE);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G X(jp.tokyodisneyresort.portalapp.utils.I0 i10, List it) {
        C4448t.f(it, "it");
        i10.p(Boolean.FALSE);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Y(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.f0.Reloaded it) {
        C4448t.f(it, "it");
        i10.p(Boolean.valueOf(it.getRefreshing()));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z(String str, p335z8.f0.ScannedTicketNumberUpdated action) {
        C4448t.f(action, "action");
        return action.getScannedTicketNo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G a0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.f0.ParkSelected it) {
        C4448t.f(it, "it");
        if (i10.e() != it.getParkType()) {
            i10.p(it.getParkType());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G b0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.f0.TicketsFetched it) {
        C4448t.f(it, "it");
        if (i10.e() != it.getSelectedPark()) {
            i10.p(it.getSelectedPark());
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p337za.G c0(jp.tokyodisneyresort.portalapp.utils.I0 i10, TpsTicketSelectScreenStore tpsTicketSelectScreenStore, z8.f0.e it) {
        L7.N n10;
        Object next;
        TicketInfoV7 ticketInfoV7Hn;
        C4448t.f(it, "it");
        List<TicketGroupTicketV3> listE = tpsTicketSelectScreenStore.allTickets.e();
        if (listE != null) {
            Iterator<T> it2 = listE.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!C4448t.a(((TicketGroupTicketV3) next).Fn(), tpsTicketSelectScreenStore.scannedTicketNo.e()));
            TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) next;
            if (ticketGroupTicketV3 == null || (ticketInfoV7Hn = ticketGroupTicketV3.Hn()) == null) {
                n10 = (L7.N) i10.e();
            } else {
                if (p311xa.g1.F(ticketInfoV7Hn) && p311xa.g1.G(ticketInfoV7Hn)) {
                    n10 = (L7.N) i10.e();
                } else if (p311xa.g1.F(ticketInfoV7Hn)) {
                    n10 = L7.N.TDL;
                } else {
                    n10 = p311xa.g1.G(ticketInfoV7Hn) ? L7.N.TDS : (L7.N) i10.e();
                }
                if (n10 == null) {
                    n10 = (L7.N) i10.e();
                }
            }
        } else {
            n10 = (L7.N) i10.e();
        }
        i10.p(n10);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.f0.TicketSelected it) {
        C4448t.f(it, "it");
        i10.p(it.getSelectedTicket());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G e0(jp.tokyodisneyresort.portalapp.utils.I0 i10, TpsTicketSelectScreenStore tpsTicketSelectScreenStore, z8.f0.a it) {
        C4448t.f(it, "it");
        List<TicketGroupTicketV3> listE = tpsTicketSelectScreenStore.tickets.e();
        Object obj = null;
        if (listE != null) {
            for (Object obj2 : listE) {
                if (C4448t.a(((TicketGroupTicketV3) obj2).Fn(), p230r7.g.f51057a.a0())) {
                    obj = obj2;
                    break;
                }
            }
            obj = (TicketGroupTicketV3) obj;
        }
        i10.p(obj);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G f0(jp.tokyodisneyresort.portalapp.utils.I0 i10, TpsTicketSelectScreenStore tpsTicketSelectScreenStore, z8.f0.e it) {
        C4448t.f(it, "it");
        List<TicketGroupTicketV3> listE = tpsTicketSelectScreenStore.allTickets.e();
        Object obj = null;
        if (listE != null) {
            for (Object obj2 : listE) {
                if (C4448t.a(((TicketGroupTicketV3) obj2).Fn(), tpsTicketSelectScreenStore.scannedTicketNo.e())) {
                    obj = obj2;
                    break;
                }
            }
            obj = (TicketGroupTicketV3) obj;
        }
        i10.p(obj);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(List list, p335z8.f0.TicketsFetched action) {
        C4448t.f(action, "action");
        return action.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(List list, p335z8.f0.TicketsFetched action) {
        C4448t.f(action, "action");
        return action.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G i0(jp.tokyodisneyresort.portalapp.utils.I0 i10, TpsTicketSelectScreenStore tpsTicketSelectScreenStore, List it) {
        C4448t.f(it, "it");
        i10.p(tpsTicketSelectScreenStore.U(it, tpsTicketSelectScreenStore.selectedPark.e()));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G j0(jp.tokyodisneyresort.portalapp.utils.I0 i10, TpsTicketSelectScreenStore tpsTicketSelectScreenStore, p335z8.f0.ParkSelected it) {
        C4448t.f(it, "it");
        List<TicketGroupTicketV3> listU = tpsTicketSelectScreenStore.U(tpsTicketSelectScreenStore.allTickets.e(), it.getParkType());
        if (listU == null) {
            listU = C4423q.k();
        }
        i10.p(listU);
        return p337za.G.f62060a;
    }

    public final LiveData<TicketGroupTicketV3> T() {
        return this.selectedTicket;
    }

    public final LiveData<Boolean> V() {
        return this.isReloading;
    }

    public final LiveData<List<p246sa.l>> g() {
        return this.ticketDeleteTypes;
    }

    public final LiveData<L7.N> j() {
        return this.selectedPark;
    }

    public final LiveData<FetchTicketGroupResult> m() {
        return this.fetchTicketGroupResult;
    }

    public final LiveData<String> o() {
        return this.scannedTicketNo;
    }

    public final LiveData<List<TicketGroupTicketV3>> p() {
        return this.tickets;
    }

    public final LiveData<List<L7.K0>> q() {
        return this.ticketSpecificCategories;
    }
}
