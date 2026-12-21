package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDeliveryDestinationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4909b4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageButton f53180w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RealtimeBlurView f53181x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f53182y;

    protected AbstractC4909b4(Object obj, View view, int i10, ImageButton imageButton, RealtimeBlurView realtimeBlurView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f53180w = imageButton;
        this.f53181x = realtimeBlurView;
        this.f53182y = recyclerView;
    }

    public static AbstractC4909b4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC4909b4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC4909b4) ViewDataBinding.q(layoutInflater, R$layout.dialog_photo_delivery_destination, viewGroup, z10, obj);
    }
}
