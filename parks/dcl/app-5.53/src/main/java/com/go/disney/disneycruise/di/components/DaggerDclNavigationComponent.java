package com.go.disney.disneycruise.di.components;

import android.app.Application;
import com.disney.wdpro.aligator.Navigator;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerDclNavigationComponent {
    private DaggerDclNavigationComponent() {
    }

    public static DclNavigationComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder implements DclNavigationComponent.Builder {
        private Application application;
        private Navigator.NavigationListener navigationListener;

        private Builder() {
        }

        @Override // com.go.disney.disneycruise.di.components.DclNavigationComponent.Builder
        public Builder application(Application application) {
            this.application = (Application) Preconditions.checkNotNull(application);
            return this;
        }

        @Override // com.go.disney.disneycruise.di.components.DclNavigationComponent.Builder
        public Builder navigationListener(Navigator.NavigationListener navigationListener) {
            this.navigationListener = (Navigator.NavigationListener) Preconditions.checkNotNull(navigationListener);
            return this;
        }

        @Override // com.go.disney.disneycruise.di.components.DclNavigationComponent.Builder
        public DclNavigationComponent build() {
            Preconditions.checkBuilderRequirement(this.application, Application.class);
            Preconditions.checkBuilderRequirement(this.navigationListener, Navigator.NavigationListener.class);
            return new DclNavigationComponentImpl(this.application, this.navigationListener);
        }
    }

    private static final class DclNavigationComponentImpl implements DclNavigationComponent {
        private final DclNavigationComponentImpl dclNavigationComponentImpl = this;
        private final Navigator.NavigationListener navigationListener;

        DclNavigationComponentImpl(Application application, Navigator.NavigationListener navigationListener) {
            this.navigationListener = navigationListener;
        }

        @Override // com.go.disney.disneycruise.di.components.DclNavigationComponent
        public Navigator.NavigationListener provideNavigationListener() {
            return this.navigationListener;
        }
    }
}
