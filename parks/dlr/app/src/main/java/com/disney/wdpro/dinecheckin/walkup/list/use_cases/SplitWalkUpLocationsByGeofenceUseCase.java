package com.disney.wdpro.dinecheckin.walkup.list.use_cases;

import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.dinecheckin.walkup.list.model.WalkUpLocation;
import com.disney.wdpro.dinecheckin.walkup.use_cases.AllowToJoinTheWalkUpListUseCase;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase;", "", "allowToJoinTheWalkUpListUseCase", "Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;)V", "invoke", "", "Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase$FacilitySection;", "", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpLocation;", "walkUpLocations", "walkUpSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "FacilitySection", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplitWalkUpLocationsByGeofenceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitWalkUpLocationsByGeofenceUseCase.kt\ncom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,58:1\n1491#2:59\n1516#2,3:60\n1519#2,3:70\n382#3,7:63\n*S KotlinDebug\n*F\n+ 1 SplitWalkUpLocationsByGeofenceUseCase.kt\ncom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase\n*L\n39#1:59\n39#1:60,3\n39#1:70,3\n39#1:63,7\n*E\n"})
public final class SplitWalkUpLocationsByGeofenceUseCase {
    public static final int $stable = 0;

    @NotNull
    private final AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/SplitWalkUpLocationsByGeofenceUseCase$FacilitySection;", "", "<init>", "(Ljava/lang/String;I)V", "NEAR_ME", "FAR_AWAY", "UNAVAILABLE", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FacilitySection {
        NEAR_ME,
        FAR_AWAY,
        UNAVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FacilitySection> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public SplitWalkUpLocationsByGeofenceUseCase(@NotNull AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase) {
        Intrinsics.checkNotNullParameter(allowToJoinTheWalkUpListUseCase, "allowToJoinTheWalkUpListUseCase");
        this.allowToJoinTheWalkUpListUseCase = allowToJoinTheWalkUpListUseCase;
    }

    @NotNull
    public final Map<FacilitySection, List<WalkUpLocation>> invoke(@NotNull List<WalkUpLocation> walkUpLocations, @Nullable WalkUpSettings walkUpSettings) {
        FacilitySection facilitySection;
        Intrinsics.checkNotNullParameter(walkUpLocations, "walkUpLocations");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : walkUpLocations) {
            WalkUpLocation walkUpLocation = (WalkUpLocation) obj;
            if (walkUpLocation.isAvailable()) {
                AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase = this.allowToJoinTheWalkUpListUseCase;
                WalkUpSettings effectiveWalkUpSettings = walkUpLocation.getEffectiveWalkUpSettings();
                if (effectiveWalkUpSettings == null) {
                    effectiveWalkUpSettings = walkUpSettings;
                }
                facilitySection = allowToJoinTheWalkUpListUseCase.invoke(effectiveWalkUpSettings, Float.valueOf(walkUpLocation.getDistanceInMeters()), walkUpLocation.getWaitTimeInMinutes()) ? FacilitySection.NEAR_ME : FacilitySection.FAR_AWAY;
            } else {
                facilitySection = FacilitySection.UNAVAILABLE;
            }
            Object arrayList = linkedHashMap.get(facilitySection);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(facilitySection, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }
}
