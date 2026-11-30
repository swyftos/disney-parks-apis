package com.disney.wdpro.ma.support.navigation;

import com.disney.wdpro.aligator.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "ScreenType", "", "getScreen", "()Ljava/lang/Object;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "", "shouldExcludeFromNavHistory", "()Z", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MANavigationState<ScreenType> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <ScreenType> boolean shouldExcludeFromNavHistory(@NotNull MANavigationState<ScreenType> mANavigationState) {
            return MANavigationState.super.shouldExcludeFromNavHistory();
        }
    }

    ScreenType getScreen();

    void navigate(@NotNull c navigator);

    default boolean shouldExcludeFromNavHistory() {
        return false;
    }
}
