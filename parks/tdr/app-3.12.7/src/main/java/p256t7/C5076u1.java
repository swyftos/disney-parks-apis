package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestTicketInfoBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C5076u1 extends AbstractC5067t1 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final ViewDataBinding.i f54140J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final SparseIntArray f54141K;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ConstraintLayout f54142H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f54143I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f54141K = sparseIntArray;
        sparseIntArray.put(R$id.container, 1);
        sparseIntArray.put(R$id.show_back_image, 2);
        sparseIntArray.put(R$id.show_overlay_image, 3);
        sparseIntArray.put(R$id.ticket_number, 4);
        sparseIntArray.put(R$id.age_and_ticket_type, 5);
        sparseIntArray.put(R$id.open_curtain_time, 6);
        sparseIntArray.put(R$id.show_name, 7);
        sparseIntArray.put(R$id.nickname, 8);
        sparseIntArray.put(R$id.guideline_start, 9);
        sparseIntArray.put(R$id.guideline_end, 10);
        sparseIntArray.put(R$id.qr_image, 11);
    }

    public C5076u1(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 12, f54140J, f54141K));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f54143I = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f54143I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f54143I = 1L;
        }
        y();
    }

    private C5076u1(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[5], (CardView) objArr[1], (Guideline) objArr[10], (Guideline) objArr[9], (TextView) objArr[8], (TextView) objArr[6], (ImageView) objArr[11], (ImageView) objArr[2], (TextView) objArr[7], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f54143I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f54142H = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
