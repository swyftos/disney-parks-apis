package com.newrelic.agent.android.sessionReplay.compose;

import d3.p;
import d3.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposePrivacyUtils;", "", "<init>", "()V", "Ld3/v;", "node", "", "getEffectivePrivacyTag", "(Ld3/v;)Ljava/lang/String;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ComposePrivacyUtils {
    public static final int $stable = 0;
    public static final ComposePrivacyUtils INSTANCE = new ComposePrivacyUtils();

    private ComposePrivacyUtils() {
    }

    public final String getEffectivePrivacyTag(v node) {
        Intrinsics.checkNotNullParameter(node, "node");
        String str = (String) p.a(node.p(), NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey);
        return (str == null || str.length() == 0) ? "" : str;
    }
}
