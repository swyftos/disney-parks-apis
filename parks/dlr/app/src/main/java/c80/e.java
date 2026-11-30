package c80;

import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class e<T extends g> implements c80.a {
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

        static /* bridge */ /* synthetic */ b e(a aVar) {
            aVar.getClass();
            return null;
        }

        public a<T> j(Comparator<T> comparator) {
            this.comparator = comparator;
            return this;
        }

        public a<T> k(List<T> list) {
            this.items = list;
            return this;
        }

        public a<T> l(int i) {
            this.viewType = i;
            return this;
        }
    }

    public interface b<S extends g> {
    }

    public e(a<T> aVar) {
        this.textResId = -1;
        this.viewType = ((a) aVar).viewType;
        this.textResId = ((a) aVar).textResId;
        this.accessibilityResId = ((a) aVar).accessibilityResId;
        this.countVisible = ((a) aVar).countVisible;
        this.showBottomLine = ((a) aVar).showBottomLine;
        a.e(aVar);
        this.comparator = ((a) aVar).comparator;
        this.text = ((a) aVar).text;
        if (((a) aVar).items == null) {
            this.items = n1.i();
        } else {
            this.items = ((a) aVar).items;
        }
    }

    public static /* synthetic */ boolean a(int i, e eVar) {
        return eVar.getViewType() == i;
    }

    public static <R extends e> p<R> findSectionByViewType(List<R> list, final int i) {
        return e0.p(list).o(new t() { // from class: c80.d
            public final boolean apply(Object obj) {
                return e.a(i, (e) obj);
            }
        });
    }

    public static <V extends g, R extends e<V>> p<R> findSectionContaining(List<R> list, final V v) {
        return e0.p(list).o(new t() { // from class: c80.c
            public final boolean apply(Object obj) {
                return ((e) obj).contains(v);
            }
        });
    }

    private List<T> sortedList(Collection<T> collection) {
        return n1.j(this.comparator != null ? n1.j(e0.p(collection).x(this.comparator)) : n1.j(collection));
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
        ArrayList arrayListI = n1.i();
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
        if (!addAll(list)) {
            throw null;
        }
        throw null;
    }

    public void addAndNotify(T t) {
        if (this.items.contains(t)) {
            return;
        }
        if (!add(t)) {
            throw null;
        }
        throw null;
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
        if (!remove(t)) {
            throw null;
        }
        throw null;
    }

    public void removeItemsAndNotify(List<T> list) {
        n1.j(list);
        this.items.removeAll(list);
        if (!isEmpty()) {
            throw null;
        }
        throw null;
    }

    public void setAccessibilityResId(int i) {
        this.accessibilityResId = i;
    }

    @Override // c80.a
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
