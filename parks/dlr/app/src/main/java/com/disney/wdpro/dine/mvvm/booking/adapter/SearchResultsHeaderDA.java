package com.disney.wdpro.dine.mvvm.booking.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.HeaderDineBookingSearchViewBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\f2\f\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchResultsHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultsHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class SearchResultsHeaderDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SearchResultsHeaderRecyclerModel> {
    public static final int VIEW_TYPE = 200;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/HeaderDineBookingSearchViewBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA;Landroid/view/ViewGroup;)V", "searchResultTitle", "Landroid/widget/TextView;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchResultsHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultsHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,34:1\n20#2:35\n*S KotlinDebug\n*F\n+ 1 SearchResultsHeaderDA.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultsHeaderDA$ViewHolder\n*L\n22#1:35\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<HeaderDineBookingSearchViewBinding> {

        @NotNull
        private final TextView searchResultTitle;
        final /* synthetic */ SearchResultsHeaderDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull SearchResultsHeaderDA searchResultsHeaderDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = searchResultsHeaderDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            HeaderDineBookingSearchViewBinding headerDineBookingSearchViewBindingInflate = HeaderDineBookingSearchViewBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(headerDineBookingSearchViewBindingInflate, "create(...)");
            super(headerDineBookingSearchViewBindingInflate);
            TextView textView = getBinding().diningSearchResultTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "diningSearchResultTitle");
            this.searchResultTitle = textView;
        }

        public final void bind$dine_ui_release(@NotNull SearchResultsHeaderRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.searchResultTitle.setText(item.getTitleHeader());
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        Intrinsics.checkNotNull(parent);
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@Nullable ViewHolder holder, @Nullable SearchResultsHeaderRecyclerModel item) {
        if (item == null || holder == null) {
            return;
        }
        holder.bind$dine_ui_release(item);
    }
}
