package jp.tokyodisneyresort.portalapp.di.modules;

import android.app.Application;
import android.content.Context;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/e0;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "a", "()Landroid/app/Application;", "Landroid/app/Application;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1677e0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Application application;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ApplicationModule.kt */
    @Metadata(d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u000e2 \u0010\r\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JW\u0010*\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010/\u001a\u00020,H\u0007¢\u0006\u0004\b2\u00103J\u0097\u0001\u0010K\u001a\u00020J2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010&\u001a\u00020%2\u0006\u0010B\u001a\u00020'2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0006H\u0007¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bN\u0010OJ\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020P002\u0006\u0010/\u001a\u00020MH\u0007¢\u0006\u0004\bQ\u0010RJ\u001f\u0010X\u001a\u00020W2\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020UH\u0007¢\u0006\u0004\bX\u0010YJ\u000f\u0010[\u001a\u00020ZH\u0007¢\u0006\u0004\b[\u0010\\J\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020]002\u0006\u0010/\u001a\u00020ZH\u0007¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020`2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u00020cH\u0007¢\u0006\u0004\bd\u0010eJ\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020f002\u0006\u0010/\u001a\u00020cH\u0007¢\u0006\u0004\bg\u0010hJ\u0017\u0010l\u001a\u00020k2\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bl\u0010mJ\u000f\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bo\u0010pJ\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020q002\u0006\u0010/\u001a\u00020nH\u0007¢\u0006\u0004\br\u0010sJ'\u0010u\u001a\u00020t2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\bu\u0010vJ/\u0010z\u001a\u00020y2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010x\u001a\u00020w2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bz\u0010{J\u000f\u0010}\u001a\u00020|H\u0007¢\u0006\u0004\b}\u0010~J#\u0010\u0081\u0001\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00062\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0007¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0083\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/e0$a;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Landroid/content/Context;", "i", "(Landroid/app/Application;)Landroid/content/Context;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/I;", "Lo7/b;", "providers", "Landroidx/lifecycle/K$b;", "w", "(Ljava/util/Map;)Landroidx/lifecycle/K$b;", "Lw8/d;", "j", "()Lw8/d;", "dispatcher", "h", "(Lw8/d;)Landroidx/lifecycle/I;", "LZ7/e;", "loginLogic", "Le8/n;", "onlineCheckInLogic", "LJ7/c;", "applicationLogic", "Lo8/b;", "spotlightLogic", "Ll8/b;", "recommendFoodsLogic", "Lj8/c;", "radioNodeLogic", "Lb8/f;", "mobileOrderLogic", "LT7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "onlinePhotoLogic", "Lx8/e;", "g", "(LZ7/e;Le8/n;LJ7/c;Lo8/b;Ll8/b;Lj8/c;Lb8/f;LT7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;)Lx8/e;", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "v", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "wrapper", "Lw8/q;", "LD8/O;", "d", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)Lw8/q;", "Lt8/f;", "userInformationLogic", "Ln8/e;", "reservationLogic", "LR7/e;", "entryRequestLogic", "Lp8/q;", "ticketLogic", "LV7/a;", "deviceTokenLogic", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "photoLogic", "Lq8/a;", "ticketAndHistoryLogic", "LS7/b;", "experienceShareLogic", "Lw7/U;", "gaTracker", "context", "Lx8/o4;", "u", "(LZ7/e;Lt8/f;Ln8/e;LR7/e;Lp8/q;LV7/a;LU7/l;Lh8/k;LT7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Le8/n;Lq8/a;LS7/b;Lb8/f;Lj8/c;Lw7/U;Landroid/content/Context;)Lx8/o4;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "q", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "LD8/u;", "p", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)Lw8/q;", "Lg8/f;", "parkLogic", "LY7/b;", "locationLogic", "Lx8/s1;", "o", "(Lg8/f;LY7/b;)Lx8/s1;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "l", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "LD8/o;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)Lw8/q;", "Lx8/D0;", "k", "(LT7/f;)Lx8/D0;", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "s", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "LD8/C;", "c", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;)Lw8/q;", "Ld8/i;", "newsLogic", "Lx8/R2;", "r", "(Ld8/i;)Lx8/R2;", "Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "f", "()Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "LD8/a;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;)Lw8/q;", "Lx8/d;", "e", "(LU7/l;Lh8/k;LT7/f;)Lx8/d;", "Lu8/b;", "videoDownloadLogic", "Lx8/X2;", "t", "(Le8/n;Lu8/b;LS7/b;Lw7/U;)Lx8/X2;", "Lx8/H0;", "n", "()Lx8/H0;", "LA7/a;", "clientAnalyticsLogic", "m", "(Landroid/content/Context;LA7/a;)Lw7/U;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ApplicationModule.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/di/modules/e0$a$a", "Landroidx/lifecycle/K$b;", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0089a implements androidx.lifecycle.K.b {
            final /* synthetic */ Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> b;

            C0089a(Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> map) {
                this.b = map;
            }

            public <T extends androidx.lifecycle.I> T a(Class<T> modelClass) {
                kotlin.jvm.internal.t.f(modelClass, "modelClass");
                p042o7.b<androidx.lifecycle.I> bVar = this.b.get(modelClass);
                if (bVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                androidx.lifecycle.I i = bVar.get();
                kotlin.jvm.internal.t.d(i, "null cannot be cast to non-null type T of jp.tokyodisneyresort.portalapp.di.modules.ApplicationModule.Companion.provideViewModelFactory.<no name provided>.create");
                return (T) i;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final w8.q<D8.a> a(BaseFastPassStoreWrapper wrapper) {
            kotlin.jvm.internal.t.f(wrapper, "wrapper");
            return new w8.q<>(new C8.b(), wrapper.a(), new p048q7.a[]{new w8.k()});
        }

        public final w8.q<D8.o> b(FilterStoreWrapper wrapper) {
            kotlin.jvm.internal.t.f(wrapper, "wrapper");
            return new w8.q<>(new C8.h(), wrapper.a(), new p048q7.a[]{new p057t7.a()});
        }

        public final w8.q<D8.C> c(NewsStoreWrapper wrapper) {
            kotlin.jvm.internal.t.f(wrapper, "wrapper");
            return new w8.q<>(new C8.n(), wrapper.a(), new p048q7.a[]{new p057t7.a()});
        }

        public final w8.q<D8.O> d(UserStoreWrapper wrapper) {
            kotlin.jvm.internal.t.f(wrapper, "wrapper");
            return new w8.q<>(new C8.r(), wrapper.a(), new p048q7.a[]{new w8.k()});
        }

        public final x8.d e(U7.l fastPassLogic, h8.k premierAccessLogic, T7.f facilityLogic) {
            kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
            kotlin.jvm.internal.t.f(premierAccessLogic, "premierAccessLogic");
            kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
            return new x8.d(fastPassLogic, premierAccessLogic, facilityLogic);
        }

        public final BaseFastPassStoreWrapper f() {
            return new BaseFastPassStoreWrapper((D8.b) null, 1, (kotlin.jvm.internal.k) null);
        }

        public final x8.e g(Z7.e loginLogic, e8.n onlineCheckInLogic, J7.c applicationLogic, o8.b spotlightLogic, l8.b recommendFoodsLogic, j8.c radioNodeLogic, b8.f mobileOrderLogic, T7.f facilityLogic, OnlinePhotoLogic onlinePhotoLogic) {
            kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
            kotlin.jvm.internal.t.f(onlineCheckInLogic, "onlineCheckInLogic");
            kotlin.jvm.internal.t.f(applicationLogic, "applicationLogic");
            kotlin.jvm.internal.t.f(spotlightLogic, "spotlightLogic");
            kotlin.jvm.internal.t.f(recommendFoodsLogic, "recommendFoodsLogic");
            kotlin.jvm.internal.t.f(radioNodeLogic, "radioNodeLogic");
            kotlin.jvm.internal.t.f(mobileOrderLogic, "mobileOrderLogic");
            kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
            kotlin.jvm.internal.t.f(onlinePhotoLogic, "onlinePhotoLogic");
            return new x8.e(loginLogic, onlineCheckInLogic, applicationLogic, spotlightLogic, recommendFoodsLogic, radioNodeLogic, mobileOrderLogic, facilityLogic, onlinePhotoLogic);
        }

        public final androidx.lifecycle.I h(w8.d dispatcher) {
            kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
            return new BaseScreenStore(dispatcher);
        }

        public final Context i(Application application) {
            kotlin.jvm.internal.t.f(application, "application");
            Context applicationContext = application.getApplicationContext();
            kotlin.jvm.internal.t.e(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }

        public final w8.d j() {
            return new w8.d();
        }

        public final x8.D0 k(T7.f facilityLogic) {
            kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
            return new x8.D0(facilityLogic);
        }

        public final FilterStoreWrapper l() {
            return new FilterStoreWrapper((D8.p) null, 1, (kotlin.jvm.internal.k) null);
        }

        public final p069w7.U m(Context context, Xa.a clientAnalyticsLogic) {
            kotlin.jvm.internal.t.f(context, "context");
            kotlin.jvm.internal.t.f(clientAnalyticsLogic, "clientAnalyticsLogic");
            return new p069w7.U(context, clientAnalyticsLogic);
        }

        public final x8.H0 n() {
            return new x8.H0();
        }

        public final x8.s1 o(g8.f parkLogic, Y7.b locationLogic) {
            kotlin.jvm.internal.t.f(parkLogic, "parkLogic");
            kotlin.jvm.internal.t.f(locationLogic, "locationLogic");
            return new x8.s1(parkLogic, locationLogic);
        }

        public final w8.q<D8.u> p(LocationStoreWrapper wrapper) {
            kotlin.jvm.internal.t.f(wrapper, "wrapper");
            return new w8.q<>(new C8.k(), wrapper.a(), new p048q7.a[]{new w8.k()});
        }

        public final LocationStoreWrapper q() {
            return new LocationStoreWrapper((D8.v) null, 1, (kotlin.jvm.internal.k) null);
        }

        public final x8.R2 r(d8.i newsLogic) {
            kotlin.jvm.internal.t.f(newsLogic, "newsLogic");
            return new x8.R2(newsLogic);
        }

        public final NewsStoreWrapper s() {
            return new NewsStoreWrapper((D8.D) null, 1, (kotlin.jvm.internal.k) null);
        }

        public final x8.X2 t(e8.n onlineCheckInLogic, u8.b videoDownloadLogic, S7.b experienceShareLogic, p069w7.U gaTracker) {
            kotlin.jvm.internal.t.f(onlineCheckInLogic, "onlineCheckInLogic");
            kotlin.jvm.internal.t.f(videoDownloadLogic, "videoDownloadLogic");
            kotlin.jvm.internal.t.f(experienceShareLogic, "experienceShareLogic");
            kotlin.jvm.internal.t.f(gaTracker, "gaTracker");
            return new x8.X2(onlineCheckInLogic, videoDownloadLogic, experienceShareLogic, gaTracker);
        }

        public final x8.o4 u(Z7.e loginLogic, t8.f userInformationLogic, n8.e reservationLogic, R7.e entryRequestLogic, p8.q ticketLogic, V7.a deviceTokenLogic, U7.l fastPassLogic, h8.k premierAccessLogic, T7.f facilityLogic, OnlinePhotoLogic photoLogic, e8.n onlineCheckInLogic, q8.a ticketAndHistoryLogic, S7.b experienceShareLogic, b8.f mobileOrderLogic, j8.c radioNodeLogic, p069w7.U gaTracker, Context context) {
            kotlin.jvm.internal.t.f(loginLogic, "loginLogic");
            kotlin.jvm.internal.t.f(userInformationLogic, "userInformationLogic");
            kotlin.jvm.internal.t.f(reservationLogic, "reservationLogic");
            kotlin.jvm.internal.t.f(entryRequestLogic, "entryRequestLogic");
            kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
            kotlin.jvm.internal.t.f(deviceTokenLogic, "deviceTokenLogic");
            kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
            kotlin.jvm.internal.t.f(premierAccessLogic, "premierAccessLogic");
            kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
            kotlin.jvm.internal.t.f(photoLogic, "photoLogic");
            kotlin.jvm.internal.t.f(onlineCheckInLogic, "onlineCheckInLogic");
            kotlin.jvm.internal.t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
            kotlin.jvm.internal.t.f(experienceShareLogic, "experienceShareLogic");
            kotlin.jvm.internal.t.f(mobileOrderLogic, "mobileOrderLogic");
            kotlin.jvm.internal.t.f(radioNodeLogic, "radioNodeLogic");
            kotlin.jvm.internal.t.f(gaTracker, "gaTracker");
            kotlin.jvm.internal.t.f(context, "context");
            return new x8.o4(loginLogic, userInformationLogic, reservationLogic, entryRequestLogic, ticketLogic, deviceTokenLogic, fastPassLogic, premierAccessLogic, facilityLogic, photoLogic, onlineCheckInLogic, ticketAndHistoryLogic, experienceShareLogic, mobileOrderLogic, radioNodeLogic, gaTracker, context);
        }

        public final UserStoreWrapper v() {
            return new UserStoreWrapper((D8.P) null, 1, (kotlin.jvm.internal.k) null);
        }

        public final androidx.lifecycle.K.b w(Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> providers) {
            kotlin.jvm.internal.t.f(providers, "providers");
            return new C0089a(providers);
        }

        private Companion() {
        }
    }

    public C1677e0(Application application) {
        kotlin.jvm.internal.t.f(application, "application");
        this.application = application;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }
}
