package com.disney.wdpro.support.linking;

import com.disney.wdpro.support.ftue.FtueActionHelper;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkingHubTabType.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/linking/LinkingHubTabType;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CAMERA_VIEW", "SCAN_VIEW", "MANUAL_ENTRY_VIEW", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum LinkingHubTabType {
    CAMERA_VIEW(FtueActionHelper.CAMERA_REGEX),
    SCAN_VIEW("scan"),
    MANUAL_ENTRY_VIEW("manual_entry");

    private final String key;

    LinkingHubTabType(String str) {
        this.key = str;
    }

    public final String getKey() {
        return this.key;
    }
}
