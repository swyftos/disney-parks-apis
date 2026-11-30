package com.disney.wdpro.ma.orion.ui.party.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "", "setSelectionLimit", "", "selectionLimit", "", "(Ljava/lang/Integer;)V", "calculateMaxPartyState", "Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState;", "partyCount", "isBelowLimit", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionMaxPartyLimiter {
    @NotNull
    MaxPartyState calculateMaxPartyState(int partyCount);

    boolean isBelowLimit(int partyCount);

    void setSelectionLimit(@Nullable Integer selectionLimit);
}
