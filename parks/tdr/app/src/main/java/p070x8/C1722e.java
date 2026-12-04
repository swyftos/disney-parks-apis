package p070x8;

import A8.AbstractC0268c;
import G7.H;
import Y8.AbstractC0579e;
import Y8.C;
import Y8.RadioNodeAdvertiseEvent;
import Y8.t;
import Z7.e;
import android.content.Context;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RecommendFoodsResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.utils.O;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 12\u00020\u0001:\u00019BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010\u001fJ\r\u0010#\u001a\u00020\u001b¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001b¢\u0006\u0004\b'\u0010\u001fJ\u0015\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001b¢\u0006\u0004\b,\u0010\u001fJ\u0015\u0010/\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u001b¢\u0006\u0004\b1\u0010\u001fJ\u0015\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u001b¢\u0006\u0004\b6\u0010\u001fJ\r\u00107\u001a\u00020\u001b¢\u0006\u0004\b7\u0010\u001fJ\r\u00108\u001a\u00020\u001b¢\u0006\u0004\b8\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lx8/e;", "", "LZ7/e;", "loginLogic", "Le8/n;", "onlineCheckInLogic", "LJ7/c;", "applicationLogic", "Lo8/b;", "spotlightLogic", "Ll8/b;", "recommendFoodsLogic", "Lj8/c;", "radioNodeLogic", "Lb8/f;", "mobileOrderLogic", "LT7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "onlinePhotoLogic", "<init>", "(LZ7/e;Le8/n;LJ7/c;Lo8/b;Ll8/b;Lj8/c;Lb8/f;LT7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;)V", "Landroid/content/Context;", "context", "", "receiptNo", "hotelCodeValue", "Lw8/b;", "u", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "w", "()Lw8/b;", "q", "(Landroid/content/Context;)Lw8/b;", "r", "p", "orderId", "v", "(Ljava/lang/String;)Lw8/b;", "m", "LQ7/a;", "deepLinkInfo", "x", "(LQ7/a;)Lw8/b;", "o", "LY8/e;", "event", "s", "(LY8/e;)Lw8/b;", "j", "LQ7/b;", "result", "t", "(LQ7/b;)Lw8/b;", "k", "n", "l", "a", "LZ7/e;", "b", "Le8/n;", "c", "LJ7/c;", "d", "Lo8/b;", "e", "Ll8/b;", "f", "Lj8/c;", "g", "Lb8/f;", "h", "LT7/f;", "i", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1722e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e loginLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final e8.n onlineCheckInLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final J7.c applicationLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final o8.b spotlightLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final l8.b recommendFoodsLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final j8.c radioNodeLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final OnlinePhotoLogic onlinePhotoLogic;

    /* JADX INFO: renamed from: x8.e$b */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$clearDeepLinkInfo$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(eVar);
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
            return AbstractC0268c.a.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$c */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$clearDeepLinkStartServiceResult$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(eVar);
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
            return AbstractC0268c.d.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$d */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$clearPhotoKeys$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC0268c.h.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$fetchMobileOrderOrders$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C0199e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        C0199e(Ca.e<? super C0199e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new C0199e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((C0199e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C1722e.this.mobileOrderLogic.q(C1722e.this.mobileOrderLogic.n());
            return AbstractC0268c.g.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$f */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$fetchPhotoKeys$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        f(Ca.e<? super f> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new f(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C1722e.this.onlinePhotoLogic.G(C1722e.this.onlinePhotoLogic.x());
            return AbstractC0268c.i.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$g */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$fetchRadioNodePrefAndTokens$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        g(Ca.e<? super g> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new g(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (C1722e.this.loginLogic.e().f()) {
                RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = C1722e.this.radioNodeLogic.d();
                if (radioNodeTokenRealmObjectD == null || (radioNodeTokenRealmObjectD.cn() && radioNodeTokenRealmObjectD.bn().before(new Date()))) {
                    H hE = C1722e.this.radioNodeLogic.e();
                    C1722e.this.radioNodeLogic.f(hE);
                    if (hE.c()) {
                        RadioNodeTokenRealmObject radioNodeTokenRealmObjectD2 = C1722e.this.radioNodeLogic.d();
                        if (radioNodeTokenRealmObjectD2 != null) {
                            X8.a.a.b(new RadioNodeAdvertiseEvent(true, radioNodeTokenRealmObjectD2.an()));
                        }
                    } else {
                        X8.a.a.b(new RadioNodeAdvertiseEvent(false, null, 2, null));
                    }
                } else if (radioNodeTokenRealmObjectD.cn() && !jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.d()) {
                    X8.a.a.b(new RadioNodeAdvertiseEvent(true, radioNodeTokenRealmObjectD.an()));
                } else if (!radioNodeTokenRealmObjectD.cn()) {
                    X8.a.a.b(new RadioNodeAdvertiseEvent(false, null, 2, null));
                }
            }
            return AbstractC0268c.f.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$h */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$fetchRecommendFoods$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        h(Ca.e<? super h> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new h(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            RecommendFoodsResponse recommendFoodsResponseD = C1722e.this.recommendFoodsLogic.d();
            if (recommendFoodsResponseD == null) {
                return AbstractC0268c.f.a;
            }
            C1722e.this.recommendFoodsLogic.e(recommendFoodsResponseD);
            X8.a.a.b(new C());
            return new AbstractC0268c.RecommendFoodsGot(recommendFoodsResponseD);
        }
    }

    /* JADX INFO: renamed from: x8.e$i */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$fetchSmartKeyStatusesByWorker$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ Context l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Context context, Ca.e<? super i> eVar) {
            super(1, eVar);
            this.l = context;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new i(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((i) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!C1722e.this.loginLogic.e().f()) {
                return AbstractC0268c.f.a;
            }
            List listM = C1722e.this.onlineCheckInLogic.M();
            G7.m mVarE0 = C1722e.this.onlineCheckInLogic.e0();
            if (mVarE0 != null) {
                C1722e c1722e = C1722e.this;
                Context context = this.l;
                c1722e.onlineCheckInLogic.A(context);
                c1722e.onlineCheckInLogic.k0(context, mVarE0);
            }
            NoticeSmartKeyData noticeSmartKeyDataH = C1722e.this.onlineCheckInLogic.H(listM, C1722e.this.onlineCheckInLogic.M());
            X8.a.a.b(new Y8.H());
            return new AbstractC0268c.SmartKeyNoticeGot(noticeSmartKeyDataH);
        }
    }

    /* JADX INFO: renamed from: x8.e$j */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$fetchSpotlight$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        j(Ca.e<? super j> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new j(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((j) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            SpotlightResponse spotlightResponseC = C1722e.this.spotlightLogic.c();
            if (spotlightResponseC == null) {
                return AbstractC0268c.f.a;
            }
            C1722e.this.spotlightLogic.d(spotlightResponseC);
            return new AbstractC0268c.SpotlightGot(spotlightResponseC);
        }
    }

    /* JADX INFO: renamed from: x8.e$k */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$findDeepLinkInfo$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ AbstractC0579e k;
        final /* synthetic */ C1722e l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(AbstractC0579e abstractC0579e, C1722e c1722e, Ca.e<? super k> eVar) {
            super(1, eVar);
            this.k = abstractC0579e;
            this.l = c1722e;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new k(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((k) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            AbstractC0579e abstractC0579e = this.k;
            if (abstractC0579e instanceof AbstractC0579e.ShowRestaurantDetailDeepLink) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.f(this.l.facilityLogic.C(((AbstractC0579e.ShowRestaurantDetailDeepLink) this.k).getFacilityCode())));
            }
            if (abstractC0579e instanceof AbstractC0579e.ShowAttractionDetailDeepLink) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.a(this.l.facilityLogic.i(((AbstractC0579e.ShowAttractionDetailDeepLink) this.k).getFacilityCode())));
            }
            if (abstractC0579e instanceof AbstractC0579e.ShowInAppFacilityDetailDeepLink) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.b(this.l.facilityLogic.t(((AbstractC0579e.ShowInAppFacilityDetailDeepLink) this.k).getFacilityCode())));
            }
            if (abstractC0579e instanceof AbstractC0579e.ShowMobileOrderDetailDeepLink) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.d(((AbstractC0579e.ShowMobileOrderDetailDeepLink) abstractC0579e).getMobileOrderId()));
            }
            if (abstractC0579e instanceof AbstractC0579e.ShowTpsShoppingDeepLink) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.l(((AbstractC0579e.ShowTpsShoppingDeepLink) abstractC0579e).getIntent()));
            }
            if (abstractC0579e instanceof AbstractC0579e.d) {
                return new AbstractC0268c.DeepLinkInfoFound(Q7.a.c.a);
            }
            if (abstractC0579e instanceof AbstractC0579e.ShowReceivedTicketDeepLink) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.e(((AbstractC0579e.ShowReceivedTicketDeepLink) abstractC0579e).getTicket()));
            }
            if (abstractC0579e instanceof AbstractC0579e.f) {
                return new AbstractC0268c.DeepLinkInfoFound(Q7.a.h.a);
            }
            if (abstractC0579e instanceof AbstractC0579e.g) {
                return new AbstractC0268c.DeepLinkInfoFound(Q7.a.i.a);
            }
            if (abstractC0579e instanceof AbstractC0579e.j) {
                return new AbstractC0268c.DeepLinkInfoFound(Q7.a.j.a);
            }
            if (abstractC0579e instanceof AbstractC0579e.k) {
                return new AbstractC0268c.DeepLinkInfoFound(Q7.a.k.a);
            }
            if (abstractC0579e instanceof AbstractC0579e.ShowBrazeDeepLinkUri) {
                return new AbstractC0268c.DeepLinkInfoFound(new Q7.a.g(((AbstractC0579e.ShowBrazeDeepLinkUri) abstractC0579e).getDecodeUriData()));
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: x8.e$l */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$findDeepLinkStartServiceResult$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ Q7.b k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Q7.b bVar, Ca.e<? super l> eVar) {
            super(1, eVar);
            this.k = bVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new l(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((l) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0268c.DeepLinkStartServiceResultFound(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.e$m */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$getSmartKeyPush$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ Context n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str, String str2, Context context, Ca.e<? super m> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
            this.n = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G f(C1722e c1722e, Context context) {
            G7.m mVarE0 = c1722e.onlineCheckInLogic.e0();
            if (mVarE0 != null) {
                c1722e.onlineCheckInLogic.A(context);
                c1722e.onlineCheckInLogic.k0(context, mVarE0);
            }
            return G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new m(this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((m) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!C1722e.this.loginLogic.e().f()) {
                return AbstractC0268c.f.a;
            }
            final C1722e c1722e = C1722e.this;
            final Context context = this.n;
            O.d("BaseScreenActionCreator", new Ka.a() { // from class: x8.f
                @Override // Ka.a
                public final Object invoke() {
                    return C1722e.m.f(c1722e, context);
                }
            });
            return new AbstractC0268c.SmartKeyServiceDataGot(C1722e.this.onlineCheckInLogic.N(this.l, this.m));
        }
    }

    /* JADX INFO: renamed from: x8.e$n */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$handleMobileOrderMessage$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str, Ca.e<? super n> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new n(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((n) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C1722e.this.mobileOrderLogic.q(C1722e.this.mobileOrderLogic.n());
            X8.a.a.b(new t(this.l));
            return AbstractC0268c.f.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$o */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$requestMasterDataService$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        o(Ca.e<? super o> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1722e.this.new o(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((o) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8K = C1722e.this.applicationLogic.k();
            if (applicationGeneralMasterResponseV8K != null) {
                C1722e.this.applicationLogic.n(applicationGeneralMasterResponseV8K);
            }
            return AbstractC0268c.f.a;
        }
    }

    /* JADX INFO: renamed from: x8.e$p */
    /* JADX INFO: compiled from: BaseScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BaseScreenActionCreator$saveDeepLinkInfoWhenLogin$1", f = "BaseScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ Q7.a k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Q7.a aVar, Ca.e<? super p> eVar) {
            super(1, eVar);
            this.k = aVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new p(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((p) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0268c.DeepLinkInfoSavedWhenLoginIn(this.k);
        }
    }

    public C1722e(e loginLogic, e8.n onlineCheckInLogic, J7.c applicationLogic, o8.b spotlightLogic, l8.b recommendFoodsLogic, j8.c radioNodeLogic, b8.f mobileOrderLogic, T7.f facilityLogic, OnlinePhotoLogic onlinePhotoLogic) {
        C1346t.f(loginLogic, "loginLogic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C1346t.f(applicationLogic, "applicationLogic");
        C1346t.f(spotlightLogic, "spotlightLogic");
        C1346t.f(recommendFoodsLogic, "recommendFoodsLogic");
        C1346t.f(radioNodeLogic, "radioNodeLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(onlinePhotoLogic, "onlinePhotoLogic");
        this.loginLogic = loginLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
        this.applicationLogic = applicationLogic;
        this.spotlightLogic = spotlightLogic;
        this.recommendFoodsLogic = recommendFoodsLogic;
        this.radioNodeLogic = radioNodeLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.facilityLogic = facilityLogic;
        this.onlinePhotoLogic = onlinePhotoLogic;
    }

    public final ActionCreate j() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate k() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate l() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate m() {
        return new ActionCreate(new C0199e(null));
    }

    public final ActionCreate n() {
        return new ActionCreate(new f(null));
    }

    public final ActionCreate o() {
        return new ActionCreate(new g(null));
    }

    public final ActionCreate p() {
        return new ActionCreate(new h(null));
    }

    public final ActionCreate q(Context context) {
        C1346t.f(context, "context");
        return new ActionCreate(new i(context, null));
    }

    public final ActionCreate r() {
        return new ActionCreate(new j(null));
    }

    public final ActionCreate s(AbstractC0579e event) {
        C1346t.f(event, "event");
        return new ActionCreate(new k(event, this, null));
    }

    public final ActionCreate t(Q7.b result) {
        C1346t.f(result, "result");
        return new ActionCreate(new l(result, null));
    }

    public final ActionCreate u(Context context, String receiptNo, String hotelCodeValue) {
        C1346t.f(context, "context");
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(hotelCodeValue, "hotelCodeValue");
        return new ActionCreate(new m(receiptNo, hotelCodeValue, context, null));
    }

    public final ActionCreate v(String orderId) {
        C1346t.f(orderId, "orderId");
        return new ActionCreate(new n(orderId, null));
    }

    public final ActionCreate w() {
        return new ActionCreate(new o(null));
    }

    public final ActionCreate x(Q7.a deepLinkInfo) {
        C1346t.f(deepLinkInfo, "deepLinkInfo");
        return new ActionCreate(new p(deepLinkInfo, null));
    }
}
