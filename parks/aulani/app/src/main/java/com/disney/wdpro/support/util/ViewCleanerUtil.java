package com.disney.wdpro.support.util;

import android.view.View;
import com.google.common.collect.Lists;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ViewCleanerUtil {
    private List<ViewCleaner> viewCleaners = Lists.newArrayList();

    public interface ViewCleanerDelegate<T extends View> {
        void cleanView(T viewToClean);

        int getId();
    }

    public List<ViewCleaner> getViewCleaners() {
        return this.viewCleaners;
    }

    public void cleanViews() {
        Iterator<ViewCleaner> it = this.viewCleaners.iterator();
        while (it.hasNext()) {
            it.next().cleanViews();
        }
    }

    public void addViewCleaner(ViewCleaner viewCleaner) {
        this.viewCleaners.add(viewCleaner);
    }

    public static class ViewCleaner<T extends View> {
        ViewCleanerDelegate<T> cleanerDelegate;
        List<WeakReference<T>> viewsReferences = Lists.newArrayList();

        public ViewCleaner(ViewCleanerDelegate<T> cleanerDelegate) {
            this.cleanerDelegate = cleanerDelegate;
        }

        public ViewCleaner addViewToClean(T view) {
            this.viewsReferences.add(new WeakReference<>(view));
            return this;
        }

        public void cleanViews() {
            for (WeakReference<T> weakReference : this.viewsReferences) {
                if (weakReference.get() != null) {
                    this.cleanerDelegate.cleanView(weakReference.get());
                }
            }
        }
    }
}
