package androidx.camera.view;

import androidx.p001lifecycle.m0;
import androidx.p001lifecycle.p0;
import androidx.p001lifecycle.s0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class ForwardingLiveData<T> extends p0<T> {
    private m0<T> mLiveDataSource;

    ForwardingLiveData() {
    }

    @Override // androidx.p001lifecycle.m0
    public T getValue() {
        m0<T> m0Var = this.mLiveDataSource;
        if (m0Var == null) {
            return null;
        }
        return m0Var.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void setSource(m0<T> m0Var) {
        m0<T> m0Var2 = this.mLiveDataSource;
        if (m0Var2 != null) {
            super.removeSource(m0Var2);
        }
        this.mLiveDataSource = m0Var;
        super.addSource(m0Var, new s0() { // from class: androidx.camera.view.d
            @Override // androidx.p001lifecycle.s0
            public final void onChanged(Object obj) {
                this.f2293a.setValue(obj);
            }
        });
    }
}
