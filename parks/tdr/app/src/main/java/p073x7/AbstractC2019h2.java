package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInImageRoomNumberBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2019h2 extends ViewDataBinding {
    public final LinearLayoutCompat w;
    public final TextView x;

    protected AbstractC2019h2(Object obj, View view, int i, LinearLayoutCompat linearLayoutCompat, TextView textView) {
        super(obj, view, i);
        this.w = linearLayoutCompat;
        this.x = textView;
    }

    public static AbstractC2019h2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2019h2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2019h2) ViewDataBinding.q(layoutInflater, R$layout.custom_online_check_in_image_room_number, viewGroup, z, obj);
    }
}
