package com.disney.wdpro.locationservices.location_regions.services.models.common;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.CoreConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;", C4Constants.LogDomain.DEFAULT, "version", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVersion", "()Ljava/lang/String;", CoreConstant.DEFAULT_PROFILE_SVC_VERSION, "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum LocationServicesSDKClientVersion {
    V2("2.0");

    public static final String SDK_VERSION_NAME = "sdkVersion";
    private final String version;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    LocationServicesSDKClientVersion(String str) {
        this.version = str;
    }

    public static EnumEntries<LocationServicesSDKClientVersion> getEntries() {
        return $ENTRIES;
    }

    public final String getVersion() {
        return this.version;
    }
}
