package com.disney.id.android.model;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/ErrorCode;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "AuthenticationExpired", "DeviceMissing", "DeviceRequired", "LocationAcquisitionError", "LocationNotAllowed", "NetworkConnectionError", "RequestBlocked", "RequestTemporarilyBlocked", "ServiceCapacity", "TemporarilyThrottled", "TemporarilyUnavailable", "UnexpectedError", "UpgradeRequired", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum ErrorCode {
    AuthenticationExpired,
    DeviceMissing,
    DeviceRequired,
    LocationAcquisitionError,
    LocationNotAllowed,
    NetworkConnectionError,
    RequestBlocked,
    RequestTemporarilyBlocked,
    ServiceCapacity,
    TemporarilyThrottled,
    TemporarilyUnavailable,
    UnexpectedError,
    UpgradeRequired;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }
}
