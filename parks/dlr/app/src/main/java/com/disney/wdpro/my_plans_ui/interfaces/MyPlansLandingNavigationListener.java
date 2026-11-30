package com.disney.wdpro.my_plans_ui.interfaces;

import com.disney.wdpro.aligator.NavigationEntry;
import im.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/interfaces/MyPlansLandingNavigationListener;", "Lim/b;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "", "navigateToItineraryDetail", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateToLinkToAccount", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MyPlansLandingNavigationListener extends b {
    /* bridge */ /* synthetic */ default void navigate(String str) {
        super.navigate(str);
    }

    /* synthetic */ void navigate(String str, NavigationEntry navigationEntry);

    void navigateToItineraryDetail(@NotNull NavigationEntry<?> navigationEntry);

    void navigateToLinkToAccount(@NotNull NavigationEntry<?> navigationEntry);
}
