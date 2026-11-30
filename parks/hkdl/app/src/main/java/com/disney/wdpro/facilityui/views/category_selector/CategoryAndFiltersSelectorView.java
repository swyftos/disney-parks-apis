package com.disney.wdpro.facilityui.views.category_selector;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ku.CategorySelectorItem;
import ku.FilterButtonState;
import ku.g;
import ls.g2;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0002%&B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "position", "", "f", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "", "Lku/e;", "items", "setCategoryItems", "(Ljava/util/List;)V", "Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "categorySelectorListener", "setCategorySelectorListener", "(Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;)V", "Lku/f;", "setFilterItems", "rvCategories", "Landroidx/recyclerview/widget/RecyclerView;", "Lku/b;", "categoriesAdapter", "Lku/b;", "Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "rvFilters", "Lku/g;", "filtersAdapter", "Lku/g;", "Companion", "b", "c", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CategoryAndFiltersSelectorView extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ku.b categoriesAdapter;
    private b categorySelectorListener;
    private final g filtersAdapter;
    private final RecyclerView rvCategories;
    private final RecyclerView rvFilters;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$a", "Landroidx/recyclerview/widget/RecyclerView$j;", "", "b", "()V", "onChanged", "", "positionStart", "itemCount", "onItemRangeChanged", "(II)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.j {
        a() {
        }

        private final void b() {
            RecyclerView recyclerView = CategoryAndFiltersSelectorView.this.rvCategories;
            final CategoryAndFiltersSelectorView categoryAndFiltersSelectorView = CategoryAndFiltersSelectorView.this;
            recyclerView.post(new Runnable() { // from class: ku.d
                @Override // java.lang.Runnable
                public final void run() {
                    CategoryAndFiltersSelectorView.a.c(categoryAndFiltersSelectorView);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(CategoryAndFiltersSelectorView categoryAndFiltersSelectorView) {
            categoryAndFiltersSelectorView.f(categoryAndFiltersSelectorView.rvCategories, categoryAndFiltersSelectorView.categoriesAdapter.M());
        }

        public void onChanged() {
            super.onChanged();
            b();
        }

        public void onItemRangeChanged(int positionStart, int itemCount) {
            super.onItemRangeChanged(positionStart, itemCount);
            b();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "", "Lku/e;", "item", "", "position", "", "a", "(Lku/e;I)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(CategorySelectorItem item, int position);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$c;", "", "<init>", "()V", "", "viewStart", "viewEnd", "boxStart", "boxEnd", "", "marginSmall", "a", "(IIIIF)I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int a(int viewStart, int viewEnd, int boxStart, int boxEnd, float marginSmall) {
            return (boxStart + ((boxEnd - boxStart) / 2)) - ((viewStart + ((viewEnd - viewStart) / 2)) + ((int) (marginSmall * 2)));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$d", "Landroidx/recyclerview/widget/p;", "", "viewStart", "viewEnd", "boxStart", "boxEnd", "snapPreference", "calculateDtToFit", "(IIIII)I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends p {
        final /* synthetic */ RecyclerView $this_scrollAndCenterItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(RecyclerView recyclerView, Context context) {
            super(context);
            this.$this_scrollAndCenterItem = recyclerView;
        }

        public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
            return CategoryAndFiltersSelectorView.INSTANCE.a(viewStart, viewEnd, boxStart, boxEnd, this.$this_scrollAndCenterItem.getResources().getDimension(g2.margin_small) / this.$this_scrollAndCenterItem.getResources().getDisplayMetrics().density);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryAndFiltersSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(CategoryAndFiltersSelectorView categoryAndFiltersSelectorView, CategorySelectorItem categorySelectorItem, int i) {
        Intrinsics.checkNotNullParameter(categorySelectorItem, "item");
        b bVar = categoryAndFiltersSelectorView.categorySelectorListener;
        if (bVar != null) {
            bVar.a(categorySelectorItem, i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(RecyclerView recyclerView, int i) {
        d dVar = new d(recyclerView, recyclerView.getContext());
        dVar.setTargetPosition(i);
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(dVar);
        }
    }

    public final void setCategoryItems(List<CategorySelectorItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.categoriesAdapter.P(items);
    }

    public final void setCategorySelectorListener(b categorySelectorListener) {
        Intrinsics.checkNotNullParameter(categorySelectorListener, "categorySelectorListener");
        this.categorySelectorListener = categorySelectorListener;
    }

    public final void setFilterItems(List<FilterButtonState> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.filtersAdapter.K(items);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryAndFiltersSelectorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(context).inflate(l2.view_category_and_filters, (ViewGroup) this, true);
        RecyclerView recyclerViewFindViewById = findViewById(j2.rv_category_selector);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.rvCategories = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        ku.b bVar = new ku.b(new Function2() { // from class: ku.c
            public final Object invoke(Object obj, Object obj2) {
                return CategoryAndFiltersSelectorView.b(this.a, (CategorySelectorItem) obj, ((Integer) obj2).intValue());
            }
        });
        this.categoriesAdapter = bVar;
        recyclerView.setAdapter(bVar);
        bVar.registerAdapterDataObserver(new a());
        RecyclerView recyclerViewFindViewById2 = findViewById(j2.rv_category_filters);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView2 = recyclerViewFindViewById2;
        this.rvFilters = recyclerView2;
        recyclerView2.setLayoutManager(new LinearLayoutManager(context, 0, false));
        g gVar = new g();
        this.filtersAdapter = gVar;
        recyclerView2.setAdapter(gVar);
    }

    public /* synthetic */ CategoryAndFiltersSelectorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
