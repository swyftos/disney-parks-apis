package com.disney.wdpro.ma.support.couchbase.plan_data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataConstants;", "", "<init>", "()V", "DEFAULT_EXP_CONTENT_ID_WDW", "", "DEFAULT_EXP_CONTENT_ID_DLR", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPlanDataConstants {

    @NotNull
    public static final String DEFAULT_EXP_CONTENT_ID_DLR = "dlr.exp.1_0.en_us.";

    @NotNull
    public static final String DEFAULT_EXP_CONTENT_ID_WDW = "wdw.exp.1_0.en_us.";

    @NotNull
    public static final MAPlanDataConstants INSTANCE = new MAPlanDataConstants();

    private MAPlanDataConstants() {
    }
}
