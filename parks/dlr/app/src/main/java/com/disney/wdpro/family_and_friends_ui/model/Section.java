package com.disney.wdpro.family_and_friends_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b#\b\u0016\u0018\u0000 C*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002DCB]\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u001bJ\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0001¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0004¢\u0006\u0004\b/\u0010.J\u0015\u00100\u001a\u00020\b2\u0006\u0010&\u001a\u00028\u0000¢\u0006\u0004\b0\u0010*J\u001b\u00102\u001a\u00020\b2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00172\u0006\u0010&\u001a\u00028\u0000¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00172\u0006\u0010&\u001a\u00028\u0000¢\u0006\u0004\b8\u00107R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00109\u001a\u0004\b:\u0010.\"\u0004\b;\u0010<R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00109\u001a\u0004\b=\u0010.\"\u0004\b>\u0010<R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\b\t\u0010\u001bR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010?R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010@R(\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010AR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010B¨\u0006E"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "", "viewType", "textResId", "accessibilityResId", "", "isCountVisible", "showBottomLine", "Lcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;", "sectionUpdateListener", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "<init>", "(IIIZZLcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;Ljava/util/Comparator;)V", "", "items", "", "sortedList", "(Ljava/util/Collection;)Ljava/util/List;", "", "init", "(Ljava/util/Collection;)V", "shouldShowBottomLine", "()Z", "index", "get", "(I)Lcom/disney/wdpro/commons/adapter/g;", "element", "set", "(ILcom/disney/wdpro/commons/adapter/g;)V", "", "getItems", "()Ljava/util/List;", "isEmpty", "item", "indexOf", "(Lcom/disney/wdpro/commons/adapter/g;)I", "contains", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "clear", "()V", "size", "()I", "sizeIncludingSection", "add", "itemsToAdd", "addAll", "(Ljava/util/List;)Z", "addAllAndNotify", "(Ljava/util/List;)V", "addAndNotify", "(Lcom/disney/wdpro/commons/adapter/g;)V", "removeAndNotify", "I", "getTextResId", "setTextResId", "(I)V", "getAccessibilityResId", "setAccessibilityResId", "Z", "Lcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;", "Ljava/util/Comparator;", "Ljava/util/List;", "Companion", "SectionUpdateListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Section.kt\ncom/disney/wdpro/family_and_friends_ui/model/Section\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,235:1\n1869#2,2:236\n1#3:238\n*S KotlinDebug\n*F\n+ 1 Section.kt\ncom/disney/wdpro/family_and_friends_ui/model/Section\n*L\n92#1:236,2\n*E\n"})
public class Section<T extends g> extends FadeRecyclerViewType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int accessibilityResId;

    @Nullable
    private final Comparator<T> comparator;
    private final boolean isCountVisible;

    @NotNull
    private List<T> items;

    @NotNull
    private final SectionUpdateListener<g> sectionUpdateListener;
    private final boolean showBottomLine;
    private int textResId;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b\"\b\b\u0001\u0010\u0005*\u00020\u0004\"\u000e\b\u0002\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\b2\u0006\u0010\n\u001a\u00028\u0001H\u0007¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\f\b\u0001\u0010\u0007*\u0006\u0012\u0002\b\u00030\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/Section$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/adapter/g;", "V", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "R", "", "sections", "item", "Lcom/google/common/base/p;", "findSectionContaining", "(Ljava/util/List;Lcom/disney/wdpro/commons/adapter/g;)Lcom/google/common/base/p;", "", "viewType", "findSectionByViewType", "(Ljava/util/List;I)Lcom/google/common/base/p;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Section.kt\ncom/disney/wdpro/family_and_friends_ui/model/Section$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n295#2,2:236\n295#2,2:238\n*S KotlinDebug\n*F\n+ 1 Section.kt\ncom/disney/wdpro/family_and_friends_ui/model/Section$Companion\n*L\n218#1:236,2\n232#1:238,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <R extends Section<?>> p<R> findSectionByViewType(@NotNull List<? extends R> sections, int viewType) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            for (Object obj : sections) {
                if (((Section) obj).getViewType() == viewType) {
                    p<R> pVarB = p.b(obj);
                    Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
                    return pVarB;
                }
            }
            obj = null;
            p<R> pVarB2 = p.b(obj);
            Intrinsics.checkNotNullExpressionValue(pVarB2, "fromNullable(...)");
            return pVarB2;
        }

        @JvmStatic
        @NotNull
        public final <V extends g, R extends Section<V>> p<R> findSectionContaining(@NotNull List<? extends R> sections, @NotNull V item) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            Intrinsics.checkNotNullParameter(item, "item");
            for (Object obj : sections) {
                if (((Section) obj).contains(item)) {
                    p<R> pVarB = p.b(obj);
                    Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
                    return pVarB;
                }
            }
            obj = null;
            p<R> pVarB2 = p.b(obj);
            Intrinsics.checkNotNullExpressionValue(pVarB2, "fromNullable(...)");
            return pVarB2;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0003J#\u0010\b\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\n\u0010\tJ#\u0010\u000b\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\f\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\f\u0010\tJ)\u0010\u000f\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH&¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;", "Lcom/disney/wdpro/commons/adapter/g;", "S", "", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "section", "item", "", "notifyItemAndHeaderInserted", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Lcom/disney/wdpro/commons/adapter/g;)V", "notifyItemAndHeaderRemoved", "notifyItemInserted", "notifyItemRemoved", "", "items", "notifyItemsInserted", "(Lcom/disney/wdpro/family_and_friends_ui/model/Section;Ljava/util/List;)V", "notifyItemsAndHeaderInserted", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SectionUpdateListener<S extends g> {
        void notifyItemAndHeaderInserted(@NotNull Section<?> section, @NotNull S item);

        void notifyItemAndHeaderRemoved(@NotNull Section<?> section, @NotNull S item);

        void notifyItemInserted(@NotNull Section<?> section, @NotNull S item);

        void notifyItemRemoved(@NotNull Section<?> section, @NotNull S item);

        void notifyItemsAndHeaderInserted(@NotNull Section<?> section, @NotNull List<? extends S> items);

        void notifyItemsInserted(@NotNull Section<?> section, @NotNull List<? extends S> items);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Section(int i, int i2, int i3, boolean z, boolean z2, @NotNull SectionUpdateListener<g> sectionUpdateListener, @Nullable Comparator<T> comparator) {
        super(i);
        Intrinsics.checkNotNullParameter(sectionUpdateListener, "sectionUpdateListener");
        this.textResId = i2;
        this.accessibilityResId = i3;
        this.isCountVisible = z;
        this.showBottomLine = z2;
        this.sectionUpdateListener = sectionUpdateListener;
        this.comparator = comparator;
        this.items = new ArrayList();
    }

    @JvmStatic
    @NotNull
    public static final <R extends Section<?>> p<R> findSectionByViewType(@NotNull List<? extends R> list, int i) {
        return INSTANCE.findSectionByViewType(list, i);
    }

    @JvmStatic
    @NotNull
    public static final <V extends g, R extends Section<V>> p<R> findSectionContaining(@NotNull List<? extends R> list, @NotNull V v) {
        return INSTANCE.findSectionContaining(list, v);
    }

    private final List<T> sortedList(Collection<? extends T> items) {
        List<T> listSortedWith;
        Comparator<T> comparator = this.comparator;
        return (comparator == null || (listSortedWith = CollectionsKt.sortedWith(items, comparator)) == null) ? CollectionsKt.toList(items) : listSortedWith;
    }

    public final boolean add(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.items.contains(item)) {
            this.items.add(item);
            List<T> mutableList = CollectionsKt.toMutableList(sortedList(this.items));
            this.items = mutableList;
            if (mutableList.size() == 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean addAll(@NotNull List<? extends T> itemsToAdd) {
        Intrinsics.checkNotNullParameter(itemsToAdd, "itemsToAdd");
        Iterator<T> it = itemsToAdd.iterator();
        int i = 0;
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (!this.items.contains(gVar)) {
                this.items.add((T) gVar);
                i++;
            }
        }
        List<T> mutableList = CollectionsKt.toMutableList(sortedList(this.items));
        this.items = mutableList;
        return mutableList.size() == i;
    }

    public final void addAllAndNotify(@NotNull List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (addAll(items)) {
            this.sectionUpdateListener.notifyItemsAndHeaderInserted(this, items);
        } else {
            this.sectionUpdateListener.notifyItemsInserted(this, items);
        }
    }

    public final void addAndNotify(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.items.contains(item)) {
            return;
        }
        if (add(item)) {
            this.sectionUpdateListener.notifyItemAndHeaderInserted(this, item);
        } else {
            this.sectionUpdateListener.notifyItemInserted(this, item);
        }
    }

    public final void clear() {
        this.items.clear();
    }

    public final boolean contains(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.items.contains(item);
    }

    @NotNull
    public final T get(int index) {
        return this.items.get(index);
    }

    public final int getAccessibilityResId() {
        return this.accessibilityResId;
    }

    @NotNull
    public final List<T> getItems() {
        return this.items;
    }

    public final int getTextResId() {
        return this.textResId;
    }

    public final int indexOf(@NotNull g item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return CollectionsKt.indexOf(this.items, item);
    }

    public final void init(@NotNull Collection<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        clear();
        this.items.addAll(sortedList(items));
    }

    /* JADX INFO: renamed from: isCountVisible, reason: from getter */
    public final boolean getIsCountVisible() {
        return this.isCountVisible;
    }

    public final boolean isEmpty() {
        return this.items.isEmpty();
    }

    public final void removeAndNotify(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.items.remove(item);
        if (this.items.isEmpty()) {
            this.sectionUpdateListener.notifyItemAndHeaderRemoved(this, item);
        } else {
            this.sectionUpdateListener.notifyItemRemoved(this, item);
        }
    }

    public final void set(int index, @NotNull T element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.items.set(index, element);
    }

    public final void setAccessibilityResId(int i) {
        this.accessibilityResId = i;
    }

    public final void setTextResId(int i) {
        this.textResId = i;
    }

    /* JADX INFO: renamed from: shouldShowBottomLine, reason: from getter */
    public final boolean getShowBottomLine() {
        return this.showBottomLine;
    }

    public final int size() {
        return this.items.size();
    }

    public final int sizeIncludingSection() {
        if (this.items.isEmpty()) {
            return 0;
        }
        return this.items.size() + 1;
    }
}
