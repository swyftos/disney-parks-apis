package com.disney.wdpro.park.activities;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/activities/z;", "", "<init>", "()V", "", "Lcom/disney/wdpro/park/activities/y;", "entries", "Ljava/util/List;", "a", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z {

    @NotNull
    public static final z INSTANCE = new z();

    @NotNull
    private static final List<PredefinedDebugKeyEntry> entries = CollectionsKt.listOf(new PredefinedDebugKeyEntry[]{new PredefinedDebugKeyEntry(com.disney.wdpro.park.settings.q.FLAG_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR, "Force Enable Trip omnibus features (e.g. Vista NavBar, New Feature Menu, Trip, Explore, Party RAC, etc) even when backend toggle is off"), new PredefinedDebugKeyEntry("minAppVersionForOneIdVersionFive", "Force Enable Identity (OneId v5) feature, even when backend toggle is off"), new PredefinedDebugKeyEntry("enableShutterflyAndroidWDW", "Force Enable PhotoPass Shutterfly feature - WDW"), new PredefinedDebugKeyEntry("enableShutterflyAndroidDLR", "Force Enable PhotoPass Shutterfly feature - DLR")});
    public static final int $stable = 8;

    private z() {
    }

    @NotNull
    public final List<PredefinedDebugKeyEntry> a() {
        return entries;
    }
}
