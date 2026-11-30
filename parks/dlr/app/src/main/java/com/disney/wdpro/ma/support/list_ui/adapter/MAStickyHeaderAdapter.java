package com.disney.wdpro.ma.support.list_ui.adapter;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderAdapter;", "", "isStickyHeader", "", "position", "", "setupStickyHeaderView", "", "stickyHeader", "Landroid/view/View;", "teardownStickyHeaderView", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAStickyHeaderAdapter {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setupStickyHeaderView(@NotNull MAStickyHeaderAdapter mAStickyHeaderAdapter, @NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "stickyHeader");
            MAStickyHeaderAdapter.super.setupStickyHeaderView(view);
        }

        @Deprecated
        public static void teardownStickyHeaderView(@NotNull MAStickyHeaderAdapter mAStickyHeaderAdapter, @NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "stickyHeader");
            MAStickyHeaderAdapter.super.teardownStickyHeaderView(view);
        }
    }

    boolean isStickyHeader(int position);

    default void setupStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
    }

    default void teardownStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
    }
}
