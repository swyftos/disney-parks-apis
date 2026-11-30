package com.disney.wdpro.ma.support.navigation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationFlowProvider;", "ScreenType", "ScreenAction", "", "flow", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "createFirstAction", "Lkotlin/Function0;", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MANavigationFlowProvider<ScreenType, ScreenAction> {
    @NotNull
    MANavigationFlow<ScreenType, ScreenAction> flow(@NotNull Function0<? extends ScreenAction> createFirstAction);
}
