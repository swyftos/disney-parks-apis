package com.disney.wdpro.support.section;

import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class e<T extends g> implements com.disney.wdpro.support.section.a {
    public static final int NO_ID = -1;
    private int accessibilityResId;
    private final Comparator<T> comparator;
    private final boolean countVisible;
    private boolean fade;
    private List<T> items;
    private final b<T> listener;
    private final boolean showBottomLine;
    private String text;
    private int textResId;
    private final int viewType;

    public static class a<T extends g> {
        private int accessibilityResId;
        private Comparator<T> comparator;
        private boolean countVisible;
        private List<T> items;
        private b<T> listener;
        private boolean showBottomLine;
        private String text;
        private int textResId = -1;
        private int viewType;

        public e<T> j() {
            return new e<>(this);
        }

        public a<T> k(Comparator<T> comparator) {
            this.comparator = comparator;
            return this;
        }

        public a<T> l(boolean z) {
            this.countVisible = z;
            return this;
        }

        public a<T> m(List<T> list) {
            this.items = list;
            return this;
        }

        public a<T> n(b bVar) {
            this.listener = bVar;
            return this;
        }

        public a<T> o(boolean z) {
            this.showBottomLine = z;
            return this;
        }

        public a<T> p(int i) {
            this.viewType = i;
            return this;
        }
    }

    public interface b<S extends g> {
        void notifyItemAndHeaderInserted(e eVar, S s);

        void notifyItemAndHeaderRemoved(e eVar, S s);

        void notifyItemInserted(e eVar, S s);

        void notifyItemRemoved(e eVar, S s);

        void notifyItemsAndHeaderInserted(e eVar, List<S> list);

        void notifyItemsAndHeaderRemoved(e eVar, List<S> list);

        void notifyItemsInserted(e eVar, List<S> list);

        void notifyItemsRemoved(e eVar, List<S> list);
    }

    public e(a<T> aVar) {
        this.textResId = -1;
        this.viewType = ((a) aVar).viewType;
        this.textResId = ((a) aVar).textResId;
        this.accessibilityResId = ((a) aVar).accessibilityResId;
        this.countVisible = ((a) aVar).countVisible;
        this.showBottomLine = ((a) aVar).showBottomLine;
        this.listener = ((a) aVar).listener;
        this.comparator = ((a) aVar).comparator;
        this.text = ((a) aVar).text;
        if (((a) aVar).items == null) {
            this.items = q1.i();
        } else {
            this.items = ((a) aVar).items;
        }
    }

    public static /* synthetic */ boolean a(int i, e eVar) {
        return eVar.getViewType() == i;
    }

    public static <R extends e> p<R> findSectionByViewType(List<R> list, final int i) {
        return g0.q(list).p(new t() { // from class: com.disney.wdpro.support.section.d
            public final boolean apply(Object obj) {
                return e.a(i, (e) obj);
            }
        });
    }

    public static <V extends g, R extends e<V>> p<R> findSectionContaining(List<R> list, final V v) {
        return g0.q(list).p(new t() { // from class: com.disney.wdpro.support.section.c
            public final boolean apply(Object obj) {
                return ((e) obj).contains(v);
            }
        });
    }

    private List<T> sortedList(Collection<T> collection) {
        return q1.j(this.comparator != null ? q1.j(g0.q(collection).x(this.comparator)) : q1.j(collection));
    }

    public boolean add(T t) {
        if (this.items.contains(t)) {
            return false;
        }
        boolean zIsEmpty = isEmpty();
        this.items.add(t);
        this.items = sortedList(this.items);
        return zIsEmpty;
    }

    public boolean addAll(List<T> list) {
        boolean zIsEmpty = isEmpty();
        ArrayList arrayListI = q1.i();
        for (T t : list) {
            if (!this.items.contains(t)) {
                arrayListI.add(t);
            }
        }
        this.items.addAll(arrayListI);
        this.items = sortedList(this.items);
        return zIsEmpty && !arrayListI.isEmpty();
    }

    public void addAllAndNotify(List<T> list) {
        if (addAll(list)) {
            this.listener.notifyItemsAndHeaderInserted(this, list);
        } else {
            this.listener.notifyItemsInserted(this, list);
        }
    }

    public void addAndNotify(T t) {
        if (this.items.contains(t)) {
            return;
        }
        if (add(t)) {
            this.listener.notifyItemAndHeaderInserted(this, t);
        } else {
            this.listener.notifyItemInserted(this, t);
        }
    }

    public void clear() {
        this.items.clear();
    }

    public boolean contains(T t) {
        return this.items.contains(t);
    }

    public int getAccessibilityResId() {
        return this.accessibilityResId;
    }

    public List<T> getItems() {
        return this.items;
    }

    public String getText() {
        return this.text;
    }

    public int getTextResId() {
        return this.textResId;
    }

    public int getViewType() {
        return this.viewType;
    }

    public int indexOf(T t) {
        return this.items.indexOf(t);
    }

    public void init(Collection<T> collection) {
        clear();
        this.items.addAll(sortedList(collection));
    }

    public boolean isCountVisible() {
        return this.countVisible;
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    public boolean remove(T t) {
        if (this.items.contains(t)) {
            this.items.remove(t);
        }
        return isEmpty();
    }

    public void removeAndNotify(T t) {
        if (remove(t)) {
            this.listener.notifyItemAndHeaderRemoved(this, t);
        } else {
            this.listener.notifyItemRemoved(this, t);
        }
    }

    public void removeItemsAndNotify(List<T> list) {
        ArrayList arrayListJ = q1.j(list);
        this.items.removeAll(list);
        if (isEmpty()) {
            this.listener.notifyItemsAndHeaderRemoved(this, arrayListJ);
        } else {
            this.listener.notifyItemsRemoved(this, arrayListJ);
        }
    }

    public void setAccessibilityResId(int i) {
        this.accessibilityResId = i;
    }

    @Override // com.disney.wdpro.support.section.a
    public void setFade(boolean z) {
        this.fade = z;
    }

    public void setTextResId(int i) {
        this.textResId = i;
    }

    public boolean shouldFade() {
        return this.fade;
    }

    public boolean shouldShowBottomLine() {
        return this.showBottomLine;
    }

    public int size() {
        return this.items.size();
    }

    public int sizeIncludingSection() {
        if (isEmpty()) {
            return 0;
        }
        return this.items.size() + 1;
    }
}
