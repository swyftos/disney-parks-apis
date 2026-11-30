package com.disney.wdpro.facility.flex;

import android.view.View;
import com.google.common.collect.n1;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class d0 {
    private List<a> viewCleaners = n1.i();

    public static class a<T extends View> {
        b<T> cleanerDelegate;
        List<WeakReference<T>> viewsReferences;

        public void a() {
            for (WeakReference<T> weakReference : this.viewsReferences) {
                if (weakReference.get() != null) {
                    this.cleanerDelegate.cleanView(weakReference.get());
                }
            }
        }
    }

    public interface b<T extends View> {
        void cleanView(T t);
    }

    public void a() {
        Iterator<a> it = this.viewCleaners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public List<a> b() {
        return this.viewCleaners;
    }
}
