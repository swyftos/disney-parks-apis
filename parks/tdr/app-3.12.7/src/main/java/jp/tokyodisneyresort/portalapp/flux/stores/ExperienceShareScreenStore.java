package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.p013lifecycle.LiveData;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.AbstractC5810n;

/* JADX INFO: compiled from: ExperienceShareScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR%\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00120\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\fR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001f\u0010\fR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010$R\u001f\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u00068\u0006¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b(\u0010\fR\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0006¢\u0006\f\n\u0004\b*\u0010\n\u001a\u0004\b+\u0010\fR\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u00068\u0006¢\u0006\f\n\u0004\b.\u0010\n\u001a\u0004\b/\u0010\fR\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u00068\u0006¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b2\u0010\fR\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00068\u0006¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b6\u0010\fR\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002040\u00068\u0006¢\u0006\f\n\u0004\b8\u0010\n\u001a\u0004\b9\u0010\fR\u001d\u0010=\u001a\b\u0012\u0004\u0012\u0002040\u00068\u0006¢\u0006\f\n\u0004\b;\u0010\n\u001a\u0004\b<\u0010\f¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/ExperienceShareScreenStore;", "Lv8/h;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/LiveData;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "h", "Landroidx/lifecycle/LiveData;", "T", "()Landroidx/lifecycle/LiveData;", "groups", "i", "S", "group", "Ljava/lang/Exception;", "Lkotlin/Exception;", "j", "X", "requestExperienceShareGroupsException", "k", "W", "registeredGroup", "", "l", "U", "invitationCode", "LZ8/J;", "m", "R", "experienceShareGroupMemberListMode", "n", "a0", "setSmartKeyId", "(Landroidx/lifecycle/LiveData;)V", "smartKeyId", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "o", "Z", "smartKey", "p", "Y", "reservationNumber", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "q", "V", "onlineCheckInGroup", "r", "b0", "updatedOnlineCheckInGroup", "", "s", "h0", "isSucceededGroupLeave", "t", "f0", "isSucceededGroupDissolve", "u", "j0", "isTicketAndHistoriesUpdatedAfterGroupDissolve", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExperienceShareScreenStore extends p283v8.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PartyGroup>> groups;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PartyGroup> group;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Exception> requestExperienceShareGroupsException;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<PartyGroup> registeredGroup;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> invitationCode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Z8.J> experienceShareGroupMemberListMode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private LiveData<String> smartKeyId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartKeyRealmObject> smartKey;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> reservationNumber;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnlineCheckinGroup> onlineCheckInGroup;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<OnlineCheckinGroup> updatedOnlineCheckInGroup;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSucceededGroupLeave;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSucceededGroupDissolve;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isTicketAndHistoriesUpdatedAfterGroupDissolve;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperienceShareScreenStore(p283v8.d dispatcher) {
        super(dispatcher);
        C4448t.f(dispatcher, "dispatcher");
        final p012ab.t<p283v8.a> tVarD = dispatcher.d();
        this.groups = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40668a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$1$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40669j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40670k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40669j = obj;
                        this.f40670k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40668a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40670k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40670k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40669j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40670k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40668a;
                        if (obj instanceof AbstractC5810n.ExperienceShareGroupsRequested) {
                            anonymousClass1.f40670k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.d0((List) obj, (AbstractC5810n.ExperienceShareGroupsRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD2 = dispatcher.d();
        this.group = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40693a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$2$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40694j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40695k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40694j = obj;
                        this.f40695k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40693a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40695k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40695k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40694j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40695k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40693a;
                        if (obj instanceof AbstractC5810n.SpecificDateExperienceShareGroupRequestedAndGot) {
                            anonymousClass1.f40695k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.c0((PartyGroup) obj, (AbstractC5810n.SpecificDateExperienceShareGroupRequestedAndGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD3 = dispatcher.d();
        this.requestExperienceShareGroupsException = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40698a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$3$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40699j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40700k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40699j = obj;
                        this.f40700k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40698a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40700k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40700k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40699j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40700k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40698a;
                        if (obj instanceof AbstractC5810n.SpecificDateExperienceShareGroupRequestedAndGot) {
                            anonymousClass1.f40700k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.o0((Exception) obj, (AbstractC5810n.SpecificDateExperienceShareGroupRequestedAndGot) obj2);
            }
        }, 2, null);
        final androidx.p013lifecycle.r rVar = new androidx.p013lifecycle.r();
        final p012ab.t<p283v8.a> tVarD4 = dispatcher.d();
        rVar.q(p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$registeredGroup$lambda$5$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$registeredGroup$lambda$5$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40662a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$registeredGroup$lambda$5$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$registeredGroup$lambda$5$$inlined$subscribe$1$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40663j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40664k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40663j = obj;
                        this.f40664k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40662a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40664k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40664k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40663j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40664k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40662a;
                        if (obj instanceof AbstractC5810n.ExperienceShareGroupRegisterRequested) {
                            anonymousClass1.f40664k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.m0((PartyGroup) obj, (AbstractC5810n.ExperienceShareGroupRegisterRequested) obj2);
            }
        }, 2, null), new ExperienceShareScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ExperienceShareScreenStore.n0(rVar, (PartyGroup) obj);
            }
        }));
        this.registeredGroup = rVar;
        final p012ab.t<p283v8.a> tVarD5 = dispatcher.d();
        this.invitationCode = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40703a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$4$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40704j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40705k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40704j = obj;
                        this.f40705k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40703a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40705k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40705k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40704j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40705k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40703a;
                        if (obj instanceof AbstractC5810n.ExperienceShareGroupInviteRequested) {
                            anonymousClass1.f40705k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.e0((String) obj, (AbstractC5810n.ExperienceShareGroupInviteRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD6 = dispatcher.d();
        this.experienceShareGroupMemberListMode = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40708a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$5$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40709j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40710k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40709j = obj;
                        this.f40710k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40708a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40710k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40710k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40709j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40710k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40708a;
                        if (obj instanceof AbstractC5810n.ExperienceShareGroupMemberListModeChanged) {
                            anonymousClass1.f40710k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.Q((Z8.J) obj, (AbstractC5810n.ExperienceShareGroupMemberListModeChanged) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD7 = dispatcher.d();
        this.smartKeyId = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40713a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$6$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40714j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40715k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40714j = obj;
                        this.f40715k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40713a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40715k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40715k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40714j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40715k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40713a;
                        if (obj instanceof AbstractC5810n.SmartKeyIdSaved) {
                            anonymousClass1.f40715k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.r0((String) obj, (AbstractC5810n.SmartKeyIdSaved) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD8 = dispatcher.d();
        this.smartKey = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40718a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$7$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40719j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40720k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40719j = obj;
                        this.f40720k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40718a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40720k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40720k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40719j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40720k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40718a;
                        if (obj instanceof AbstractC5810n.SmartKeyGot) {
                            anonymousClass1.f40720k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.q0((SmartKeyRealmObject) obj, (AbstractC5810n.SmartKeyGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD9 = dispatcher.d();
        this.reservationNumber = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40723a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$8$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40724j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40725k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40724j = obj;
                        this.f40725k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40723a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40725k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40725k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40724j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40725k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40723a;
                        if (obj instanceof AbstractC5810n.ReservationNumberSaved) {
                            anonymousClass1.f40725k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.p0((String) obj, (AbstractC5810n.ReservationNumberSaved) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD10 = dispatcher.d();
        this.onlineCheckInGroup = p311xa.D.b(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40728a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$9$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40729j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40730k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40729j = obj;
                        this.f40730k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40728a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40730k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40730k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40729j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40730k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40728a;
                        if (obj instanceof AbstractC5810n.OnlineCheckInGroupGot) {
                            anonymousClass1.f40730k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.l0((OnlineCheckinGroup) obj, (AbstractC5810n.OnlineCheckInGroupGot) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD11 = dispatcher.d();
        this.updatedOnlineCheckInGroup = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40673a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$10$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40674j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40675k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40674j = obj;
                        this.f40675k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40673a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40675k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40675k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40674j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40675k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40673a;
                        if (obj instanceof AbstractC5810n.OnlineCheckInGroupMembersUpdateRequested) {
                            anonymousClass1.f40675k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return ExperienceShareScreenStore.s0((OnlineCheckinGroup) obj, (AbstractC5810n.OnlineCheckInGroupMembersUpdateRequested) obj2);
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD12 = dispatcher.d();
        this.isSucceededGroupLeave = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$11

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$11$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40678a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$11$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$11$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40679j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40680k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40679j = obj;
                        this.f40680k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40678a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40680k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40680k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40679j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40680k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40678a;
                        if (obj instanceof AbstractC5810n.ExperienceShareGroupLeaveRequested) {
                            anonymousClass1.f40680k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ExperienceShareScreenStore.i0((Boolean) obj, (AbstractC5810n.ExperienceShareGroupLeaveRequested) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD13 = dispatcher.d();
        this.isSucceededGroupDissolve = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$12

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$12$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40683a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$12$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$12$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40684j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40685k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40684j = obj;
                        this.f40685k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40683a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40685k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40685k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40684j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40685k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40683a;
                        if (obj instanceof AbstractC5810n.ExperienceShareGroupDissolveRequested) {
                            anonymousClass1.f40685k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ExperienceShareScreenStore.g0((Boolean) obj, (AbstractC5810n.ExperienceShareGroupDissolveRequested) obj2));
            }
        }, 2, null);
        final p012ab.t<p283v8.a> tVarD14 = dispatcher.d();
        this.isTicketAndHistoriesUpdatedAfterGroupDissolve = p311xa.D.d(new p012ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$13

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$13$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements p012ab.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p012ab.e f40688a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$13$2$1, reason: invalid class name */
                @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore$special$$inlined$subscribe$13$2", f = "ExperienceShareScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 extends p144kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    /* synthetic */ Object f40689j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f40690k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p144kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f40689j = obj;
                        this.f40690k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p012ab.e eVar) {
                    this.f40688a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p012ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i10 = anonymousClass1.f40690k;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f40690k = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.f40689j;
                    Object objF = Da.b.f();
                    int i11 = anonymousClass1.f40690k;
                    if (i11 == 0) {
                        p337za.s.b(obj2);
                        p012ab.e eVar2 = this.f40688a;
                        if (obj instanceof AbstractC5810n.TicketAndHistoriesUpdated) {
                            anonymousClass1.f40690k = 1;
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
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w1
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ExperienceShareScreenStore.k0((Boolean) obj, (AbstractC5810n.TicketAndHistoriesUpdated) obj2));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Z8.J Q(Z8.J j10, AbstractC5810n.ExperienceShareGroupMemberListModeChanged action) {
        C4448t.f(action, "action");
        return action.getMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyGroup c0(PartyGroup partyGroup, AbstractC5810n.SpecificDateExperienceShareGroupRequestedAndGot action) {
        C4448t.f(action, "action");
        return action.getGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d0(List list, AbstractC5810n.ExperienceShareGroupsRequested action) {
        C4448t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e0(String str, AbstractC5810n.ExperienceShareGroupInviteRequested action) {
        C4448t.f(action, "action");
        return action.getExperienceShareGroupInviteResponse().Fn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g0(Boolean bool, AbstractC5810n.ExperienceShareGroupDissolveRequested action) {
        C4448t.f(action, "action");
        return action.getIsSucceeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i0(Boolean bool, AbstractC5810n.ExperienceShareGroupLeaveRequested action) {
        C4448t.f(action, "action");
        return action.getIsSucceeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k0(Boolean bool, AbstractC5810n.TicketAndHistoriesUpdated action) {
        C4448t.f(action, "action");
        return action.getIsGroupDissolve();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckinGroup l0(OnlineCheckinGroup onlineCheckinGroup, AbstractC5810n.OnlineCheckInGroupGot action) {
        C4448t.f(action, "action");
        return action.getOnlineCheckInGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyGroup m0(PartyGroup partyGroup, AbstractC5810n.ExperienceShareGroupRegisterRequested action) {
        C4448t.f(action, "action");
        return action.getExperienceShareGroupRegisteredGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G n0(androidx.p013lifecycle.r rVar, PartyGroup partyGroup) {
        rVar.p(partyGroup);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Exception o0(Exception exc, AbstractC5810n.SpecificDateExperienceShareGroupRequestedAndGot action) {
        C4448t.f(action, "action");
        return action.getRequestExperienceShareGroupsException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p0(String str, AbstractC5810n.ReservationNumberSaved action) {
        C4448t.f(action, "action");
        return action.getReservationNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartKeyRealmObject q0(SmartKeyRealmObject smartKeyRealmObject, AbstractC5810n.SmartKeyGot action) {
        C4448t.f(action, "action");
        return action.getSmartKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r0(String str, AbstractC5810n.SmartKeyIdSaved action) {
        C4448t.f(action, "action");
        return action.getSmartKeyId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnlineCheckinGroup s0(OnlineCheckinGroup onlineCheckinGroup, AbstractC5810n.OnlineCheckInGroupMembersUpdateRequested action) {
        C4448t.f(action, "action");
        return action.getOnlineCheckInGroup();
    }

    public final LiveData<Z8.J> R() {
        return this.experienceShareGroupMemberListMode;
    }

    public final LiveData<PartyGroup> S() {
        return this.group;
    }

    public final LiveData<List<PartyGroup>> T() {
        return this.groups;
    }

    public final LiveData<String> U() {
        return this.invitationCode;
    }

    public final LiveData<OnlineCheckinGroup> V() {
        return this.onlineCheckInGroup;
    }

    public final LiveData<PartyGroup> W() {
        return this.registeredGroup;
    }

    public final LiveData<Exception> X() {
        return this.requestExperienceShareGroupsException;
    }

    public final LiveData<String> Y() {
        return this.reservationNumber;
    }

    public final LiveData<SmartKeyRealmObject> Z() {
        return this.smartKey;
    }

    public final LiveData<String> a0() {
        return this.smartKeyId;
    }

    public final LiveData<OnlineCheckinGroup> b0() {
        return this.updatedOnlineCheckInGroup;
    }

    public final LiveData<Boolean> f0() {
        return this.isSucceededGroupDissolve;
    }

    public final LiveData<Boolean> h0() {
        return this.isSucceededGroupLeave;
    }

    public final LiveData<Boolean> j0() {
        return this.isTicketAndHistoriesUpdatedAfterGroupDissolve;
    }
}
