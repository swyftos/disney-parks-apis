package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTicketInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5067t1 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f54077A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f54078B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ImageView f54079C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ImageView f54080D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f54081E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final ImageView f54082F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f54083G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f54084w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CardView f54085x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Guideline f54086y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Guideline f54087z;

    protected AbstractC5067t1(Object obj, View view, int i10, TextView textView, CardView cardView, Guideline guideline, Guideline guideline2, TextView textView2, TextView textView3, ImageView imageView, ImageView imageView2, TextView textView4, ImageView imageView3, TextView textView5) {
        super(obj, view, i10);
        this.f54084w = textView;
        this.f54085x = cardView;
        this.f54086y = guideline;
        this.f54087z = guideline2;
        this.f54077A = textView2;
        this.f54078B = textView3;
        this.f54079C = imageView;
        this.f54080D = imageView2;
        this.f54081E = textView4;
        this.f54082F = imageView3;
        this.f54083G = textView5;
    }

    public static AbstractC5067t1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5067t1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5067t1) ViewDataBinding.q(layoutInflater, R$layout.custom_entry_request_ticket_info, viewGroup, z10, obj);
    }
}
