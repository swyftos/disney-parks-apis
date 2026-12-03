package p073x7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Y1 extends X1 {
    private static final ViewDataBinding.i E = null;
    private static final SparseIntArray F;
    private long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R$id.image_card, 1);
        sparseIntArray.put(R$id.image_hotel_logo, 2);
        sparseIntArray.put(R$id.text_status, 3);
        sparseIntArray.put(R$id.image_hotel_key_logo, 4);
        sparseIntArray.put(R$id.room_number, 5);
        sparseIntArray.put(R$id.text_stay_length, 6);
    }

    public Y1(e eVar, View[] viewArr) {
        this(eVar, viewArr, ViewDataBinding.v(eVar, viewArr, 7, E, F));
    }

    protected void h() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.D = 1L;
        }
        y();
    }

    private Y1(e eVar, View[] viewArr, Object[] objArr) {
        super(eVar, viewArr[0], 0, (CardView) objArr[0], (ImageView) objArr[1], (ImageView) objArr[4], (ImageView) objArr[2], (OnlineCheckInRoomNumberView) objArr[5], (TextView) objArr[3], (TextView) objArr[6]);
        this.D = -1L;
        this.w.setTag(null);
        C(viewArr);
        r();
    }
}
