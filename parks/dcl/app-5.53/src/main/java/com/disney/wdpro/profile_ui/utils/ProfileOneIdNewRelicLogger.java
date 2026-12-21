package com.disney.wdpro.profile_ui.utils;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.CrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewRelicLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileOneIdNewRelicLogger;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "authzClientId", "", "(Lcom/disney/wdpro/analytics/CrashHelper;Ljava/lang/String;)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileOneIdNewRelicLogger extends NewRelicLogger {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileOneIdNewRelicLogger(CrashHelper crashHelper, String str) {
        super(NewRelicLogger.EventType.ProfileOneId, crashHelper, str);
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(str, "authzClientId");
    }
}
