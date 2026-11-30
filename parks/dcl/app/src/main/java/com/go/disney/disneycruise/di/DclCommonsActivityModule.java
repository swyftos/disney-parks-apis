package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.common.DclNavigationProvider;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclCommonsActivityModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/di/DclCommonsActivityModule;", "", "dclNavigationProvider", "Lcom/go/disney/disneycruise/common/DclNavigationProvider;", "<init>", "(Lcom/go/disney/disneycruise/common/DclNavigationProvider;)V", "provideDclNavigatorProvider", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class DclCommonsActivityModule {
    private final DclNavigationProvider dclNavigationProvider;

    public DclCommonsActivityModule(DclNavigationProvider dclNavigationProvider) {
        Intrinsics.checkNotNullParameter(dclNavigationProvider, "dclNavigationProvider");
        this.dclNavigationProvider = dclNavigationProvider;
    }

    @Provides
    /* JADX INFO: renamed from: provideDclNavigatorProvider, reason: from getter */
    public final DclNavigationProvider getDclNavigationProvider() {
        return this.dclNavigationProvider;
    }
}
