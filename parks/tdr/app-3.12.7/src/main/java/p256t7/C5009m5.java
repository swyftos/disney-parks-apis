package p256t7;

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
import p311xa.N;

/* JADX INFO: renamed from: t7.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilityDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5009m5 extends AbstractC5000l5 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final ViewDataBinding.i f53743U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final SparseIntArray f53744V;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final ConstraintLayout f53745S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f53746T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53744V = sparseIntArray;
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

    public C5009m5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 23, f53743U, f53744V));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53746T;
            this.f53746T = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53685A, true);
            N.j(this.f53745S, true);
            N.g(this.f53692H, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53746T != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53746T = 1L;
        }
        y();
    }

    private C5009m5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (LinearLayout) objArr[18], (ImageButton) objArr[22], (Button) objArr[10], (Space) objArr[21], (ScrollView) objArr[1], (LinearLayout) objArr[19], (ImageView) objArr[4], (FrameLayout) objArr[3], (LinearLayout) objArr[17], (LinearLayout) objArr[9], (LinearLayout) objArr[8], (TextView) objArr[2], (TextView) objArr[20], (LinearLayout) objArr[15], (LinearLayout) objArr[11], (TextView) objArr[13], (TextView) objArr[14], (TextView) objArr[12], (TextView) objArr[6], (TextView) objArr[16], (TextView) objArr[5], (TextView) objArr[7]);
        this.f53746T = -1L;
        this.f53685A.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53745S = constraintLayout;
        constraintLayout.setTag(null);
        this.f53692H.setTag(null);
        B(view);
        r();
    }
}
