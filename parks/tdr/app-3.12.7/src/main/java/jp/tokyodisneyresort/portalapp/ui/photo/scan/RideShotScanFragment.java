package jp.tokyodisneyresort.portalapp.ui.photo.scan;

import A8.b;
import D7.PhotoDetermineQrCodeResponse;
import D7.PhotoRideConfirmResponseV2;
import D7.PhotoRideDecideResponseV2;
import Ka.l;
import L7.EnumC1431b;
import L7.Z;
import O9.q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.camera.view.PreviewView;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.scan.RideShotScanFragment;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p181na.j;
import p194oa.h;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC5037p6;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: RideShotScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0001`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010T\u001a\u00020O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR \u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001a0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/scan/RideShotScanFragment;", "Lna/j;", "<init>", "()V", "LD7/w;", "photo", "LO9/q;", "N0", "(LD7/w;)LO9/q;", "LK8/Z;", "G0", "()LK8/Z;", "", "qrCodeText", "D0", "(Ljava/lang/String;)LK8/Z;", "J0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "b0", "Lt7/p6;", "h", "Lt7/p6;", "S0", "()Lt7/p6;", "i1", "(Lt7/p6;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "V0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Lv8/d;", "j", "Lv8/d;", "T0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "k", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "X0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "l", "Lw8/H3;", "W0", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "m", "Ls7/U;", "U0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Loa/h;", "n", "Loa/h;", "R0", "()Loa/h;", "analyzer", "Lkotlin/Function0;", "o", "LKa/a;", "J", "()LKa/a;", "onPermissionCancelListener", "Landroidx/camera/view/PreviewView;", "K", "()Landroidx/camera/view/PreviewView;", "previewView", "p", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RideShotScanFragment extends j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static q f45987q;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public AbstractC5037p6 binding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final h analyzer;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onPermissionCancelListener;

    /* JADX INFO: compiled from: RideShotScanFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45996a;

        static {
            int[] iArr = new int[Z.values().length];
            try {
                iArr[Z.RIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z.PHOTOKEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45996a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RideShotScanFragment.this.requireActivity().getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RideShotScanFragment f45999b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46000a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f46001b;

            public a(View view, d dVar) {
                this.f46000a = view;
                this.f46001b = dVar;
            }

            public final void a(Long l10) {
                this.f46000a.setOnClickListener(this.f46001b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, RideShotScanFragment rideShotScanFragment) {
            this.f45998a = view;
            this.f45999b = rideShotScanFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45998a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45998a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45998a, this)));
            RideShotScanFragment rideShotScanFragment = this.f45999b;
            PhotoKeyActivity.Companion companion = PhotoKeyActivity.INSTANCE;
            Context contextRequireContext = rideShotScanFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            rideShotScanFragment.startActivity(companion.a(contextRequireContext, n.b.f51689b));
            this.f45999b.requireActivity().finish();
        }
    }

    public RideShotScanFragment() {
        F6.b bVarA = new F6.b.a().b(256, new int[0]).a();
        C4448t.e(bVarA, "build(...)");
        this.analyzer = new h(bVarA, new l() { // from class: ba.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.C0(this.f22859a, (String) obj);
            }
        }, null, null, 12, null);
        this.onPermissionCancelListener = new Ka.a() { // from class: ba.q
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.h1(this.f22860a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(RideShotScanFragment rideShotScanFragment, String barcodeValue) {
        C4448t.f(barcodeValue, "barcodeValue");
        rideShotScanFragment.d0();
        p283v8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().F(barcodeValue)}, v.FULL_SCREEN, null, 4, null);
        H.b(rideShotScanFragment, 250L);
        return G.f62060a;
    }

    private final K8.Z D0(final String qrCodeText) {
        final K8.Z zB = K8.Z.INSTANCE.b(new l() { // from class: ba.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.E0(this.f22850a, (K8.Z.a) obj);
            }
        });
        zB.p(new l() { // from class: ba.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.F0(zB, this, qrCodeText, (String) obj);
            }
        });
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(RideShotScanFragment rideShotScanFragment, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(rideShotScanFragment.getString(R$string.label_photo_go_to_may_photos));
        build.f(rideShotScanFragment.getString(R$string.label_photo_added_photos));
        build.g(8388611);
        build.c(false);
        build.d(false);
        String string = rideShotScanFragment.getString(R$string.label_photo_button_move);
        C4448t.e(string, "getString(...)");
        build.a(string, K8.Z.b.TERTIARY);
        String string2 = rideShotScanFragment.getString(R$string.label_photo_button_cancel);
        C4448t.e(string2, "getString(...)");
        build.a(string2, K8.Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(K8.Z z10, RideShotScanFragment rideShotScanFragment, String str, String it) {
        C4448t.f(it, "it");
        if (C4448t.a(it, z10.getString(R$string.label_photo_button_move))) {
            p283v8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().h(str)}, null, null, 6, null);
        } else {
            rideShotScanFragment.D();
        }
        return G.f62060a;
    }

    private final K8.Z G0() {
        final K8.Z zB = K8.Z.INSTANCE.b(new l() { // from class: ba.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.H0(this.f22861a, (K8.Z.a) obj);
            }
        });
        zB.g0(new Ka.a() { // from class: ba.s
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.I0(zB);
            }
        });
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(RideShotScanFragment rideShotScanFragment, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(rideShotScanFragment.getString(R$string.label_photo_not_uploaded));
        build.c(false);
        String string = rideShotScanFragment.getString(R$string.label_dialog_button_ok);
        C4448t.e(string, "getString(...)");
        build.a(string, K8.Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(K8.Z z10) {
        O1.d.a(z10).M(R$id.action_rideShotScanFragment_to_photoListFragment, new PhotoListFragmentArgs(true).b());
        return G.f62060a;
    }

    private final K8.Z J0() {
        K8.Z zB = K8.Z.INSTANCE.b(new l() { // from class: ba.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.K0(this.f22848a, (K8.Z.a) obj);
            }
        });
        zB.g0(new Ka.a() { // from class: ba.h
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.L0(this.f22849a);
            }
        });
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(RideShotScanFragment rideShotScanFragment, K8.Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(rideShotScanFragment.getString(R$string.label_photo_not_in_park));
        build.c(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(RideShotScanFragment rideShotScanFragment) {
        rideShotScanFragment.D();
        return G.f62060a;
    }

    private final q N0(final PhotoRideConfirmResponseV2 photo) {
        q qVarA = q.INSTANCE.a(photo.getImageUrl());
        qVarA.Y(new Ka.a() { // from class: ba.e
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.P0(this.f22844a, photo);
            }
        });
        qVarA.W(new Ka.a() { // from class: ba.f
            @Override // Ka.a
            public final Object invoke() {
                return RideShotScanFragment.Q0(this.f22846a, photo);
            }
        });
        return qVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P0(RideShotScanFragment rideShotScanFragment, PhotoRideConfirmResponseV2 photoRideConfirmResponseV2) {
        p283v8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().D(photoRideConfirmResponseV2.getRidePhotoNumber(), true)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(RideShotScanFragment rideShotScanFragment, PhotoRideConfirmResponseV2 photoRideConfirmResponseV2) {
        p283v8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().D(photoRideConfirmResponseV2.getRidePhotoNumber(), false)}, v.FULL_SCREEN, null, 4, null);
        f45987q = null;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(final RideShotScanFragment rideShotScanFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (!rideShotScanFragment.isResumed()) {
            return G.f62060a;
        }
        rideShotScanFragment.d0();
        if (C5742s.N0(it.getError()) || C5742s.l(it.getError()) || C5742s.o0(it.getError())) {
            K8.Z.Companion companion = K8.Z.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = rideShotScanFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            K8.Z zD = companion.d(C5742s.h(error, contextRequireContext, false, null, 6, null));
            zD.g0(new Ka.a() { // from class: ba.b
                @Override // Ka.a
                public final Object invoke() {
                    return RideShotScanFragment.a1(this.f22840a);
                }
            });
            zD.L(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: ba.c
                @Override // Ka.a
                public final Object invoke() {
                    return RideShotScanFragment.b1(this.f22841a);
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: ba.d
                @Override // Ka.a
                public final Object invoke() {
                    return RideShotScanFragment.Z0(this.f22842a, it);
                }
            };
            Context contextRequireContext2 = rideShotScanFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.s(contextRequireContext2, it.getError(), aVar, aVar2, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z0(RideShotScanFragment rideShotScanFragment, A8.b bVar) {
        p283v8.d dVarT0 = rideShotScanFragment.T0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarT0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(RideShotScanFragment rideShotScanFragment) {
        rideShotScanFragment.D();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(RideShotScanFragment rideShotScanFragment) {
        rideShotScanFragment.D();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c1(RideShotScanFragment rideShotScanFragment, PhotoRideConfirmResponseV2 it) {
        C4448t.f(it, "it");
        if (!rideShotScanFragment.isResumed()) {
            return G.f62060a;
        }
        if (it.getUploaded()) {
            q qVar = f45987q;
            if (qVar != null) {
                qVar.x();
            }
            f45987q = null;
            q qVarN0 = rideShotScanFragment.N0(it);
            f45987q = qVarN0;
            if (qVarN0 != null) {
                qVarN0.L(rideShotScanFragment.getChildFragmentManager(), "RideShotPhotoConfirmDialogFragment");
            }
        } else {
            rideShotScanFragment.G0().L(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            rideShotScanFragment.U0().n1();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(RideShotScanFragment rideShotScanFragment, boolean z10) {
        if (z10) {
            O1.d.a(rideShotScanFragment).M(R$id.action_rideShotScanFragment_to_photoListFragment, new PhotoListFragmentArgs(true).b());
            rideShotScanFragment.U0().p1();
        } else {
            rideShotScanFragment.D();
            rideShotScanFragment.U0().l1();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e1(RideShotScanFragment rideShotScanFragment, PhotoRideDecideResponseV2 it) {
        C4448t.f(it, "it");
        PhotoFacility facility = it.getFacility();
        if (facility == null) {
            return G.f62060a;
        }
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = rideShotScanFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.f(contextRequireContext, facility.K6(), facility.a4());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(RideShotScanFragment rideShotScanFragment, p337za.q qVar) {
        C4448t.f(qVar, "<destruct>");
        PhotoDetermineQrCodeResponse photoDetermineQrCodeResponse = (PhotoDetermineQrCodeResponse) qVar.a();
        String str = (String) qVar.b();
        Z zA = photoDetermineQrCodeResponse.a();
        int i10 = zA == null ? -1 : b.f45996a[zA.ordinal()];
        if (i10 != -1) {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                rideShotScanFragment.D0(str).L(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            } else if (rideShotScanFragment.V0().getStore().b().getIsInPark()) {
                p283v8.d.c(rideShotScanFragment.T0(), new ActionCreate[]{rideShotScanFragment.W0().B(EnumC1431b.RIDE_PHOTO_QR_SCAN, str)}, null, null, 6, null);
            } else {
                rideShotScanFragment.J0().L(rideShotScanFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g1(RideShotScanFragment rideShotScanFragment, boolean z10) {
        if (z10) {
            O1.d.a(rideShotScanFragment).L(R$id.action_rideShotScanFragment_to_photoListFragment);
        } else if (z10) {
            throw new NoWhenBranchMatchedException();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h1(RideShotScanFragment rideShotScanFragment) {
        if (!O1.d.a(rideShotScanFragment).R()) {
            rideShotScanFragment.requireActivity().getOnBackPressedDispatcher().l();
        }
        return G.f62060a;
    }

    @Override // p181na.j
    public Ka.a<G> J() {
        return this.onPermissionCancelListener;
    }

    @Override // p181na.j
    public PreviewView K() {
        PreviewView cameraCapturePreviewView = S0().f53918C;
        C4448t.e(cameraCapturePreviewView, "cameraCapturePreviewView");
        return cameraCapturePreviewView;
    }

    @Override // p181na.j
    /* JADX INFO: renamed from: R0, reason: from getter */
    public h getAnalyzer() {
        return this.analyzer;
    }

    public final AbstractC5037p6 S0() {
        AbstractC5037p6 abstractC5037p6 = this.binding;
        if (abstractC5037p6 != null) {
            return abstractC5037p6;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d T0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U U0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper V0() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final H3 W0() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore X0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // p181na.j
    public void b0() {
        RideShotScanFragmentArgs.Companion companion = RideShotScanFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        String ridePhotoNumber = companion.a(arguments).getRidePhotoNumber();
        G g10 = null;
        if (ridePhotoNumber == null || ridePhotoNumber.length() <= 0) {
            ridePhotoNumber = null;
        }
        if (ridePhotoNumber != null) {
            T0().b(new ActionCreate[]{W0().B(EnumC1431b.RIDE_PHOTO_QR_SCAN, ridePhotoNumber)}, v.FULL_SCREEN, "error_tag_from_bundle_ride_photo_number");
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("ridePhotoNumber");
                g10 = G.f62060a;
            }
            if (g10 != null) {
                return;
            }
        }
        super.b0();
    }

    public final void i1(AbstractC5037p6 abstractC5037p6) {
        C4448t.f(abstractC5037p6, "<set-?>");
        this.binding = abstractC5037p6;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<PhotoRideConfirmResponseV2> liveDataR3 = X0().r3();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataR3, viewLifecycleOwner, new l() { // from class: ba.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.c1(this.f22839a, (PhotoRideConfirmResponseV2) obj);
            }
        });
        LiveData<Boolean> liveDataP3 = X0().p3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataP3, viewLifecycleOwner2, new l() { // from class: ba.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.d1(this.f22854a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<PhotoRideDecideResponseV2> liveDataF3 = X0().f3();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataF3, viewLifecycleOwner3, new l() { // from class: ba.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.e1(this.f22855a, (PhotoRideDecideResponseV2) obj);
            }
        });
        LiveData<p337za.q<PhotoDetermineQrCodeResponse, String>> liveDataM2 = X0().M2();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataM2, viewLifecycleOwner4, new l() { // from class: ba.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.f1(this.f22856a, (p337za.q) obj);
            }
        });
        LiveData<Boolean> liveDataZ2 = X0().z2();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataZ2, viewLifecycleOwner5, new l() { // from class: ba.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.g1(this.f22857a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = X0().a();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner6, new l() { // from class: ba.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RideShotScanFragment.Y0(this.f22858a, (b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        i1((AbstractC5037p6) f.e(inflater, R$layout.fragment_ride_shot_scan, container, false));
        OlcToolbar toolbar = S0().f53921F;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        Button buttonPhotoScan = S0().f53917B;
        C4448t.e(buttonPhotoScan, "buttonPhotoScan");
        buttonPhotoScan.setOnClickListener(new d(buttonPhotoScan, this));
        S0().f53921F.setTitleTextColorNonOverride(androidx.core.content.a.c(requireContext(), R$color.f37733w1));
        U.x1(U0(), "Onlinephoto_RideshotScan", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_SCAN_RIDE_SHOT);
        return S0().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        q qVar;
        super.onDestroyView();
        q qVar2 = f45987q;
        if (qVar2 != null && qVar2 != null && qVar2.isAdded() && (qVar = f45987q) != null) {
            qVar.x();
        }
        f45987q = null;
    }
}
