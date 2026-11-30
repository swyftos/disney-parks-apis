package com.disney.wdpro.ticketcommerce.ui.viewitems;

import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "ticketTypeItemList", "<init>", "(Ljava/util/List;)V", "", "getViewType", "()I", "Ljava/util/List;", "getTicketTypeItemList", "()Ljava/util/List;", "setTicketTypeItemList", "Landroid/os/Parcelable;", "recyclerViewState", "Landroid/os/Parcelable;", "getRecyclerViewState", "()Landroid/os/Parcelable;", "setRecyclerViewState", "(Landroid/os/Parcelable;)V", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectTicketTypeItem implements g {

    @Nullable
    private Parcelable recyclerViewState;

    @NotNull
    private List<TicketTypeItem> ticketTypeItemList;

    public SelectTicketTypeItem(@NotNull List<TicketTypeItem> list) {
        Intrinsics.checkNotNullParameter(list, "ticketTypeItemList");
        this.ticketTypeItemList = list;
    }

    @Nullable
    public final Parcelable getRecyclerViewState() {
        return this.recyclerViewState;
    }

    @NotNull
    public final List<TicketTypeItem> getTicketTypeItemList() {
        return this.ticketTypeItemList;
    }

    public int getViewType() {
        return RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM;
    }

    public final void setRecyclerViewState(@Nullable Parcelable parcelable) {
        this.recyclerViewState = parcelable;
    }

    public final void setTicketTypeItemList(@NotNull List<TicketTypeItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.ticketTypeItemList = list;
    }
}
