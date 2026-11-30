package com.disney.wdpro.park.activities;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/activities/z;", "", "<init>", "()V", "", "Lcom/disney/wdpro/park/activities/y;", "entries", "Ljava/util/List;", "a", "()Ljava/util/List;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class z {
    public static final z INSTANCE = new z();
    private static final List<PredefinedDebugKeyEntry> entries = CollectionsKt.listOf(new PredefinedDebugKeyEntry[]{new PredefinedDebugKeyEntry("minAppVersionOmnibusTripExploreNavBar", "Force Enable Trip omnibus features (e.g. Vista NavBar, New Feature Menu, Trip, Explore, Party RAC, etc) even when backend toggle is off"), new PredefinedDebugKeyEntry("minAppVersionForOneIdVersionFive", "Force Enable Identity (OneId v5) feature, even when backend toggle is off"), new PredefinedDebugKeyEntry("enableShutterflyAndroidWDW", "Force Enable PhotoPass Shutterfly feature - WDW"), new PredefinedDebugKeyEntry("enableShutterflyAndroidDLR", "Force Enable PhotoPass Shutterfly feature - DLR")});
    public static final int $stable = 8;

    private z() {
    }

    public final List<PredefinedDebugKeyEntry> a() {
        return entries;
    }
}
