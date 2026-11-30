package com.disney.wdpro.ma.orion.domain.repositories.availability;

import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableHour;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesWithGuestStatus;
import com.disney.wdpro.ma.orion.services.ea.models.response.AvailableTimesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.Hour;
import com.disney.wdpro.ma.orion.services.ea.models.response.Time;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionProductAvailabilityMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesWithGuestStatus;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/AvailableTimesResponse;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionProductAvailabilityMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionProductAvailabilityMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/availability/OrionProductAvailabilityMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1563#2:37\n1634#2,2:38\n774#2:40\n865#2,2:41\n1563#2:43\n1634#2,3:44\n1636#2:47\n*S KotlinDebug\n*F\n+ 1 OrionProductAvailabilityMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/availability/OrionProductAvailabilityMapper\n*L\n17#1:37\n17#1:38,2\n20#1:40\n20#1:41,2\n20#1:43\n20#1:44,3\n17#1:47\n*E\n"})
public final class OrionProductAvailabilityMapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AvailableTimesResponse.Status.values().length];
            try {
                iArr[AvailableTimesResponse.Status.PARK_HOPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionProductAvailabilityMapper() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    @NotNull
    public final OrionAvailableTimesWithGuestStatus invoke(@NotNull AvailableTimesResponse response) {
        LocalTime hour;
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(response, "response");
        List hours = response.getHours();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (hours != null) {
            List<Hour> list = hours;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Hour hour2 : list) {
                String displayHour = hour2.getDisplayHour();
                if (displayHour != null && (hour = hour2.getHour()) != null) {
                    List times = hour2.getTimes();
                    if (times != null) {
                        ArrayList<Time> arrayList2 = new ArrayList();
                        for (Object obj : times) {
                            Time time = (Time) obj;
                            if (time.getTime() != null && time.getDisplayTime() != null) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        for (Time time2 : arrayList2) {
                            LocalTime time3 = time2.getTime();
                            if (time3 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            String displayTime = time2.getDisplayTime();
                            if (displayTime == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            arrayList3.add(new OrionAvailableTime(time3, displayTime, false, 4, null));
                        }
                        setEmptySet = CollectionsKt.toSet(arrayList3);
                        if (setEmptySet == null) {
                            setEmptySet = SetsKt.emptySet();
                        }
                    } else {
                        setEmptySet = SetsKt.emptySet();
                    }
                    if (!setEmptySet.isEmpty()) {
                        linkedHashMap.put(displayHour, new OrionAvailableHour(hour, setEmptySet));
                    }
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        AvailableTimesResponse.Status status = response.getStatus();
        return new OrionAvailableTimesWithGuestStatus((status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) == 1 ? OrionAvailableTimesGuestStatus.PARK_HOPPING : OrionAvailableTimesGuestStatus.NONE, linkedHashMap);
    }
}
