package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.sticky_header.k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;", "Lcom/disney/wdpro/support/sticky_header/k;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "stickyHeaderAdapter", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/commons/adapter/c;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;", "model", "", "setModels", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "insertionIndex", "moveModel", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;I)V", "clearModel", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyAdapter extends k<g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdatePartyAdapter(@NotNull Map<Integer, ? extends c<?, ?>> map, @NotNull c<?, ?> cVar) {
        super(map, cVar);
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(cVar, "stickyHeaderAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void clearModel() {
        ((e) this).items.clear();
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void moveModel(@NotNull ParticipantDA.Model model, int insertionIndex) {
        Intrinsics.checkNotNullParameter(model, "model");
        int iIndexOf = ((e) this).items.indexOf(model);
        if (iIndexOf != -1) {
            ((e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
        ((e) this).items.add(insertionIndex, model);
        notifyItemInserted(insertionIndex);
    }

    public final void setModels(@NotNull UpdatePartyRecyclerModelWrapper model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setMixedItemsAndSectionsAndNotify(model.toRecyclerViewTypeList());
    }
}
