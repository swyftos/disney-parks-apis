package com.go.disney.disneycruise.di.components;

import android.app.Application;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import dagger.BindsInstance;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclNavigationComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/di/components/DclNavigationComponent;", "", "provideNavigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "Builder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclNavigationComponent {

    /* JADX INFO: compiled from: DclNavigationComponent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/di/components/DclNavigationComponent$Builder;", "", "application", "Landroid/app/Application;", "navigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "build", "Lcom/go/disney/disneycruise/di/components/DclNavigationComponent;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Component.Builder
    public interface Builder {
        @BindsInstance
        Builder application(Application application);

        DclNavigationComponent build();

        @BindsInstance
        Builder navigationListener(Navigator.NavigationListener navigationListener);
    }

    Navigator.NavigationListener provideNavigationListener();
}
