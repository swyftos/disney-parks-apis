package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.content.Context;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.dine.ui.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "Landroid/content/Context;", "context", "<init>", "(Ljava/util/Map;Landroid/content/Context;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;", "modelWrapper", "", "setInitialModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;)V", "indexOfFirstAddOnCard", "()I", "showEmptySpaceAtBottom", "()V", "removeEmptySpaceAtBottom", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder$Model;", "emptySpace", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n363#2,7:45\n*S KotlinDebug\n*F\n+ 1 AddOnAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter\n*L\n32#1:45,7\n*E\n"})
public final class AddOnAdapter extends e<g> {

    @NotNull
    private final EmptyViewBinder.Model emptySpace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddOnAdapter(@NotNull Map<Integer, ? extends c<?, ?>> map, @NotNull Context context) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        this.emptySpace = new EmptyViewBinder.Model(context.getResources().getDimensionPixelSize(R.dimen.dine_ui_add_on_list_empty_space_height));
    }

    public final int indexOfFirstAddOnCard() {
        List<T> list = this.items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((g) it.next()) instanceof AddOnItemDA.Model) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void removeEmptySpaceAtBottom() {
        removeViewTypeAndNotify(this.emptySpace);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void setInitialModelWrapper(@NotNull AddOnRecyclerModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List<T> list = this.items;
        list.clear();
        list.add(modelWrapper.getAddOnHeaderRecyclerModel());
        list.addAll(modelWrapper.getAddOnItemsModels());
        list.add(modelWrapper.getAddOnFooterRecyclerModel());
        notifyDataSetChanged();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void showEmptySpaceAtBottom() {
        Collection collection = this.items;
        Intrinsics.checkNotNullExpressionValue(collection, "items");
        if (collection.isEmpty()) {
            return;
        }
        List<T> list = this.items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        if (((g) CollectionsKt.last(list)).getViewType() != 606) {
            this.items.add(this.emptySpace);
            List<T> list2 = this.items;
            Intrinsics.checkNotNullExpressionValue(list2, "items");
            notifyItemInserted(CollectionsKt.getLastIndex(list2));
        }
    }
}
