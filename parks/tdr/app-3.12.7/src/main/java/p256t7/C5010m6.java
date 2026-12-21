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

/* JADX INFO: renamed from: t7.m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessTicketConfirmBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5010m6 extends AbstractC5001l6 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final ViewDataBinding.i f53747J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final SparseIntArray f53748K;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final ConstraintLayout f53749G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ScrollView f53750H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f53751I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53748K = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 3);
        sparseIntArray.put(R$id.caution_text, 4);
        sparseIntArray.put(R$id.unavailable_tickets_title, 5);
        sparseIntArray.put(R$id.unavailable_tickets_border, 6);
        sparseIntArray.put(R$id.unavailable_tickets_container, 7);
        sparseIntArray.put(R$id.available_tickets_title, 8);
        sparseIntArray.put(R$id.available_tickets_border, 9);
        sparseIntArray.put(R$id.available_tickets_container, 10);
        sparseIntArray.put(R$id.available_tickets, 11);
    }

    public C5010m6(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, f53747J, f53748K));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        long j10;
        synchronized (this) {
            j10 = this.f53751I;
            this.f53751I = 0L;
        }
        if ((j10 & 1) != 0) {
            N.h(this.f53750H, true);
            N.g(this.f53708B, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53751I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53751I = 1L;
        }
        y();
    }

    private C5010m6(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (Group) objArr[11], (View) objArr[9], (LinearLayout) objArr[10], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[2], (OlcToolbar) objArr[3], (View) objArr[6], (LinearLayout) objArr[7], (TextView) objArr[5]);
        this.f53751I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53749G = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[1];
        this.f53750H = scrollView;
        scrollView.setTag(null);
        this.f53708B.setTag(null);
        B(view);
        r();
    }
}
