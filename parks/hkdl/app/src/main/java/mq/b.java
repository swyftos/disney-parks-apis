package mq;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lmq/b;", "", "<init>", "(Ljava/lang/String;I)V", "FetchProfileOrAffiliations", "FetchLocationSettings", "LocationServicesDisabled", "LocationNotInRange", "FetchWaitTimesConfiguration", "CapacityError", "WalkUpDisabledError", "FetchWalkUpReservations", "AlreadyOnTheList", "ConflictReservations", "FacilityNotFound", "CreateSessionError", "QuestionnaireModulesEmpty", "WaitTimeModifiedByPartySize", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum b {
    FetchProfileOrAffiliations,
    FetchLocationSettings,
    LocationServicesDisabled,
    LocationNotInRange,
    FetchWaitTimesConfiguration,
    CapacityError,
    WalkUpDisabledError,
    FetchWalkUpReservations,
    AlreadyOnTheList,
    ConflictReservations,
    FacilityNotFound,
    CreateSessionError,
    QuestionnaireModulesEmpty,
    WaitTimeModifiedByPartySize;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }
}
