package com.disney.wdpro.facilityui.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/util/StatusType;", "", "<init>", "(Ljava/lang/String;I)V", "PRIVATE_EVENT", "WEATHER_EVENT", "REFURBISHMENT_EVENT", "CAST_EVENT", "EVENT_EVENT", "OTHER_EVENT", "SCHEDULE_EVENT", "SEASON_EVENT", "DOWN_EVENT", "RENEW_EVENT", "COMING_SOON_EVENT", "TEMP_QUEUE_STOP_EVENT", "EXIT_ONLY", "NO_MORE_QUEUE_FOR_TODAY_EVENT", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum StatusType {
    PRIVATE_EVENT,
    WEATHER_EVENT,
    REFURBISHMENT_EVENT,
    CAST_EVENT,
    EVENT_EVENT,
    OTHER_EVENT,
    SCHEDULE_EVENT,
    SEASON_EVENT,
    DOWN_EVENT,
    RENEW_EVENT,
    COMING_SOON_EVENT,
    TEMP_QUEUE_STOP_EVENT,
    EXIT_ONLY,
    NO_MORE_QUEUE_FOR_TODAY_EVENT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
