package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/ConflictActions;", "", "guestRemoved", "", "conflictTitle", "", "conflictMessage", "numGuestsInBucket", "", "allConflictsResolved", "guestsReadyToGo", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ConflictActions {
    void allConflictsResolved(@NotNull List<LinkedGuest> guestsReadyToGo);

    void guestRemoved(@NotNull String conflictTitle, @NotNull String conflictMessage, int numGuestsInBucket);
}
