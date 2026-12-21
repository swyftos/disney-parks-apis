package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclOnBoardVacationPlanningComponent {
    private DaggerDclOnBoardVacationPlanningComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

        private Builder() {
        }

        @Deprecated
        public Builder dclOnBoardVacationPlanningModule(DclOnBoardVacationPlanningModule dclOnBoardVacationPlanningModule) {
            Preconditions.checkNotNull(dclOnBoardVacationPlanningModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public DclOnBoardVacationPlanningComponent build() {
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new DclOnBoardVacationPlanningComponentImpl(this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DclOnBoardVacationPlanningComponentImpl implements DclOnBoardVacationPlanningComponent {
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        private final DclOnBoardVacationPlanningComponentImpl dclOnBoardVacationPlanningComponentImpl = this;

        DclOnBoardVacationPlanningComponentImpl(DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
        }

        @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardVacationPlanningComponent
        public DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper() {
            return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        }
    }
}
