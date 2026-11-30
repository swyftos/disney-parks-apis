package com.go.disney.disneycruise.onboard.app.state;

import com.go.disney.disneycruise.app.state.AppVoyageState;

/* JADX INFO: loaded from: classes5.dex */
public class VoyageStateRepository {
    private final VoyageStateLocalDataSource voyageStateLocalDataSource;

    public VoyageStateRepository(VoyageStateLocalDataSource voyageStateLocalDataSource) {
        this.voyageStateLocalDataSource = voyageStateLocalDataSource;
    }

    public AppVoyageState getVoyageState() {
        return this.voyageStateLocalDataSource.getVoyageState();
    }

    public void setVoyageState(AppVoyageState voyageState) {
        this.voyageStateLocalDataSource.setVoyageState(voyageState);
    }

    public boolean isStatePreVoyage() {
        return this.voyageStateLocalDataSource.isStatePreVoyage();
    }

    public boolean isStateRollover() {
        return this.voyageStateLocalDataSource.isStateRollover();
    }

    public boolean isStateInVoyage() {
        return this.voyageStateLocalDataSource.isStateInVoyage();
    }

    public boolean isStatePostVoyage() {
        return this.voyageStateLocalDataSource.isStatePostVoyage();
    }
}
