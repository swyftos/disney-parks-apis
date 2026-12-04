package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendMapView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.OnlineCheckInFloorNumberView;

/* JADX INFO: renamed from: x7.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMinimumAttendBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2183z5 extends ViewDataBinding {
    public final MinimumAttendMapView A;
    public final OnlineCheckInFloorNumberView B;
    public final RecyclerView C;
    public final OlcToolbar D;
    public final CoordinatorLayout w;
    public final CoordinatorLayout x;
    public final Guideline y;
    public final ImageView z;

    protected AbstractC2183z5(Object obj, View view, int i, CoordinatorLayout coordinatorLayout, CoordinatorLayout coordinatorLayout2, Guideline guideline, ImageView imageView, MinimumAttendMapView minimumAttendMapView, OnlineCheckInFloorNumberView onlineCheckInFloorNumberView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = coordinatorLayout;
        this.x = coordinatorLayout2;
        this.y = guideline;
        this.z = imageView;
        this.A = minimumAttendMapView;
        this.B = onlineCheckInFloorNumberView;
        this.C = recyclerView;
        this.D = olcToolbar;
    }

    public static AbstractC2183z5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2183z5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2183z5) ViewDataBinding.q(layoutInflater, R$layout.fragment_minimum_attend, viewGroup, z, obj);
    }
}
