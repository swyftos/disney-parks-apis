package p256t7;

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

/* JADX INFO: renamed from: t7.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMinimumAttendBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5107x5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final MinimumAttendMapView f54337A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OnlineCheckInFloorNumberView f54338B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final RecyclerView f54339C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OlcToolbar f54340D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CoordinatorLayout f54341w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CoordinatorLayout f54342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Guideline f54343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f54344z;

    protected AbstractC5107x5(Object obj, View view, int i10, CoordinatorLayout coordinatorLayout, CoordinatorLayout coordinatorLayout2, Guideline guideline, ImageView imageView, MinimumAttendMapView minimumAttendMapView, OnlineCheckInFloorNumberView onlineCheckInFloorNumberView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f54341w = coordinatorLayout;
        this.f54342x = coordinatorLayout2;
        this.f54343y = guideline;
        this.f54344z = imageView;
        this.f54337A = minimumAttendMapView;
        this.f54338B = onlineCheckInFloorNumberView;
        this.f54339C = recyclerView;
        this.f54340D = olcToolbar;
    }

    public static AbstractC5107x5 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5107x5 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5107x5) ViewDataBinding.q(layoutInflater, R$layout.fragment_minimum_attend, viewGroup, z10, obj);
    }
}
