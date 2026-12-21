package com.disney.cruise.disneycruise.utils;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.threatmetrix.TrustDefender.Config;
import com.threatmetrix.TrustDefender.EndNotifier;
import com.threatmetrix.TrustDefender.Profile;
import com.threatmetrix.TrustDefender.ProfilingOptions;
import com.threatmetrix.TrustDefender.TrustDefender;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrustDefenderHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/TrustDefenderHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "init", "", "doProfile", "profilingOptions", "", "", "sessionId", "CompletionNotifier", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TrustDefenderHelper {
    private final Context context;

    /* JADX INFO: compiled from: TrustDefenderHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007R\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/TrustDefenderHelper$CompletionNotifier;", "Lcom/threatmetrix/TrustDefender/EndNotifier;", "<init>", "()V", "complete", "", "result", "Lcom/threatmetrix/TrustDefender/Profile$Result;", "Lcom/threatmetrix/TrustDefender/Profile;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class CompletionNotifier implements EndNotifier {
        public void complete(Profile.Result result) {
            Intrinsics.checkNotNullParameter(result, "result");
        }
    }

    public TrustDefenderHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void init() {
        Config context = new Config().setOrgId("s5ai0yv2").setFPServer("fp.disney.go.com").setContext(this.context);
        Intrinsics.checkNotNullExpressionValue(context, "setContext(...)");
        TrustDefender.getInstance().init(context);
    }

    public final void doProfile(List<String> profilingOptions, String sessionId) {
        Intrinsics.checkNotNullParameter(profilingOptions, "profilingOptions");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ProfilingOptions sessionID = new ProfilingOptions().setCustomAttributes(profilingOptions).setSessionID(sessionId);
        Intrinsics.checkNotNullExpressionValue(sessionID, "setSessionID(...)");
        TrustDefender.getInstance().doProfileRequest(sessionID, new CompletionNotifier());
    }
}
