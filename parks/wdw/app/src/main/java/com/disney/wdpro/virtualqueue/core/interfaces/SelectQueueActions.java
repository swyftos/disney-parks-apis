package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "", "showCreateParty", "", "isAnonymous", "", VirtualQueueConstants.SELECT_GUEST_IN_PARTY, VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "facilityId", "", "showReviewDetails", "showRequestEnableLocation", "showFinderDetails", "showHyperlink", ImagesContract.URL, "park", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SelectQueueActions {
    void showCreateParty(boolean isAnonymous, boolean selectGuestInParty, @NotNull Queue queue, @NotNull String facilityId);

    void showFinderDetails(@NotNull String facilityId);

    void showHyperlink(@NotNull String url, @NotNull Queue queue, @NotNull String park);

    void showRequestEnableLocation();

    void showReviewDetails(@NotNull Queue queue, @NotNull String facilityId);
}
