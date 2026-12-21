package jp.tokyodisneyresort.portalapp.flux.stores;

import O7.WinningEntryRequest;
import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5804k;

/* JADX INFO: compiled from: EntryRequestInfoScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "LO7/h;", "h", "Landroidx/lifecycle/LiveData;", "F", "()Landroidx/lifecycle/LiveData;", "winningEntryRequest", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "i", "p", "tickets", "", "j", "E", "position", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestInfoScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<WinningEntryRequest> winningEntryRequest;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<EntryRequestOfferHistoryTicketInfo>> tickets;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestInfoScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        LiveData<WinningEntryRequest> liveDataB = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40391a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1$2", f = "EntryRequestInfoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40392j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40393k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40392j = obj;
                        this.f40393k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40391a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40393k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40393k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40392j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40393k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40391a;
                        if (obj instanceof AbstractC5804k.Initialized) {
                            anonymousClass1.f40393k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestInfoScreenStore.I((WinningEntryRequest) obj, (AbstractC5804k.Initialized) obj2);
            }
        }, 2, null);
        this.winningEntryRequest = liveDataB;
        this.tickets = androidx.p013lifecycle.H.b(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoScreenStore.H((WinningEntryRequest) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.position = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40396a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2$2", f = "EntryRequestInfoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40397j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40398k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40397j = obj;
                        this.f40398k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40396a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40398k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40398k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40397j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40398k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40396a;
                        if (obj instanceof AbstractC5804k.PositionChanged) {
                            anonymousClass1.f40398k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.X
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(EntryRequestInfoScreenStore.G((Integer) obj, (AbstractC5804k.PositionChanged) obj2));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int G(Integer num, AbstractC5804k.PositionChanged action) {
        C4448t.f(action, "action");
        return action.getPosition() + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List H(WinningEntryRequest it) {
        C4448t.f(it, "it");
        return it.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WinningEntryRequest I(WinningEntryRequest winningEntryRequest, AbstractC5804k.Initialized action) {
        C4448t.f(action, "action");
        return action.getWinningEntryRequest();
    }

    public final LiveData<Integer> E() {
        return this.position;
    }

    public final LiveData<WinningEntryRequest> F() {
        return this.winningEntryRequest;
    }

    public final LiveData<List<EntryRequestOfferHistoryTicketInfo>> p() {
        return this.tickets;
    }
}
