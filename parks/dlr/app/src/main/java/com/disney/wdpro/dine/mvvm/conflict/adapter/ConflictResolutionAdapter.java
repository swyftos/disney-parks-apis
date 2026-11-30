package com.disney.wdpro.dine.mvvm.conflict.adapter;

import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "", "disableActionsOnDoubleConflictingItems", "()V", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionModelWrapper;", "wrapper", "setModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionModelWrapper;)V", "updateCurrentConflictItem", "getHeaderItemPosition", "()I", "getCurrentConflictItemPosition", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictResolutionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictResolutionAdapter.kt\ncom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter\n+ 2 ListExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ListExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n61#2:48\n62#2,4:56\n363#3,7:49\n363#3,7:60\n1924#3,3:67\n*S KotlinDebug\n*F\n+ 1 ConflictResolutionAdapter.kt\ncom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter\n*L\n28#1:48\n28#1:56,4\n28#1:49,7\n37#1:60,7\n40#1:67,3\n*E\n"})
public final class ConflictResolutionAdapter extends e<g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConflictResolutionAdapter(@NotNull Map<Integer, ? extends com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    private final void disableActionsOnDoubleConflictingItems() {
        Iterable iterable = this.items;
        Intrinsics.checkNotNullExpressionValue(iterable, "items");
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            g gVar = (g) obj;
            if (gVar instanceof DoubleConflictItemRecyclerModel) {
                ((DoubleConflictItemRecyclerModel) gVar).setClickable(false);
                notifyItemChanged(i);
            }
            i = i2;
        }
    }

    public final int getCurrentConflictItemPosition() {
        List<T> list = this.items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((g) it.next()) instanceof CurrentConflictItemRecyclerModel) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int getHeaderItemPosition() {
        return 0;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void setModelWrapper(@NotNull ConflictResolutionModelWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        List<T> list = this.items;
        list.clear();
        list.add(new ConflictHeaderRecyclerModel());
        list.add(wrapper.getCurrentConflictItemRecyclerModel());
        list.add(new OrSeparatorRecyclerModel());
        list.add(wrapper.getConflictItemRecyclerModel());
        notifyDataSetChanged();
    }

    public final void updateCurrentConflictItem() {
        List<T> list = this.items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((g) it.next()) instanceof CurrentConflictItemRecyclerModel) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            Object obj = list.get(i);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemRecyclerModel");
            }
            ((CurrentConflictItemRecyclerModel) obj).setDoubleConflictMessageVisible(true);
            notifyItemChanged(i);
            disableActionsOnDoubleConflictingItems();
        }
    }
}
