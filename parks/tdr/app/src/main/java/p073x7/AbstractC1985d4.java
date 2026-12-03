package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDeliveryDestinationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1985d4 extends ViewDataBinding {
    public final ImageButton w;
    public final RealtimeBlurView x;
    public final RecyclerView y;

    protected AbstractC1985d4(Object obj, View view, int i, ImageButton imageButton, RealtimeBlurView realtimeBlurView, RecyclerView recyclerView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = realtimeBlurView;
        this.y = recyclerView;
    }

    public static AbstractC1985d4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC1985d4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC1985d4) ViewDataBinding.q(layoutInflater, R$layout.dialog_photo_delivery_destination, viewGroup, z, obj);
    }
}
