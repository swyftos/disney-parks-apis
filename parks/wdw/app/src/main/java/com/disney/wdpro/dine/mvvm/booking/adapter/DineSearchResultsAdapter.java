package com.disney.wdpro.dine.mvvm.booking.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/DineSearchResultsAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "actionListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;)V", "", "titleHeader", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "searchResultList", "", "setSearchResults", "(Ljava/lang/String;Ljava/util/List;)V", "clearResults", "()V", "getSearchResultList", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineSearchResultsAdapter extends com.disney.wdpro.commons.adapter.e<g> {
    public DineSearchResultsAdapter(@NotNull SearchResultCardDA.ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        m1 m1Var = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        m1Var.k(200, new com.disney.wdpro.support.recyclerview.a(new SearchResultsHeaderDA(), new SearchResultsHeaderAccessibilityDA()));
        m1Var.k(201, new com.disney.wdpro.support.recyclerview.a(new SearchResultCardDA(actionListener), new SearchResultCardAccessibilityDA()));
    }

    public final void clearResults() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    @NotNull
    public final List<SearchResultCardRecyclerModel> getSearchResultList() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        return CollectionsKt.filterIsInstance(list, SearchResultCardRecyclerModel.class);
    }

    public final void setSearchResults(@NotNull String titleHeader, @NotNull List<SearchResultCardRecyclerModel> searchResultList) {
        Intrinsics.checkNotNullParameter(titleHeader, "titleHeader");
        Intrinsics.checkNotNullParameter(searchResultList, "searchResultList");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new SearchResultsHeaderRecyclerModel(titleHeader, false));
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(searchResultList);
        notifyDataSetChanged();
    }
}
