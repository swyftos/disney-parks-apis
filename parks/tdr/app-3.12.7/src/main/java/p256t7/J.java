package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityJoinGroupIdBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class J extends I {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f52223C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f52224D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f52225B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f52224D = sparseIntArray;
        sparseIntArray.put(R$id.toolbar, 1);
        sparseIntArray.put(R$id.join_group_description, 2);
        sparseIntArray.put(R$id.edit_text, 3);
        sparseIntArray.put(R$id.ok_button, 4);
    }

    public J(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f52223C, f52224D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f52225B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f52225B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f52225B = 1L;
        }
        y();
    }

    private J(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (ConstraintLayout) objArr[0], (ClearEditTextView) objArr[3], (TextView) objArr[2], (Button) objArr[4], (OlcToolbar) objArr[1]);
        this.f52225B = -1L;
        this.f52188w.setTag(null);
        B(view);
        r();
    }
}
