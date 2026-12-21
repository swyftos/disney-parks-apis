package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import B9.OnlineCheckInUiState;
import D9.MinimumAttendFragmentArgs;
import D9.x;
import Ka.l;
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
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ActivityC2321u;
import androidx.fragment.app.Fragment;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.OnBackPressedDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendFragment;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p159m0.Q;
import p159m0.f0;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5107x5;
import p283v8.ActionCreate;
import p296w8.C5617x3;
import p311xa.A0;
import p311xa.R0;
import p311xa.a1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: MinimumAttendFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J)\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment;", "La7/b;", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "x", "y", "Q", "(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;", "", "pinX", "Lza/G;", "Y", "(I)V", "i0", "", "startPoint", "", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeDataList", "l0", "(Ljava/lang/String;Ljava/util/List;)V", "s0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/x5;", "b", "Lt7/x5;", "binding", "Ls7/U;", "c", "Ls7/U;", "getGaTracker", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lv8/d;", "d", "Lv8/d;", "T", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "W", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OnlineCheckInScreenStore;)V", "sharedStore", "Lw8/x3;", "f", "Lw8/x3;", "V", "()Lw8/x3;", "setSharedActionCreator", "(Lw8/x3;)V", "sharedActionCreator", "LD9/n;", "g", "LN1/g;", "R", "()LD9/n;", "args", "h", "Landroid/graphics/Bitmap;", "pinBitmap", "i", "Ljava/lang/Integer;", "resourceWidth", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "j", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "k", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "routeStepListAdapter", "l", "I", "topInsetPx", "m", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinimumAttendFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5107x5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public OnlineCheckInScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5617x3 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final kotlin.g args = new kotlin.g(O.b(MinimumAttendFragmentArgs.class), new i(this));

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Bitmap pinBitmap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Integer resourceWidth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e routeStepListAdapter;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int topInsetPx;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OnBackPressedDispatcher onBackPressedDispatcher;
            ActivityC2321u activity = MinimumAttendFragment.this.getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.l();
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        d() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            AbstractC5107x5 abstractC5107x5 = MinimumAttendFragment.this.binding;
            BottomSheetBehavior bottomSheetBehavior = null;
            if (abstractC5107x5 == null) {
                C4448t.w("binding");
                abstractC5107x5 = null;
            }
            abstractC5107x5.o().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MinimumAttendFragment.this.s0();
            BottomSheetBehavior bottomSheetBehavior2 = MinimumAttendFragment.this.bottomSheetBehavior;
            if (bottomSheetBehavior2 == null) {
                C4448t.w("bottomSheetBehavior");
                bottomSheetBehavior2 = null;
            }
            if (bottomSheetBehavior2.j0() != 3) {
                BottomSheetBehavior bottomSheetBehavior3 = MinimumAttendFragment.this.bottomSheetBehavior;
                if (bottomSheetBehavior3 == null) {
                    C4448t.w("bottomSheetBehavior");
                } else {
                    bottomSheetBehavior = bottomSheetBehavior3;
                }
                bottomSheetBehavior.H0(4);
            }
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$e", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Lza/G;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f45490a;

        e(Drawable drawable) {
            this.f45490a = drawable;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            C4448t.f(view, "view");
            C4448t.f(outline, "outline");
            float[] cornerRadii = ((GradientDrawable) this.f45490a).getCornerRadii();
            if (cornerRadii == null) {
                cornerRadii = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            }
            Path path = new Path();
            path.addRoundRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), cornerRadii, Path.Direction.CW);
            outline.setPath(path);
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$f", "LN3/c;", "Landroid/graphics/Bitmap;", "resource", "LO3/d;", "transition", "Lza/G;", "b", "(Landroid/graphics/Bitmap;LO3/d;)V", "Landroid/graphics/drawable/Drawable;", "errorDrawable", "j", "(Landroid/graphics/drawable/Drawable;)V", "placeholder", "g", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends N3.c<Bitmap> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SmartKeyRealmObject f45492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OnlineCheckInUiState f45493f;

        f(SmartKeyRealmObject smartKeyRealmObject, OnlineCheckInUiState onlineCheckInUiState) {
            this.f45492e = smartKeyRealmObject;
            this.f45493f = onlineCheckInUiState;
        }

        @Override // N3.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void c(Bitmap resource, O3.d<? super Bitmap> transition) {
            C4448t.f(resource, "resource");
            AbstractC5107x5 abstractC5107x5 = MinimumAttendFragment.this.binding;
            if (abstractC5107x5 == null) {
                C4448t.w("binding");
                abstractC5107x5 = null;
            }
            abstractC5107x5.f54337A.getHotelMap().setImageBitmap(MinimumAttendFragment.this.Q(resource, this.f45492e.Pn(), this.f45492e.Qn()));
            MinimumAttendFragment.this.resourceWidth = Integer.valueOf(resource.getWidth());
            MinimumAttendFragment.this.Y(this.f45493f.getSmartKey().Pn());
        }

        @Override // N3.i
        public void g(Drawable placeholder) {
            MinimumAttendFragment.this.i0();
        }

        @Override // N3.c, N3.i
        public void j(Drawable errorDrawable) {
            super.j(errorDrawable);
            MinimumAttendFragment.this.i0();
        }
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$g", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a<jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0406e> f45494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MinimumAttendFragment f45495b;

        g(a<jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0406e> aVar, MinimumAttendFragment minimumAttendFragment) {
            this.f45494a = aVar;
            this.f45495b = minimumAttendFragment;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e10) {
            C4448t.f(e10, "e");
            if (this.f45494a.f(e10.getX(), e10.getY()) == null) {
                return false;
            }
            jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = this.f45495b.routeStepListAdapter;
            if (eVar == null) {
                C4448t.w("routeStepListAdapter");
                eVar = null;
            }
            eVar.r().invoke();
            return true;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Integer.valueOf(((HotelRoomGuideRoute) t10).Hn()), Integer.valueOf(((HotelRoomGuideRoute) t11).Hn()));
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LN1/f;", "Args", "Landroid/os/Bundle;", "a", "()Landroid/os/Bundle;"}, k = 3, mv = {2, 1, 0})
    public static final class i extends AbstractC4450v implements Ka.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f45496a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Fragment fragment) {
            super(0);
            this.f45496a = fragment;
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f45496a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f45496a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap Q(Bitmap bitmap, float x10, float y10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        C4448t.e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Bitmap bitmap2 = this.pinBitmap;
        if (bitmap2 == null) {
            C4448t.w("pinBitmap");
            bitmap2 = null;
        }
        Bitmap bitmap3 = this.pinBitmap;
        if (bitmap3 == null) {
            C4448t.w("pinBitmap");
            bitmap3 = null;
        }
        float width = x10 - (bitmap3.getWidth() / 2);
        Bitmap bitmap4 = this.pinBitmap;
        if (bitmap4 == null) {
            C4448t.w("pinBitmap");
            bitmap4 = null;
        }
        canvas.drawBitmap(bitmap2, width, y10 - bitmap4.getHeight(), (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MinimumAttendFragmentArgs R() {
        return (MinimumAttendFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(final int pinX) {
        AbstractC5107x5 abstractC5107x5 = this.binding;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        abstractC5107x5.f54337A.post(new Runnable() { // from class: D9.d
            @Override // java.lang.Runnable
            public final void run() {
                MinimumAttendFragment.Z(this.f1716a, pinX);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(MinimumAttendFragment minimumAttendFragment, int i10) {
        Integer num = minimumAttendFragment.resourceWidth;
        if (num != null) {
            int iIntValue = num.intValue();
            AbstractC5107x5 abstractC5107x5 = minimumAttendFragment.binding;
            AbstractC5107x5 abstractC5107x6 = null;
            if (abstractC5107x5 == null) {
                C4448t.w("binding");
                abstractC5107x5 = null;
            }
            float width = i10 * (abstractC5107x5.f54337A.getHotelMap().getWidth() / iIntValue);
            AbstractC5107x5 abstractC5107x7 = minimumAttendFragment.binding;
            if (abstractC5107x7 == null) {
                C4448t.w("binding");
                abstractC5107x7 = null;
            }
            float width2 = width - (abstractC5107x7.f54337A.getWidth() / 2);
            AbstractC5107x5 abstractC5107x8 = minimumAttendFragment.binding;
            if (abstractC5107x8 == null) {
                C4448t.w("binding");
                abstractC5107x8 = null;
            }
            int i11 = (int) width2;
            abstractC5107x8.f54337A.setEndScrollPoint(Integer.valueOf(i11));
            AbstractC5107x5 abstractC5107x9 = minimumAttendFragment.binding;
            if (abstractC5107x9 == null) {
                C4448t.w("binding");
            } else {
                abstractC5107x6 = abstractC5107x9;
            }
            abstractC5107x6.f54337A.scrollTo(i11, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(final MinimumAttendFragment minimumAttendFragment, q qVar) {
        HotelRoomGuideRoute next;
        C4448t.f(qVar, "<destruct>");
        OnlineCheckInUiState onlineCheckInUiState = (OnlineCheckInUiState) qVar.a();
        final SmartKeyRealmObject smartKey = onlineCheckInUiState.getSmartKey();
        AbstractC5107x5 abstractC5107x5 = minimumAttendFragment.binding;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        CoordinatorLayout coordinatorLayout = abstractC5107x5.f54342x;
        int iV = a1.v(smartKey);
        Context contextRequireContext = minimumAttendFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        coordinatorLayout.setBackgroundColor(R0.a(iV, contextRequireContext));
        com.bumptech.glide.c.u(minimumAttendFragment.requireContext()).d().T0(smartKey.Rn()).L0(minimumAttendFragment.new f(smartKey, onlineCheckInUiState));
        AbstractC5107x5 abstractC5107x6 = minimumAttendFragment.binding;
        if (abstractC5107x6 == null) {
            C4448t.w("binding");
            abstractC5107x6 = null;
        }
        abstractC5107x6.f54338B.J(Integer.valueOf(smartKey.Zn()), smartKey.Nn(), smartKey.Gn());
        Iterator<HotelRoomGuideRoute> it = smartKey.Sn().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iHn = next.Hn();
                do {
                    HotelRoomGuideRoute next2 = it.next();
                    int iHn2 = next2.Hn();
                    if (iHn > iHn2) {
                        next = next2;
                        iHn = iHn2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        HotelRoomGuideRoute hotelRoomGuideRoute = next;
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = minimumAttendFragment.routeStepListAdapter;
        if (eVar == null) {
            C4448t.w("routeStepListAdapter");
            eVar = null;
        }
        eVar.B(smartKey.ao(), smartKey.Nn());
        minimumAttendFragment.l0(hotelRoomGuideRoute != null ? hotelRoomGuideRoute.Gn() : null, hotelRoomGuideRoute != null ? hotelRoomGuideRoute.Fn() : null);
        eVar.z(new Ka.a() { // from class: D9.i
            @Override // Ka.a
            public final Object invoke() {
                return MinimumAttendFragment.c0(this.f1722a, smartKey);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(final MinimumAttendFragment minimumAttendFragment, SmartKeyRealmObject smartKeyRealmObject) {
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.Companion aVar = jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.INSTANCE;
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = minimumAttendFragment.routeStepListAdapter;
        if (eVar == null) {
            C4448t.w("routeStepListAdapter");
            eVar = null;
        }
        String strS = eVar.getStartPoint();
        List listT0 = C4423q.T0(smartKeyRealmObject.Sn(), new h());
        ArrayList arrayList = new ArrayList(C4423q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((HotelRoomGuideRoute) it.next()).Gn());
        }
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c cVarA = aVar.a(strS, arrayList);
        cVarA.d0(new l() { // from class: D9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.d0(this.f1715a, (String) obj);
            }
        });
        cVarA.L(minimumAttendFragment.getChildFragmentManager(), "RouteSelectBottomSheetDialogFragment");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(MinimumAttendFragment minimumAttendFragment, String it) {
        C4448t.f(it, "it");
        p283v8.d.c(minimumAttendFragment.T(), new ActionCreate[]{minimumAttendFragment.V().j(minimumAttendFragment.R().getId(), it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(MinimumAttendFragment minimumAttendFragment, HotelRoomGuideRoute it) {
        C4448t.f(it, "it");
        minimumAttendFragment.l0(it.Gn(), it.Fn());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 f0(final MinimumAttendFragment minimumAttendFragment, CoordinatorLayout coordinatorLayout, View view, f0 insets) {
        C4448t.f(view, "<unused var>");
        C4448t.f(insets, "insets");
        int i10 = insets.f(f0.k.e()).f22482b;
        minimumAttendFragment.topInsetPx = i10;
        coordinatorLayout.setPadding(coordinatorLayout.getPaddingLeft(), i10, coordinatorLayout.getPaddingRight(), coordinatorLayout.getPaddingBottom());
        coordinatorLayout.post(new Runnable() { // from class: D9.h
            @Override // java.lang.Runnable
            public final void run() {
                MinimumAttendFragment.g0(this.f1721a);
            }
        });
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(MinimumAttendFragment minimumAttendFragment) {
        minimumAttendFragment.s0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(MinimumAttendFragment minimumAttendFragment, HotelRoomGuideRouteStep routeData) {
        C4448t.f(routeData, "routeData");
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.d.INSTANCE.a(routeData.Hn(), routeData.Fn(), routeData.Jn(), routeData.Gn()).L(minimumAttendFragment.getChildFragmentManager(), "RouteStepDetailBottomSheetDialogFragment");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        AbstractC5107x5 abstractC5107x5 = this.binding;
        AbstractC5107x5 abstractC5107x6 = null;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        MinimumAttendMapView layoutHotelMap = abstractC5107x5.f54337A;
        C4448t.e(layoutHotelMap, "layoutHotelMap");
        layoutHotelMap.setVisibility(4);
        AbstractC5107x5 abstractC5107x7 = this.binding;
        if (abstractC5107x7 == null) {
            C4448t.w("binding");
        } else {
            abstractC5107x6 = abstractC5107x7;
        }
        ImageView imageNo = abstractC5107x6.f54344z;
        C4448t.e(imageNo, "imageNo");
        imageNo.setVisibility(0);
    }

    private final void l0(String startPoint, List<? extends HotelRoomGuideRouteStep> routeDataList) {
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = null;
        if (bottomSheetBehavior == null) {
            C4448t.w("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        final boolean z10 = bottomSheetBehavior.j0() == 3;
        AbstractC5107x5 abstractC5107x5 = this.binding;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        final boolean zIsNestedScrollingEnabled = abstractC5107x5.f54339C.isNestedScrollingEnabled();
        AbstractC5107x5 abstractC5107x6 = this.binding;
        if (abstractC5107x6 == null) {
            C4448t.w("binding");
            abstractC5107x6 = null;
        }
        final RecyclerView.m itemAnimator = abstractC5107x6.f54339C.getItemAnimator();
        if (z10) {
            AbstractC5107x5 abstractC5107x7 = this.binding;
            if (abstractC5107x7 == null) {
                C4448t.w("binding");
                abstractC5107x7 = null;
            }
            abstractC5107x7.f54339C.setNestedScrollingEnabled(false);
            AbstractC5107x5 abstractC5107x8 = this.binding;
            if (abstractC5107x8 == null) {
                C4448t.w("binding");
                abstractC5107x8 = null;
            }
            abstractC5107x8.f54339C.setItemAnimator(null);
        }
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar2 = this.routeStepListAdapter;
        if (eVar2 == null) {
            C4448t.w("routeStepListAdapter");
        } else {
            eVar = eVar2;
        }
        eVar.C(startPoint, routeDataList, new Ka.a() { // from class: D9.j
            @Override // Ka.a
            public final Object invoke() {
                return MinimumAttendFragment.m0(this.f1724a, z10, zIsNestedScrollingEnabled, itemAnimator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(final MinimumAttendFragment minimumAttendFragment, boolean z10, final boolean z11, final RecyclerView.m mVar) {
        AbstractC5107x5 abstractC5107x5 = minimumAttendFragment.binding;
        AbstractC5107x5 abstractC5107x6 = null;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        abstractC5107x5.f54339C.post(new Runnable() { // from class: D9.k
            @Override // java.lang.Runnable
            public final void run() {
                MinimumAttendFragment.n0(this.f1728a);
            }
        });
        if (z10) {
            AbstractC5107x5 abstractC5107x7 = minimumAttendFragment.binding;
            if (abstractC5107x7 == null) {
                C4448t.w("binding");
                abstractC5107x7 = null;
            }
            abstractC5107x7.f54339C.post(new Runnable() { // from class: D9.l
                @Override // java.lang.Runnable
                public final void run() {
                    MinimumAttendFragment.o0(this.f1729a, z11, mVar);
                }
            });
            AbstractC5107x5 abstractC5107x8 = minimumAttendFragment.binding;
            if (abstractC5107x8 == null) {
                C4448t.w("binding");
            } else {
                abstractC5107x6 = abstractC5107x8;
            }
            abstractC5107x6.f54341w.post(new Runnable() { // from class: D9.m
                @Override // java.lang.Runnable
                public final void run() {
                    MinimumAttendFragment.p0(this.f1732a);
                }
            });
        } else {
            BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = minimumAttendFragment.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                C4448t.w("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            if (bottomSheetBehavior.j0() == 4) {
                AbstractC5107x5 abstractC5107x9 = minimumAttendFragment.binding;
                if (abstractC5107x9 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5107x6 = abstractC5107x9;
                }
                abstractC5107x6.f54341w.post(new Runnable() { // from class: D9.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MinimumAttendFragment.q0(this.f1714a);
                    }
                });
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(MinimumAttendFragment minimumAttendFragment) {
        AbstractC5107x5 abstractC5107x5 = minimumAttendFragment.binding;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        abstractC5107x5.f54339C.C1(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(MinimumAttendFragment minimumAttendFragment, boolean z10, RecyclerView.m mVar) {
        AbstractC5107x5 abstractC5107x5 = minimumAttendFragment.binding;
        AbstractC5107x5 abstractC5107x6 = null;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        abstractC5107x5.f54339C.setNestedScrollingEnabled(z10);
        AbstractC5107x5 abstractC5107x7 = minimumAttendFragment.binding;
        if (abstractC5107x7 == null) {
            C4448t.w("binding");
        } else {
            abstractC5107x6 = abstractC5107x7;
        }
        abstractC5107x6.f54339C.setItemAnimator(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(MinimumAttendFragment minimumAttendFragment) {
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = minimumAttendFragment.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            C4448t.w("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.H0(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(MinimumAttendFragment minimumAttendFragment) {
        minimumAttendFragment.s0();
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = minimumAttendFragment.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            C4448t.w("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.H0(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        AbstractC5107x5 abstractC5107x5 = this.binding;
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior = null;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        int bottom = abstractC5107x5.f54343y.getBottom();
        AbstractC5107x5 abstractC5107x6 = this.binding;
        if (abstractC5107x6 == null) {
            C4448t.w("binding");
            abstractC5107x6 = null;
        }
        int height = abstractC5107x6.f54342x.getHeight();
        int i10 = (height - bottom) + this.topInsetPx;
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 == null) {
            C4448t.w("bottomSheetBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior2;
        }
        bottomSheetBehavior.D0(Math.min(i10, height));
    }

    public final p283v8.d T() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5617x3 V() {
        C5617x3 c5617x3 = this.sharedActionCreator;
        if (c5617x3 != null) {
            return c5617x3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final OnlineCheckInScreenStore W() {
        OnlineCheckInScreenStore onlineCheckInScreenStore = this.sharedStore;
        if (onlineCheckInScreenStore != null) {
            return onlineCheckInScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.pin_attendkey);
        this.pinBitmap = bitmapDecodeResource;
        if (bitmapDecodeResource == null) {
            C4448t.w("pinBitmap");
            bitmapDecodeResource = null;
        }
        this.pinBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, 116, 120, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5107x5 abstractC5107x5D = AbstractC5107x5.D(inflater, container, false);
        this.binding = abstractC5107x5D;
        if (abstractC5107x5D == null) {
            C4448t.w("binding");
            abstractC5107x5D = null;
        }
        View viewO = abstractC5107x5D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC5107x5 abstractC5107x5 = this.binding;
        AbstractC5107x5 abstractC5107x6 = null;
        Object[] objArr = 0;
        if (abstractC5107x5 == null) {
            C4448t.w("binding");
            abstractC5107x5 = null;
        }
        OlcToolbar toolbar = abstractC5107x5.f54340D;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        AbstractC5107x5 abstractC5107x7 = this.binding;
        if (abstractC5107x7 == null) {
            C4448t.w("binding");
            abstractC5107x7 = null;
        }
        final CoordinatorLayout bottomSheetLayout = abstractC5107x7.f54341w;
        C4448t.e(bottomSheetLayout, "bottomSheetLayout");
        BottomSheetBehavior<CoordinatorLayout> bottomSheetBehaviorF0 = BottomSheetBehavior.f0(bottomSheetLayout);
        boolean z10 = false;
        bottomSheetBehaviorF0.A0(false);
        this.bottomSheetBehavior = bottomSheetBehaviorF0;
        Q.y0(bottomSheetLayout, new p159m0.G() { // from class: D9.a
            @Override // p159m0.G
            public final f0 a(View view2, f0 f0Var) {
                return MinimumAttendFragment.f0(this.f1712a, bottomSheetLayout, view2, f0Var);
            }
        });
        Q.h0(bottomSheetLayout);
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar = new jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e();
        eVar.A(new l() { // from class: D9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.h0(this.f1718a, (HotelRoomGuideRouteStep) obj);
            }
        });
        this.routeStepListAdapter = eVar;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar2 = this.routeStepListAdapter;
        if (eVar2 == null) {
            C4448t.w("routeStepListAdapter");
            eVar2 = null;
        }
        a aVar = new a(eVar2, z10, 2, objArr == true ? 1 : 0);
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        int iW2 = linearLayoutManager.w2();
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar3 = this.routeStepListAdapter;
        if (eVar3 == null) {
            C4448t.w("routeStepListAdapter");
            eVar3 = null;
        }
        x xVar = new x(contextRequireContext, iW2, eVar3);
        AbstractC5107x5 abstractC5107x8 = this.binding;
        if (abstractC5107x8 == null) {
            C4448t.w("binding");
            abstractC5107x8 = null;
        }
        RecyclerView recyclerView = abstractC5107x8.f54339C;
        recyclerView.setLayoutManager(linearLayoutManager);
        jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e eVar4 = this.routeStepListAdapter;
        if (eVar4 == null) {
            C4448t.w("routeStepListAdapter");
            eVar4 = null;
        }
        recyclerView.setAdapter(eVar4);
        recyclerView.setNestedScrollingEnabled(true);
        recyclerView.o(aVar);
        recyclerView.o(xVar);
        GestureDetector gestureDetector = new GestureDetector(requireContext(), new g(aVar, this));
        AbstractC5107x5 abstractC5107x9 = this.binding;
        if (abstractC5107x9 == null) {
            C4448t.w("binding");
            abstractC5107x9 = null;
        }
        abstractC5107x9.f54339C.r(new c(gestureDetector));
        AbstractC5107x5 abstractC5107x10 = this.binding;
        if (abstractC5107x10 == null) {
            C4448t.w("binding");
            abstractC5107x10 = null;
        }
        abstractC5107x10.o().getViewTreeObserver().addOnGlobalLayoutListener(new d());
        AbstractC5107x5 abstractC5107x11 = this.binding;
        if (abstractC5107x11 == null) {
            C4448t.w("binding");
            abstractC5107x11 = null;
        }
        Drawable background = abstractC5107x11.f54339C.getBackground();
        if (background instanceof GradientDrawable) {
            AbstractC5107x5 abstractC5107x12 = this.binding;
            if (abstractC5107x12 == null) {
                C4448t.w("binding");
                abstractC5107x12 = null;
            }
            abstractC5107x12.f54339C.setOutlineProvider(new e(background));
            AbstractC5107x5 abstractC5107x13 = this.binding;
            if (abstractC5107x13 == null) {
                C4448t.w("binding");
            } else {
                abstractC5107x6 = abstractC5107x13;
            }
            abstractC5107x6.f54339C.setClipToOutline(true);
        }
        LiveData<q<OnlineCheckInUiState, Boolean>> liveDataX = W().X();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner, new l() { // from class: D9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.b0(this.f1719a, (p337za.q) obj);
            }
        });
        LiveData<HotelRoomGuideRoute> liveDataV = W().V();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataV, viewLifecycleOwner2, new l() { // from class: D9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MinimumAttendFragment.e0(this.f1720a, (HotelRoomGuideRoute) obj);
            }
        });
        p283v8.d.c(T(), new ActionCreate[]{V().l(R().getId())}, null, null, 6, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.ONLINE_CHECK_IN_MINIMUM_ATTEND);
    }

    /* JADX INFO: compiled from: MinimumAttendFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/MinimumAttendFragment$c", "Landroidx/recyclerview/widget/RecyclerView$t;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f45488a;

        c(GestureDetector gestureDetector) {
            this.f45488a = gestureDetector;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView rv, MotionEvent e10) {
            C4448t.f(rv, "rv");
            C4448t.f(e10, "e");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public boolean c(RecyclerView rv, MotionEvent e10) {
            C4448t.f(rv, "rv");
            C4448t.f(e10, "e");
            return this.f45488a.onTouchEvent(e10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void e(boolean disallowIntercept) {
        }
    }
}
