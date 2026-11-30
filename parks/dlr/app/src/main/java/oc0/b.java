package oc0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.sdkinternal.i;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class b {
    private static final GmsLogger b = new GmsLogger("ModelFileHelper", "");
    public static final String c = String.format("com.google.mlkit.%s.models", "translate");
    public static final String d = String.format("com.google.mlkit.%s.models", ComposeSessionReplayConstants.Modes.CUSTOM);
    static final String e = String.format("com.google.mlkit.%s.models", "base");
    private final i a;

    public b(i iVar) {
        this.a = iVar;
    }
}
