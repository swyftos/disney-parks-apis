package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class MergedDataBinderMapper extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Class<? extends d>> f8631a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<d> f8632b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f8633c = new CopyOnWriteArrayList();

    private boolean e() {
        boolean z4 = false;
        for (String str : this.f8633c) {
            try {
                Class<?> cls = Class.forName(str);
                if (d.class.isAssignableFrom(cls)) {
                    d((d) cls.newInstance());
                    this.f8633c.remove(str);
                    z4 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e5) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e5);
            } catch (InstantiationException e6) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e6);
            }
        }
        return z4;
    }

    @Override // androidx.databinding.d
    public ViewDataBinding b(e eVar, View view, int i5) {
        Iterator<d> it = this.f8632b.iterator();
        while (it.hasNext()) {
            ViewDataBinding viewDataBindingB = it.next().b(eVar, view, i5);
            if (viewDataBindingB != null) {
                return viewDataBindingB;
            }
        }
        if (e()) {
            return b(eVar, view, i5);
        }
        return null;
    }

    @Override // androidx.databinding.d
    public ViewDataBinding c(e eVar, View[] viewArr, int i5) {
        Iterator<d> it = this.f8632b.iterator();
        while (it.hasNext()) {
            ViewDataBinding viewDataBindingC = it.next().c(eVar, viewArr, i5);
            if (viewDataBindingC != null) {
                return viewDataBindingC;
            }
        }
        if (e()) {
            return c(eVar, viewArr, i5);
        }
        return null;
    }

    public void d(d dVar) {
        if (this.f8631a.add((Class<? extends d>) dVar.getClass())) {
            this.f8632b.add(dVar);
            Iterator<d> it = dVar.a().iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        }
    }
}
