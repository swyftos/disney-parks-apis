package jp.tokyodisneyresort.portalapp.flux.stores;

import B9.OnlineCheckInUiState;
import D7.OnlineCheckinKeyResponseV4;
import D7.OnlineCheckinResponseV4;
import L7.OnlineCheckinDevice;
import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.SmartKeyVideo;

/* JADX INFO: compiled from: OnlineCheckInScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000bR#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u000bR#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r0\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001f\u0010\u000bR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\t\u001a\u0004\b'\u0010\u000bR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b*\u0010\u000bR)\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,0\u00068\u0006¢\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000bR\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b4\u0010\u000b¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "h", "Landroidx/lifecycle/LiveData;", "Z", "()Landroidx/lifecycle/LiveData;", "smartKeyActivity", "", "LL7/B;", "i", "Q", "checkInDevices", "LD7/n;", "j", "R", "checkInResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "k", "U", "guides", "l", "T", "guide", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "m", "getNotices", "notices", "LD7/l;", "n", "Y", "smartCheckInKeyResponse", "Lw8/a4;", "o", "S", "downloadedSmartKeyVideo", "p", "W", "notice", "Lza/q;", "LB9/t;", "", "q", "X", "onlineCheckInUiState", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "r", "V", "hotelRoomGuideRoute", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartKeyRealmObject> smartKeyActivity;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<OnlineCheckinDevice>> checkInDevices;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnlineCheckinResponseV4> checkInResponse;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<OnlineCheckinGuide>> guides;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnlineCheckinGuide> guide;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<OnlineCheckInNoticeInfo>> notices;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnlineCheckinKeyResponseV4> smartCheckInKeyResponse;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartKeyVideo> downloadedSmartKeyVideo;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnlineCheckInNoticeInfo> notice;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p337za.q<OnlineCheckInUiState, Boolean>> onlineCheckInUiState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<HotelRoomGuideRoute> hotelRoomGuideRoute;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.smartKeyActivity = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41305a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$1$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41306j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41307k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41306j = obj;
                        this.f41307k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41305a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41307k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41307k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41306j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41307k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41305a;
                        if (obj instanceof p335z8.N.SmartKeyActivityGot) {
                            anonymousClass1.f41307k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.i0((SmartKeyRealmObject) obj, (p335z8.N.SmartKeyActivityGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.checkInDevices = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41315a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$2$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41316j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41317k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41316j = obj;
                        this.f41317k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41315a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41317k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41317k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41316j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41317k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41315a;
                        if (obj instanceof p335z8.N.CheckInDevicesRequested) {
                            anonymousClass1.f41317k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.N((List) obj, (p335z8.N.CheckInDevicesRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.checkInResponse = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41320a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$3$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41321j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41322k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41321j = obj;
                        this.f41322k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41320a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41322k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41322k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41321j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41322k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41320a;
                        if (obj instanceof p335z8.N.CheckInPosted) {
                            anonymousClass1.f41322k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.O((OnlineCheckinResponseV4) obj, (p335z8.N.CheckInPosted) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        this.guides = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41325a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$4$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41326j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41327k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41326j = obj;
                        this.f41327k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41325a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41327k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41327k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41326j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41327k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41325a;
                        if (obj instanceof p335z8.N.GuidesGot) {
                            anonymousClass1.f41327k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.b0((List) obj, (p335z8.N.GuidesGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.guide = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41330a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$5$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41331j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41332k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41331j = obj;
                        this.f41332k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41330a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41332k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41332k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41331j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41332k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41330a;
                        if (obj instanceof p335z8.N.GuideGot) {
                            anonymousClass1.f41332k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.a0((OnlineCheckinGuide) obj, (p335z8.N.GuideGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.notices = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41335a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$6$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41336j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41337k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41336j = obj;
                        this.f41337k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41335a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41337k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41337k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41336j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41337k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41335a;
                        if (obj instanceof p335z8.N.NoticesGot) {
                            anonymousClass1.f41337k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.e0((List) obj, (p335z8.N.NoticesGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        this.smartCheckInKeyResponse = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41340a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$7$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41341j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41342k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41341j = obj;
                        this.f41342k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41340a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41342k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41342k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41341j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41342k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41340a;
                        if (obj instanceof p335z8.N.SmartKeyDataRequested) {
                            anonymousClass1.f41342k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.h0((OnlineCheckinKeyResponseV4) obj, (p335z8.N.SmartKeyDataRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        this.downloadedSmartKeyVideo = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41345a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$8$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41346j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41347k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41346j = obj;
                        this.f41347k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41345a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41347k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41347k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41346j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41347k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41345a;
                        if (obj instanceof p335z8.N.SmartKeyAnimDownloadCompleted) {
                            anonymousClass1.f41347k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.P((SmartKeyVideo) obj, (p335z8.N.SmartKeyAnimDownloadCompleted) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        this.notice = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41350a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$9$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41351j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41352k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41351j = obj;
                        this.f41352k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41350a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41352k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41352k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41351j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41352k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41350a;
                        if (obj instanceof p335z8.N.NoticeGot) {
                            anonymousClass1.f41352k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.d0((OnlineCheckInNoticeInfo) obj, (p335z8.N.NoticeGot) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.I0 i10 = new jp.tokyodisneyresort.portalapp.utils.I0(this);
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41295a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$1$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41296j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41297k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41296j = obj;
                        this.f41297k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41295a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41297k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41297k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41296j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41297k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41295a;
                        if (obj instanceof p335z8.N.OnlineCheckInUiStateGot) {
                            anonymousClass1.f41297k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInScreenStore.g0(i10, (p335z8.N.OnlineCheckInUiStateGot) obj);
            }
        });
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        i10.s(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41300a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$onlineCheckInUiState$lambda$11$$inlined$subscribe$2$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41301j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41302k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41301j = obj;
                        this.f41302k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41300a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41302k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41302k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41301j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41302k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41300a;
                        if (obj instanceof p335z8.N.OnlineCheckInUiStateRequested) {
                            anonymousClass1.f41302k = 1;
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
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OnlineCheckInScreenStore.f0(i10, (p335z8.N.OnlineCheckInUiStateRequested) obj);
            }
        });
        this.onlineCheckInUiState = i10;
        final p012ab.t<p283v8.a> tVarD12 = dispatcher.d();
        this.hotelRoomGuideRoute = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f41310a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore$special$$inlined$subscribe$10$2", f = "OnlineCheckInScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f41311j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f41312k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41311j = obj;
                        this.f41312k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f41310a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f41312k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f41312k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f41311j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f41312k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f41310a;
                        if (obj instanceof p335z8.N.HotelRoomGuideRouteGot) {
                            anonymousClass1.f41312k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return OnlineCheckInScreenStore.c0((HotelRoomGuideRoute) obj, (p335z8.N.HotelRoomGuideRouteGot) obj2);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List N(List list, p335z8.N.CheckInDevicesRequested action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckinResponseV4 O(OnlineCheckinResponseV4 c0785n, p335z8.N.CheckInPosted action) {
        C4448t.f(action, "action");
        return action.getOnlineCheckInResponseV4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartKeyVideo P(SmartKeyVideo smartKeyVideo, p335z8.N.SmartKeyAnimDownloadCompleted action) {
        C4448t.f(action, "action");
        return action.getDownloadedSmartKeyVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckinGuide a0(OnlineCheckinGuide onlineCheckinGuide, p335z8.N.GuideGot action) {
        C4448t.f(action, "action");
        return action.getGuide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b0(List list, p335z8.N.GuidesGot action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelRoomGuideRoute c0(HotelRoomGuideRoute hotelRoomGuideRoute, p335z8.N.HotelRoomGuideRouteGot action) {
        C4448t.f(action, "action");
        return action.getHotelRoomGuideRoute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckInNoticeInfo d0(OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, p335z8.N.NoticeGot action) {
        C4448t.f(action, "action");
        return action.getNotice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e0(List list, p335z8.N.NoticesGot action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G f0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.N.OnlineCheckInUiStateRequested it) {
        C4448t.f(it, "it");
        i10.p(p337za.w.a(it.getOnlineCheckInUiState(), Boolean.FALSE));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G g0(jp.tokyodisneyresort.portalapp.utils.I0 i10, p335z8.N.OnlineCheckInUiStateGot it) {
        C4448t.f(it, "it");
        i10.p(p337za.w.a(it.getOnlineCheckInUiState(), Boolean.TRUE));
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckinKeyResponseV4 h0(OnlineCheckinKeyResponseV4 onlineCheckinKeyResponseV4, p335z8.N.SmartKeyDataRequested action) {
        C4448t.f(action, "action");
        return action.getOnlineCheckInKeyResponseV4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartKeyRealmObject i0(SmartKeyRealmObject smartKeyRealmObject, p335z8.N.SmartKeyActivityGot action) {
        C4448t.f(action, "action");
        return action.getSmartKeyActivity();
    }

    public final LiveData<List<OnlineCheckinDevice>> Q() {
        return this.checkInDevices;
    }

    public final LiveData<OnlineCheckinResponseV4> R() {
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

    public final LiveData<p337za.q<OnlineCheckInUiState, Boolean>> X() {
        return this.onlineCheckInUiState;
    }

    public final LiveData<OnlineCheckinKeyResponseV4> Y() {
        return this.smartCheckInKeyResponse;
    }

    public final LiveData<SmartKeyRealmObject> Z() {
        return this.smartKeyActivity;
    }
}
