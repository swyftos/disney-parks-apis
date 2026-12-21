package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: PagerAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSetObservable f22235a = new DataSetObservable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSetObserver f22236b;

    public abstract void a(ViewGroup viewGroup, int i10, Object obj);

    public void c(ViewGroup viewGroup) {
        b(viewGroup);
    }

    public abstract int d();

    public int e(Object obj) {
        return -1;
    }

    public CharSequence f(int i10) {
        return null;
    }

    public float g(int i10) {
        return 1.0f;
    }

    public abstract Object h(ViewGroup viewGroup, int i10);

    public abstract boolean i(View view, Object obj);

    public void j() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f22236b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f22235a.notifyChanged();
    }

    public void k(DataSetObserver dataSetObserver) {
        this.f22235a.registerObserver(dataSetObserver);
    }

    public Parcelable m() {
        return null;
    }

    public void o(ViewGroup viewGroup, int i10, Object obj) {
        n(viewGroup, i10, obj);
    }

    void p(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f22236b = dataSetObserver;
        }
    }

    public void r(ViewGroup viewGroup) {
        q(viewGroup);
    }

    public void s(DataSetObserver dataSetObserver) {
        this.f22235a.unregisterObserver(dataSetObserver);
    }

    @Deprecated
    public void b(View view) {
    }

    @Deprecated
    public void q(View view) {
    }

    public void l(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Deprecated
    public void n(View view, int i10, Object obj) {
    }
}
