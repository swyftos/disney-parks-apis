package com.assaabloy.mobilekeys.api.network;

import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/assaabloy/mobilekeys/api/network/NetworkConnectionEvent;", "", "identifier", "", "eventType", "Lcom/assaabloy/mobilekeys/api/ReaderConnectionEventType;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "Lcom/assaabloy/mobilekeys/api/ReaderConnectionInfoType;", "(Ljava/lang/String;Lcom/assaabloy/mobilekeys/api/ReaderConnectionEventType;Lcom/assaabloy/mobilekeys/api/ReaderConnectionInfoType;)V", "getEventType", "()Lcom/assaabloy/mobilekeys/api/ReaderConnectionEventType;", "getIdentifier", "()Ljava/lang/String;", "getInfo", "()Lcom/assaabloy/mobilekeys/api/ReaderConnectionInfoType;", "Companion", "mobilekeys-android-sdk_release"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
public final class NetworkConnectionEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ReaderConnectionEventType eventType;
    private final String identifier;
    private final ReaderConnectionInfoType info;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\u0007J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/assaabloy/mobilekeys/api/network/NetworkConnectionEvent$Companion;", "", "()V", "connectionClosed", "Lcom/assaabloy/mobilekeys/api/network/NetworkConnectionEvent;", "identifier", "", "connectionClosed$mobilekeys_android_sdk_release", "connectionInfo", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "Lcom/assaabloy/mobilekeys/api/ReaderConnectionInfoType;", "connectionInfo$mobilekeys_android_sdk_release", "connectionOpened", "connectionOpened$mobilekeys_android_sdk_release", "mobilekeys-android-sdk_release"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final NetworkConnectionEvent connectionClosed$mobilekeys_android_sdk_release(String identifier) {
            Intrinsics.checkParameterIsNotNull(identifier, "identifier");
            return new NetworkConnectionEvent(identifier, ReaderConnectionEventType.CLOSED, ReaderConnectionInfoType.INFO_NO_INFO, null);
        }

        @JvmStatic
        public final NetworkConnectionEvent connectionInfo$mobilekeys_android_sdk_release(String identifier, ReaderConnectionInfoType info) {
            Intrinsics.checkParameterIsNotNull(identifier, "identifier");
            Intrinsics.checkParameterIsNotNull(info, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            return new NetworkConnectionEvent(identifier, ReaderConnectionEventType.INFO, info, null);
        }

        @JvmStatic
        public final NetworkConnectionEvent connectionOpened$mobilekeys_android_sdk_release(String identifier) {
            Intrinsics.checkParameterIsNotNull(identifier, "identifier");
            return new NetworkConnectionEvent(identifier, ReaderConnectionEventType.OPENED, ReaderConnectionInfoType.INFO_NO_INFO, null);
        }
    }

    private NetworkConnectionEvent(String str, ReaderConnectionEventType readerConnectionEventType, ReaderConnectionInfoType readerConnectionInfoType) {
        this.identifier = str;
        this.eventType = readerConnectionEventType;
        this.info = readerConnectionInfoType;
    }

    public /* synthetic */ NetworkConnectionEvent(String str, ReaderConnectionEventType readerConnectionEventType, ReaderConnectionInfoType readerConnectionInfoType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, readerConnectionEventType, readerConnectionInfoType);
    }

    public final ReaderConnectionEventType getEventType() {
        return this.eventType;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final ReaderConnectionInfoType getInfo() {
        return this.info;
    }
}
