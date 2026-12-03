package jp.tokyodisneyresort.portalapp.flux.stores;

import C9.OnlineCheckInUiState;
import androidx.lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p070x8.SmartKeyVideo;

/* JADX INFO: compiled from: OnlineCheckInScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000bR#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000bR#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000bR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000bR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b*\u0010\u000bR)\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,0\u00068\u0006¢\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000bR\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b4\u0010\u000b¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "h", "Landroidx/lifecycle/LiveData;", "Z", "()Landroidx/lifecycle/LiveData;", "smartKeyActivity", "", "LO7/B;", "i", "Q", "checkInDevices", "LG7/n;", "j", "R", "checkInResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "k", "U", "guides", "l", "T", "guide", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "m", "getNotices", "notices", "LG7/l;", "n", "Y", "smartCheckInKeyResponse", "Lx8/A3;", "o", "S", "downloadedSmartKeyVideo", "p", "W", "notice", "Lza/q;", "LC9/t;", "", "q", "X", "onlineCheckInUiState", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "r", "V", "hotelRoomGuideRoute", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<SmartKeyRealmObject> smartKeyActivity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<List<O7.B>> checkInDevices;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<G7.n> checkInResponse;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LiveData<List<OnlineCheckinGuide>> guides;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LiveData<OnlineCheckinGuide> guide;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final LiveData<List<OnlineCheckInNoticeInfo>> notices;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final LiveData<G7.l> smartCheckInKeyResponse;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final LiveData<SmartKeyVideo> downloadedSmartKeyVideo;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LiveData<OnlineCheckInNoticeInfo> notice;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LiveData<p079za.q<OnlineCheckInUiState, Boolean>> onlineCheckInUiState;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final LiveData<HotelRoomGuideRoute> hotelRoomGuideRoute;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInScreenStore(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final p002ab.t<p066w8.a> tVarD = dispatcher.d();
        this.smartKeyActivity = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.SmartKeyActivityGot) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.i0((SmartKeyRealmObject) obj, (A8.N.SmartKeyActivityGot) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD2 = dispatcher.d();
        this.checkInDevices = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.CheckInDevicesRequested) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.N((List) obj, (A8.N.CheckInDevicesRequested) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD3 = dispatcher.d();
        this.checkInResponse = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.CheckInPosted) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.O((G7.n) obj, (A8.N.CheckInPosted) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD4 = dispatcher.d();
        this.guides = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.GuidesGot) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.b0((List) obj, (A8.N.GuidesGot) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD5 = dispatcher.d();
        this.guide = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.GuideGot) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.a0((OnlineCheckinGuide) obj, (A8.N.GuideGot) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD6 = dispatcher.d();
        this.notices = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.NoticesGot) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.e0((List) obj, (A8.N.NoticesGot) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD7 = dispatcher.d();
        this.smartCheckInKeyResponse = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.SmartKeyDataRequested) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.h0((G7.l) obj, (A8.N.SmartKeyDataRequested) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD8 = dispatcher.d();
        this.downloadedSmartKeyVideo = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.SmartKeyAnimDownloadCompleted) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.P((SmartKeyVideo) obj, (A8.N.SmartKeyAnimDownloadCompleted) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD9 = dispatcher.d();
        this.notice = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.NoticeGot) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.d0((OnlineCheckInNoticeInfo) obj, (A8.N.NoticeGot) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.G0 g0 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD10 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.OnlineCheckInUiStateGot) {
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInScreenStore.g0(g0, (A8.N.OnlineCheckInUiStateGot) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD11 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.OnlineCheckInUiStateRequested) {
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInScreenStore.f0(g0, (A8.N.OnlineCheckInUiStateRequested) obj);
            }
        });
        this.onlineCheckInUiState = g0;
        final p002ab.t<p066w8.a> tVarD12 = dispatcher.d();
        this.hotelRoomGuideRoute = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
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
                        if (obj instanceof A8.N.HotelRoomGuideRouteGot) {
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.c0((HotelRoomGuideRoute) obj, (A8.N.HotelRoomGuideRouteGot) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List N(List list, A8.N.CheckInDevicesRequested action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.n O(G7.n nVar, A8.N.CheckInPosted action) {
        C1346t.f(action, "action");
        return action.getOnlineCheckInResponseV4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartKeyVideo P(SmartKeyVideo smartKeyVideo, A8.N.SmartKeyAnimDownloadCompleted action) {
        C1346t.f(action, "action");
        return action.getDownloadedSmartKeyVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckinGuide a0(OnlineCheckinGuide onlineCheckinGuide, A8.N.GuideGot action) {
        C1346t.f(action, "action");
        return action.getGuide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b0(List list, A8.N.GuidesGot action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelRoomGuideRoute c0(HotelRoomGuideRoute hotelRoomGuideRoute, A8.N.HotelRoomGuideRouteGot action) {
        C1346t.f(action, "action");
        return action.getHotelRoomGuideRoute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckInNoticeInfo d0(OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, A8.N.NoticeGot action) {
        C1346t.f(action, "action");
        return action.getNotice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e0(List list, A8.N.NoticesGot action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f0(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.N.OnlineCheckInUiStateRequested it) {
        C1346t.f(it, "it");
        g0.p(p079za.w.a(it.getOnlineCheckInUiState(), Boolean.FALSE));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G g0(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.N.OnlineCheckInUiStateGot it) {
        C1346t.f(it, "it");
        g0.p(p079za.w.a(it.getOnlineCheckInUiState(), Boolean.TRUE));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.l h0(G7.l lVar, A8.N.SmartKeyDataRequested action) {
        C1346t.f(action, "action");
        return action.getOnlineCheckInKeyResponseV4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartKeyRealmObject i0(SmartKeyRealmObject smartKeyRealmObject, A8.N.SmartKeyActivityGot action) {
        C1346t.f(action, "action");
        return action.getSmartKeyActivity();
    }

    public final LiveData<List<O7.B>> Q() {
        return this.checkInDevices;
    }

    public final LiveData<G7.n> R() {
        return this.checkInResponse;
    }

    public final LiveData<SmartKeyVideo> S() {
        return this.downloadedSmartKeyVideo;
    }

    public final LiveData<OnlineCheckinGuide> T() {
        return this.guide;
    }

    public final LiveData<List<OnlineCheckinGuide>> U() {
        return this.guides;
    }

    public final LiveData<HotelRoomGuideRoute> V() {
        return this.hotelRoomGuideRoute;
    }

    public final LiveData<OnlineCheckInNoticeInfo> W() {
        return this.notice;
    }

    public final LiveData<p079za.q<OnlineCheckInUiState, Boolean>> X() {
        return this.onlineCheckInUiState;
    }

    public final LiveData<G7.l> Y() {
        return this.smartCheckInKeyResponse;
    }

    public final LiveData<SmartKeyRealmObject> Z() {
        return this.smartKeyActivity;
    }
}
