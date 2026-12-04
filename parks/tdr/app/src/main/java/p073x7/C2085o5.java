package p073x7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import ya.M;

/* JADX INFO: renamed from: x7.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilityDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C2085o5 extends AbstractC2076n5 {
    private static final ViewDataBinding.i U = null;
    private static final SparseIntArray V;
    private final ConstraintLayout S;
    private long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(R$id.image_frame, 3);
        sparseIntArray.put(R$id.image, 4);
        sparseIntArray.put(R$id.text_sponsor, 5);
        sparseIntArray.put(R$id.text_location_area, 6);
        sparseIntArray.put(R$id.title, 7);
        sparseIntArray.put(R$id.menu_button_container_wrapper, 8);
        sparseIntArray.put(R$id.menu_button_container, 9);
        sparseIntArray.put(R$id.button_map, 10);
        sparseIntArray.put(R$id.ride_shot_layout, 11);
        sparseIntArray.put(R$id.ride_shot_title, 12);
        sparseIntArray.put(R$id.ride_shot_message, 13);
        sparseIntArray.put(R$id.ride_shot_setting, 14);
        sparseIntArray.put(R$id.overview_layout, 15);
        sparseIntArray.put(R$id.text_overview, 16);
        sparseIntArray.put(R$id.layout_announcement, 17);
        sparseIntArray.put(R$id.bottom_layout, 18);
        sparseIntArray.put(R$id.detail_container, 19);
        sparseIntArray.put(R$id.notes_text, 20);
        sparseIntArray.put(R$id.button_padding, 21);
        sparseIntArray.put(R$id.button_back, 22);
    }

    public C2085o5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 23, U, V));
    }

    protected void h() {
        long j;
        synchronized (this) {
            j = this.T;
            this.T = 0L;
        }
        if ((j & 1) != 0) {
            M.h(this.A, true);
            M.j(this.S, true);
            M.g(this.H, true);
        }
    }

    public boolean p() {
        synchronized (this) {
            try {
                return this.T != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        synchronized (this) {
            this.T = 1L;
        }
        y();
    }

    private C2085o5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[18], (ImageButton) objArr[22], (Button) objArr[10], (Space) objArr[21], (ScrollView) objArr[1], (LinearLayout) objArr[19], (ImageView) objArr[4], (FrameLayout) objArr[3], (LinearLayout) objArr[17], (LinearLayout) objArr[9], (LinearLayout) objArr[8], (TextView) objArr[2], (TextView) objArr[20], (LinearLayout) objArr[15], (LinearLayout) objArr[11], (TextView) objArr[13], (TextView) objArr[14], (TextView) objArr[12], (TextView) objArr[6], (TextView) objArr[16], (TextView) objArr[5], (TextView) objArr[7]);
        this.T = -1L;
        this.A.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.S = constraintLayout;
        constraintLayout.setTag(null);
        this.H.setTag(null);
        B(view);
        r();
    }
}
