package com.disney.wdpro.facilityui.views.category_selector;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.views.n;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.disney.wdpro.support.widget.h;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004!\"#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/g;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/disney/wdpro/facilityui/views/category_selector/f;", "item", "", "K", "(Landroid/view/View;Lcom/disney/wdpro/facilityui/views/category_selector/f;)V", "", "items", "setItems", "(Ljava/util/List;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "getItemCount", "()I", "", "Ljava/util/List;", "Companion", "b", "a", "c", "d", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g extends RecyclerView.h<RecyclerView.g0> {
    public static final int VIEW_TYPE_ALL_FILTERS = 0;
    public static final int VIEW_TYPE_FILTER = 1;
    public static final int VIEW_TYPE_FILTER_SINGLE = 3;
    public static final int VIEW_TYPE_RESET_FILTERS = 2;

    @NotNull
    private final List<FilterButtonState> items;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/g$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/views/category_selector/g;Landroid/view/View;)V", "Lcom/disney/wdpro/facilityui/views/category_selector/f;", "item", "", "c", "(Lcom/disney/wdpro/facilityui/views/category_selector/f;)V", "Lcom/disney/wdpro/support/widget/DrawerPillButton;", "filterButton", "Lcom/disney/wdpro/support/widget/DrawerPillButton;", "", "btnWidth", "F", "btnHeight", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFiltersAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FiltersAdapter.kt\ncom/disney/wdpro/facilityui/views/category_selector/FiltersAdapter$AllFiltersViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
    public final class a extends RecyclerView.g0 {
        private final float btnHeight;
        private final float btnWidth;

        @NotNull
        private final DrawerPillButton filterButton;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull g gVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = gVar;
            DrawerPillButton drawerPillButtonFindViewById = view.findViewById(j2.filterButton);
            Intrinsics.checkNotNullExpressionValue(drawerPillButtonFindViewById, "findViewById(...)");
            this.filterButton = drawerPillButtonFindViewById;
            this.btnWidth = view.getContext().getResources().getDimension(g2.feature_filters_btn_width);
            this.btnHeight = view.getContext().getResources().getDimension(g2.feature_filters_btn_height);
        }

        public final void c(@NotNull FilterButtonState item) {
            Intrinsics.checkNotNullParameter(item, "item");
            AppCompatTextView appCompatTextViewFindViewById = this.filterButton.findViewById(j2.pb_text);
            appCompatTextViewFindViewById.getLayoutParams().width = (int) TypedValue.applyDimension(1, this.btnWidth, ((RecyclerView.g0) this).itemView.getResources().getDisplayMetrics());
            appCompatTextViewFindViewById.getLayoutParams().height = (int) TypedValue.applyDimension(1, this.btnHeight, ((RecyclerView.g0) this).itemView.getResources().getDisplayMetrics());
            this.filterButton.setText(e0.q(((RecyclerView.g0) this).itemView.getContext(), item.getButtonTitle(), n2.icon_filter_all));
            this.filterButton.setContentDescription(item.getAccessibilityTitle());
            this.filterButton.setSelected(item.getCount() > 0);
            this.this$0.K(this.filterButton, item);
            String accessibilityTitle = item.getAccessibilityTitle();
            if (StringsKt.isBlank(accessibilityTitle)) {
                accessibilityTitle = ((RecyclerView.g0) this).itemView.getContext().getString(n2.fast_all_filters);
                Intrinsics.checkNotNullExpressionValue(accessibilityTitle, "getString(...)");
            }
            com.disney.wdpro.support.util.b.g(((RecyclerView.g0) this).itemView, accessibilityTitle);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/g$c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "", "showArrow", "<init>", "(Lcom/disney/wdpro/facilityui/views/category_selector/g;Landroid/view/View;Z)V", "", "d", "()I", "e", "Lcom/disney/wdpro/facilityui/views/category_selector/f;", "item", "", "c", "(Lcom/disney/wdpro/facilityui/views/category_selector/f;)V", "Z", "Lcom/disney/wdpro/support/widget/DrawerPillButton;", "filterButton", "Lcom/disney/wdpro/support/widget/DrawerPillButton;", "rowMargin", "I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends RecyclerView.g0 {

        @NotNull
        private final DrawerPillButton filterButton;
        private final int rowMargin;
        private final boolean showArrow;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull g gVar, View view, boolean z) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = gVar;
            this.showArrow = z;
            DrawerPillButton drawerPillButtonFindViewById = view.findViewById(j2.filterButton);
            Intrinsics.checkNotNullExpressionValue(drawerPillButtonFindViewById, "findViewById(...)");
            this.filterButton = drawerPillButtonFindViewById;
            this.rowMargin = view.getResources().getDimensionPixelSize(g2.margin_xsmall);
        }

        private final int d() {
            if (getBindingAdapterPosition() == 1) {
                return 0;
            }
            return this.rowMargin;
        }

        private final int e() {
            if (getBindingAdapterPosition() == this.this$0.items.size() - 1) {
                return 0;
            }
            return this.rowMargin;
        }

        public final void c(@NotNull FilterButtonState item) {
            Intrinsics.checkNotNullParameter(item, "item");
            RecyclerView.r layoutParams = ((RecyclerView.g0) this).itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.r rVar = layoutParams;
            rVar.setMargins(d(), 0, e(), 0);
            ((RecyclerView.g0) this).itemView.setLayoutParams(rVar);
            this.filterButton.setText(item.getButtonTitle());
            this.filterButton.setContentDescription(item.getAccessibilityTitle());
            this.filterButton.setSelected(item.getCount() > 0);
            DrawerPillButton.l(this.filterButton, this.showArrow, (h) null, 2, (Object) null);
            this.this$0.K(this.filterButton, item);
            com.disney.wdpro.support.util.b.g(((RecyclerView.g0) this).itemView, item.getButtonTitle());
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/g$d;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/views/category_selector/g;Landroid/view/View;)V", "Lcom/disney/wdpro/facilityui/views/category_selector/f;", "item", "", "c", "(Lcom/disney/wdpro/facilityui/views/category_selector/f;)V", "Landroid/widget/TextView;", "filterResetText", "Landroid/widget/TextView;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d extends RecyclerView.g0 {

        @NotNull
        private final TextView filterResetText;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull g gVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = gVar;
            View viewFindViewById = view.findViewById(j2.filterResetText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.filterResetText = (TextView) viewFindViewById;
        }

        public final void c(@NotNull FilterButtonState item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.filterResetText.setText(item.getButtonTitle());
            this.filterResetText.setContentDescription(item.getAccessibilityTitle());
            this.this$0.K(this.filterResetText, item);
            com.disney.wdpro.support.util.b.g(((RecyclerView.g0) this).itemView, item.getButtonTitle());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/views/category_selector/g$e", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends n {
        final /* synthetic */ FilterButtonState $item;

        e(FilterButtonState filterButtonState) {
            this.$item = filterButtonState;
        }

        public void onDebouncedClick(View v) {
            this.$item.d().invoke();
        }
    }

    public g() {
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(View view, FilterButtonState item) {
        view.setOnClickListener(new e(item));
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getType();
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof a) {
            ((a) holder).c(this.items.get(position));
        } else if (holder instanceof c) {
            ((c) holder).c(this.items.get(position));
        } else if (holder instanceof d) {
            ((d) holder).c(this.items.get(position));
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.filter_all_item, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new a(this, viewInflate);
        }
        if (viewType != 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(l2.filter_pill_item, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new c(this, viewInflate2, viewType != 3);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(l2.filter_reset_item, parent, false);
        Intrinsics.checkNotNull(viewInflate3);
        return new d(this, viewInflate3);
    }

    public final void setItems(@NotNull List<FilterButtonState> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items.clear();
        this.items.addAll(items);
        notifyDataSetChanged();
    }
}
