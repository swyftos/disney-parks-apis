package com.disney.hkdlcore.constants;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlcore/constants/CoreConstant;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "API_WEBC_PREFIX", C4Constants.LogDomain.DEFAULT, CoreConstant.BROADCAST_ACTION_KEY, CoreConstant.BROADCAST_INTENT_FILTER_ACTION, "DEFAULT_API_TIMEOUT_SECONDS", C4Constants.LogDomain.DEFAULT, "DEFAULT_PRODUCT_ORDER_API_VERSION", "DEFAULT_PROFILE_SVC_VERSION", "HOME", "DOWNLOADED_RESOURCES", "BroadcastAction", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CoreConstant {
    public static final int $stable = 0;
    public static final String API_WEBC_PREFIX = "webc/store";
    public static final String BROADCAST_ACTION_KEY = "BROADCAST_ACTION_KEY";
    public static final String BROADCAST_INTENT_FILTER_ACTION = "BROADCAST_INTENT_FILTER_ACTION";
    public static final int DEFAULT_API_TIMEOUT_SECONDS = 30;
    public static final String DEFAULT_PRODUCT_ORDER_API_VERSION = "v1";
    public static final String DEFAULT_PROFILE_SVC_VERSION = "V2";
    public static final String DOWNLOADED_RESOURCES = "downloaded_resources";
    public static final String HOME = "hkdl://home";
    public static final CoreConstant INSTANCE = new CoreConstant();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlcore/constants/CoreConstant$BroadcastAction;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "BROADCAST_BACK_TO_HOME", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum BroadcastAction {
        BROADCAST_BACK_TO_HOME;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<BroadcastAction> getEntries() {
            return $ENTRIES;
        }
    }

    private CoreConstant() {
    }
}
