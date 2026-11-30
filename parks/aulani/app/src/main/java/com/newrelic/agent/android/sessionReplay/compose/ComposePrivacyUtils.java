package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.media3.container.NalUnitUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposePrivacyUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposePrivacyUtils;", "", "()V", "getEffectivePrivacyTag", "", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class ComposePrivacyUtils {
    public static final int $stable = 0;
    public static final ComposePrivacyUtils INSTANCE = new ComposePrivacyUtils();

    private ComposePrivacyUtils() {
    }

    public final String getEffectivePrivacyTag(SemanticsNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        String str = (String) SemanticsConfigurationKt.getOrNull(node.getConfig(), NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey);
        String str2 = str;
        return (str2 == null || str2.length() == 0) ? "" : str;
    }
}
