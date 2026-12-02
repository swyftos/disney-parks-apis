package jp.tokyodisneyresort.portalapp.ui.photo.scan;

import B8.b;
import D8.LocationState;
import G7.t;
import G7.w;
import G7.x;
import Ka.l;
import L8.Y;
import O7.Z;
import P9.q;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.camera.view.PreviewView;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.scan.RideShotScanFragment;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p043oa.j;
import p046pa.h;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.r6;

/* JADX INFO: compiled from: RideShotScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0001`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010T\u001a\u00020O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR \u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001a0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/scan/RideShotScanFragment;", "Loa/j;", "<init>", "()V", "LG7/w;", "photo", "LP9/q;", "O0", "(LG7/w;)LP9/q;", "LL8/Y;", "H0", "()LL8/Y;", "", "qrCodeText", "E0", "(Ljava/lang/String;)LL8/Y;", "K0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "b0", "Lx7/r6;", "h", "Lx7/r6;", "S0", "()Lx7/r6;", "i1", "(Lx7/r6;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "V0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Lw8/d;", "j", "Lw8/d;", "T0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "k", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "X0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "l", "Lx8/h3;", "W0", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "m", "Lw7/U;", "U0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lpa/h;", "n", "Lpa/h;", "R0", "()Lpa/h;", "analyzer", "Lkotlin/Function0;", "o", "LKa/a;", "L", "()LKa/a;", "onPermissionCancelListener", "Landroidx/camera/view/PreviewView;", "M", "()Landroidx/camera/view/PreviewView;", "previewView", "p", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RideShotScanFragment extends j {
    private static q q;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public r6 binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final h analyzer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Ka.a<G> onPermissionCancelListener;

    /* JADX INFO: compiled from: RideShotScanFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Z.values().length];
            try {
                iArr[Z.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RideShotScanFragment.this.requireActivity().getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ RideShotScanFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, RideShotScanFragment rideShotScanFragment) {
            this.a = view;
            this.b = rideShotScanFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            RideShotScanFragment rideShotScanFragment = this.b;
            PhotoKeyActivity.Companion companion = PhotoKeyActivity.INSTANCE;
            Context contextRequireContext = rideShotScanFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            rideShotScanFragment.startActivity(companion.a(contextRequireContext, n.b.b));
            this.b.requireActivity().finish();
        }
    }

    public RideShotScanFragment() {
        J6.b bVarA = new J6.b.a().b(256, new int[0]).a();
        C1346t.e(bVarA, "build(...)");
        this.analyzer = new h(bVarA, new l() { // from class: ca.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.D0(this.a, (String) obj);
            }
        }, null, null, 12, null);
        this.onPermissionCancelListener = new Ka.a() { // from class: ca.q
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.h1(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(RideShotScanFragment rideShotScanFragment, String barcodeValue) {
        C1346t.f(barcodeValue, "barcodeValue");
        rideShotScanFragment.d0();
        p066w8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().G(barcodeValue)}, u.FULL_SCREEN, null, 4, null);
        U7.G.b(rideShotScanFragment, 250L);
        return G.a;
    }

    private final Y E0(final String qrCodeText) {
        final Y yB = Y.INSTANCE.b(new l() { // from class: ca.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.F0(this.a, (Y.a) obj);
            }
        });
        yB.o(new l() { // from class: ca.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.G0(yB, this, qrCodeText, (String) obj);
            }
        });
        return yB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(RideShotScanFragment rideShotScanFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(rideShotScanFragment.getString(R.string.label_photo_go_to_may_photos));
        build.f(rideShotScanFragment.getString(R.string.label_photo_added_photos));
        build.g(8388611);
        build.c(false);
        build.d(false);
        String string = rideShotScanFragment.getString(R.string.label_photo_button_move);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        String string2 = rideShotScanFragment.getString(R.string.label_photo_button_cancel);
        C1346t.e(string2, "getString(...)");
        build.a(string2, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(Y y, RideShotScanFragment rideShotScanFragment, String str, String it) {
        C1346t.f(it, "it");
        if (C1346t.a(it, y.getString(R.string.label_photo_button_move))) {
            p066w8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().h(str)}, null, null, 6, null);
        } else {
            rideShotScanFragment.D();
        }
        return G.a;
    }

    private final Y H0() {
        final Y yB = Y.INSTANCE.b(new l() { // from class: ca.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.I0(this.a, (Y.a) obj);
            }
        });
        yB.g0(new Ka.a() { // from class: ca.s
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.J0(yB);
            }
        });
        return yB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(RideShotScanFragment rideShotScanFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(rideShotScanFragment.getString(R.string.label_photo_not_uploaded));
        build.c(false);
        String string = rideShotScanFragment.getString(R.string.label_dialog_button_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(Y y) {
        P1.d.a(y).M(R.id.action_rideShotScanFragment_to_photoListFragment, new PhotoListFragmentArgs(true).b());
        return G.a;
    }

    private final Y K0() {
        Y yB = Y.INSTANCE.b(new l() { // from class: ca.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.L0(this.a, (Y.a) obj);
            }
        });
        yB.g0(new Ka.a() { // from class: ca.h
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.M0(this.a);
            }
        });
        return yB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(RideShotScanFragment rideShotScanFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(rideShotScanFragment.getString(R.string.label_photo_not_in_park));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(RideShotScanFragment rideShotScanFragment) {
        rideShotScanFragment.D();
        return G.a;
    }

    private final q O0(final w photo) {
        q qVarA = q.INSTANCE.a(photo.a());
        qVarA.Z(new Ka.a() { // from class: ca.e
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.P0(this.a, photo);
            }
        });
        qVarA.Y(new Ka.a() { // from class: ca.f
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.Q0(this.a, photo);
            }
        });
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(RideShotScanFragment rideShotScanFragment, w wVar) {
        p066w8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().E(wVar.b(), true)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(RideShotScanFragment rideShotScanFragment, w wVar) {
        p066w8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().E(wVar.b(), false)}, u.FULL_SCREEN, null, 4, null);
        q = null;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(final RideShotScanFragment rideShotScanFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (!rideShotScanFragment.isResumed()) {
            return G.a;
        }
        rideShotScanFragment.d0();
        if (C1946s.O0(it.getError()) || C1946s.m(it.getError()) || C1946s.p0(it.getError())) {
            Y.Companion companion = Y.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = rideShotScanFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Y yD = companion.d(C1946s.h(error, contextRequireContext, false, null, 6, null));
            yD.g0(new Ka.a() { // from class: ca.b
                @Override // Ka.a
                public final Object invoke() {
                    return RideShotScanFragment.a1(this.a);
                }
            });
            yD.N(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: ca.c
                @Override // Ka.a
                public final Object invoke() {
                    return RideShotScanFragment.b1(this.a);
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: ca.d
                @Override // Ka.a
                public final Object invoke() {
                    return RideShotScanFragment.Z0(this.a, it);
                }
            };
            Context contextRequireContext2 = rideShotScanFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.s(contextRequireContext2, it.getError(), aVar, aVar2, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(RideShotScanFragment rideShotScanFragment, B8.b bVar) {
        p066w8.d dVarT0 = rideShotScanFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarT0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(RideShotScanFragment rideShotScanFragment) {
        rideShotScanFragment.D();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(RideShotScanFragment rideShotScanFragment) {
        rideShotScanFragment.D();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(RideShotScanFragment rideShotScanFragment, w it) {
        C1346t.f(it, "it");
        if (!rideShotScanFragment.isResumed()) {
            return G.a;
        }
        if (it.d()) {
            q qVar = q;
            if (qVar != null) {
                qVar.x();
            }
            q = null;
            q qVarO0 = rideShotScanFragment.O0(it);
            q = qVarO0;
            if (qVarO0 != null) {
                qVarO0.N(rideShotScanFragment.getChildFragmentManager(), "RideShotPhotoConfirmDialogFragment");
            }
        } else {
            rideShotScanFragment.H0().N(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            rideShotScanFragment.U0().n1();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(RideShotScanFragment rideShotScanFragment, boolean z) {
        if (z) {
            P1.d.a(rideShotScanFragment).M(R.id.action_rideShotScanFragment_to_photoListFragment, new PhotoListFragmentArgs(true).b());
            rideShotScanFragment.U0().p1();
        } else {
            rideShotScanFragment.D();
            rideShotScanFragment.U0().l1();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(RideShotScanFragment rideShotScanFragment, x it) {
        C1346t.f(it, "it");
        PhotoFacility photoFacilityA = it.a();
        if (photoFacilityA == null) {
            return G.a;
        }
        w7.d dVar = w7.d.a;
        Context contextRequireContext = rideShotScanFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.f(contextRequireContext, photoFacilityA.K6(), photoFacilityA.a4());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(RideShotScanFragment rideShotScanFragment, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        t tVar = (t) qVar.a();
        String str = (String) qVar.b();
        Z zA = tVar.a();
        int i = zA == null ? -1 : b.a[zA.ordinal()];
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                rideShotScanFragment.E0(str).N(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (((LocationState) rideShotScanFragment.V0().getStore().b()).getIsInPark()) {
                p066w8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().C(O7.b.f, str)}, null, null, 6, null);
            } else {
                rideShotScanFragment.K0().N(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(RideShotScanFragment rideShotScanFragment, boolean z) {
        if (z) {
            P1.d.a(rideShotScanFragment).L(R.id.action_rideShotScanFragment_to_photoListFragment);
        } else if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(RideShotScanFragment rideShotScanFragment) {
        if (!P1.d.a(rideShotScanFragment).R()) {
            rideShotScanFragment.requireActivity().getOnBackPressedDispatcher().l();
        }
        return G.a;
    }

    @Override // p043oa.j
    public Ka.a<G> L() {
        return this.onPermissionCancelListener;
    }

    @Override // p043oa.j
    public PreviewView M() {
        PreviewView cameraCapturePreviewView = S0().C;
        C1346t.e(cameraCapturePreviewView, "cameraCapturePreviewView");
        return cameraCapturePreviewView;
    }

    @Override // p043oa.j
    /* JADX INFO: renamed from: R0, reason: from getter and merged with bridge method [inline-methods] */
    public h J() {
        return this.analyzer;
    }

    public final r6 S0() {
        r6 r6Var = this.binding;
        if (r6Var != null) {
            return r6Var;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d T0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U U0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper V0() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final C1741h3 W0() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore X0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // p043oa.j
    public void b0() {
        RideShotScanFragmentArgs.Companion companion = RideShotScanFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        String ridePhotoNumber = companion.a(arguments).getRidePhotoNumber();
        G g = null;
        if (ridePhotoNumber == null || ridePhotoNumber.length() <= 0) {
            ridePhotoNumber = null;
        }
        if (ridePhotoNumber != null) {
            T0().b(new ActionCreate[]{W0().C(O7.b.f, ridePhotoNumber)}, u.FULL_SCREEN, "error_tag_from_bundle_ride_photo_number");
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("ridePhotoNumber");
                g = G.a;
            }
            if (g != null) {
                return;
            }
        }
        super.b0();
    }

    public final void i1(r6 r6Var) {
        C1346t.f(r6Var, "<set-?>");
        this.binding = r6Var;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<w> liveDataR3 = X0().r3();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR3, viewLifecycleOwner, new l() { // from class: ca.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.c1(this.a, (w) obj);
            }
        });
        LiveData<Boolean> liveDataP3 = X0().p3();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP3, viewLifecycleOwner2, new l() { // from class: ca.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.d1(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<x> liveDataF3 = X0().f3();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF3, viewLifecycleOwner3, new l() { // from class: ca.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.e1(this.a, (x) obj);
            }
        });
        LiveData<p079za.q<t, String>> liveDataM2 = X0().M2();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataM2, viewLifecycleOwner4, new l() { // from class: ca.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.f1(this.a, (p079za.q) obj);
            }
        });
        LiveData<Boolean> liveDataZ2 = X0().z2();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataZ2, viewLifecycleOwner5, new l() { // from class: ca.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.g1(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = X0().a();
        m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner6, new l() { // from class: ca.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.Y0(this.a, (b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        i1((r6) f.e(inflater, R.layout.fragment_ride_shot_scan, container, false));
        OlcToolbar toolbar = S0().F;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        Button buttonPhotoScan = S0().B;
        C1346t.e(buttonPhotoScan, "buttonPhotoScan");
        buttonPhotoScan.setOnClickListener(new d(buttonPhotoScan, this));
        S0().F.setTitleTextColorNonOverride(androidx.core.content.a.c(requireContext(), R.color.w1));
        U0().w1("Onlinephoto_RideshotScan");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.h1);
        return S0().o();
    }

    public void onDestroyView() {
        q qVar;
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        q qVar2 = q;
        if (qVar2 != null && qVar2 != null && qVar2.isAdded() && (qVar = q) != null) {
            qVar.x();
        }
        q = null;
    }
}
