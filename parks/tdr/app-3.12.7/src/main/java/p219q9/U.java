package p219q9;

import A8.b;
import C8.LoadingScreen;
import C8.LocationState;
import C8.User;
import K8.Z;
import Ka.l;
import Ka.p;
import L7.K0;
import X8.ShowSnackbarEvent;
import Xb.e;
import Y7.LoginSession;
import Y7.h;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2321u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.main.c;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.x0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.r;
import p283v8.t;
import p296w8.C5565o1;
import p296w8.C5615x1;
import p296w8.Q1;
import p296w8.Q4;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.i1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: LoadingFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\u0018\u0000 \u009b\u00012\u00020\u0001:\u0003\u009c\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J-\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J#\u0010\u001e\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0003R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR.\u0010d\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b]\u0010^\u0012\u0004\bc\u0010\u0003\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010l\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010t\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR.\u0010z\u001a\b\u0012\u0004\u0012\u00020u0[8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bv\u0010^\u0012\u0004\by\u0010\u0003\u001a\u0004\bw\u0010`\"\u0004\bx\u0010bR%\u0010\u0082\u0001\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R4\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010[8\u0006@\u0006X\u0087.¢\u0006\u001c\n\u0005\b\u0084\u0001\u0010^\u0012\u0005\b\u0087\u0001\u0010\u0003\u001a\u0005\b\u0085\u0001\u0010`\"\u0005\b\u0086\u0001\u0010bR*\u0010\u0090\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008b\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009d\u0001"}, d2 = {"Lq9/U;", "La7/b;", "<init>", "()V", "", "Lq9/a;", "errors", "Lza/G;", "o1", "(Ljava/util/List;)V", "", "error", "Lkotlin/Function0;", "retry", "k1", "(Ljava/lang/Throwable;LKa/a;)V", "s1", "exception", "", "isAvailableApp", "r1", "(Ljava/lang/Throwable;LKa/a;Z)V", "", "message", "x1", "(Ljava/lang/String;LKa/a;)V", "p0", "n1", "hasUpdated", "hasUpdateApiError", "E0", "(Ljava/lang/Boolean;Ljava/lang/Throwable;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "b", "Z", "isFirstLaunch", "Lv8/d;", "c", "Lv8/d;", "u0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "z0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;)V", "sharedStore", "Lw8/Q1;", "e", "Lw8/Q1;", "y0", "()Lw8/Q1;", "setSharedActionCreator", "(Lw8/Q1;)V", "sharedActionCreator", "Lw8/Q4;", "f", "Lw8/Q4;", "C0", "()Lw8/Q4;", "setUserActionCreator", "(Lw8/Q4;)V", "userActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "D0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lv8/r;", "LC8/P;", "h", "Lv8/r;", "t0", "()Lv8/r;", "setAsyncUserDispatcher", "(Lv8/r;)V", "getAsyncUserDispatcher$annotations", "asyncUserDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "A0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;)V", "storeWrapper", "Lw8/o1;", "j", "Lw8/o1;", "q0", "()Lw8/o1;", "setActionCreator", "(Lw8/o1;)V", "actionCreator", "LC8/s;", "k", "s0", "setAsyncDispatcher", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lw8/x1;", "l", "Lw8/x1;", "w0", "()Lw8/x1;", "setLocationActionCreator", "(Lw8/x1;)V", "locationActionCreator", "LC8/u;", "m", "x0", "setLocationDispatcher", "getLocationDispatcher$annotations", "locationDispatcher", "Lic/b;", "n", "Lic/b;", "B0", "()Lic/b;", "q1", "(Lic/b;)V", "subscriptions", "o", "destroySubscriptions", "Lq9/U$b;", "p", "Lq9/U$b;", "fragmentHandler", "", "q", "Ljava/util/Set;", "savedIgnoredLoadingErrorKeys", "r", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U extends p008a7.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isFirstLaunch;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @a
    public MainScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @a
    public Q1 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @a
    public Q4 userActionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @a
    public r<User> asyncUserDispatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @a
    public LoadingScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @a
    public C5565o1 actionCreator;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @a
    public r<LoadingScreen> asyncDispatcher;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @a
    public C5615x1 locationActionCreator;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @a
    public r<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public ic.b subscriptions;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ic.b destroySubscriptions = new ic.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final b fragmentHandler = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Set<String> savedIgnoredLoadingErrorKeys = new LinkedHashSet();

    /* JADX INFO: renamed from: q9.U$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoadingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lq9/U$a;", "", "<init>", "()V", "Lq9/U;", "a", "()Lq9/U;", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final U a() {
            return new U();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LoadingFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lq9/U$b;", "Ljp/tokyodisneyresort/portalapp/utils/x0;", "<init>", "()V", "Landroid/os/Message;", "message", "Lza/G;", "b", "(Landroid/os/Message;)V", "Lq9/U;", "c", "Lq9/U;", "getFragment", "()Lq9/U;", "d", "(Lq9/U;)V", "fragment", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private U fragment;

        @Override // jp.tokyodisneyresort.portalapp.utils.x0
        protected void b(Message message) {
            C4448t.f(message, "message");
            U u10 = this.fragment;
            if (u10 == null || message.what != 0) {
                return;
            }
            u10.s1();
        }

        public final void d(U u10) {
            this.fragment = u10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A1(ActivityC2321u activityC2321u) {
        activityC2321u.finish();
        return G.f62060a;
    }

    private final void E0(Boolean hasUpdated, Throwable hasUpdateApiError) {
        if (hasUpdateApiError == null) {
            d.c(u0(), new ActionCreate[]{y0().o()}, null, null, 6, null);
            if (!C4448t.a(hasUpdated, Boolean.TRUE)) {
                d.c(u0(), new ActionCreate[]{y0().J(), y0().o(), y0().U(c.b.f44494b)}, null, null, 6, null);
                return;
            } else {
                b bVar = this.fragmentHandler;
                bVar.sendMessage(bVar.obtainMessage(0));
                return;
            }
        }
        if (C5742s.O(hasUpdateApiError)) {
            k1(hasUpdateApiError, new Ka.a() { // from class: q9.A
                @Override // Ka.a
                public final Object invoke() {
                    return U.F0();
                }
            });
            return;
        }
        if (C4448t.a(hasUpdated, Boolean.TRUE)) {
            b bVar2 = this.fragmentHandler;
            bVar2.sendMessage(bVar2.obtainMessage(0));
        } else {
            if (C4448t.a(hasUpdated, Boolean.FALSE)) {
                d.c(u0(), new ActionCreate[]{y0().J(), y0().o(), y0().U(c.b.f44494b)}, null, null, 6, null);
                return;
            }
            Ka.a aVar = new Ka.a() { // from class: q9.B
                @Override // Ka.a
                public final Object invoke() {
                    return U.G0(this.f50363a);
                }
            };
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.s(contextRequireContext, hasUpdateApiError, new Ka.a() { // from class: q9.D
                @Override // Ka.a
                public final Object invoke() {
                    return U.H0();
                }
            }, aVar, N.DIALOG, null, false, 96, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(U u10) {
        d.c(u10.u0(), new ActionCreate[]{u10.y0().x()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(U u10, List list) {
        C4448t.c(list);
        u10.o1(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(U u10, c it) {
        C4448t.f(it, "it");
        if (it instanceof c.d) {
            r.g(u10.t0(), new Ka.a[]{u10.C0().X()}, null, null, 6, null);
        } else if (it instanceof c.TutorialEnded) {
            LoginSession loginSession = u10.D0().getUserStore().b().getLoginSession();
            boolean z10 = u10.A0().getStore().b().getRequestStatus().d() != t.REQUESTING;
            boolean z11 = ((c.TutorialEnded) it).getReason() != c.TutorialEnded.a.COMPLETE_WITH_LOGIN;
            if (loginSession != null && z10) {
                r.g(u10.s0(), new Ka.a[]{C5565o1.A(u10.q0(), loginSession, z11, null, null, false, 28, null)}, null, null, 6, null);
            }
            if (loginSession != null && loginSession.f()) {
                r.g(u10.t0(), new Ka.a[]{u10.C0().b0()}, null, null, 6, null);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(U u10, boolean z10) {
        d.c(u10.u0(), new ActionCreate[]{u10.y0().o()}, null, null, 6, null);
        if (z10) {
            q<Boolean, Throwable> qVarE = u10.z0().g0().e();
            Boolean boolC = qVarE != null ? qVarE.c() : null;
            q<Boolean, Throwable> qVarE2 = u10.z0().g0().e();
            u10.E0(boolC, qVarE2 != null ? qVarE2.d() : null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(final U u10, final A8.b it) {
        C4448t.f(it, "it");
        u10.k1(it.getError(), new Ka.a() { // from class: q9.E
            @Override // Ka.a
            public final Object invoke() {
                return U.P0(this.f50365a, it);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(U u10, A8.b bVar) {
        d dVarU0 = u10.u0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarU0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(U u10, q qVar) {
        RequestStatus requestStatus = (RequestStatus) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        if (requestStatus.getProgress() == t.SUCCEEDED && zBooleanValue) {
            u10.o1(u10.A0().getStore().b().d());
            r.g(u10.x0(), new Ka.a[]{u10.w0().r()}, null, null, 6, null);
            d.c(u10.u0(), new ActionCreate[]{u10.y0().U(c.C0392c.f44495b)}, null, null, 6, null);
            LoginSession loginSession = u10.D0().getUserStore().b().getLoginSession();
            if (loginSession != null && loginSession.f()) {
                r.g(u10.t0(), new Ka.a[]{u10.C0().b0()}, null, null, 6, null);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S0(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean T0(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(final U u10, final A8.a aVar) {
        Log.e("SplashActivity", aVar.getError().getMessage(), aVar.getError());
        r.g(u10.s0(), new Ka.a[]{u10.q0().H()}, null, null, 6, null);
        u10.k1(aVar.getError(), new Ka.a() { // from class: q9.G
            @Override // Ka.a
            public final Object invoke() {
                return U.V0(this.f50369a, aVar);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0(U u10, A8.a aVar) {
        r<LoadingScreen> rVarS0 = u10.s0();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarS0, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X0(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Y0(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(final U u10, final A8.a aVar) {
        Log.e("LoadingFragment", aVar.getError().getMessage(), aVar.getError());
        r.g(u10.t0(), new Ka.a[]{u10.C0().C()}, null, null, 6, null);
        u10.k1(aVar.getError(), new Ka.a() { // from class: q9.F
            @Override // Ka.a
            public final Object invoke() {
                return U.a1(this.f50367a, aVar);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(U u10, A8.a aVar) {
        r<User> rVarT0 = u10.t0();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarT0, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(U u10, List list) {
        C4448t.c(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p246sa.l lVar = (p246sa.l) it.next();
            W8.a aVar = W8.a.f12775a;
            Context contextRequireContext = u10.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            aVar.b(new ShowSnackbarEvent(lVar.j(contextRequireContext)));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(U u10, List list) {
        C4448t.c(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            K0 k10 = (K0) it.next();
            Context contextRequireContext = u10.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            p336z9.a.TicketDeleteNotice ticketDeleteNoticeB = i1.b(k10, contextRequireContext);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            W8.a.f12775a.b(new ShowSnackbarEvent((p336z9.a.TicketDeleteNotice) it2.next()));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(U u10, LoginSession loginSession) {
        if (loginSession.getUserType() == h.NotInitialized) {
            u10.isFirstLaunch = true;
            r.g(u10.t0(), new Ka.a[]{u10.C0().V()}, null, null, 6, null);
        } else {
            c cVarE = u10.z0().q0().e();
            if (cVarE != null && cVarE.b(c.b.f44494b)) {
                d.c(u10.u0(), new ActionCreate[]{u10.y0().x()}, null, null, 6, null);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q i1(RequestStatus requestStatus, Boolean bool) {
        return new q(requestStatus, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q j1(p pVar, Object obj, Object obj2) {
        return (q) pVar.invoke(obj, obj2);
    }

    private final void k1(Throwable error, Ka.a<G> retry) {
        if (C5742s.N(error)) {
            r.g(s0(), new Ka.a[]{q0().X(C4423q.e(new IgnoredLoadingError(error, EnumC4827b.OTHER_ERROR)))}, null, null, 6, null);
        } else {
            if (!C5742s.O(error)) {
                r1(error, retry, !this.isFirstLaunch);
                return;
            }
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.s(contextRequireContext, error, new Ka.a() { // from class: q9.H
                @Override // Ka.a
                public final Object invoke() {
                    return U.l1();
                }
            }, new Ka.a() { // from class: q9.I
                @Override // Ka.a
                public final Object invoke() {
                    return U.m1();
                }
            }, null, null, false, 112, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1() {
        return G.f62060a;
    }

    private final void n1() {
        g.f51057a.Q0(false);
    }

    private final void o1(List<IgnoredLoadingError> errors) {
        C4831f.d(errors, this.savedIgnoredLoadingErrorKeys, new l() { // from class: q9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.p1(this.f50436a, (List) obj);
            }
        });
    }

    private final void p0() {
        X6.c cVar = new X6.c(getContext());
        try {
            X6.b.d(cVar.getWritableDatabase());
        } finally {
            cVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p1(U u10, List it) {
        C4448t.f(it, "it");
        d.c(u10.u0(), new ActionCreate[]{u10.y0().P(it)}, null, null, 6, null);
        return G.f62060a;
    }

    private final void r1(Throwable exception, Ka.a<G> retry, boolean isAvailableApp) {
        if (isAvailableApp && q0().W()) {
            d.c(u0(), new ActionCreate[]{y0().U(c.C0392c.f44495b)}, null, null, 6, null);
            return;
        }
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        x1(C5742s.h(exception, contextRequireContext, false, null, 4, null), retry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s1() {
        final Ka.a aVar = new Ka.a() { // from class: q9.v
            @Override // Ka.a
            public final Object invoke() {
                return U.t1(this.f50430a);
            }
        };
        final ActivityC2321u activity = getActivity();
        if (activity != null) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: q9.w
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.u1(this.f50431a, (Z.a) obj);
                }
            });
            zB.g0(new Ka.a() { // from class: q9.x
                @Override // Ka.a
                public final Object invoke() {
                    return U.v1(aVar);
                }
            });
            zB.p(new l() { // from class: q9.y
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.w1(aVar, zB, activity, (String) obj);
                }
            });
            zB.L(activity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(U u10) {
        d.c(u10.u0(), new ActionCreate[]{u10.y0().J(), u10.y0().o(), u10.y0().U(c.b.f44494b)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u1(U u10, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(u10.getString(R$string.label_dialog_update));
        build.c(true);
        String string = u10.getString(R$string.label_dialog_button_store);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(Ka.a aVar) {
        aVar.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w1(Ka.a aVar, Z z10, ActivityC2321u activityC2321u, String it) {
        C4448t.f(it, "it");
        aVar.invoke();
        Intent intent = new Intent("android.intent.action.VIEW");
        int i10 = R$string.store_uri;
        Context context = z10.getContext();
        intent.setData(Uri.parse(z10.getString(i10, context != null ? context.getPackageName() : null)));
        z10.startActivity(intent);
        activityC2321u.finish();
        return G.f62060a;
    }

    private final void x1(final String message, final Ka.a<G> retry) {
        final ActivityC2321u activity = getActivity();
        if (activity != null) {
            Z zB = Z.INSTANCE.b(new l() { // from class: q9.J
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.y1(this.f50371a, message, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: q9.K
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.z1(retry, (String) obj);
                }
            });
            zB.f0(new Ka.a() { // from class: q9.L
                @Override // Ka.a
                public final Object invoke() {
                    return U.A1(activity);
                }
            });
            activity.getSupportFragmentManager().r().e(zB, "OlcBlurDialogFragment").j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y1(U u10, String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(u10.getString(R$string.label_dialog_title_error));
        build.f(str);
        build.c(false);
        String string = u10.getString(R$string.label_reload);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.TERTIARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z1(Ka.a aVar, String it) {
        C4448t.f(it, "it");
        aVar.invoke();
        return G.f62060a;
    }

    public final LoadingScreenStoreWrapper A0() {
        LoadingScreenStoreWrapper loadingScreenStoreWrapper = this.storeWrapper;
        if (loadingScreenStoreWrapper != null) {
            return loadingScreenStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    public final ic.b B0() {
        ic.b bVar = this.subscriptions;
        if (bVar != null) {
            return bVar;
        }
        C4448t.w("subscriptions");
        return null;
    }

    public final Q4 C0() {
        Q4 q10 = this.userActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("userActionCreator");
        return null;
    }

    public final UserStoreWrapper D0() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ic.b bVar = this.destroySubscriptions;
        Tb.c<R> cVarF = A0().getStore().f1344d.f(new E0());
        final l lVar = new l() { // from class: q9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.I0(this.f50417a, (List) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: q9.r
            @Override // Xb.b
            public final void a(Object obj) {
                U.J0(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        d.c(u0(), new ActionCreate[]{y0().U(c.d.f44496b)}, null, null, 6, null);
        p0();
        n1();
        A0.z(z0().q0(), this, new l() { // from class: q9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.K0(this.f50364a, (c) obj);
            }
        });
        A0.z(A0.y(z0().g0()), this, new l() { // from class: q9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.L0(this.f50375a, ((Boolean) obj).booleanValue());
            }
        });
        A0.z(z0().a(), this, new l() { // from class: q9.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.N0(this.f50376a, (b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.destroySubscriptions.d();
        this.fragmentHandler.d(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.fragmentHandler.a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.fragmentHandler.d(this);
        this.fragmentHandler.c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        q1(new ic.b());
        ic.b bVarB0 = B0();
        Tb.c<R> cVarF = D0().getUserStore().f1217c.f(new E0());
        final l lVar = new l() { // from class: q9.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.g1(this.f50377a, (LoginSession) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: q9.l
            @Override // Xb.b
            public final void a(Object obj) {
                U.h1(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVarB0, hVarV);
        ic.b bVarB1 = B0();
        hc.a<RequestStatus> aVar = A0().getStore().f1342b;
        hc.a<Boolean> aVar2 = A0().getStore().f1343c;
        final p pVar = new p() { // from class: q9.m
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return U.i1((RequestStatus) obj, (Boolean) obj2);
            }
        };
        Tb.c cVarF2 = Tb.c.c(aVar, aVar2, new e() { // from class: q9.n
            @Override // Xb.e
            public final Object b(Object obj, Object obj2) {
                return U.j1(pVar, obj, obj2);
            }
        }).f(new E0());
        final l lVar2 = new l() { // from class: q9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.Q0(this.f50424a, (q) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: q9.p
            @Override // Xb.b
            public final void a(Object obj) {
                U.R0(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVarB1, hVarV2);
        ic.b bVarB2 = B0();
        hc.a<A8.a<LoadingScreen>> aVar3 = A0().getStore().f1347g;
        final l lVar3 = new l() { // from class: q9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.S0((A8.a) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar3.k(new Xb.d() { // from class: q9.s
            @Override // Xb.d
            public final Object a(Object obj) {
                return U.T0(lVar3, obj);
            }
        }).f(new E0());
        final l lVar4 = new l() { // from class: q9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.U0(this.f50428a, (A8.a) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: q9.u
            @Override // Xb.b
            public final void a(Object obj) {
                U.W0(lVar4, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVarB2, hVarV3);
        ic.b bVarB3 = B0();
        hc.a<A8.a<User>> aVar4 = D0().getUserStore().f1221g;
        final l lVar5 = new l() { // from class: q9.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.X0((A8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar4.k(new Xb.d() { // from class: q9.Q
            @Override // Xb.d
            public final Object a(Object obj) {
                return U.Y0(lVar5, obj);
            }
        }).f(new E0());
        final l lVar6 = new l() { // from class: q9.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.Z0(this.f50379a, (A8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: q9.T
            @Override // Xb.b
            public final void a(Object obj) {
                U.b1(lVar6, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVarB3, hVarV4);
        ic.b bVarB4 = B0();
        Tb.c<R> cVarF5 = A0().getStore().f1345e.f(new E0());
        final l lVar7 = new l() { // from class: q9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.c1(this.f50418a, (List) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: q9.i
            @Override // Xb.b
            public final void a(Object obj) {
                U.d1(lVar7, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVarB4, hVarV5);
        ic.b bVarB5 = B0();
        Tb.c<R> cVarF6 = A0().getStore().f1346f.f(new E0());
        final l lVar8 = new l() { // from class: q9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.e1(this.f50420a, (List) obj);
            }
        };
        Tb.h hVarV6 = cVarF6.v(new Xb.b() { // from class: q9.k
            @Override // Xb.b
            public final void a(Object obj) {
                U.f1(lVar8, obj);
            }
        });
        C4448t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVarB5, hVarV6);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        B0().d();
    }

    public final C5565o1 q0() {
        C5565o1 c5565o1 = this.actionCreator;
        if (c5565o1 != null) {
            return c5565o1;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final void q1(ic.b bVar) {
        C4448t.f(bVar, "<set-?>");
        this.subscriptions = bVar;
    }

    public final r<LoadingScreen> s0() {
        r<LoadingScreen> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final r<User> t0() {
        r<User> rVar = this.asyncUserDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncUserDispatcher");
        return null;
    }

    public final d u0() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5615x1 w0() {
        C5615x1 c5615x1 = this.locationActionCreator;
        if (c5615x1 != null) {
            return c5615x1;
        }
        C4448t.w("locationActionCreator");
        return null;
    }

    public final r<LocationState> x0() {
        r<LocationState> rVar = this.locationDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("locationDispatcher");
        return null;
    }

    public final Q1 y0() {
        Q1 q10 = this.sharedActionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final MainScreenStore z0() {
        MainScreenStore mainScreenStore = this.sharedStore;
        if (mainScreenStore != null) {
            return mainScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }
}
