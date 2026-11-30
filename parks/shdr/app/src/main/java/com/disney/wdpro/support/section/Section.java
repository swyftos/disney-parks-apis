package com.disney.wdpro.support.section;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.google.common.base.Optional;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class Section<T extends RecyclerViewType> implements FadeRecyclerViewType {
    private int accessibilityResId;
    private final Comparator<T> comparator;
    private final boolean countVisible;
    private boolean fade;
    private List<T> items;
    private final SectionUpdateListener<T> listener;
    private final boolean showBottomLine;
    private int textResId;
    private final int viewType;

    public static class SectionBuilder<T extends RecyclerViewType> {
        private int accessibilityResId;
        private Comparator<T> comparator;
        private boolean countVisible;
        private List<T> items;
        private SectionUpdateListener<T> listener;
        private boolean showBottomLine;
        private int textResId;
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

    public interface SectionUpdateListener<S extends RecyclerViewType> {
        void notifyItemAndHeaderInserted(Section section, S s);

        void notifyItemAndHeaderRemoved(Section section, S s);

        void notifyItemInserted(Section section, S s);

        void notifyItemRemoved(Section section, S s);

        void notifyItemsAndHeaderInserted(Section section, List<S> list);

        void notifyItemsInserted(Section section, List<S> list);
    }

    public Section(SectionBuilder<T> sectionBuilder) {
        this.viewType = ((SectionBuilder) sectionBuilder).viewType;
        this.textResId = ((SectionBuilder) sectionBuilder).textResId;
        this.accessibilityResId = ((SectionBuilder) sectionBuilder).accessibilityResId;
        this.countVisible = ((SectionBuilder) sectionBuilder).countVisible;
        this.showBottomLine = ((SectionBuilder) sectionBuilder).showBottomLine;
        this.listener = ((SectionBuilder) sectionBuilder).listener;
        this.comparator = ((SectionBuilder) sectionBuilder).comparator;
        if (((SectionBuilder) sectionBuilder).items == null) {
            this.items = Lists.newArrayList();
        } else {
            this.items = ((SectionBuilder) sectionBuilder).items;
        }
    }

    public static <R extends Section> Optional<R> findSectionByViewType(List<R> list, final int i) {
        return FluentIterable.from(list).firstMatch(new Predicate<R>() { // from class: com.disney.wdpro.support.section.Section.2
            /* JADX WARN: Incorrect types in method signature: (TR;)Z */
            @Override // com.google.common.base.Predicate
            public boolean apply(Section section) {
                return section.getViewType() == i;
            }
        });
    }

    public static <V extends RecyclerViewType, R extends Section<V>> Optional<R> findSectionContaining(List<R> list, final V v) {
        return FluentIterable.from(list).firstMatch(new Predicate<R>() { // from class: com.disney.wdpro.support.section.Section.1
            /* JADX WARN: Incorrect types in method signature: (TR;)Z */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.base.Predicate
            public boolean apply(Section section) {
                return section.contains(v);
            }
        });
    }

    private List<T> sortedList(Collection<T> collection) {
        return Lists.newArrayList(this.comparator != null ? Lists.newArrayList(FluentIterable.from(collection).toSortedList(this.comparator)) : Lists.newArrayList(collection));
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
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (T t : list) {
            if (!this.items.contains(t)) {
                arrayListNewArrayList.add(t);
            }
        }
        this.items.addAll(arrayListNewArrayList);
        this.items = sortedList(this.items);
        return zIsEmpty && !arrayListNewArrayList.isEmpty();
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

    public int getTextResId() {
        return this.textResId;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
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

    public void setAccessibilityResId(int i) {
        this.accessibilityResId = i;
    }

    @Override // com.disney.wdpro.support.section.FadeRecyclerViewType
    public void setFade(boolean z) {
        this.fade = z;
    }

    public void setTextResId(int i) {
        this.textResId = i;
    }

    @Override // com.disney.wdpro.support.section.FadeRecyclerViewType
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
