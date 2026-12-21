package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInImageRoomNumberBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4943f2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayoutCompat f53366w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53367x;

    protected AbstractC4943f2(Object obj, View view, int i10, LinearLayoutCompat linearLayoutCompat, TextView textView) {
        super(obj, view, i10);
        this.f53366w = linearLayoutCompat;
        this.f53367x = textView;
    }

    public static AbstractC4943f2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC4943f2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC4943f2) ViewDataBinding.q(layoutInflater, R$layout.custom_online_check_in_image_room_number, viewGroup, z10, obj);
    }
}
