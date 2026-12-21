package jp.tokyodisneyresort.portalapp.di.modules;

import C8.BaseFastPassState;
import C8.C0756o;
import C8.LocationState;
import C8.User;
import Xa.C2042c0;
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
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5497d;
import p296w8.C5503e;
import p296w8.C5584r3;
import p296w8.C5615x1;
import p296w8.C5617x3;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/e0;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "a", "()Landroid/app/Application;", "Landroid/app/Application;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3701e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Application application;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ApplicationModule.kt */
    @Metadata(d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u000e2 \u0010\r\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJW\u00100\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104J\u001d\u00108\u001a\b\u0012\u0004\u0012\u000207062\u0006\u00105\u001a\u000202H\u0007¢\u0006\u0004\b8\u00109J\u009f\u0001\u0010S\u001a\u00020R2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010,\u001a\u00020+2\u0006\u0010H\u001a\u00020-2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\u0006\u0010*\u001a\u00020)2\u0006\u0010N\u001a\u00020M2\u0006\u0010(\u001a\u00020'2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u0006H\u0007¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0007¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020X062\u0006\u00105\u001a\u00020UH\u0007¢\u0006\u0004\bY\u0010ZJ\u001f\u0010`\u001a\u00020_2\u0006\u0010\\\u001a\u00020[2\u0006\u0010^\u001a\u00020]H\u0007¢\u0006\u0004\b`\u0010aJ\u000f\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\bc\u0010dJ\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020e062\u0006\u00105\u001a\u00020bH\u0007¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020h2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\bi\u0010jJ\u000f\u0010l\u001a\u00020kH\u0007¢\u0006\u0004\bl\u0010mJ\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020n062\u0006\u00105\u001a\u00020kH\u0007¢\u0006\u0004\bo\u0010pJ\u0017\u0010t\u001a\u00020s2\u0006\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH\u0007¢\u0006\u0004\bw\u0010xJ\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020y062\u0006\u00105\u001a\u00020vH\u0007¢\u0006\u0004\bz\u0010{J'\u0010}\u001a\u00020|2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b}\u0010~J4\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0006\u0010 \u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\u0006\u0010L\u001a\u00020K2\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0013\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J$\u0010\u0089\u0001\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u00062\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008b\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/e0$a;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Landroid/content/Context;", "j", "(Landroid/app/Application;)Landroid/content/Context;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/I;", "Lk7/b;", "providers", "Landroidx/lifecycle/K$b;", "y", "(Ljava/util/Map;)Landroidx/lifecycle/K$b;", "Lv8/d;", "k", "()Lv8/d;", "LW7/d;", "v", "()LW7/d;", "LW7/a;", "e", "()LW7/a;", "dispatcher", "i", "(Lv8/d;)Landroidx/lifecycle/I;", "LY7/e;", "loginLogic", "Ld8/n;", "onlineCheckInLogic", "LG7/d;", "applicationLogic", "Lo8/b;", "spotlightLogic", "Lk8/b;", "recommendFoodsLogic", "Li8/c;", "radioNodeLogic", "La8/f;", "mobileOrderLogic", "LQ7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "onlinePhotoLogic", "Lw8/e;", "h", "(LY7/e;Ld8/n;LG7/d;Lo8/b;Lk8/b;Li8/c;La8/f;LQ7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;)Lw8/e;", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "x", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "wrapper", "Lv8/r;", "LC8/P;", "d", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)Lv8/r;", "Lt8/f;", "userInformationLogic", "Lm8/e;", "reservationLogic", "LO7/e;", "entryRequestLogic", "Lp8/C;", "ticketLogic", "LS7/a;", "deviceTokenLogic", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "photoLogic", "Lq8/a;", "ticketAndHistoryLogic", "LP7/b;", "experienceShareLogic", "Ln8/r;", "reservationTicketSyncLogic", "Ls7/U;", "gaTracker", "context", "Lw8/Q4;", "w", "(LY7/e;Lt8/f;Lm8/e;LO7/e;Lp8/C;LS7/a;LR7/l;Lg8/k;LQ7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Ld8/n;Lq8/a;LP7/b;La8/f;Ln8/r;Li8/c;Ls7/U;Landroid/content/Context;)Lw8/Q4;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "r", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "LC8/u;", "q", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)Lv8/r;", "Lf8/f;", "parkLogic", "LX7/b;", "locationLogic", "Lw8/x1;", "p", "(Lf8/f;LX7/b;)Lw8/x1;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "m", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "LC8/o;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)Lv8/r;", "Lw8/H0;", "l", "(LQ7/f;)Lw8/H0;", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "t", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;", "LC8/D;", "c", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsStoreWrapper;)Lv8/r;", "Lc8/i;", "newsLogic", "Lw8/r3;", "s", "(Lc8/i;)Lw8/r3;", "Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "g", "()Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;", "LC8/a;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/BaseFastPassStoreWrapper;)Lv8/r;", "Lw8/d;", "f", "(LR7/l;Lg8/k;LQ7/f;)Lw8/d;", "Lu8/l;", "videoDownloadLogic", "Lw8/x3;", "u", "(Ld8/n;Lu8/l;LP7/b;Ls7/U;)Lw8/x3;", "Lw8/L0;", "o", "()Lw8/L0;", "Lw7/a;", "clientAnalyticsLogic", "n", "(Landroid/content/Context;Lw7/a;)Ls7/U;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ApplicationModule.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"jp/tokyodisneyresort/portalapp/di/modules/e0$a$a", "Landroidx/lifecycle/K$b;", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0354a implements androidx.lifecycle.K.b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>> f38144b;

            C0354a(Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>> map) {
                this.f38144b = map;
            }

            @Override // androidx.lifecycle.K.b
            public <T extends androidx.p013lifecycle.I> T b(Class<T> modelClass) {
                C4448t.f(modelClass, "modelClass");
                p139k7.b<androidx.p013lifecycle.I> bVar = this.f38144b.get(modelClass);
                if (bVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                androidx.p013lifecycle.I i10 = bVar.get();
                C4448t.d(i10, "null cannot be cast to non-null type T of jp.tokyodisneyresort.portalapp.di.modules.ApplicationModule.Companion.provideViewModelFactory.<no name provided>.create");
                return (T) i10;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final p283v8.r<BaseFastPassState> a(BaseFastPassStoreWrapper wrapper) {
            C4448t.f(wrapper, "wrapper");
            return new p283v8.r<>(new B8.b(), wrapper.getStore(), new p283v8.l());
        }

        public final p283v8.r<C0756o> b(FilterStoreWrapper wrapper) {
            C4448t.f(wrapper, "wrapper");
            return new p283v8.r<>(new B8.h(), wrapper.getStore(), new p204p7.a());
        }

        public final p283v8.r<C8.D> c(NewsStoreWrapper wrapper) {
            C4448t.f(wrapper, "wrapper");
            return new p283v8.r<>(new B8.n(), wrapper.getStore(), new p204p7.a());
        }

        public final p283v8.r<User> d(UserStoreWrapper wrapper) {
            C4448t.f(wrapper, "wrapper");
            return new p283v8.r<>(new B8.r(), wrapper.getUserStore(), new p283v8.l());
        }

        public final W7.a e() {
            return new W7.a(Xa.M.a(Xa.S0.b(null, 1, null).plus(C2042c0.b())));
        }

        public final C5497d f(R7.l fastPassLogic, p088g8.k premierAccessLogic, Q7.f facilityLogic) {
            C4448t.f(fastPassLogic, "fastPassLogic");
            C4448t.f(premierAccessLogic, "premierAccessLogic");
            C4448t.f(facilityLogic, "facilityLogic");
            return new C5497d(fastPassLogic, premierAccessLogic, facilityLogic);
        }

        public final BaseFastPassStoreWrapper g() {
            return new BaseFastPassStoreWrapper(null, 1, null);
        }

        public final C5503e h(Y7.e loginLogic, p049d8.n onlineCheckInLogic, G7.d applicationLogic, p192o8.b spotlightLogic, p140k8.b recommendFoodsLogic, p114i8.c radioNodeLogic, p009a8.f mobileOrderLogic, Q7.f facilityLogic, OnlinePhotoLogic onlinePhotoLogic) {
            C4448t.f(loginLogic, "loginLogic");
            C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
            C4448t.f(applicationLogic, "applicationLogic");
            C4448t.f(spotlightLogic, "spotlightLogic");
            C4448t.f(recommendFoodsLogic, "recommendFoodsLogic");
            C4448t.f(radioNodeLogic, "radioNodeLogic");
            C4448t.f(mobileOrderLogic, "mobileOrderLogic");
            C4448t.f(facilityLogic, "facilityLogic");
            C4448t.f(onlinePhotoLogic, "onlinePhotoLogic");
            return new C5503e(loginLogic, onlineCheckInLogic, applicationLogic, spotlightLogic, recommendFoodsLogic, radioNodeLogic, mobileOrderLogic, facilityLogic, onlinePhotoLogic);
        }

        public final androidx.p013lifecycle.I i(p283v8.d dispatcher) {
            C4448t.f(dispatcher, "dispatcher");
            return new BaseScreenStore(dispatcher);
        }

        public final Context j(Application application) {
            C4448t.f(application, "application");
            Context applicationContext = application.getApplicationContext();
            C4448t.e(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }

        public final p283v8.d k() {
            return new p283v8.d();
        }

        public final p296w8.H0 l(Q7.f facilityLogic) {
            C4448t.f(facilityLogic, "facilityLogic");
            return new p296w8.H0(facilityLogic);
        }

        public final FilterStoreWrapper m() {
            return new FilterStoreWrapper(null, 1, null);
        }

        public final p243s7.U n(Context context, p295w7.a clientAnalyticsLogic) {
            C4448t.f(context, "context");
            C4448t.f(clientAnalyticsLogic, "clientAnalyticsLogic");
            return new p243s7.U(context, clientAnalyticsLogic);
        }

        public final p296w8.L0 o() {
            return new p296w8.L0();
        }

        public final C5615x1 p(p075f8.f parkLogic, X7.b locationLogic) {
            C4448t.f(parkLogic, "parkLogic");
            C4448t.f(locationLogic, "locationLogic");
            return new C5615x1(parkLogic, locationLogic);
        }

        public final p283v8.r<LocationState> q(LocationStoreWrapper wrapper) {
            C4448t.f(wrapper, "wrapper");
            return new p283v8.r<>(new B8.k(), wrapper.getStore(), new p283v8.l());
        }

        public final LocationStoreWrapper r() {
            return new LocationStoreWrapper(null, 1, null);
        }

        public final C5584r3 s(p036c8.i newsLogic) {
            C4448t.f(newsLogic, "newsLogic");
            return new C5584r3(newsLogic);
        }

        public final NewsStoreWrapper t() {
            return new NewsStoreWrapper(null, 1, null);
        }

        public final C5617x3 u(p049d8.n onlineCheckInLogic, p270u8.l videoDownloadLogic, P7.b experienceShareLogic, p243s7.U gaTracker) {
            C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
            C4448t.f(videoDownloadLogic, "videoDownloadLogic");
            C4448t.f(experienceShareLogic, "experienceShareLogic");
            C4448t.f(gaTracker, "gaTracker");
            return new C5617x3(onlineCheckInLogic, videoDownloadLogic, experienceShareLogic, gaTracker);
        }

        public final W7.d v() {
            return new W7.b(C2042c0.b());
        }

        public final p296w8.Q4 w(Y7.e loginLogic, p257t8.f userInformationLogic, p167m8.e reservationLogic, O7.e entryRequestLogic, p205p8.C ticketLogic, S7.a deviceTokenLogic, R7.l fastPassLogic, p088g8.k premierAccessLogic, Q7.f facilityLogic, OnlinePhotoLogic photoLogic, p049d8.n onlineCheckInLogic, p218q8.a ticketAndHistoryLogic, P7.b experienceShareLogic, p009a8.f mobileOrderLogic, p179n8.r reservationTicketSyncLogic, p114i8.c radioNodeLogic, p243s7.U gaTracker, Context context) {
            C4448t.f(loginLogic, "loginLogic");
            C4448t.f(userInformationLogic, "userInformationLogic");
            C4448t.f(reservationLogic, "reservationLogic");
            C4448t.f(entryRequestLogic, "entryRequestLogic");
            C4448t.f(ticketLogic, "ticketLogic");
            C4448t.f(deviceTokenLogic, "deviceTokenLogic");
            C4448t.f(fastPassLogic, "fastPassLogic");
            C4448t.f(premierAccessLogic, "premierAccessLogic");
            C4448t.f(facilityLogic, "facilityLogic");
            C4448t.f(photoLogic, "photoLogic");
            C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
            C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
            C4448t.f(experienceShareLogic, "experienceShareLogic");
            C4448t.f(mobileOrderLogic, "mobileOrderLogic");
            C4448t.f(reservationTicketSyncLogic, "reservationTicketSyncLogic");
            C4448t.f(radioNodeLogic, "radioNodeLogic");
            C4448t.f(gaTracker, "gaTracker");
            C4448t.f(context, "context");
            return new p296w8.Q4(loginLogic, userInformationLogic, reservationLogic, entryRequestLogic, ticketLogic, deviceTokenLogic, fastPassLogic, premierAccessLogic, facilityLogic, photoLogic, onlineCheckInLogic, ticketAndHistoryLogic, experienceShareLogic, mobileOrderLogic, reservationTicketSyncLogic, radioNodeLogic, gaTracker, context);
        }

        public final UserStoreWrapper x() {
            return new UserStoreWrapper(null, 1, null);
        }

        public final androidx.lifecycle.K.b y(Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>> providers) {
            C4448t.f(providers, "providers");
            return new C0354a(providers);
        }

        private Companion() {
        }
    }

    public C3701e0(Application application) {
        C4448t.f(application, "application");
        this.application = application;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }
}
