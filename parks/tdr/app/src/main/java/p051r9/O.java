package p051r9;

import B8.b;
import D8.LoadingScreen;
import D8.LocationState;
import D8.User;
import Ka.l;
import Ka.p;
import L8.Y;
import O7.K0;
import U7.C1925g1;
import U7.C1946s;
import U7.C1960z0;
import X4.e;
import X4.j;
import Y8.ShowSnackbarEvent;
import Z7.g;
import Z7.h;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.main.c;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.v0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.q;
import p066w8.s;
import p070x8.C1785l1;
import p070x8.C1830s1;
import p070x8.G1;
import p070x8.o4;
import p079za.G;
import v7.f;

/* JADX INFO: compiled from: LoadingFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0090\u00012\u00020\u0001:\u0003\u0091\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J-\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J#\u0010\u0019\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0003R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR.\u0010_\u001a\b\u0012\u0004\u0012\u00020W0V8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bX\u0010Y\u0012\u0004\b^\u0010\u0003\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR.\u0010u\u001a\b\u0012\u0004\u0012\u00020p0V8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bq\u0010Y\u0012\u0004\bt\u0010\u0003\u001a\u0004\br\u0010[\"\u0004\bs\u0010]R\"\u0010}\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R2\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020~0V8\u0006@\u0006X\u0087.¢\u0006\u001b\n\u0004\b\u007f\u0010Y\u0012\u0005\b\u0082\u0001\u0010\u0003\u001a\u0005\b\u0080\u0001\u0010[\"\u0005\b\u0081\u0001\u0010]R*\u0010\u008b\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0092\u0001"}, d2 = {"Lr9/O;", "Le7/b;", "<init>", "()V", "", "error", "Lkotlin/Function0;", "Lza/G;", "retry", "j1", "(Ljava/lang/Throwable;LKa/a;)V", "p1", "exception", "", "isAvailableApp", "o1", "(Ljava/lang/Throwable;LKa/a;Z)V", "", "message", "u1", "(Ljava/lang/String;LKa/a;)V", "o0", "m1", "hasUpdated", "hasUpdateApiError", "E0", "(Ljava/lang/Boolean;Ljava/lang/Throwable;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "b", "Z", "isFirstLaunch", "Lw8/d;", "c", "Lw8/d;", "s0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "y0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;)V", "sharedStore", "Lx8/G1;", "e", "Lx8/G1;", "x0", "()Lx8/G1;", "setSharedActionCreator", "(Lx8/G1;)V", "sharedActionCreator", "Lx8/o4;", "f", "Lx8/o4;", "C0", "()Lx8/o4;", "setUserActionCreator", "(Lx8/o4;)V", "userActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "D0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw8/q;", "LD8/O;", "h", "Lw8/q;", "r0", "()Lw8/q;", "setAsyncUserDispatcher", "(Lw8/q;)V", "getAsyncUserDispatcher$annotations", "asyncUserDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "A0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;)V", "storeWrapper", "Lx8/l1;", "j", "Lx8/l1;", "p0", "()Lx8/l1;", "setActionCreator", "(Lx8/l1;)V", "actionCreator", "LD8/s;", "k", "q0", "setAsyncDispatcher", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lx8/s1;", "l", "Lx8/s1;", "u0", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "LD8/u;", "m", "v0", "setLocationDispatcher", "getLocationDispatcher$annotations", "locationDispatcher", "Lic/b;", "n", "Lic/b;", "B0", "()Lic/b;", "n1", "(Lic/b;)V", "subscriptions", "Lr9/O$b;", "o", "Lr9/O$b;", "fragmentHandler", "p", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class O extends e7.b {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isFirstLaunch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @a
    public MainScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @a
    public G1 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @a
    public o4 userActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @a
    public q<User> asyncUserDispatcher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @a
    public LoadingScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @a
    public C1785l1 actionCreator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @a
    public q<LoadingScreen> asyncDispatcher;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @a
    public q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ic.b subscriptions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final b fragmentHandler = new b();

    /* JADX INFO: renamed from: r9.O$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoadingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lr9/O$a;", "", "<init>", "()V", "Lr9/O;", "a", "()Lr9/O;", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final O a() {
            return new O();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LoadingFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lr9/O$b;", "Ljp/tokyodisneyresort/portalapp/utils/v0;", "<init>", "()V", "Landroid/os/Message;", "message", "Lza/G;", "b", "(Landroid/os/Message;)V", "Lr9/O;", "c", "Lr9/O;", "getFragment", "()Lr9/O;", "d", "(Lr9/O;)V", "fragment", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends v0 {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private O fragment;

        @Override // jp.tokyodisneyresort.portalapp.utils.v0
        protected void b(Message message) {
            C1346t.f(message, "message");
            O o = this.fragment;
            if (o == null || message.what != 0) {
                return;
            }
            o.p1();
        }

        public final void d(O o) {
            this.fragment = o;
        }
    }

    /* JADX INFO: compiled from: RemoteConfigWrapper.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<TResult> implements e {
        public final void a(j<Boolean> it) {
            C1346t.f(it, "it");
        }
    }

    private final void E0(Boolean hasUpdated, Throwable hasUpdateApiError) {
        if (hasUpdateApiError == null) {
            d.c(s0(), new ActionCreate[]{x0().o()}, null, null, 6, null);
            if (!C1346t.a(hasUpdated, Boolean.TRUE)) {
                d.c(s0(), new ActionCreate[]{x0().K(), x0().o(), x0().P(jp.tokyodisneyresort.portalapp.ui.main.c.b.b)}, null, null, 6, null);
                return;
            } else {
                b bVar = this.fragmentHandler;
                bVar.sendMessage(bVar.obtainMessage(0));
                return;
            }
        }
        if (C1946s.P(hasUpdateApiError)) {
            j1(hasUpdateApiError, new Ka.a() { // from class: r9.v
                @Override // Ka.a
                public final Object invoke() {
                    return O.F0();
                }
            });
            return;
        }
        if (C1346t.a(hasUpdated, Boolean.TRUE)) {
            b bVar2 = this.fragmentHandler;
            bVar2.sendMessage(bVar2.obtainMessage(0));
        } else {
            if (C1346t.a(hasUpdated, Boolean.FALSE)) {
                d.c(s0(), new ActionCreate[]{x0().K(), x0().o(), x0().P(jp.tokyodisneyresort.portalapp.ui.main.c.b.b)}, null, null, 6, null);
                return;
            }
            Ka.a aVar = new Ka.a() { // from class: r9.w
                @Override // Ka.a
                public final Object invoke() {
                    return O.G0(this.a);
                }
            };
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.s(contextRequireContext, hasUpdateApiError, new Ka.a() { // from class: r9.x
                @Override // Ka.a
                public final Object invoke() {
                    return O.H0();
                }
            }, aVar, L.DIALOG, null, false, 96, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(O o) {
        d.c(o.s0(), new ActionCreate[]{o.x0().z()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(O o, jp.tokyodisneyresort.portalapp.ui.main.c it) {
        C1346t.f(it, "it");
        if (it instanceof jp.tokyodisneyresort.portalapp.ui.main.c.d) {
            q.g(o.r0(), new Ka.a[]{o.C0().W()}, null, null, 6, null);
        } else if (it instanceof jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded) {
            g loginSession = ((User) o.D0().getUserStore().b()).getLoginSession();
            boolean z = ((LoadingScreen) o.A0().getStore().b()).getRequestStatus().d() != s.REQUESTING;
            boolean z2 = ((jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded) it).getReason() != jp.tokyodisneyresort.portalapp.ui.main.c.TutorialEnded.a.COMPLETE_WITH_LOGIN;
            if (loginSession != null && z) {
                q.g(o.q0(), new Ka.a[]{o.p0().t(loginSession, z2)}, null, null, 6, null);
                q.g(o.q0(), new Ka.a[]{o.p0().M()}, null, null, 6, null);
            }
            if (loginSession != null && loginSession.f()) {
                q.g(o.r0(), new Ka.a[]{o.C0().a0()}, null, null, 6, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(O o, boolean z) {
        d.c(o.s0(), new ActionCreate[]{o.x0().o()}, null, null, 6, null);
        if (z) {
            p079za.q qVar = (p079za.q) o.y0().g0().e();
            Boolean bool = qVar != null ? (Boolean) qVar.c() : null;
            p079za.q qVar2 = (p079za.q) o.y0().g0().e();
            o.E0(bool, qVar2 != null ? (Throwable) qVar2.d() : null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(final O o, final B8.b it) {
        C1346t.f(it, "it");
        o.j1(it.getError(), new Ka.a() { // from class: r9.z
            @Override // Ka.a
            public final Object invoke() {
                return O.L0(this.a, it);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(O o, B8.b bVar) {
        d dVarS0 = o.s0();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarS0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M0(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O0(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(final O o, final B8.a aVar) {
        Log.e("SplashActivity", aVar.getError().getMessage(), aVar.getError());
        q.g(o.q0(), new Ka.a[]{o.p0().K()}, null, null, 6, null);
        o.j1(aVar.getError(), new Ka.a() { // from class: r9.A
            @Override // Ka.a
            public final Object invoke() {
                return O.Q0(this.a, aVar);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(O o, B8.a aVar) {
        q<LoadingScreen> qVarQ0 = o.q0();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarQ0, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S0(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean T0(l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U0(final O o, final B8.a aVar) {
        Log.e("LoadingFragment", aVar.getError().getMessage(), aVar.getError());
        q.g(o.r0(), new Ka.a[]{o.C0().B()}, null, null, 6, null);
        o.j1(aVar.getError(), new Ka.a() { // from class: r9.B
            @Override // Ka.a
            public final Object invoke() {
                return O.V0(this.a, aVar);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V0(O o, B8.a aVar) {
        q<User> qVarR0 = o.r0();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarR0, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X0(O o, List list) {
        C1346t.c(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p058ta.l lVar = (p058ta.l) it.next();
            X8.a aVar = X8.a.a;
            Context contextRequireContext = o.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            aVar.b(new ShowSnackbarEvent(lVar.j(contextRequireContext)));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(O o, List list) {
        C1346t.c(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            K0 k0 = (K0) it.next();
            Context contextRequireContext = o.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            A9.a.TicketDeleteNotice ticketDeleteNoticeB = C1925g1.b(k0, contextRequireContext);
            if (ticketDeleteNoticeB != null) {
                arrayList.add(ticketDeleteNoticeB);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            X8.a.a.b(new ShowSnackbarEvent((A9.a.TicketDeleteNotice) it2.next()));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(O o, List list) {
        d dVarS0 = o.s0();
        G1 g1X0 = o.x0();
        C1346t.c(list);
        d.c(dVarS0, new ActionCreate[]{g1X0.L(list)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(O o, g gVar) {
        if (gVar.e() == h.a) {
            o.isFirstLaunch = true;
            q.g(o.r0(), new Ka.a[]{o.C0().U()}, null, null, 6, null);
        } else {
            jp.tokyodisneyresort.portalapp.ui.main.c cVar = (jp.tokyodisneyresort.portalapp.ui.main.c) o.y0().q0().e();
            if (cVar != null && cVar.b(jp.tokyodisneyresort.portalapp.ui.main.c.b.b)) {
                d.c(o.s0(), new ActionCreate[]{o.x0().z()}, null, null, 6, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q f1(RequestStatus requestStatus, Boolean bool) {
        return new p079za.q(requestStatus, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q g1(p pVar, Object obj, Object obj2) {
        return (p079za.q) pVar.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(O o, p079za.q qVar) {
        RequestStatus requestStatus = (RequestStatus) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        if (requestStatus.getProgress() == s.SUCCEEDED && zBooleanValue) {
            q.g(o.v0(), new Ka.a[]{o.u0().r()}, null, null, 6, null);
            d.c(o.s0(), new ActionCreate[]{o.x0().P(jp.tokyodisneyresort.portalapp.ui.main.c.C0123c.b)}, null, null, 6, null);
            g loginSession = ((User) o.D0().getUserStore().b()).getLoginSession();
            if (loginSession != null && loginSession.f()) {
                q.g(o.r0(), new Ka.a[]{o.C0().a0()}, null, null, 6, null);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void j1(Throwable error, Ka.a<G> retry) {
        if (C1946s.O(error)) {
            q.g(q0(), new Ka.a[]{p0().Q(C1321q.e(new IgnoredLoadingError(error, EnumC1573b.OTHER_ERROR)))}, null, null, 6, null);
        } else {
            if (!C1946s.P(error)) {
                o1(error, retry, !this.isFirstLaunch);
                return;
            }
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.s(contextRequireContext, error, new Ka.a() { // from class: r9.C
                @Override // Ka.a
                public final Object invoke() {
                    return O.k1();
                }
            }, new Ka.a() { // from class: r9.D
                @Override // Ka.a
                public final Object invoke() {
                    return O.l1();
                }
            }, null, null, false, 112, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l1() {
        return G.a;
    }

    private final void m1() {
        f.a.Q0(false);
    }

    private final void o0() {
        b7.c cVar = new b7.c(getContext());
        try {
            b7.b.d(cVar.getWritableDatabase());
        } finally {
            cVar.close();
        }
    }

    private final void o1(Throwable exception, Ka.a<G> retry, boolean isAvailableApp) {
        if (isAvailableApp && p0().O() && p0().P()) {
            d.c(s0(), new ActionCreate[]{x0().P(jp.tokyodisneyresort.portalapp.ui.main.c.C0123c.b)}, null, null, 6, null);
            return;
        }
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        u1(C1946s.h(exception, contextRequireContext, false, null, 4, null), retry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p1() {
        final Ka.a aVar = new Ka.a() { // from class: r9.r
            @Override // Ka.a
            public final Object invoke() {
                return O.q1(this.a);
            }
        };
        final u activity = getActivity();
        if (activity != null) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: r9.s
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return O.r1(this.a, (Y.a) obj);
                }
            });
            yB.g0(new Ka.a() { // from class: r9.t
                @Override // Ka.a
                public final Object invoke() {
                    return O.s1(aVar);
                }
            });
            yB.o(new l() { // from class: r9.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return O.t1(aVar, yB, activity, (String) obj);
                }
            });
            yB.N(activity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(O o) {
        d.c(o.s0(), new ActionCreate[]{o.x0().K(), o.x0().o(), o.x0().P(jp.tokyodisneyresort.portalapp.ui.main.c.b.b)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r1(O o, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(o.getString(R.string.label_dialog_update));
        build.c(true);
        String string = o.getString(R.string.label_dialog_button_store);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s1(Ka.a aVar) {
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t1(Ka.a aVar, Y y, u uVar, String it) {
        C1346t.f(it, "it");
        aVar.invoke();
        Intent intent = new Intent("android.intent.action.VIEW");
        int i = R.string.store_uri;
        Context context = y.getContext();
        intent.setData(Uri.parse(y.getString(i, new Object[]{context != null ? context.getPackageName() : null})));
        y.startActivity(intent);
        uVar.finish();
        return G.a;
    }

    private final void u1(final String message, final Ka.a<G> retry) {
        final u activity = getActivity();
        if (activity != null) {
            Y yB = Y.INSTANCE.b(new l() { // from class: r9.E
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return O.v1(this.a, message, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: r9.F
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return O.w1(retry, (String) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: r9.G
                @Override // Ka.a
                public final Object invoke() {
                    return O.x1(activity);
                }
            });
            activity.getSupportFragmentManager().r().e(yB, "OlcBlurDialogFragment").j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(O o, String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(o.getString(R.string.label_dialog_title_error));
        build.f(str);
        build.c(false);
        String string = o.getString(R.string.label_reload);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w1(Ka.a aVar, String it) {
        C1346t.f(it, "it");
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x1(u uVar) {
        uVar.finish();
        return G.a;
    }

    public final LoadingScreenStoreWrapper A0() {
        LoadingScreenStoreWrapper loadingScreenStoreWrapper = this.storeWrapper;
        if (loadingScreenStoreWrapper != null) {
            return loadingScreenStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    public final ic.b B0() {
        ic.b bVar = this.subscriptions;
        if (bVar != null) {
            return bVar;
        }
        C1346t.w("subscriptions");
        return null;
    }

    public final o4 C0() {
        o4 o4Var = this.userActionCreator;
        if (o4Var != null) {
            return o4Var;
        }
        C1346t.w("userActionCreator");
        return null;
    }

    public final UserStoreWrapper D0() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C1346t.w("userStoreWrapper");
        return null;
    }

    public final void n1(ic.b bVar) {
        C1346t.f(bVar, "<set-?>");
        this.subscriptions = bVar;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        d.c(s0(), new ActionCreate[]{x0().P(jp.tokyodisneyresort.portalapp.ui.main.c.d.b)}, null, null, 6, null);
        o0();
        m1();
        C1960z0.z(y0().q0(), this, new l() { // from class: r9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.I0(this.a, (c) obj);
            }
        });
        C1960z0.z(C1960z0.y(y0().g0()), this, new l() { // from class: r9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.J0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(y0().a(), this, new l() { // from class: r9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.K0(this.a, (b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        return null;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        this.fragmentHandler.d(null);
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        this.fragmentHandler.a();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        this.fragmentHandler.d(this);
        this.fragmentHandler.c();
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        n1(new ic.b());
        v8.b bVar = v8.b.a;
        com.google.firebase.remoteconfig.a.k().i().b(new c());
        ic.b bVarB0 = B0();
        Tb.c<R> cVarF = D0().getUserStore().c.f(new C0());
        final l lVar = new l() { // from class: r9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.d1(this.a, (g) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: r9.h
            @Override // Xb.b
            public final void a(Object obj) {
                O.e1(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVarB0, hVarV);
        ic.b bVarB1 = B0();
        hc.a<RequestStatus> aVar = A0().getStore().b;
        hc.a<Boolean> aVar2 = A0().getStore().c;
        final p pVar = new p() { // from class: r9.i
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return O.f1((RequestStatus) obj, (Boolean) obj2);
            }
        };
        Tb.c cVarF2 = Tb.c.c(aVar, aVar2, new Xb.e() { // from class: r9.j
            @Override // Xb.e
            public final Object b(Object obj, Object obj2) {
                return O.g1(pVar, obj, obj2);
            }
        }).f(new C0());
        final l lVar2 = new l() { // from class: r9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.h1(this.a, (p079za.q) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: r9.l
            @Override // Xb.b
            public final void a(Object obj) {
                O.i1(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVarB1, hVarV2);
        ic.b bVarB2 = B0();
        hc.a<B8.a<LoadingScreen>> aVar3 = A0().getStore().g;
        final l lVar3 = new l() { // from class: r9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.M0((B8.a) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar3.k(new Xb.d() { // from class: r9.o
            @Override // Xb.d
            public final Object a(Object obj) {
                return O.O0(lVar3, obj);
            }
        }).f(new C0());
        final l lVar4 = new l() { // from class: r9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.P0(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: r9.q
            @Override // Xb.b
            public final void a(Object obj) {
                O.R0(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVarB2, hVarV3);
        ic.b bVarB3 = B0();
        hc.a<B8.a<User>> aVar4 = D0().getUserStore().g;
        final l lVar5 = new l() { // from class: r9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.S0((B8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar4.k(new Xb.d() { // from class: r9.J
            @Override // Xb.d
            public final Object a(Object obj) {
                return O.T0(lVar5, obj);
            }
        }).f(new C0());
        final l lVar6 = new l() { // from class: r9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.U0(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: r9.L
            @Override // Xb.b
            public final void a(Object obj) {
                O.W0(lVar6, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVarB3, hVarV4);
        ic.b bVarB4 = B0();
        Tb.c<R> cVarF5 = A0().getStore().e.f(new C0());
        final l lVar7 = new l() { // from class: r9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.X0(this.a, (List) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: r9.N
            @Override // Xb.b
            public final void a(Object obj) {
                O.Y0(lVar7, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVarB4, hVarV5);
        ic.b bVarB5 = B0();
        Tb.c<R> cVarF6 = A0().getStore().f.f(new C0());
        final l lVar8 = new l() { // from class: r9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.Z0(this.a, (List) obj);
            }
        };
        Tb.h hVarV6 = cVarF6.v(new Xb.b() { // from class: r9.e
            @Override // Xb.b
            public final void a(Object obj) {
                O.a1(lVar8, obj);
            }
        });
        C1346t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVarB5, hVarV6);
        ic.b bVarB6 = B0();
        Tb.c<R> cVarF7 = A0().getStore().d.f(new C0());
        final l lVar9 = new l() { // from class: r9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.b1(this.a, (List) obj);
            }
        };
        Tb.h hVarV7 = cVarF7.v(new Xb.b() { // from class: r9.g
            @Override // Xb.b
            public final void a(Object obj) {
                O.c1(lVar9, obj);
            }
        });
        C1346t.e(hVarV7, "subscribe(...)");
        dc.b.a(bVarB6, hVarV7);
    }

    public void onStop() {
        super/*androidx.fragment.app.Fragment*/.onStop();
        B0().d();
    }

    public final C1785l1 p0() {
        C1785l1 c1785l1 = this.actionCreator;
        if (c1785l1 != null) {
            return c1785l1;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<LoadingScreen> q0() {
        q<LoadingScreen> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final q<User> r0() {
        q<User> qVar = this.asyncUserDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncUserDispatcher");
        return null;
    }

    public final d s0() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1830s1 u0() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final q<LocationState> v0() {
        q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    public final G1 x0() {
        G1 g1 = this.sharedActionCreator;
        if (g1 != null) {
            return g1;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final MainScreenStore y0() {
        MainScreenStore mainScreenStore = this.sharedStore;
        if (mainScreenStore != null) {
            return mainScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }
}
