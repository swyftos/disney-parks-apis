package com.disney.wdpro.fnb.commons.util;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/fnb/commons/util/v;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "<init>", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", StringUtils.EMPTY, "firstPositionVisible", "lastPositionVisible", StringUtils.EMPTY, "a", "(II)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "c", "()V", "Landroidx/recyclerview/widget/LinearLayoutManager;", StringUtils.EMPTY, "positionsSeenOrderedMutable", "Ljava/util/List;", StringUtils.EMPTY, "b", "()Ljava/util/List;", "positionsSeenOrdered", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v extends RecyclerView.v {
    public static final int $stable = 8;

    @NotNull
    private final LinearLayoutManager layoutManager;

    @NotNull
    private final List<Integer> positionsSeenOrderedMutable;

    public v(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "layoutManager");
        this.layoutManager = linearLayoutManager;
        this.positionsSeenOrderedMutable = new ArrayList();
    }

    private final void a(int firstPositionVisible, int lastPositionVisible) {
        if (firstPositionVisible > lastPositionVisible) {
            return;
        }
        while (true) {
            if (!this.positionsSeenOrderedMutable.contains(Integer.valueOf(firstPositionVisible))) {
                this.positionsSeenOrderedMutable.add(Integer.valueOf(firstPositionVisible));
            }
            if (firstPositionVisible == lastPositionVisible) {
                return;
            } else {
                firstPositionVisible++;
            }
        }
    }

    @NotNull
    public final List<Integer> b() {
        return CollectionsKt.toList(this.positionsSeenOrderedMutable);
    }

    public final void c() {
        this.positionsSeenOrderedMutable.clear();
        int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0) {
            iFindFirstVisibleItemPosition = 0;
        }
        a(iFindFirstVisibleItemPosition, this.layoutManager.findLastVisibleItemPosition());
    }

    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0) {
            iFindFirstVisibleItemPosition = 0;
        }
        a(iFindFirstVisibleItemPosition, this.layoutManager.findLastVisibleItemPosition());
    }
}
