package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import C9.OnlineCheckInUiState;
import E9.MinimumAttendFragmentArgs;
import E9.x;
import Ka.l;
import U7.C1913Y0;
import U7.C1960z0;
import U7.P0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendFragment;
import n0.Q;
import n0.f0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.AbstractC1348v;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p066w8.ActionCreate;
import p070x8.X2;
import p079za.G;
import p079za.q;
import w7.U;
import x7.z5;

/* JADX INFO: compiled from: MinimumAttendFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J)\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment;", "Le7/b;", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "x", "y", "R", "(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;", "", "pinX", "Lza/G;", "Z", "(I)V", "i0", "", "startPoint", "", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeDataList", "j0", "(Ljava/lang/String;Ljava/util/List;)V", "r0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lx7/z5;", "b", "Lx7/z5;", "binding", "Lw7/U;", "c", "Lw7/U;", "getGaTracker", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lw8/d;", "d", "Lw8/d;", "V", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "Y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lx8/X2;", "f", "Lx8/X2;", "X", "()Lx8/X2;", "setSharedActionCreator", "(Lx8/X2;)V", "sharedActionCreator", "LE9/n;", "g", "LO1/g;", "S", "()LE9/n;", "args", "h", "Landroid/graphics/Bitmap;", "pinBitmap", "i", "Ljava/lang/Integer;", "resourceWidth", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "j", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "k", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "routeStepListAdapter", "l", "I", "topInsetPx", "m", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MinimumAttendFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private z5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public X2 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final O1.g args = new O1.g(O.b(MinimumAttendFragmentArgs.class), new i(this));

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Bitmap pinBitmap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Integer resourceWidth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e routeStepListAdapter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int topInsetPx;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            u activity = MinimumAttendFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        d() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewDataBinding viewDataBinding = MinimumAttendFragment.this.binding;
            BottomSheetBehavior bottomSheetBehavior = null;
            if (viewDataBinding == null) {
                C1346t.w("binding");
                viewDataBinding = null;
            }
            viewDataBinding.o().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MinimumAttendFragment.this.r0();
            BottomSheetBehavior bottomSheetBehavior2 = MinimumAttendFragment.this.bottomSheetBehavior;
            if (bottomSheetBehavior2 == null) {
                C1346t.w("bottomSheetBehavior");
                bottomSheetBehavior2 = null;
            }
            if (bottomSheetBehavior2.j0() != 3) {
                BottomSheetBehavior bottomSheetBehavior3 = MinimumAttendFragment.this.bottomSheetBehavior;
                if (bottomSheetBehavior3 == null) {
                    C1346t.w("bottomSheetBehavior");
                } else {
                    bottomSheetBehavior = bottomSheetBehavior3;
                }
                bottomSheetBehavior.H0(4);
            }
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$e", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Lza/G;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e extends ViewOutlineProvider {
        final /* synthetic */ Drawable a;

        e(Drawable drawable) {
            this.a = drawable;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            C1346t.f(view, "view");
            C1346t.f(outline, "outline");
            float[] cornerRadii = ((GradientDrawable) this.a).getCornerRadii();
            if (cornerRadii == null) {
                cornerRadii = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            }
            Path path = new Path();
            path.addRoundRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), cornerRadii, Path.Direction.CW);
            outline.setPath(path);
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$f", "LO3/c;", "Landroid/graphics/Bitmap;", "resource", "LP3/d;", "transition", "Lza/G;", "b", "(Landroid/graphics/Bitmap;LP3/d;)V", "Landroid/graphics/drawable/Drawable;", "errorDrawable", "j", "(Landroid/graphics/drawable/Drawable;)V", "placeholder", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f extends O3.c<Bitmap> {
        final /* synthetic */ SmartKeyRealmObject e;
        final /* synthetic */ OnlineCheckInUiState f;

        f(SmartKeyRealmObject smartKeyRealmObject, OnlineCheckInUiState onlineCheckInUiState) {
            this.e = smartKeyRealmObject;
            this.f = onlineCheckInUiState;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void d(Bitmap resource, P3.d<? super Bitmap> transition) {
            C1346t.f(resource, "resource");
            z5 z5Var = MinimumAttendFragment.this.binding;
            if (z5Var == null) {
                C1346t.w("binding");
                z5Var = null;
            }
            z5Var.A.getHotelMap().setImageBitmap(MinimumAttendFragment.this.R(resource, this.e.jn(), this.e.kn()));
            MinimumAttendFragment.this.resourceWidth = Integer.valueOf(resource.getWidth());
            MinimumAttendFragment.this.Z(this.f.getSmartKey().jn());
        }

        public void i(Drawable placeholder) {
            MinimumAttendFragment.this.i0();
        }

        public void j(Drawable errorDrawable) {
            super.j(errorDrawable);
            MinimumAttendFragment.this.i0();
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$g", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ a<jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0137e> a;
        final /* synthetic */ MinimumAttendFragment b;

        g(a<jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0137e> aVar, MinimumAttendFragment minimumAttendFragment) {
            this.a = aVar;
            this.b = minimumAttendFragment;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            C1346t.f(e, "e");
            if (this.a.f(e.getX(), e.getY()) == null) {
                return false;
            }
            jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = this.b.routeStepListAdapter;
            if (eVar == null) {
                C1346t.w("routeStepListAdapter");
                eVar = null;
            }
            eVar.r().invoke();
            return true;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((HotelRoomGuideRoute) t).bn()), Integer.valueOf(((HotelRoomGuideRoute) t2).bn()));
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class i extends AbstractC1348v implements Ka.a<Bundle> {
        final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap R(Bitmap bitmap, float x, float y) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        C1346t.e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Bitmap bitmap2 = this.pinBitmap;
        if (bitmap2 == null) {
            C1346t.w("pinBitmap");
            bitmap2 = null;
        }
        Bitmap bitmap3 = this.pinBitmap;
        if (bitmap3 == null) {
            C1346t.w("pinBitmap");
            bitmap3 = null;
        }
        float width = x - (bitmap3.getWidth() / 2);
        Bitmap bitmap4 = this.pinBitmap;
        if (bitmap4 == null) {
            C1346t.w("pinBitmap");
            bitmap4 = null;
        }
        canvas.drawBitmap(bitmap2, width, y - bitmap4.getHeight(), (Paint) null);
        return bitmapCreateBitmap;
    }

    private final MinimumAttendFragmentArgs S() {
        return (MinimumAttendFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(final int pinX) {
        z5 z5Var = this.binding;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        z5Var.A.post(new Runnable() { // from class: E9.d
            @Override // java.lang.Runnable
            public final void run() {
                MinimumAttendFragment.a0(this.a, pinX);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(MinimumAttendFragment minimumAttendFragment, int i2) {
        Integer num = minimumAttendFragment.resourceWidth;
        if (num != null) {
            int iIntValue = num.intValue();
            z5 z5Var = minimumAttendFragment.binding;
            z5 z5Var2 = null;
            if (z5Var == null) {
                C1346t.w("binding");
                z5Var = null;
            }
            float width = i2 * (z5Var.A.getHotelMap().getWidth() / iIntValue);
            z5 z5Var3 = minimumAttendFragment.binding;
            if (z5Var3 == null) {
                C1346t.w("binding");
                z5Var3 = null;
            }
            float width2 = width - (z5Var3.A.getWidth() / 2);
            z5 z5Var4 = minimumAttendFragment.binding;
            if (z5Var4 == null) {
                C1346t.w("binding");
                z5Var4 = null;
            }
            int i3 = (int) width2;
            z5Var4.A.setEndScrollPoint(Integer.valueOf(i3));
            z5 z5Var5 = minimumAttendFragment.binding;
            if (z5Var5 == null) {
                C1346t.w("binding");
            } else {
                z5Var2 = z5Var5;
            }
            z5Var2.A.scrollTo(i3, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(final MinimumAttendFragment minimumAttendFragment, q qVar) {
        Object next;
        C1346t.f(qVar, "<destruct>");
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        final SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        z5 z5Var = minimumAttendFragment.binding;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        CoordinatorLayout coordinatorLayout = z5Var.x;
        int iV = C1913Y0.v(smartKey);
        Context contextRequireContext = minimumAttendFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        coordinatorLayout.setBackgroundColor(P0.a(iV, contextRequireContext));
        com.bumptech.glide.c.u(minimumAttendFragment.requireContext()).f().T0(smartKey.ln()).L0(minimumAttendFragment.new f(smartKey, onlineCheckInUiState));
        z5 z5Var2 = minimumAttendFragment.binding;
        if (z5Var2 == null) {
            C1346t.w("binding");
            z5Var2 = null;
        }
        z5Var2.B.I(Integer.valueOf(smartKey.tn()), smartKey.hn(), smartKey.an());
        Iterator it = smartKey.mn().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iBn = ((HotelRoomGuideRoute) next).bn();
                do {
                    Object next2 = it.next();
                    int iBn2 = ((HotelRoomGuideRoute) next2).bn();
                    if (iBn > iBn2) {
                        next = next2;
                        iBn = iBn2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        HotelRoomGuideRoute hotelRoomGuideRoute = (HotelRoomGuideRoute) next;
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = minimumAttendFragment.routeStepListAdapter;
        if (eVar == null) {
            C1346t.w("routeStepListAdapter");
            eVar = null;
        }
        eVar.B(smartKey.un(), smartKey.hn());
        minimumAttendFragment.j0(hotelRoomGuideRoute != null ? hotelRoomGuideRoute.an() : null, hotelRoomGuideRoute != null ? hotelRoomGuideRoute.Zm() : null);
        eVar.z(new Ka.a() { // from class: E9.i
            @Override // Ka.a
            public final Object invoke() {
                return MinimumAttendFragment.c0(this.a, smartKey);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(final MinimumAttendFragment minimumAttendFragment, SmartKeyRealmObject smartKeyRealmObject) {
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.Companion companion = jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.INSTANCE;
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = minimumAttendFragment.routeStepListAdapter;
        if (eVar == null) {
            C1346t.w("routeStepListAdapter");
            eVar = null;
        }
        String startPoint = eVar.getStartPoint();
        List listT0 = C1321q.T0(smartKeyRealmObject.mn(), new h());
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((HotelRoomGuideRoute) it.next()).an());
        }
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c cVarA = companion.a(startPoint, arrayList);
        cVarA.d0(new l() { // from class: E9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.d0(this.a, (String) obj);
            }
        });
        cVarA.N(minimumAttendFragment.getChildFragmentManager(), "RouteSelectBottomSheetDialogFragment");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(MinimumAttendFragment minimumAttendFragment, String it) {
        C1346t.f(it, "it");
        p066w8.d.c(minimumAttendFragment.V(), new ActionCreate[]{minimumAttendFragment.X().j(minimumAttendFragment.S().getId(), it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(MinimumAttendFragment minimumAttendFragment, HotelRoomGuideRoute it) {
        C1346t.f(it, "it");
        minimumAttendFragment.j0(it.an(), it.Zm());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 f0(final MinimumAttendFragment minimumAttendFragment, CoordinatorLayout coordinatorLayout, View view, f0 insets) {
        C1346t.f(view, "<unused var>");
        C1346t.f(insets, "insets");
        int i2 = insets.f(f0.k.e()).b;
        minimumAttendFragment.topInsetPx = i2;
        coordinatorLayout.setPadding(coordinatorLayout.getPaddingLeft(), i2, coordinatorLayout.getPaddingRight(), coordinatorLayout.getPaddingBottom());
        coordinatorLayout.post(new Runnable() { // from class: E9.h
            @Override // java.lang.Runnable
            public final void run() {
                MinimumAttendFragment.g0(this.a);
            }
        });
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(MinimumAttendFragment minimumAttendFragment) {
        minimumAttendFragment.r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(MinimumAttendFragment minimumAttendFragment, HotelRoomGuideRouteStep routeData) {
        C1346t.f(routeData, "routeData");
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.d.INSTANCE.a(routeData.bn(), routeData.Zm(), routeData.dn(), routeData.an()).N(minimumAttendFragment.getChildFragmentManager(), "RouteStepDetailBottomSheetDialogFragment");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        z5 z5Var = this.binding;
        z5 z5Var2 = null;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        MinimumAttendMapView layoutHotelMap = z5Var.A;
        C1346t.e(layoutHotelMap, "layoutHotelMap");
        layoutHotelMap.setVisibility(4);
        z5 z5Var3 = this.binding;
        if (z5Var3 == null) {
            C1346t.w("binding");
        } else {
            z5Var2 = z5Var3;
        }
        ImageView imageNo = z5Var2.z;
        C1346t.e(imageNo, "imageNo");
        imageNo.setVisibility(0);
    }

    private final void j0(String startPoint, List<? extends HotelRoomGuideRouteStep> routeDataList) {
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = null;
        if (bottomSheetBehavior == null) {
            C1346t.w("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        final boolean z = bottomSheetBehavior.j0() == 3;
        z5 z5Var = this.binding;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        final boolean zIsNestedScrollingEnabled = z5Var.C.isNestedScrollingEnabled();
        z5 z5Var2 = this.binding;
        if (z5Var2 == null) {
            C1346t.w("binding");
            z5Var2 = null;
        }
        final RecyclerView.m itemAnimator = z5Var2.C.getItemAnimator();
        if (z) {
            z5 z5Var3 = this.binding;
            if (z5Var3 == null) {
                C1346t.w("binding");
                z5Var3 = null;
            }
            z5Var3.C.setNestedScrollingEnabled(false);
            z5 z5Var4 = this.binding;
            if (z5Var4 == null) {
                C1346t.w("binding");
                z5Var4 = null;
            }
            z5Var4.C.setItemAnimator((RecyclerView.m) null);
        }
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar2 = this.routeStepListAdapter;
        if (eVar2 == null) {
            C1346t.w("routeStepListAdapter");
        } else {
            eVar = eVar2;
        }
        eVar.C(startPoint, routeDataList, new Ka.a() { // from class: E9.j
            @Override // Ka.a
            public final Object invoke() {
                return MinimumAttendFragment.m0(this.a, z, zIsNestedScrollingEnabled, itemAnimator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(final MinimumAttendFragment minimumAttendFragment, boolean z, final boolean z2, final RecyclerView.m mVar) {
        z5 z5Var = minimumAttendFragment.binding;
        z5 z5Var2 = null;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        z5Var.C.post(new Runnable() { // from class: E9.k
            @Override // java.lang.Runnable
            public final void run() {
                MinimumAttendFragment.n0(this.a);
            }
        });
        if (z) {
            z5 z5Var3 = minimumAttendFragment.binding;
            if (z5Var3 == null) {
                C1346t.w("binding");
                z5Var3 = null;
            }
            z5Var3.C.post(new Runnable() { // from class: E9.l
                @Override // java.lang.Runnable
                public final void run() {
                    MinimumAttendFragment.o0(this.a, z2, mVar);
                }
            });
            z5 z5Var4 = minimumAttendFragment.binding;
            if (z5Var4 == null) {
                C1346t.w("binding");
            } else {
                z5Var2 = z5Var4;
            }
            z5Var2.w.post(new Runnable() { // from class: E9.m
                @Override // java.lang.Runnable
                public final void run() {
                    MinimumAttendFragment.p0(this.a);
                }
            });
        } else {
            BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = minimumAttendFragment.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                C1346t.w("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            if (bottomSheetBehavior.j0() == 4) {
                z5 z5Var5 = minimumAttendFragment.binding;
                if (z5Var5 == null) {
                    C1346t.w("binding");
                } else {
                    z5Var2 = z5Var5;
                }
                z5Var2.w.post(new Runnable() { // from class: E9.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MinimumAttendFragment.q0(this.a);
                    }
                });
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(MinimumAttendFragment minimumAttendFragment) {
        z5 z5Var = minimumAttendFragment.binding;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        z5Var.C.C1(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(MinimumAttendFragment minimumAttendFragment, boolean z, RecyclerView.m mVar) {
        z5 z5Var = minimumAttendFragment.binding;
        z5 z5Var2 = null;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        z5Var.C.setNestedScrollingEnabled(z);
        z5 z5Var3 = minimumAttendFragment.binding;
        if (z5Var3 == null) {
            C1346t.w("binding");
        } else {
            z5Var2 = z5Var3;
        }
        z5Var2.C.setItemAnimator(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(MinimumAttendFragment minimumAttendFragment) {
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = minimumAttendFragment.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            C1346t.w("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.H0(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(MinimumAttendFragment minimumAttendFragment) {
        minimumAttendFragment.r0();
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = minimumAttendFragment.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            C1346t.w("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.H0(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0() {
        z5 z5Var = this.binding;
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = null;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        int bottom = z5Var.y.getBottom();
        z5 z5Var2 = this.binding;
        if (z5Var2 == null) {
            C1346t.w("binding");
            z5Var2 = null;
        }
        int height = z5Var2.x.getHeight();
        int i2 = (height - bottom) + this.topInsetPx;
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 == null) {
            C1346t.w("bottomSheetBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior2;
        }
        bottomSheetBehavior.D0(Math.min(i2, height));
    }

    public final p066w8.d V() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final X2 X() {
        X2 x2 = this.sharedActionCreator;
        if (x2 != null) {
            return x2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore Y() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.pin_attendkey);
        this.pinBitmap = bitmapDecodeResource;
        if (bitmapDecodeResource == null) {
            C1346t.w("pinBitmap");
            bitmapDecodeResource = null;
        }
        this.pinBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, 116, 120, false);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = z5.D(inflater, container, false);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        z5 z5Var = this.binding;
        z5 z5Var2 = null;
        if (z5Var == null) {
            C1346t.w("binding");
            z5Var = null;
        }
        OlcToolbar toolbar = z5Var.D;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        z5 z5Var3 = this.binding;
        if (z5Var3 == null) {
            C1346t.w("binding");
            z5Var3 = null;
        }
        final CoordinatorLayout bottomSheetLayout = z5Var3.w;
        C1346t.e(bottomSheetLayout, "bottomSheetLayout");
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehaviorF0 = BottomSheetBehavior.f0(bottomSheetLayout);
        bottomSheetBehaviorF0.A0(false);
        this.bottomSheetBehavior = bottomSheetBehaviorF0;
        Q.y0(bottomSheetLayout, new n0.G() { // from class: E9.a
            public final f0 a(View view2, f0 f0Var) {
                return MinimumAttendFragment.f0(this.a, bottomSheetLayout, view2, f0Var);
            }
        });
        Q.h0(bottomSheetLayout);
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = new jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e();
        eVar.A(new l() { // from class: E9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.h0(this.a, (HotelRoomGuideRouteStep) obj);
            }
        });
        this.routeStepListAdapter = eVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar2 = this.routeStepListAdapter;
        if (eVar2 == null) {
            C1346t.w("routeStepListAdapter");
            eVar2 = null;
        }
        a aVar = new a(eVar2, false, 2, null);
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        int iW2 = linearLayoutManager.w2();
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar3 = this.routeStepListAdapter;
        if (eVar3 == null) {
            C1346t.w("routeStepListAdapter");
            eVar3 = null;
        }
        x xVar = new x(contextRequireContext, iW2, eVar3);
        z5 z5Var4 = this.binding;
        if (z5Var4 == null) {
            C1346t.w("binding");
            z5Var4 = null;
        }
        RecyclerView recyclerView = z5Var4.C;
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView.h hVar = this.routeStepListAdapter;
        if (hVar == null) {
            C1346t.w("routeStepListAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        recyclerView.setNestedScrollingEnabled(true);
        recyclerView.n(aVar);
        recyclerView.n(xVar);
        GestureDetector gestureDetector = new GestureDetector(requireContext(), new g(aVar, this));
        z5 z5Var5 = this.binding;
        if (z5Var5 == null) {
            C1346t.w("binding");
            z5Var5 = null;
        }
        z5Var5.C.q(new c(gestureDetector));
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        viewDataBinding.o().getViewTreeObserver().addOnGlobalLayoutListener(new d());
        z5 z5Var6 = this.binding;
        if (z5Var6 == null) {
            C1346t.w("binding");
            z5Var6 = null;
        }
        Drawable background = z5Var6.C.getBackground();
        if (background instanceof GradientDrawable) {
            z5 z5Var7 = this.binding;
            if (z5Var7 == null) {
                C1346t.w("binding");
                z5Var7 = null;
            }
            z5Var7.C.setOutlineProvider(new e(background));
            z5 z5Var8 = this.binding;
            if (z5Var8 == null) {
                C1346t.w("binding");
            } else {
                z5Var2 = z5Var8;
            }
            z5Var2.C.setClipToOutline(true);
        }
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = Y().X();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX, viewLifecycleOwner, new l() { // from class: E9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.b0(this.a, (p079za.q) obj);
            }
        });
        LiveData<HotelRoomGuideRoute> liveDataV = Y().V();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataV, viewLifecycleOwner2, new l() { // from class: E9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.e0(this.a, (HotelRoomGuideRoute) obj);
            }
        });
        p066w8.d.c(V(), new ActionCreate[]{X().l(S().getId())}, null, null, 6, null);
        w7.d dVar = w7.d.a;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar.k(contextRequireContext2, w7.b.w2);
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$c", "Landroidx/recyclerview/widget/RecyclerView$t;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements RecyclerView.t {
        final /* synthetic */ GestureDetector a;

        c(GestureDetector gestureDetector) {
            this.a = gestureDetector;
        }

        public void a(RecyclerView rv, MotionEvent e) {
            C1346t.f(rv, "rv");
            C1346t.f(e, "e");
        }

        public boolean c(RecyclerView rv, MotionEvent e) {
            C1346t.f(rv, "rv");
            C1346t.f(e, "e");
            return this.a.onTouchEvent(e);
        }

        public void e(boolean disallowIntercept) {
        }
    }
}
