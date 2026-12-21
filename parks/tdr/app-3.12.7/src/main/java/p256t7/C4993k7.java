package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.k7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareRoomKeyUserHeaderBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4993k7 extends AbstractC4984j7 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final ViewDataBinding.i f53639B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final SparseIntArray f53640C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f53641A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ConstraintLayout f53642z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53640C = sparseIntArray;
        sparseIntArray.put(R$id.text_other_user_section_title, 1);
        sparseIntArray.put(R$id.view_border, 2);
        sparseIntArray.put(R$id.text_information, 3);
    }

    public C4993k7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 4, f53639B, f53640C));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53641A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53641A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53641A = 1L;
        }
        y();
    }

    private C4993k7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (TextView) objArr[3], (TextView) objArr[1], (View) objArr[2]);
        this.f53641A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f53642z = constraintLayout;
        constraintLayout.setTag(null);
        B(view);
        r();
    }
}
