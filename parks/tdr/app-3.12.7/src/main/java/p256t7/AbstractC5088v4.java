package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;

/* JADX INFO: renamed from: t7.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAttentionBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5088v4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f54216A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f54217w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OnlineCheckInVideoView f54218x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f54219y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f54220z;

    protected AbstractC5088v4(Object obj, View view, int i10, ConstraintLayout constraintLayout, OnlineCheckInVideoView onlineCheckInVideoView, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f54217w = constraintLayout;
        this.f54218x = onlineCheckInVideoView;
        this.f54219y = textView;
        this.f54220z = textView2;
        this.f54216A = olcToolbar;
    }

    public static AbstractC5088v4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5088v4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5088v4) ViewDataBinding.q(layoutInflater, R$layout.fragment_attention, viewGroup, z10, obj);
    }
}
