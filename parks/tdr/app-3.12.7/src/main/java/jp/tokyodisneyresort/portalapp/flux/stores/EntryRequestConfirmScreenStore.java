package jp.tokyodisneyresort.portalapp.flux.stores;

import O7.WinningEntryRequest;
import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5803j;

/* JADX INFO: compiled from: EntryRequestConfirmScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b \u0010\fR3\u0010(\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\f\u0012\n\u0018\u00010$j\u0004\u0018\u0001`%0\"0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\n\u001a\u0004\b'\u0010\fR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\n\u001a\u0004\b*\u0010\fR\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u00068\u0006¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b.\u0010\f¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "h", "Landroidx/lifecycle/LiveData;", "W", "()Landroidx/lifecycle/LiveData;", "fixedTickets", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "i", "e", "selectedFacility", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "j", "Z", "selectedEntryRequestFacilityStage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "k", "Y", "selectedEntryRequestArea", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "l", "V", "entryRequestOfferResponse", "LO7/h;", "m", "b0", "winningEntryRequest", "Lza/q;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "n", "U", "entitlementIdResponse", "o", "X", "offerId", "", "p", "a0", "shouldDisplayEntryStartLoading", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestConfirmScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<TicketGroupTicketV3>> fixedTickets;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestFacilityV2> selectedFacility;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestFacilityStage> selectedEntryRequestFacilityStage;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestAreaInfo> selectedEntryRequestArea;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<EntryRequestOfferResponseV2> entryRequestOfferResponse;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<WinningEntryRequest> winningEntryRequest;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p337za.q<String, Exception>> entitlementIdResponse;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> offerId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> shouldDisplayEntryStartLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestConfirmScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.fixedTickets = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40353a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$1$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40354j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40355k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40354j = obj;
                        this.f40355k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40353a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40355k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40355k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40354j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40355k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40353a;
                        if (obj instanceof AbstractC5803j.Initialized) {
                            anonymousClass1.f40355k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.T((List) obj, (AbstractC5803j.Initialized) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.selectedFacility = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40358a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$2$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40359j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40360k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40359j = obj;
                        this.f40360k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40358a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40360k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40360k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40359j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40360k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40358a;
                        if (obj instanceof AbstractC5803j.Initialized) {
                            anonymousClass1.f40360k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.f0((EntryRequestFacilityV2) obj, (AbstractC5803j.Initialized) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.selectedEntryRequestFacilityStage = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40363a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$3$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40364j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40365k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40364j = obj;
                        this.f40365k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40363a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40365k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40365k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40364j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40365k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40363a;
                        if (obj instanceof AbstractC5803j.Initialized) {
                            anonymousClass1.f40365k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.e0((EntryRequestFacilityStage) obj, (AbstractC5803j.Initialized) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.selectedEntryRequestArea = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40368a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$4$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40369j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40370k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40369j = obj;
                        this.f40370k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40368a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40370k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40370k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40369j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40370k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40368a;
                        if (obj instanceof AbstractC5803j.Initialized) {
                            anonymousClass1.f40370k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.d0((EntryRequestAreaInfo) obj, (AbstractC5803j.Initialized) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.entryRequestOfferResponse = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40373a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$5$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40374j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40375k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40374j = obj;
                        this.f40375k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40373a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40375k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40375k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40374j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40375k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40373a;
                        if (obj instanceof AbstractC5803j.b) {
                            anonymousClass1.f40375k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.S((EntryRequestOfferResponseV2) obj, (AbstractC5803j.b) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.winningEntryRequest = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40378a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$6$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40379j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40380k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40379j = obj;
                        this.f40380k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40378a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40380k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40380k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40379j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40380k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40378a;
                        if (obj instanceof AbstractC5803j.b) {
                            anonymousClass1.f40380k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.i0((WinningEntryRequest) obj, (AbstractC5803j.b) obj2);
            }
        }, 2, null);
        final androidx.p013lifecycle.r rVar = new androidx.p013lifecycle.r();
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        rVar.q(p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40332a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$1$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40333j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40334k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40333j = obj;
                        this.f40334k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40332a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40334k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40334k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40333j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40334k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40332a;
                        if (obj instanceof AbstractC5803j.b) {
                            anonymousClass1.f40334k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.U
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.O((p337za.q) obj, (AbstractC5803j.b) obj2);
            }
        }, 2, null), new EntryRequestConfirmScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmScreenStore.P(rVar, (p337za.q) obj);
            }
        }));
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        rVar.q(p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40337a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$entitlementIdResponse$lambda$10$$inlined$subscribe$2$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40338j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40339k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40338j = obj;
                        this.f40339k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40337a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40339k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40339k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40338j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40339k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40337a;
                        if (obj instanceof AbstractC5803j.a) {
                            anonymousClass1.f40339k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.Q((p337za.q) obj, (AbstractC5803j.a) obj2);
            }
        }, 2, null), new EntryRequestConfirmScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmScreenStore.R(rVar, (p337za.q) obj);
            }
        }));
        this.entitlementIdResponse = rVar;
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        this.offerId = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40383a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$special$$inlined$subscribe$7$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40384j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40385k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40384j = obj;
                        this.f40385k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40383a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40385k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40385k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40384j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40385k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40383a;
                        if (obj instanceof AbstractC5803j.b) {
                            anonymousClass1.f40385k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestConfirmScreenStore.c0((String) obj, (AbstractC5803j.b) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40343a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$1$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40344j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40345k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40344j = obj;
                        this.f40345k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40343a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40345k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40345k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40344j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40345k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40343a;
                        if (obj instanceof AbstractC5803j.EntryStartLoadingDisplayUpdated) {
                            anonymousClass1.f40345k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmScreenStore.g0(i10, (AbstractC5803j.EntryStartLoadingDisplayUpdated) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40348a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore$shouldDisplayEntryStartLoading$lambda$14$$inlined$subscribe$2$2", f = "EntryRequestConfirmScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40349j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40350k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40349j = obj;
                        this.f40350k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40348a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40350k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40350k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40349j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40350k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40348a;
                        if (obj instanceof AbstractC5803j.c) {
                            anonymousClass1.f40350k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmScreenStore.h0(i10, (AbstractC5803j.c) obj);
            }
        });
        this.shouldDisplayEntryStartLoading = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.q O(p337za.q qVar, AbstractC5803j.b action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G P(androidx.p013lifecycle.r rVar, p337za.q qVar) {
        rVar.p(qVar);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.q Q(p337za.q qVar, AbstractC5803j.a action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G R(androidx.p013lifecycle.r rVar, p337za.q qVar) {
        rVar.p(qVar);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestOfferResponseV2 S(EntryRequestOfferResponseV2 entryRequestOfferResponseV2, AbstractC5803j.b action) {
        C4448t.f(action, "action");
        return action.getEntryRequestOfferResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List T(List list, AbstractC5803j.Initialized action) {
        C4448t.f(action, "action");
        return action.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c0(String str, AbstractC5803j.b action) {
        C4448t.f(action, "action");
        return action.getOfferId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestAreaInfo d0(EntryRequestAreaInfo entryRequestAreaInfo, AbstractC5803j.Initialized action) {
        C4448t.f(action, "action");
        return action.getEntryRequestArea();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestFacilityStage e0(EntryRequestFacilityStage entryRequestFacilityStage, AbstractC5803j.Initialized action) {
        C4448t.f(action, "action");
        return action.getEntryRequestFacilityStage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestFacilityV2 f0(EntryRequestFacilityV2 entryRequestFacilityV2, AbstractC5803j.Initialized action) {
        C4448t.f(action, "action");
        return action.getEntryRequestFacility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G g0(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5803j.EntryStartLoadingDisplayUpdated it) {
        C4448t.f(it, "it");
        i10.p(Boolean.valueOf(it.getShouldDisplay()));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G h0(jp.tokyodisneyresort.portalapp.utils.I0 i10, AbstractC5803j.c it) {
        C4448t.f(it, "it");
        i10.p(null);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WinningEntryRequest i0(WinningEntryRequest winningEntryRequest, AbstractC5803j.b action) {
        C4448t.f(action, "action");
        return action.getWinningEntryRequest();
    }

    public final LiveData<p337za.q<String, Exception>> U() {
        return this.entitlementIdResponse;
    }

    public final LiveData<EntryRequestOfferResponseV2> V() {
        return this.entryRequestOfferResponse;
    }

    public final LiveData<List<TicketGroupTicketV3>> W() {
        return this.fixedTickets;
    }

    public final LiveData<String> X() {
        return this.offerId;
    }

    public final LiveData<EntryRequestAreaInfo> Y() {
        return this.selectedEntryRequestArea;
    }

    public final LiveData<EntryRequestFacilityStage> Z() {
        return this.selectedEntryRequestFacilityStage;
    }

    public final LiveData<Boolean> a0() {
        return this.shouldDisplayEntryStartLoading;
    }

    public final LiveData<WinningEntryRequest> b0() {
        return this.winningEntryRequest;
    }

    public final LiveData<EntryRequestFacilityV2> e() {
        return this.selectedFacility;
    }
}
