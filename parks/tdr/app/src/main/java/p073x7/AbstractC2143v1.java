package p073x7;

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

/* JADX INFO: renamed from: x7.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTicketInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2143v1 extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final ImageView C;
    public final ImageView D;
    public final TextView E;
    public final ImageView F;
    public final TextView G;
    public final TextView w;
    public final CardView x;
    public final Guideline y;
    public final Guideline z;

    protected AbstractC2143v1(Object obj, View view, int i, TextView textView, CardView cardView, Guideline guideline, Guideline guideline2, TextView textView2, TextView textView3, ImageView imageView, ImageView imageView2, TextView textView4, ImageView imageView3, TextView textView5) {
        super(obj, view, i);
        this.w = textView;
        this.x = cardView;
        this.y = guideline;
        this.z = guideline2;
        this.A = textView2;
        this.B = textView3;
        this.C = imageView;
        this.D = imageView2;
        this.E = textView4;
        this.F = imageView3;
        this.G = textView5;
    }

    public static AbstractC2143v1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2143v1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2143v1) ViewDataBinding.q(layoutInflater, R$layout.custom_entry_request_ticket_info, viewGroup, z, obj);
    }
}
