package com.disney.dpep_database.util.objects;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/dpep_database/util/objects/MethodChannelParams;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "DATA", C4Constants.LogDomain.DEFAULT, "CHANNEL_NAME", "CHANNELS", "ID", "IDS", "FILTERS", "TYPE", "DATE", "ROUTING_ID", "SPECIFIC_FACILITIES", "FACET", "EXCLUDE_SCHEDULES", "FACILITY_ID", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MethodChannelParams {

    @NotNull
    public static final String CHANNELS = "channels";

    @NotNull
    public static final String CHANNEL_NAME = "channelName";

    @NotNull
    public static final String DATA = "data";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String EXCLUDE_SCHEDULES = "excludeSchedules";

    @NotNull
    public static final String FACET = "facet";

    @NotNull
    public static final String FACILITY_ID = "facilityId";

    @NotNull
    public static final String FILTERS = "filters";

    @NotNull
    public static final String ID = "id";

    @NotNull
    public static final String IDS = "ids";

    @NotNull
    public static final MethodChannelParams INSTANCE = new MethodChannelParams();

    @NotNull
    public static final String ROUTING_ID = "routingId";

    @NotNull
    public static final String SPECIFIC_FACILITIES = "specificFacilities";

    @NotNull
    public static final String TYPE = "type";

    private MethodChannelParams() {
    }
}
