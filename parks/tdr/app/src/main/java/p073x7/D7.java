package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;

/* JADX INFO: compiled from: ListItemOnlineCheckInRoomInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D7 extends ViewDataBinding {
    public final TextView w;
    public final OnlineCheckInRoomNumberView x;

    protected D7(Object obj, View view, int i, TextView textView, OnlineCheckInRoomNumberView onlineCheckInRoomNumberView) {
        super(obj, view, i);
        this.w = textView;
        this.x = onlineCheckInRoomNumberView;
    }
}
