package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;

/* JADX INFO: renamed from: x7.g7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareRoomKeySelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2015g7 extends AbstractC2006f7 {
    private static final ViewDataBinding.i B = null;
    private static final SparseIntArray C;
    private long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R$id.check_box, 1);
        sparseIntArray.put(R$id.image_avatar_icon, 2);
        sparseIntArray.put(R$id.text_user_name, 3);
    }

    public C2015g7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, B, C));
    }

    protected void h() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.A = 1L;
        }
        y();
    }

    private C2015g7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (OlcCheckBox) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (TextView) objArr[3]);
        this.A = -1L;
        this.x.setTag(null);
        B(view);
        r();
    }
}
