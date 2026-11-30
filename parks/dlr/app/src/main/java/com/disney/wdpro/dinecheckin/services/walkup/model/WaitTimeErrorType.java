package com.disney.wdpro.dinecheckin.services.walkup.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimeErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "WAIT_TIMES_CAPACITY_ERROR", "WAIT_TIMES_QUOTE_MISSING_ERROR", "WAIT_TIMES_DINE_TIME_DISABLED_ERROR", "WAIT_TIMES_LOCATION_CLOSED", "LOCATION_NOT_FOUND", "CONFIGURATION_NOT_YET_SUPPORTED", "REQUIRED_AFFILIATION_MISSING_ERROR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WaitTimeErrorType {
    WAIT_TIMES_CAPACITY_ERROR,
    WAIT_TIMES_QUOTE_MISSING_ERROR,
    WAIT_TIMES_DINE_TIME_DISABLED_ERROR,
    WAIT_TIMES_LOCATION_CLOSED,
    LOCATION_NOT_FOUND,
    CONFIGURATION_NOT_YET_SUPPORTED,
    REQUIRED_AFFILIATION_MISSING_ERROR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<WaitTimeErrorType> getEntries() {
        return $ENTRIES;
    }
}
