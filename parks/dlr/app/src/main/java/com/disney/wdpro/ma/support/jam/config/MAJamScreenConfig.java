package com.disney.wdpro.ma.support.jam.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/config/MAJamScreenConfig;", "", "supportsIndividualConflictResolutions", "", "getSupportsIndividualConflictResolutions", "()Z", "hasAllSetSection", "getHasAllSetSection", "usesAdmissionTypeIcons", "getUsesAdmissionTypeIcons", "removeGuestsButtonLayoutPosition", "Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "getRemoveGuestsButtonLayoutPosition", "()Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAJamScreenConfig {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition(@NotNull MAJamScreenConfig mAJamScreenConfig) {
            return MAJamScreenConfig.super.getRemoveGuestsButtonLayoutPosition();
        }
    }

    boolean getHasAllSetSection();

    @NotNull
    default MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition() {
        return MAJamRemoveGuestsButtonLayoutState.TOP_OF_RESOLUTIONS;
    }

    boolean getSupportsIndividualConflictResolutions();

    boolean getUsesAdmissionTypeIcons();
}
