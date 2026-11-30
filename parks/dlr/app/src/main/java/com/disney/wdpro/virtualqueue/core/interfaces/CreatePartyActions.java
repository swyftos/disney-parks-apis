package com.disney.wdpro.virtualqueue.core.interfaces;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH&J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\fH\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "", "showLinkTicket", "", "showConfirmation", "response", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "updatedPartySize", "size", "", "toggledSelectAll", "selected", "", "toggledGuestSelection", "updateAnonymousPartySize", AnonymousPartySizeAdapter.PARTY_SIZE, "closedQuMessage", "minus", "Landroid/widget/TextView;", "plus", "warningLayout", "Landroid/widget/LinearLayout;", "onTripsFnfDrawerToggled", "expanded", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CreatePartyActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onTripsFnfDrawerToggled(@NotNull CreatePartyActions createPartyActions, boolean z) {
            CreatePartyActions.super.onTripsFnfDrawerToggled(z);
        }
    }

    void closedQuMessage(@NotNull TextView minus, @NotNull TextView plus, @NotNull LinearLayout warningLayout);

    default void onTripsFnfDrawerToggled(boolean expanded) {
    }

    void showConfirmation(@NotNull GetPositionsResponse response);

    void showLinkTicket();

    void toggledGuestSelection(boolean selected);

    void toggledSelectAll(boolean selected);

    void updateAnonymousPartySize(int partySize);

    void updatedPartySize(int size);
}
