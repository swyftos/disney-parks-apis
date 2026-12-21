package p296w8;

import Ca.k;
import android.content.Context;
import java.io.IOException;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p257t8.f;
import p283v8.ActionCreate;
import p283v8.a;
import p335z8.AbstractC5794a;
import p337za.G;
import p337za.r;
import p337za.s;

/* JADX INFO: renamed from: w8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lw8/a;", "", "LI7/b;", "avatarLogic", "Lt8/f;", "userInformationLogic", "<init>", "(LI7/b;Lt8/f;)V", "Lv8/b;", "e", "()Lv8/b;", "c", "d", "Landroid/content/Context;", "context", "", "id", "f", "(Landroid/content/Context;J)Lv8/b;", "g", "(J)Lv8/b;", "a", "LI7/b;", "b", "Lt8/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5479a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final I7.b avatarLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: renamed from: w8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$fetchAvatarList$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C0552a extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59034j;

        C0552a(Ca.e<? super C0552a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5479a.this.new C0552a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C0552a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f59034j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C5479a.this.avatarLogic.f(C5479a.this.avatarLogic.d());
            return new AbstractC5794a.IsSucceededAvatarListRequest(true);
        }
    }

    /* JADX INFO: renamed from: w8.a$b */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$getAvatarList$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59036j;

        /* JADX INFO: renamed from: w8.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0553a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d(((Avatar) t10).th(), ((Avatar) t11).th());
            }
        }

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5479a.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59036j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5794a.AvatarListGot(C4423q.T0(C5479a.this.avatarLogic.c(), new C0553a()));
        }
    }

    /* JADX INFO: renamed from: w8.a$c */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$getUserInfoAvatarId$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59038j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5479a.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59038j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            UserInfoRealmObject userInfoRealmObjectM = C5479a.this.userInformationLogic.m();
            return new AbstractC5794a.UserInfoAvatarIdGot(userInfoRealmObjectM != null ? p144kotlin.coroutines.jvm.internal.b.c(userInfoRealmObjectM.Gn()) : null);
        }
    }

    /* JADX INFO: renamed from: w8.a$d */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$requestSetAvatar$1", f = "AvatarSelectScreenActionCreator.kt", l = {49}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f59040j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f59041k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f59042l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f59043m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f59044n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f59046p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f59047q;

        /* JADX INFO: renamed from: w8.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0554a implements Ka.a<G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ca.e<G> f59048a;

            /* JADX WARN: Multi-variable type inference failed */
            C0554a(Ca.e<? super G> eVar) {
                this.f59048a = eVar;
            }

            public final void a() {
                Ca.e<G> eVar = this.f59048a;
                r.Companion companion = r.INSTANCE;
                eVar.resumeWith(r.b(G.f62060a));
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ G invoke() {
                a();
                return G.f62060a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, Context context, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f59046p = j10;
            this.f59047q = context;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5479a.this.new d(this.f59046p, this.f59047q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strFn;
            Object objF = Da.b.f();
            int i10 = this.f59044n;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    Avatar avatarB = C5479a.this.avatarLogic.b(this.f59046p);
                    if (avatarB != null && (strFn = avatarB.Fn()) != null) {
                        C5479a c5479a = C5479a.this;
                        Context context = this.f59047q;
                        this.f59040j = c5479a;
                        this.f59041k = context;
                        this.f59042l = strFn;
                        this.f59043m = this;
                        this.f59044n = 1;
                        k kVar = new k(Da.b.c(this));
                        c5479a.userInformationLogic.i(context, strFn, new C0554a(kVar));
                        Object objA = kVar.a();
                        if (objA == Da.b.f()) {
                            h.c(this);
                        }
                        if (objA == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Exception unused) {
            }
            C5479a.this.avatarLogic.e(this.f59046p);
            return new AbstractC5794a.IsSucceededAvatarSetRequest(this.f59046p);
        }
    }

    /* JADX INFO: renamed from: w8.a$e */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$saveUserInfoAvatar$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59049j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f59051l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f59051l = j10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5479a.this.new e(this.f59051l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f59049j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Avatar avatarB = C5479a.this.avatarLogic.b(this.f59051l);
            if (avatarB != null) {
                C5479a.this.userInformationLogic.n(avatarB);
            }
            if (avatarB == null) {
                avatarB = new Avatar(this.f59051l, null, null, null, null, 30, null);
            }
            return new AbstractC5794a.SucceededSaveAvatar(avatarB);
        }
    }

    public C5479a(I7.b avatarLogic, f userInformationLogic) {
        C4448t.f(avatarLogic, "avatarLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
        this.avatarLogic = avatarLogic;
        this.userInformationLogic = userInformationLogic;
    }

    public final ActionCreate c() {
        return new ActionCreate(new C0552a(null));
    }

    public final ActionCreate d() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate e() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate f(Context context, long id) {
        C4448t.f(context, "context");
        return new ActionCreate(new d(id, context, null));
    }

    public final ActionCreate g(long id) {
        return new ActionCreate(new e(id, null));
    }
}
