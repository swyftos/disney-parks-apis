package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0001*\n\b\u0001\u0010\u0004*\u0004\u0018\u00010\u00032\u00020\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "H", "Lcom/disney/wdpro/commons/adapter/g;", "T", "", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "item", "", "totalItems", "currentItemIndex", "", "c", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/commons/adapter/g;II)V", "", "payload", "e", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/commons/adapter/g;Ljava/util/List;II)V", "", "isDisplayingForStack", "d", "(Z)V", "Lmo/a;", "mapBubbleCTAStyle", "g", "(Lmo/a;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface n<H extends RecyclerView.g0, T extends com.disney.wdpro.commons.adapter.g> {
    void c(H holder, T item, int totalItems, int currentItemIndex);

    void d(boolean isDisplayingForStack);

    default void e(H holder, T item, @Nullable List<? extends Object> payload, int totalItems, int currentItemIndex) {
        c(holder, item, totalItems, currentItemIndex);
    }

    default void g(@NotNull mo.a mapBubbleCTAStyle) {
        Intrinsics.checkNotNullParameter(mapBubbleCTAStyle, "mapBubbleCTAStyle");
    }

    H onCreateViewHolder(@NotNull ViewGroup parent);
}
