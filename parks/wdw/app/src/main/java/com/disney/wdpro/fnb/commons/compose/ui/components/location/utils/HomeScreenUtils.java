package com.disney.wdpro.fnb.commons.compose.ui.components.location.utils;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000f\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lgp/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isLocationClosed", "(Lgp/x;)Z", "isLocationClosedForRefurbishment", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLocationOperatingTimes", "(Lgp/x;)Ljava/lang/String;", "ancestorId", "isAncestorALocation", "(Ljava/lang/String;)Z", "getLocationOpenTime", "isLocationOperatingButCurrentlyClosed", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HomeScreenUtils {
    @NotNull
    String getLocationOpenTime(@Nullable x finderItem);

    @NotNull
    String getLocationOperatingTimes(@Nullable x finderItem);

    boolean isAncestorALocation(@NotNull String ancestorId);

    boolean isLocationClosed(@Nullable x finderItem);

    boolean isLocationClosedForRefurbishment(@Nullable x finderItem);

    boolean isLocationOperatingButCurrentlyClosed(@Nullable x finderItem);
}
