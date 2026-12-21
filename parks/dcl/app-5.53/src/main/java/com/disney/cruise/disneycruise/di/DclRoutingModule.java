package com.disney.cruise.disneycruise.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclBaseApplication;
import com.disney.cruise.disneycruise.navigation.DclNavigationListener;
import com.disney.wdpro.aligator.Navigator;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclRoutingModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/di/DclRoutingModule;", "", "Lcom/disney/cruise/disneycruise/DclBaseApplication;", "application", "<init>", "(Lcom/disney/cruise/disneycruise/DclBaseApplication;)V", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "provideNavigationListener", "()Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "Lcom/disney/cruise/disneycruise/DclBaseApplication;", "getApplication", "()Lcom/disney/cruise/disneycruise/DclBaseApplication;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class DclRoutingModule {
    private final DclBaseApplication application;

    public DclRoutingModule(DclBaseApplication dclBaseApplication) {
        Intrinsics.checkNotNullParameter(dclBaseApplication, "application");
        this.application = dclBaseApplication;
    }

    @Provides
    @Named("OnBoardNavListener")
    public final Navigator.NavigationListener provideNavigationListener() {
        return new DclNavigationListener(this.application);
    }
}
