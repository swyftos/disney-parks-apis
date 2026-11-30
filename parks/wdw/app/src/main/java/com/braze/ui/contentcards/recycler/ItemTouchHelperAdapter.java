package com.braze.ui.contentcards.recycler;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/braze/ui/contentcards/recycler/ItemTouchHelperAdapter;", ResidentOffersDataFactory.EMPTY_STRING, "onItemDismiss", ResidentOffersDataFactory.EMPTY_STRING, "position", ResidentOffersDataFactory.EMPTY_STRING, "isItemDismissable", ResidentOffersDataFactory.EMPTY_STRING, "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ItemTouchHelperAdapter {
    boolean isItemDismissable(int position);

    void onItemDismiss(int position);
}
