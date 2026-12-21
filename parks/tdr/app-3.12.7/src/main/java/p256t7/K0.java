package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import p311xa.N;

/* JADX INFO: compiled from: ActivityUseDateSelectBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class K0 extends J0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final ViewDataBinding.i f52296Q = null;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final SparseIntArray f52297R;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final NestedScrollView f52298O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f52299P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52297R = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.content_container, 4);
        sparseIntArray.put(R$id.ticket_card_view, 5);
        sparseIntArray.put(R$id.ticket_name_text, 6);
        sparseIntArray.put(R$id.nickname_text, 7);
        sparseIntArray.put(R$id.age_div_text, 8);
        sparseIntArray.put(R$id.ticket_no_text, 9);
        sparseIntArray.put(R$id.select_park_text, 10);
        sparseIntArray.put(R$id.select_land_button, 11);
        sparseIntArray.put(R$id.select_sea_button, 12);
        sparseIntArray.put(R$id.select_button_divider, 13);
        sparseIntArray.put(R$id.visit_park_text, 14);
        sparseIntArray.put(R$id.visit_park_note_text, 15);
        sparseIntArray.put(R$id.calendar_list, 16);
        sparseIntArray.put(R$id.usage_guide_container, 17);
        sparseIntArray.put(R$id.visit_park_group, 18);
    }

    public K0(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 19, f52296Q, f52297R));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f52299P;
            this.f52299P = 0L;
        }
        if ((j10 & 1) != 0) {
            N.g(this.f52226A, true);
            N.h(this.f52298O, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52299P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52299P = 1L;
        }
        y();
    }

    private K0(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[8], (CalendarListView) objArr[16], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[4], (Button) objArr[2], (TextView) objArr[7], (View) objArr[13], (Button) objArr[11], (TextView) objArr[10], (Button) objArr[12], (CardView) objArr[5], (TextView) objArr[6], (TextView) objArr[9], (OlcToolbar) objArr[3], (GridLayout) objArr[17], (Group) objArr[18], (TextView) objArr[15], (TextView) objArr[14]);
        this.f52299P = -1L;
        this.f52242y.setTag(null);
        this.f52226A.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[1];
        this.f52298O = nestedScrollView;
        nestedScrollView.setTag(null);
        B(view);
        r();
    }
}
