package com.disney.wdpro.dine.mvvm.common.view.ext;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$p;", "decorator", "", "reAddItemDecoration", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$p;)V", "clear", "(Landroidx/recyclerview/widget/RecyclerView;)V", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RecyclerViewExtensionsKt {
    public static final void clear(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.setAdapter((RecyclerView.h) null);
        recyclerView.setLayoutManager((RecyclerView.q) null);
    }

    public static final void reAddItemDecoration(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.p pVar) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(pVar, "decorator");
        recyclerView.removeItemDecoration(pVar);
        recyclerView.addItemDecoration(pVar);
    }
}
