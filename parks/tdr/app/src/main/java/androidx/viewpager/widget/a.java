package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: PagerAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSetObservable f12883a = new DataSetObservable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSetObserver f12884b;

    public abstract void a(ViewGroup viewGroup, int i5, Object obj);

    public void c(ViewGroup viewGroup) {
        b(viewGroup);
    }

    public abstract int d();

    public int e(Object obj) {
        return -1;
    }

    public CharSequence f(int i5) {
        return null;
    }

    public float g(int i5) {
        return 1.0f;
    }

    public abstract Object h(ViewGroup viewGroup, int i5);

    public abstract boolean i(View view, Object obj);

    public void j() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f12884b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12883a.notifyChanged();
    }

    public void k(DataSetObserver dataSetObserver) {
        this.f12883a.registerObserver(dataSetObserver);
    }

    public Parcelable m() {
        return null;
    }

    public void o(ViewGroup viewGroup, int i5, Object obj) {
        n(viewGroup, i5, obj);
    }

    void p(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f12884b = dataSetObserver;
        }
    }

    public void r(ViewGroup viewGroup) {
        q(viewGroup);
    }

    public void s(DataSetObserver dataSetObserver) {
        this.f12883a.unregisterObserver(dataSetObserver);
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
    public void n(View view, int i5, Object obj) {
    }
}
