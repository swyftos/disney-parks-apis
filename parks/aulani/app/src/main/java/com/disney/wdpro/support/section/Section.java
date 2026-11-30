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

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class Section<T extends RecyclerViewType> implements FadeRecyclerViewType {
    public static final int NO_ID = -1;
    private int accessibilityResId;
    private final Comparator<T> comparator;
    private final boolean countVisible;
    private boolean fade;
    private List<T> items;
    private final SectionUpdateListener<T> listener;
    private final boolean showBottomLine;
    private String text;
    private int textResId;
    private final int viewType;

    public interface SectionUpdateListener<S extends RecyclerViewType> {
        void notifyItemAndHeaderInserted(Section section, S item);

        void notifyItemAndHeaderRemoved(Section section, S item);

        void notifyItemInserted(Section section, S item);

        void notifyItemRemoved(Section section, S item);

        void notifyItemsAndHeaderInserted(Section section, List<S> items);

        void notifyItemsAndHeaderRemoved(Section section, List<S> items);

        void notifyItemsInserted(Section section, List<S> items);

        void notifyItemsRemoved(Section section, List<S> items);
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
        if (((SectionBuilder) sectionBuilder).items == null) {
            this.items = Lists.newArrayList();
        } else {
            this.items = ((SectionBuilder) sectionBuilder).items;
        }
    }

    public void init(Collection<T> items) {
        clear();
        this.items.addAll(sortedList(items));
    }

    public boolean add(T item) {
        if (this.items.contains(item)) {
            return false;
        }
        boolean zIsEmpty = isEmpty();
        this.items.add(item);
        this.items = sortedList(this.items);
        return zIsEmpty;
    }

    public boolean remove(T item) {
        if (this.items.contains(item)) {
            this.items.remove(item);
        }
        return isEmpty();
    }

    public boolean addAll(List<T> items) {
        boolean zIsEmpty = isEmpty();
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (T t : items) {
            if (!this.items.contains(t)) {
                arrayListNewArrayList.add(t);
            }
        }
        this.items.addAll(arrayListNewArrayList);
        this.items = sortedList(this.items);
        return zIsEmpty && !arrayListNewArrayList.isEmpty();
    }

    public void addAllAndNotify(List<T> items) {
        if (addAll(items)) {
            this.listener.notifyItemsAndHeaderInserted(this, items);
        } else {
            this.listener.notifyItemsInserted(this, items);
        }
    }

    public void addAndNotify(T item) {
        if (this.items.contains(item)) {
            return;
        }
        if (add(item)) {
            this.listener.notifyItemAndHeaderInserted(this, item);
        } else {
            this.listener.notifyItemInserted(this, item);
        }
    }

    public void removeAndNotify(T item) {
        if (remove(item)) {
            this.listener.notifyItemAndHeaderRemoved(this, item);
        } else {
            this.listener.notifyItemRemoved(this, item);
        }
    }

    public void removeItemsAndNotify(List<T> items) {
        ArrayList arrayListNewArrayList = Lists.newArrayList(items);
        this.items.removeAll(items);
        if (isEmpty()) {
            this.listener.notifyItemsAndHeaderRemoved(this, arrayListNewArrayList);
        } else {
            this.listener.notifyItemsRemoved(this, arrayListNewArrayList);
        }
    }

    public int getTextResId() {
        return this.textResId;
    }

    public int getAccessibilityResId() {
        return this.accessibilityResId;
    }

    public void setTextResId(int resIdText) {
        this.textResId = resIdText;
    }

    public void setAccessibilityResId(int accessibilityResIdText) {
        this.accessibilityResId = accessibilityResIdText;
    }

    public boolean isCountVisible() {
        return this.countVisible;
    }

    public boolean shouldShowBottomLine() {
        return this.showBottomLine;
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return this.viewType;
    }

    @Override // com.disney.wdpro.support.section.FadeRecyclerViewType
    public boolean shouldFade() {
        return this.fade;
    }

    @Override // com.disney.wdpro.support.section.FadeRecyclerViewType
    public void setFade(boolean fade) {
        this.fade = fade;
    }

    public List<T> getItems() {
        return this.items;
    }

    public void clear() {
        this.items.clear();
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

    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    public boolean contains(T item) {
        return this.items.contains(item);
    }

    private List<T> sortedList(Collection<T> items) {
        ArrayList arrayListNewArrayList;
        if (this.comparator != null) {
            arrayListNewArrayList = Lists.newArrayList(FluentIterable.from(items).toSortedList(this.comparator));
        } else {
            arrayListNewArrayList = Lists.newArrayList(items);
        }
        return Lists.newArrayList(arrayListNewArrayList);
    }

    public int indexOf(T item) {
        return this.items.indexOf(item);
    }

    public static <V extends RecyclerViewType, R extends Section<V>> Optional<R> findSectionContaining(final List<R> sections, final V item) {
        return FluentIterable.from(sections).firstMatch(new Predicate() { // from class: com.disney.wdpro.support.section.Section$$ExternalSyntheticLambda0
            public final boolean apply(Object obj) {
                return ((Section) obj).contains(item);
            }
        });
    }

    public static <R extends Section> Optional<R> findSectionByViewType(final List<R> sections, final int viewType) {
        return FluentIterable.from(sections).firstMatch(new Predicate() { // from class: com.disney.wdpro.support.section.Section$$ExternalSyntheticLambda1
            public final boolean apply(Object obj) {
                return Section.lambda$findSectionByViewType$1(viewType, (Section) obj);
            }
        });
    }

    static /* synthetic */ boolean lambda$findSectionByViewType$1(int i, Section section) {
        return section.getViewType() == i;
    }

    public static class SectionBuilder<T extends RecyclerViewType> {
        private int accessibilityResId;
        private Comparator<T> comparator;
        private boolean countVisible;
        private List<T> items;
        private SectionUpdateListener<T> listener;
        private boolean showBottomLine;
        private String text;
        private int textResId = -1;
        private int viewType;

        public SectionBuilder<T> viewType(int viewType) {
            this.viewType = viewType;
            return this;
        }

        public SectionBuilder<T> textResId(int textResId) {
            this.textResId = textResId;
            return this;
        }

        public SectionBuilder<T> accessibilityResId(int accessibilityResId) {
            this.accessibilityResId = accessibilityResId;
            return this;
        }

        public SectionBuilder<T> countVisible(boolean countVisible) {
            this.countVisible = countVisible;
            return this;
        }

        public SectionBuilder<T> showBottomLine(boolean showBottomLine) {
            this.showBottomLine = showBottomLine;
            return this;
        }

        public SectionBuilder<T> setText(String text) {
            this.text = text;
            return this;
        }

        public SectionBuilder<T> listener(SectionUpdateListener listener) {
            this.listener = listener;
            return this;
        }

        public SectionBuilder<T> comparator(Comparator<T> comparator) {
            this.comparator = comparator;
            return this;
        }

        public SectionBuilder<T> items(List<T> items) {
            this.items = items;
            return this;
        }

        public Section<T> build() {
            return new Section<>(this);
        }
    }
}
