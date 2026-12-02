package com.disney.cruise.disneycruise.di;

import com.disney.wdpro.aligator.Navigator;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DaggerDclRoutingComponent {
    private DaggerDclRoutingComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private DclRoutingModule dclRoutingModule;

        private Builder() {
        }

        public Builder dclRoutingModule(DclRoutingModule dclRoutingModule) {
            this.dclRoutingModule = (DclRoutingModule) Preconditions.checkNotNull(dclRoutingModule);
            return this;
        }

        public DclRoutingComponent build() {
            Preconditions.checkBuilderRequirement(this.dclRoutingModule, DclRoutingModule.class);
            return new DclRoutingComponentImpl(this.dclRoutingModule);
        }
    }

    private static final class DclRoutingComponentImpl implements DclRoutingComponent {
        private final DclRoutingComponentImpl dclRoutingComponentImpl = this;
        private final DclRoutingModule dclRoutingModule;

        DclRoutingComponentImpl(DclRoutingModule dclRoutingModuleParam) {
            this.dclRoutingModule = dclRoutingModuleParam;
        }

        @Override // com.disney.cruise.disneycruise.di.DclRoutingComponent
        public Navigator.NavigationListener provideNavigationListener() {
            return DclRoutingModule_ProvideNavigationListenerFactory.provideNavigationListener(this.dclRoutingModule);
        }
    }
}
