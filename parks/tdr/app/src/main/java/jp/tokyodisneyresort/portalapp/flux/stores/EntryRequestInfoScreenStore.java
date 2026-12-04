package jp.tokyodisneyresort.portalapp.flux.stores;

import A8.AbstractC0276k;
import androidx.lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EntryRequestInfoScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "LR7/h;", "h", "Landroidx/lifecycle/LiveData;", "F", "()Landroidx/lifecycle/LiveData;", "winningEntryRequest", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryTicketInfo;", "i", "p", "tickets", "", "j", "E", "position", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestInfoScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<R7.h> winningEntryRequest;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<List<EntryRequestOfferHistoryTicketInfo>> tickets;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<Integer> position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntryRequestInfoScreenStore(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final p002ab.t<p066w8.a> tVarD = dispatcher.d();
        LiveData<R7.h> liveDataB = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$1$2", f = "EntryRequestInfoScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof AbstractC0276k.Initialized) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return EntryRequestInfoScreenStore.I((R7.h) obj, (AbstractC0276k.Initialized) obj2);
            }
        }, 2, null);
        this.winningEntryRequest = liveDataB;
        this.tickets = androidx.lifecycle.H.b(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoScreenStore.H((R7.h) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD2 = dispatcher.d();
        this.position = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore$special$$inlined$subscribe$2$2", f = "EntryRequestInfoScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof AbstractC0276k.PositionChanged) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.X
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(EntryRequestInfoScreenStore.G((Integer) obj, (AbstractC0276k.PositionChanged) obj2));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int G(Integer num, AbstractC0276k.PositionChanged action) {
        C1346t.f(action, "action");
        return action.getPosition() + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List H(R7.h it) {
        C1346t.f(it, "it");
        return it.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R7.h I(R7.h hVar, AbstractC0276k.Initialized action) {
        C1346t.f(action, "action");
        return action.getWinningEntryRequest();
    }

    public final LiveData<Integer> E() {
        return this.position;
    }

    public final LiveData<R7.h> F() {
        return this.winningEntryRequest;
    }

    public final LiveData<List<EntryRequestOfferHistoryTicketInfo>> p() {
        return this.tickets;
    }
}
