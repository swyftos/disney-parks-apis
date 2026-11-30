package com.disney.wdpro.apcommerce.ui.views;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.section.a;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class Section<T extends g> implements a {
    public static final int NO_ID = -1;
    private int accessibilityResId;
    private String accessibilityText;
    private final Comparator<T> comparator;
    private final boolean countVisible;
    private boolean fade;
    private List<T> items;
    private final SectionUpdateListener<T> listener;
    private final boolean showBottomLine;
    private String text;
    private int textResId;
    private final int viewType;

    public static class SectionBuilder<T extends g> {
        private int accessibilityResId;
        private String accessibilityText;
        private Comparator<T> comparator;
        private boolean countVisible;
        private List<T> items;
        private SectionUpdateListener<T> listener;
        private boolean showBottomLine;
        private String text;
        private int textResId = -1;
        private int viewType;

        public SectionBuilder<T> accessibilityResId(int i) {
            this.accessibilityResId = i;
            return this;
        }

        public Section<T> build() {
            return new Section<>(this);
        }

        public SectionBuilder<T> comparator(Comparator<T> comparator) {
            this.comparator = comparator;
            return this;
        }

        public SectionBuilder<T> countVisible(boolean z) {
            this.countVisible = z;
            return this;
        }

        public SectionBuilder<T> items(List<T> list) {
            this.items = list;
            return this;
        }

        public SectionBuilder<T> listener(SectionUpdateListener sectionUpdateListener) {
            this.listener = sectionUpdateListener;
            return this;
        }

        public SectionBuilder<T> setAccessibilityText(String str) {
            this.accessibilityText = str;
            return this;
        }

        public SectionBuilder<T> setText(String str) {
            this.text = str;
            return this;
        }

        public SectionBuilder<T> showBottomLine(boolean z) {
            this.showBottomLine = z;
            return this;
        }

        public SectionBuilder<T> textResId(int i) {
            this.textResId = i;
            return this;
        }

        public SectionBuilder<T> viewType(int i) {
            this.viewType = i;
            return this;
        }
    }

    public interface SectionUpdateListener<S extends g> {
        void notifyItemAndHeaderInserted(Section section, S s);

        void notifyItemAndHeaderRemoved(Section section, S s);

        void notifyItemInserted(Section section, S s);

        void notifyItemRemoved(Section section, S s);

        void notifyItemsAndHeaderInserted(Section section, List<S> list);

        void notifyItemsAndHeaderRemoved(Section section, List<S> list);

        void notifyItemsInserted(Section section, List<S> list);

        void notifyItemsRemoved(Section section, List<S> list);
    }

    public Section(SectionBuilder<T> sectionBuilder) {
        this.textResId = -1;
        this.viewType = ((SectionBuilder) sectionBuilder).viewType;
        this.textResId = ((SectionBuilder) sectionBuilder).textResId;
        this.accessibilityResId = ((SectionBuilder) sectionBuilder).accessibilityResId;
        this.countVisible = ((SectionBuilder) sectionBuilder).countVisible;
        this.showBottomLine = ((SectionBuilder) sectionBuilder).showBottomLine;
        this.listener = ((SectionBuilder) sectionBuilder).listener;
        this.comparator = ((SectionBuilder) sectionBuilder).comparator;
        this.text = ((SectionBuilder) sectionBuilder).text;
        this.accessibilityText = ((SectionBuilder) sectionBuilder).accessibilityText;
        if (((SectionBuilder) sectionBuilder).items == null) {
            this.items = q1.i();
        } else {
            this.items = ((SectionBuilder) sectionBuilder).items;
        }
    }

    public static <R extends Section> p<R> findSectionByViewType(List<R> list, final int i) {
        return g0.q(list).p(new t<R>() { // from class: com.disney.wdpro.apcommerce.ui.views.Section.2
            /* JADX WARN: Incorrect types in method signature: (TR;)Z */
            public boolean apply(Section section) {
                return section.getViewType() == i;
            }
        });
    }

    public static <V extends g, R extends Section<V>> p<R> findSectionContaining(List<R> list, final V v) {
        return g0.q(list).p(new t<R>() { // from class: com.disney.wdpro.apcommerce.ui.views.Section.1
            /* JADX WARN: Incorrect types in method signature: (TR;)Z */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean apply(Section section) {
                return section.contains(v);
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

    public String getAccessibilityText() {
        return this.accessibilityText;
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

    public void setAccessibilityText(String str) {
        this.accessibilityText = str;
    }

    public void setFade(boolean z) {
        this.fade = z;
    }

    public void setText(String str) {
        this.text = str;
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
