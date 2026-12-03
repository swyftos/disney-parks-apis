package p070x8;

import A8.AbstractC0266a;
import Ca.k;
import android.content.Context;
import java.util.Comparator;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.r;
import p079za.s;
import t8.f;

/* JADX INFO: renamed from: x8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lx8/a;", "", "LL7/b;", "avatarLogic", "Lt8/f;", "userInformationLogic", "<init>", "(LL7/b;Lt8/f;)V", "Lw8/b;", "e", "()Lw8/b;", "c", "d", "Landroid/content/Context;", "context", "", "id", "f", "(Landroid/content/Context;J)Lw8/b;", "g", "(J)Lw8/b;", "a", "LL7/b;", "b", "Lt8/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1702a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final L7.b avatarLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: renamed from: x8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$fetchAvatarList$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C0196a extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        C0196a(Ca.e<? super C0196a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1702a.this.new C0196a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C0196a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C1702a.this.avatarLogic.f(C1702a.this.avatarLogic.d());
            return new AbstractC0266a.IsSucceededAvatarListRequest(true);
        }
    }

    /* JADX INFO: renamed from: x8.a$b */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$getAvatarList$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        /* JADX INFO: renamed from: x8.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0197a<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(((Avatar) t).Zg(), ((Avatar) t2).Zg());
            }
        }

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1702a.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0266a.AvatarListGot(C1321q.T0(C1702a.this.avatarLogic.c(), new C0197a()));
        }
    }

    /* JADX INFO: renamed from: x8.a$c */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$getUserInfoAvatarId$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1702a.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            UserInfoRealmObject userInfoRealmObjectM = C1702a.this.userInformationLogic.m();
            return new AbstractC0266a.UserInfoAvatarIdGot(userInfoRealmObjectM != null ? p032kotlin.coroutines.jvm.internal.b.c(userInfoRealmObjectM.an()) : null);
        }
    }

    /* JADX INFO: renamed from: x8.a$d */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$requestSetAvatar$1", f = "AvatarSelectScreenActionCreator.kt", l = {49}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super a>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;
        final /* synthetic */ long p;
        final /* synthetic */ Context q;

        /* JADX INFO: renamed from: x8.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class C0198a implements Ka.a<G> {
            final /* synthetic */ Ca.e<G> a;

            /* JADX WARN: Multi-variable type inference failed */
            C0198a(Ca.e<? super G> eVar) {
                this.a = eVar;
            }

            public final void a() {
                Ca.e<G> eVar = this.a;
                r.Companion companion = r.INSTANCE;
                eVar.resumeWith(r.b(G.a));
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ G invoke() {
                a();
                return G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j, Context context, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.p = j;
            this.q = context;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1702a.this.new d(this.p, this.q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strZm;
            Object objF = Da.b.f();
            int i = this.n;
            try {
                if (i == 0) {
                    s.b(obj);
                    Avatar avatarB = C1702a.this.avatarLogic.b(this.p);
                    if (avatarB != null && (strZm = avatarB.Zm()) != null) {
                        C1702a c1702a = C1702a.this;
                        Context context = this.q;
                        this.j = c1702a;
                        this.k = context;
                        this.l = strZm;
                        this.m = this;
                        this.n = 1;
                        k kVar = new k(Da.b.c(this));
                        c1702a.userInformationLogic.i(context, strZm, new C0198a(kVar));
                        Object objA = kVar.a();
                        if (objA == Da.b.f()) {
                            h.c(this);
                        }
                        if (objA == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Exception unused) {
            }
            C1702a.this.avatarLogic.e(this.p);
            return new AbstractC0266a.IsSucceededAvatarSetRequest(this.p);
        }
    }

    /* JADX INFO: renamed from: x8.a$e */
    /* JADX INFO: compiled from: AvatarSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.AvatarSelectScreenActionCreator$saveUserInfoAvatar$1", f = "AvatarSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ long l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.l = j;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1702a.this.new e(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Avatar avatarB = C1702a.this.avatarLogic.b(this.l);
            if (avatarB != null) {
                C1702a.this.userInformationLogic.n(avatarB);
            }
            if (avatarB == null) {
                avatarB = new Avatar(this.l, (String) null, (String) null, (String) null, (String) null, 30, (C1338k) null);
            }
            return new AbstractC0266a.SucceededSaveAvatar(avatarB);
        }
    }

    public C1702a(L7.b avatarLogic, f userInformationLogic) {
        C1346t.f(avatarLogic, "avatarLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        this.avatarLogic = avatarLogic;
        this.userInformationLogic = userInformationLogic;
    }

    public final ActionCreate c() {
        return new ActionCreate(new C0196a(null));
    }

    public final ActionCreate d() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate e() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate f(Context context, long id) {
        C1346t.f(context, "context");
        return new ActionCreate(new d(id, context, null));
    }

    public final ActionCreate g(long id) {
        return new ActionCreate(new e(id, null));
    }
}
