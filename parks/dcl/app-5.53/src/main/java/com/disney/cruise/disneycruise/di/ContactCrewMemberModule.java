package com.disney.cruise.disneycruise.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCrewMemberModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u0005H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/di/ContactCrewMemberModule;", "", "activity", "Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "<init>", "(Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "provideNavigationExecutor", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "provideOnBoardDclRouter", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class ContactCrewMemberModule {
    private final DclBaseActivity activity;
    private final OnBoardDclRouter onBoardDclRouter;

    public ContactCrewMemberModule(DclBaseActivity dclBaseActivity, OnBoardDclRouter onBoardDclRouter) {
        Intrinsics.checkNotNullParameter(dclBaseActivity, "activity");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        this.activity = dclBaseActivity;
        this.onBoardDclRouter = onBoardDclRouter;
    }

    @Provides
    public final NavigationExecutor provideNavigationExecutor() {
        return this.activity;
    }

    @Provides
    /* JADX INFO: renamed from: provideOnBoardDclRouter, reason: from getter */
    public final OnBoardDclRouter getOnBoardDclRouter() {
        return this.onBoardDclRouter;
    }
}
