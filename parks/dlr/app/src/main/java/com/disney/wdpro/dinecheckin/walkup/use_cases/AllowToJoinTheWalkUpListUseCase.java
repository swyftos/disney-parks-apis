package com.disney.wdpro.dinecheckin.walkup.use_cases;

import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086\u0002¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;", "", "<init>", "()V", "invoke", "", "walkUpSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "distanceInMeters", "", "waitTimeInMinutes", "", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;Ljava/lang/Float;Ljava/lang/Integer;)Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AllowToJoinTheWalkUpListUseCase {
    public static final int $stable = 0;

    @Inject
    public AllowToJoinTheWalkUpListUseCase() {
    }

    public final boolean invoke(@Nullable WalkUpSettings walkUpSettings, @Nullable Float distanceInMeters, @Nullable Integer waitTimeInMinutes) {
        if (walkUpSettings == null || distanceInMeters == null || waitTimeInMinutes == null) {
            return false;
        }
        return distanceInMeters.floatValue() <= ((float) walkUpSettings.getDistanceInMetersWalkUpFlowNow()) || (distanceInMeters.floatValue() <= ((float) walkUpSettings.getDistanceInMeters()) && waitTimeInMinutes.intValue() >= walkUpSettings.getWaitTimeNowInMinutes()) || (distanceInMeters.floatValue() <= ((float) walkUpSettings.getDistanceInMetersWalkUpFlowLong()) && waitTimeInMinutes.intValue() >= walkUpSettings.getWaitTimeLongInMinutes());
    }
}
