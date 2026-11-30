package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.facilityui.model.FavoriteResult;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FavoriteManager {

    public static class FavoriteInfoEvent extends ResponseEvent<FavoriteResult> {
        private boolean isCheckEmpty;

        public boolean getIsCheckEmpty() {
            return this.isCheckEmpty;
        }

        public void setCheckEmpty(boolean z) {
            this.isCheckEmpty = z;
        }
    }

    public static class FinderListFavoriteRefreshEvent {
        public boolean isAddCollect;

        public FinderListFavoriteRefreshEvent(boolean z) {
            this.isAddCollect = z;
        }
    }

    @UIEvent
    FavoriteInfoEvent getFavoriteIds(boolean z);

    @UIEvent
    FinderListFavoriteRefreshEvent sendFinderListFavoriteRefreshEvent(boolean z);
}
