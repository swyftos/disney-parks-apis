package com.assaabloy.mobilekeys.api.network;

import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class NetworkConnectionEvent {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final ReaderConnectionEventType eventType;

    @NotNull
    private final String identifier;

    @NotNull
    private final ReaderConnectionInfoType info;

    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final NetworkConnectionEvent connectionClosed$mobilekeys_android_sdk_release(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            return new NetworkConnectionEvent(str, ReaderConnectionEventType.CLOSED, ReaderConnectionInfoType.INFO_NO_INFO, null);
        }

        @JvmStatic
        @NotNull
        public final NetworkConnectionEvent connectionInfo$mobilekeys_android_sdk_release(@NotNull String str, @NotNull ReaderConnectionInfoType readerConnectionInfoType) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(readerConnectionInfoType, ResidentOffersDataFactory.EMPTY_STRING);
            return new NetworkConnectionEvent(str, ReaderConnectionEventType.INFO, readerConnectionInfoType, null);
        }

        @JvmStatic
        @NotNull
        public final NetworkConnectionEvent connectionOpened$mobilekeys_android_sdk_release(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            return new NetworkConnectionEvent(str, ReaderConnectionEventType.OPENED, ReaderConnectionInfoType.INFO_NO_INFO, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private NetworkConnectionEvent(String str, ReaderConnectionEventType readerConnectionEventType, ReaderConnectionInfoType readerConnectionInfoType) {
        this.identifier = str;
        this.eventType = readerConnectionEventType;
        this.info = readerConnectionInfoType;
    }

    @NotNull
    public final ReaderConnectionEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final ReaderConnectionInfoType getInfo() {
        return this.info;
    }

    public /* synthetic */ NetworkConnectionEvent(String str, ReaderConnectionEventType readerConnectionEventType, ReaderConnectionInfoType readerConnectionInfoType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, readerConnectionEventType, readerConnectionInfoType);
    }
}
