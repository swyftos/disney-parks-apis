package com.disney.wdpro.my_plans_ui.util;

import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class Section<T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.g {
    private String accessibilitySectionText;
    private final Comparator<T> comparator;
    private final boolean countVisible;
    private boolean fade;
    private List<T> items;
    private final SectionUpdateListener listener;
    private String sectionText;
    private final boolean showBottomLine;
    private final int viewType;

    public interface SectionUpdateListener<S extends com.disney.wdpro.commons.adapter.g> {
        void notifyItemAndHeaderInserted(Section section, S s);

        void notifyItemAndHeaderRemoved(Section section, S s);

        void notifyItemInserted(Section section, S s);

        void notifyItemRemoved(Section section, S s);

        void notifyItemsAndHeaderInserted(Section section, List<S> list);

        void notifyItemsInserted(Section section, List<S> list);
    }

    public Section(int i, String str, String str2, boolean z, boolean z2, SectionUpdateListener sectionUpdateListener, Comparator<T> comparator) {
        s.t(sectionUpdateListener, "The listener can not be null");
        this.viewType = i;
        this.sectionText = str;
        this.accessibilitySectionText = str2;
        this.countVisible = z;
        this.showBottomLine = z2;
        this.listener = sectionUpdateListener;
        this.comparator = comparator;
        this.items = n1.i();
    }

    public static <R extends Section> p<R> findSectionByViewType(List<R> list, final int i) {
        return e0.p(list).o(new t<R>() { // from class: com.disney.wdpro.my_plans_ui.util.Section.2
            /* JADX WARN: Incorrect types in method signature: (TR;)Z */
            public boolean apply(Section section) {
                return section.getViewType() == i;
            }
        });
    }

    public static <V extends com.disney.wdpro.commons.adapter.g, R extends Section<V>> p<R> findSectionContaining(List<R> list, final V v) {
        return e0.p(list).o(new t<R>() { // from class: com.disney.wdpro.my_plans_ui.util.Section.1
            /* JADX WARN: Incorrect types in method signature: (TR;)Z */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean apply(Section section) {
                return section.contains(v);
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
        this.items = sortedList(arrayListI);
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

    public String getAccessibilitySectionText() {
        return this.accessibilitySectionText;
    }

    public List<T> getItems() {
        return this.items;
    }

    public String getSectionText() {
        return this.sectionText;
    }

    public int getViewType() {
        return this.viewType;
    }

    public int indexOf(com.disney.wdpro.commons.adapter.g gVar) {
        return this.items.indexOf(gVar);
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

    public void removeAndNotify(T t) {
        this.items.remove(t);
        if (isEmpty()) {
            this.listener.notifyItemAndHeaderRemoved(this, t);
        } else {
            this.listener.notifyItemRemoved(this, t);
        }
    }

    public void setAccessibilitySectionText(String str) {
    }

    public void setSectionText(String str) {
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
