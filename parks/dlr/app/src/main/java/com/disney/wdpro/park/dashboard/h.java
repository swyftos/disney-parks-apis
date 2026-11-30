package com.disney.wdpro.park.dashboard;

import com.disney.wdpro.support.dashboard.CardItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u000bH&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/dashboard/h;", "", "Lcom/disney/wdpro/support/dashboard/CardItem;", "item", "", "upsert", "(Lcom/disney/wdpro/support/dashboard/CardItem;)V", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "id", "a", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;)V", "", "remove", "(Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "", "getAll", "()Landroidx/lifecycle/m0;", "moduleId", "get", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CardItem;", "groupId", "b", "(Ljava/lang/String;)Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {
    void a(@NotNull CardItem.Module id);

    @Nullable
    List<CardItem> b(@NotNull String groupId);

    @Nullable
    CardItem get(@NotNull String moduleId);

    @NotNull
    androidx.lifecycle.m0<List<CardItem>> getAll();

    void remove(@NotNull String id);

    void upsert(@NotNull CardItem item);
}
