package p070x8;

import A8.E;
import T7.f;
import T7.h;
import U7.y0;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006 "}, d2 = {"Lx8/J1;", "", "Ld8/b;", "brazeNewsLogic", "LT7/f;", "facilityLogic", "Ls8/a;", "tpsUrlLogic", "<init>", "(Ld8/b;LT7/f;Ls8/a;)V", "", "id", "Lw8/b;", "e", "(Ljava/lang/String;)Lw8/b;", "facilityCode", "f", "h", "()Lw8/b;", "g", "processValue", "LT7/h;", "type", "d", "(Ljava/lang/String;LT7/h;)Lw8/b;", "a", "Ld8/b;", "c", "()Ld8/b;", "b", "LT7/f;", "Ls8/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class J1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d8.b brazeNewsLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final s8.a tpsUrlLogic;

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getFacilityCode$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ h k;
        final /* synthetic */ J1 l;
        final /* synthetic */ String m;

        /* JADX INFO: renamed from: x8.J1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0195a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[h.values().length];
                try {
                    iArr[h.b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[h.c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[h.d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[h.f.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[h.e.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, J1 j1, String str, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.k = hVar;
            this.l = j1;
            this.m = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            O7.l lVar;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int i = C0195a.a[this.k.ordinal()];
            if (i == 1) {
                lVar = O7.l.b;
            } else if (i == 2) {
                lVar = O7.l.c;
            } else if (i == 3) {
                lVar = O7.l.d;
            } else if (i == 4) {
                lVar = O7.l.e;
            } else {
                if (i != 5) {
                    throw new IllegalStateException("Unexpected Calls: " + this.l);
                }
                lVar = O7.l.f;
            }
            P7.a aVarS = this.l.facilityLogic.s(this.m, lVar);
            if (aVarS != null) {
                return new E.MessageDetailFacilityGot(aVarS);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getNews$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return J1.this.new b(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PushNotificationNewsRealmObject pushNotificationNewsRealmObjectB = J1.this.getBrazeNewsLogic().b(this.l);
            return new E.MessageGot(pushNotificationNewsRealmObjectB != null ? new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry(pushNotificationNewsRealmObjectB) : null);
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getRestaurantMenuUrl$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return J1.this.new c(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            String strGn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Restaurant restaurantC = J1.this.facilityLogic.C(this.l);
            if (restaurantC == null || (strGn = restaurantC.gn()) == null) {
                throw new DataNotFoundException();
            }
            return new E.MessageDetailRestaurantMenuUrlGot(strGn);
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getTpsBaseUrl$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String strA = y0.a(O7.y0.j);
            if (strA.length() <= 0) {
                strA = null;
            }
            if (strA != null) {
                return new E.MessageDetailTpsBaseUrlGot(strA);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getTpsToken$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return J1.this.new e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new E.MessageDetailTpsTokenGot(J1.this.tpsUrlLogic.h().a());
        }
    }

    @o7.a
    public J1(d8.b brazeNewsLogic, f facilityLogic, s8.a tpsUrlLogic) {
        C1346t.f(brazeNewsLogic, "brazeNewsLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(tpsUrlLogic, "tpsUrlLogic");
        this.brazeNewsLogic = brazeNewsLogic;
        this.facilityLogic = facilityLogic;
        this.tpsUrlLogic = tpsUrlLogic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final d8.b getBrazeNewsLogic() {
        return this.brazeNewsLogic;
    }

    public final ActionCreate d(String processValue, h type) {
        C1346t.f(processValue, "processValue");
        C1346t.f(type, "type");
        return new ActionCreate(new a(type, this, processValue, null));
    }

    public final ActionCreate e(String id) {
        C1346t.f(id, "id");
        return new ActionCreate(new b(id, null));
    }

    public final ActionCreate f(String facilityCode) {
        C1346t.f(facilityCode, "facilityCode");
        return new ActionCreate(new c(facilityCode, null));
    }

    public final ActionCreate g() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate h() {
        return new ActionCreate(new e(null));
    }
}
