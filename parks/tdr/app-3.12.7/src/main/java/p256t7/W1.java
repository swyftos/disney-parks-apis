package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;

/* JADX INFO: compiled from: CustomOnlineCheckInCardBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class W1 extends V1 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final ViewDataBinding.i f52966E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final SparseIntArray f52967F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f52968D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52967F = sparseIntArray;
        sparseIntArray.put(R$id.image_card, 1);
        sparseIntArray.put(R$id.image_hotel_logo, 2);
        sparseIntArray.put(R$id.text_status, 3);
        sparseIntArray.put(R$id.image_hotel_key_logo, 4);
        sparseIntArray.put(R$id.room_number, 5);
        sparseIntArray.put(R$id.text_stay_length, 6);
    }

    public W1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 7, f52966E, f52967F));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52968D = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52968D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52968D = 1L;
        }
        y();
    }

    private W1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (CardView) objArr[0], (ImageView) objArr[1], (ImageView) objArr[4], (ImageView) objArr[2], (OnlineCheckInRoomNumberView) objArr[5], (TextView) objArr[3], (TextView) objArr[6]);
        this.f52968D = -1L;
        this.f52925w.setTag(null);
        C(viewArr);
        r();
    }
}
