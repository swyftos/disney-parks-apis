package com.disney.wdpro.ma.support.navigation;

import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003R\u0012\u0010\u0004\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R$\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000b0\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "ScreenType", "ScreenAction", "", "startingScreenType", "getStartingScreenType", "()Ljava/lang/Object;", "startingAction", "getStartingAction", "path", "", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "getPath", "()Ljava/util/Set;", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MANavigationFlow<ScreenType, ScreenAction> {
    @NotNull
    Set<MANavigationDirection<ScreenType, ScreenType>> getPath();

    ScreenAction getStartingAction();

    ScreenType getStartingScreenType();
}
