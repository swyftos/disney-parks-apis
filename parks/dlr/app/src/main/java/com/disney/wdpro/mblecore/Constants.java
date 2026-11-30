package com.disney.wdpro.mblecore;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mblecore/Constants;", "", "<init>", "()V", Constants.MBLE_LOG_ACTION, "", Constants.MBLE_LOG_EXTRA_MSG, "MBLE_REQUEST_CODE_DEFAULT", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Constants {

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String MBLE_LOG_ACTION = "MBLE_LOG_ACTION";

    @NotNull
    public static final String MBLE_LOG_EXTRA_MSG = "MBLE_LOG_EXTRA_MSG";
    public static final int MBLE_REQUEST_CODE_DEFAULT = -1;

    private Constants() {
    }
}
