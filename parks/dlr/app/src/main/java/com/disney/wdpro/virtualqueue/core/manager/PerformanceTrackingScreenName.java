package com.disney.wdpro.virtualqueue.core.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingScreenName;", "", "screenName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getScreenName", "()Ljava/lang/String;", "SELECT_QUEUE_SCREEN", "CREATE_PARTY_SCREEN", "MY_DAY_SCREEN", "MY_QUEUES_SCREEN", "CONFIRMATION_SCREEN", "DETAIL_SCREEN", "CONFLICT_SCREEN", "HOW_TO_VISIT_SCREEN", "LEAVE_QUEUE_SCREEN", "REDEEM_SCREEN", "REVIEW_DETAILS_SCREEN", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PerformanceTrackingScreenName {
    SELECT_QUEUE_SCREEN("SelectQueue"),
    CREATE_PARTY_SCREEN("CreateParty"),
    MY_DAY_SCREEN("MyDay"),
    MY_QUEUES_SCREEN("MyQueues"),
    CONFIRMATION_SCREEN("Confirmation"),
    DETAIL_SCREEN("Detail"),
    CONFLICT_SCREEN("Conflict"),
    HOW_TO_VISIT_SCREEN("HowToVisit"),
    LEAVE_QUEUE_SCREEN("LeaveQueue"),
    REDEEM_SCREEN("Redeem"),
    REVIEW_DETAILS_SCREEN("ReviewDetails");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String screenName;

    PerformanceTrackingScreenName(String str) {
        this.screenName = str;
    }

    @NotNull
    public static EnumEntries<PerformanceTrackingScreenName> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getScreenName() {
        return this.screenName;
    }
}
