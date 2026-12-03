package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;

/* JADX INFO: compiled from: CustomOnlineCheckInCardBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class X1 extends ViewDataBinding {
    public final OnlineCheckInRoomNumberView A;
    public final TextView B;
    public final TextView C;
    public final CardView w;
    public final ImageView x;
    public final ImageView y;
    public final ImageView z;

    protected X1(Object obj, View view, int i, CardView cardView, ImageView imageView, ImageView imageView2, ImageView imageView3, OnlineCheckInRoomNumberView onlineCheckInRoomNumberView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = cardView;
        this.x = imageView;
        this.y = imageView2;
        this.z = imageView3;
        this.A = onlineCheckInRoomNumberView;
        this.B = textView;
        this.C = textView2;
    }
}
