package com.disney.wdpro.recommender.core.interfaces;

import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\u0006H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/interfaces/CreatePartyActions;", "", "showLinkTicket", "", "updatedPartySize", "size", "", "toggledSelectAll", "selected", "", "toggledGuestSelection", "getPartySizeLimit", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CreatePartyActions {
    int getPartySizeLimit();

    void showLinkTicket();

    void toggledGuestSelection(boolean selected);

    void toggledSelectAll(boolean selected);

    void updatedPartySize(int size);
}
