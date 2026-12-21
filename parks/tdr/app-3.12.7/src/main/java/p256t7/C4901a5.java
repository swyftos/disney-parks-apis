package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import p311xa.N;

/* JADX INFO: renamed from: t7.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTicketConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4901a5 extends Z4 {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final ViewDataBinding.i f53145I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final SparseIntArray f53146J;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final ConstraintLayout f53147F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final ScrollView f53148G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f53149H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53146J = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 2);
        sparseIntArray.put(R$id.caution_text, 3);
        sparseIntArray.put(R$id.unavaialble_tickets_title, 4);
        sparseIntArray.put(R$id.unavailable_tickets_border, 5);
        sparseIntArray.put(R$id.unavailable_tickets_container, 6);
        sparseIntArray.put(R$id.avaialble_tickets_title, 7);
        sparseIntArray.put(R$id.available_tickets_border, 8);
        sparseIntArray.put(R$id.available_tickets_container, 9);
        sparseIntArray.put(R$id.available_tickets, 10);
    }

    public C4901a5(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 11, f53145I, f53146J));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53149H;
            this.f53149H = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53148G, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53149H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53149H = 1L;
        }
        y();
    }

    private C4901a5(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[7], (Group) objArr[10], (View) objArr[8], (LinearLayout) objArr[9], (TextView) objArr[3], (OlcToolbar) objArr[2], (TextView) objArr[4], (View) objArr[5], (LinearLayout) objArr[6]);
        this.f53149H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53147F = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f53148G = scrollView;
        scrollView.setTag(null);
        B(view);
        r();
    }
}
