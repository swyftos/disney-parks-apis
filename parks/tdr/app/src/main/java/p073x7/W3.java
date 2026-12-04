package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: compiled from: DialogContentSelectionConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class W3 extends V3 {
    private static final ViewDataBinding.i G = null;
    private static final SparseIntArray H;
    private final FrameLayout E;
    private long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.title, 3);
        sparseIntArray.put(R$id.description_container, 4);
        sparseIntArray.put(R$id.description, 5);
        sparseIntArray.put(R$id.buttons_layout, 6);
        sparseIntArray.put(R$id.button_confirm, 7);
        sparseIntArray.put(R$id.button_continue, 8);
    }

    public W3(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 9, G, H));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        if ((j & 1) != 0) {
            M.e(this.w, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.F = 1L;
        }
        y();
    }

    private W3(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[1], (Button) objArr[7], (Button) objArr[8], (LinearLayout) objArr[6], (RealtimeBlurView) objArr[2], (TextView) objArr[5], (ScrollView) objArr[4], (TextView) objArr[3]);
        this.F = -1L;
        this.w.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.E = frameLayout;
        frameLayout.setTag(null);
        B(view);
        r();
    }
}
