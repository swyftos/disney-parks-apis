package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityWinningEntryRequestDetailBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S0 extends R0 {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final ViewDataBinding.i f52808P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final SparseIntArray f52809Q;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final FrameLayout f52810N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f52811O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52809Q = sparseIntArray;
        sparseIntArray.put(R$id.container, 2);
        sparseIntArray.put(R$id.view_facility_detail_top, 3);
        sparseIntArray.put(R$id.detail_action_menu_container, 4);
        sparseIntArray.put(R$id.menu_button_container, 5);
        sparseIntArray.put(R$id.button_map, 6);
        sparseIntArray.put(R$id.button_ticket, 7);
        sparseIntArray.put(R$id.explanation_item, 8);
        sparseIntArray.put(R$id.person_num_title, 9);
        sparseIntArray.put(R$id.person_num, 10);
        sparseIntArray.put(R$id.child_ticket_group, 11);
        sparseIntArray.put(R$id.persons_have_ticket, 12);
        sparseIntArray.put(R$id.child_count, 13);
        sparseIntArray.put(R$id.view_border_6, 14);
        sparseIntArray.put(R$id.used_tickets_title, 15);
        sparseIntArray.put(R$id.used_tickets_container, 16);
        sparseIntArray.put(R$id.button_back, 17);
    }

    public S0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 18, f52808P, f52809Q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52811O;
            this.f52811O = 0L;
        }
        if ((j10 & 1) != 0) {
            N.j(this.f52810N, true);
            N.h(this.f52751I, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52811O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52811O = 1L;
        }
        y();
    }

    private S0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ImageButton) objArr[17], (Button) objArr[6], (Button) objArr[7], (TextView) objArr[13], (Group) objArr[11], (ConstraintLayout) objArr[2], (LinearLayout) objArr[4], (LinearLayout) objArr[8], (LinearLayout) objArr[5], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[12], (ScrollView) objArr[1], (LinearLayout) objArr[16], (TextView) objArr[15], (View) objArr[14], (FacilityDetailTopView) objArr[3]);
        this.f52811O = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f52810N = frameLayout;
        frameLayout.setTag(null);
        this.f52751I.setTag(null);
        B(view);
        r();
    }
}
