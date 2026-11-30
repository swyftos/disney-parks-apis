package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.support.views.j;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderViewMenuCTAModel;", "Lcom/disney/wdpro/support/views/j;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "textResource", "()I", "iconStringResource", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderViewMenuCTAModel extends j {
    public static final int $stable = 8;

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        return null;
    }

    public int iconStringResource() {
        return o2.icon_menu;
    }

    public int textResource() {
        return o2.finder_detail_view_menu;
    }
}
