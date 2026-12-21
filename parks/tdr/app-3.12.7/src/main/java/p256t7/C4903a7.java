package p256t7;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import jp.tokyodisneyresort.portalapp.R$id;

/* JADX INFO: renamed from: t7.a7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareGroupMemberBindingImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C4903a7 extends Z6 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final ViewDataBinding.i f53153C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final SparseIntArray f53154D;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f53155B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53154D = sparseIntArray;
        sparseIntArray.put(R$id.check_box, 1);
        sparseIntArray.put(R$id.image_avatar_icon, 2);
        sparseIntArray.put(R$id.text_member_name, 3);
        sparseIntArray.put(R$id.text_key_assigned, 4);
    }

    public C4903a7(e eVar, View view) {
        this(eVar, view, ViewDataBinding.u(eVar, view, 5, f53153C, f53154D));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void h() {
        synchronized (this) {
            this.f53155B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean p() {
        synchronized (this) {
            try {
                return this.f53155B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void r() {
        synchronized (this) {
            this.f53155B = 1L;
        }
        y();
    }

    private C4903a7(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (CheckBox) objArr[1], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (TextView) objArr[4], (TextView) objArr[3]);
        this.f53155B = -1L;
        this.f53121x.setTag(null);
        B(view);
        r();
    }
}
