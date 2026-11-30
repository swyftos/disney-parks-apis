package com.disney.wdpro.hawkeye.headless.agt;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "EXPECTING_PV_PACKET", "EXPECTING_DEVICE_INFO_QUERY", "EXPECTING_DEVICE_FEATURE_QUERY", "EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY", "EXPECT_CENTRAL_INFORMATION_QUERY", "HANDSHAKE_FAILURE", "READY", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c {
    EXPECTING_PV_PACKET,
    EXPECTING_DEVICE_INFO_QUERY,
    EXPECTING_DEVICE_FEATURE_QUERY,
    EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY,
    EXPECT_CENTRAL_INFORMATION_QUERY,
    HANDSHAKE_FAILURE,
    READY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }
}
