package com.go.disney.disneycruise.more.adapter;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclBaseAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0005R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "context", "Landroid/content/Context;", "<init>", "(Ljava/util/Map;Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setItems", "", "list", "", "addItem", "item", "index", "(Lcom/disney/wdpro/commons/adapter/RecyclerViewType;Ljava/lang/Integer;)V", "setItem", "removeItem", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class DclBaseAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    public static final int $stable = 8;
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DclBaseAdapter(Map<Integer, ? extends DelegateAdapter<?, ?>> map, Context context) {
        super(map);
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void setItems(List<? extends RecyclerViewType> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List list2 = ((GenericBaseRecyclerViewAdapter) this).items;
        list2.clear();
        list2.addAll(list);
        notifyDataSetChanged();
    }

    public static /* synthetic */ void addItem$default(DclBaseAdapter dclBaseAdapter, RecyclerViewType recyclerViewType, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItem");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        dclBaseAdapter.addItem(recyclerViewType, num);
    }

    public final void addItem(RecyclerViewType item, Integer index) {
        Intrinsics.checkNotNullParameter(item, "item");
        List list = ((GenericBaseRecyclerViewAdapter) this).items;
        if (index != null) {
            int iIntValue = index.intValue();
            list.add(iIntValue, item);
            notifyItemChanged(iIntValue);
        } else {
            list.add(item);
            notifyDataSetChanged();
        }
    }

    public final void setItem(int index, RecyclerViewType item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((GenericBaseRecyclerViewAdapter) this).items.set(index, item);
        notifyItemChanged(index);
    }

    public final void removeItem(int index) {
        ((GenericBaseRecyclerViewAdapter) this).items.remove(index);
        notifyItemChanged(index);
    }
}
