package com.disney.wdpro.commons.monitor;

import android.location.Location;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.devtools.secretsettings.SecretLocationOverrideResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.ext.LocationMonitorExtKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "", "refresh", "Landroid/location/Location;", "getLastLocation", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Z)Landroid/location/Location;", "configuration", "", "effectiveMockCoordinateString", "(Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;)Ljava/lang/String;", "coordinates", "Lkotlin/Pair;", "splitLatitudeLongitude", "(Ljava/lang/String;)Lkotlin/Pair;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class l {
    @Nullable
    public static final String effectiveMockCoordinateString(@NotNull DineCheckInConfiguration dineCheckInConfiguration) {
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "configuration");
        return SecretLocationOverrideResolver.INSTANCE.resolveEffectiveCoordinates(dineCheckInConfiguration.getLocationCoordinatesOverride(), dineCheckInConfiguration.getLocationOffsetMetersOverride(), dineCheckInConfiguration.getLocationOffsetBearingDegreesOverride());
    }

    @Nullable
    public static final Location getLastLocation(@NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull DineCheckInConfiguration dineCheckInConfiguration, boolean z) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        Location locationC = lVar.c(z);
        String strEffectiveMockCoordinateString = effectiveMockCoordinateString(dineCheckInConfiguration);
        if (locationC == null && strEffectiveMockCoordinateString == null) {
            return null;
        }
        if (strEffectiveMockCoordinateString != null) {
            try {
                Location location = new Location("gps");
                Pair<String, String> pairSplitLatitudeLongitude = splitLatitudeLongitude(strEffectiveMockCoordinateString);
                String str = (String) pairSplitLatitudeLongitude.component1();
                String str2 = (String) pairSplitLatitudeLongitude.component2();
                if (str != null && !StringsKt.isBlank(str) && str2 != null && !StringsKt.isBlank(str2)) {
                    location.setLatitude(Double.parseDouble(str));
                    location.setLongitude(Double.parseDouble(str2));
                    return location;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return locationC;
    }

    private static final Pair<String, String> splitLatitudeLongitude(String str) {
        Pair<String, String> pair = new Pair<>("", "");
        if (str != null) {
            List listSplit$default = StringsKt.split$default(str, new String[]{EventConstantsKt.CHECK_IN_COMMA_SYMBOL}, false, 0, 6, (Object) null);
            try {
                if (!listSplit$default.isEmpty()) {
                    return new Pair<>(listSplit$default.get(0), listSplit$default.get(1));
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        return pair;
    }
}
