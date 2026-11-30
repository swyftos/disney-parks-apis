package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DaggerDclOnBoardHowDoesItWorkComponent {
    private DaggerDclOnBoardHowDoesItWorkComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

        private Builder() {
        }

        @Deprecated
        public Builder dclOnBoardHowDoesItWorkModule(DclOnBoardHowDoesItWorkModule dclOnBoardHowDoesItWorkModule) {
            Preconditions.checkNotNull(dclOnBoardHowDoesItWorkModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardHowDoesItWorkComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardHowDoesItWorkComponentImpl(this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardHowDoesItWorkComponentImpl implements DclOnBoardHowDoesItWorkComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardHowDoesItWorkComponentImpl dclOnBoardHowDoesItWorkComponentImpl = this;

        DclOnBoardHowDoesItWorkComponentImpl(DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardHowDoesItWorkComponent
        public DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper() {
            return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        }
    }
}
