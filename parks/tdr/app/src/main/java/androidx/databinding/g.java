package androidx.databinding;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: WeakListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g<T> extends WeakReference<ViewDataBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f8664a;

    public boolean a() {
        if (this.f8664a != null) {
            throw null;
        }
        this.f8664a = null;
        return false;
    }
}
