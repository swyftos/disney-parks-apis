package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwner;
import com.newrelic.agent.android.sessionReplay.SessionReplayThingyRecorder;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ComposeTreeCapture {
    private final SessionReplayThingyRecorder recorder;

    public ComposeTreeCapture(SessionReplayThingyRecorder sessionReplayThingyRecorder) {
        this.recorder = sessionReplayThingyRecorder;
    }

    public SessionReplayViewThingyInterface captureComposeView(AndroidComposeView androidComposeView) {
        SemanticsNode unmergedRootSemanticsNode;
        if (androidComposeView == null) {
            return null;
        }
        float f = androidComposeView.getResources().getDisplayMetrics().density;
        SemanticsOwner semanticsOwner = androidComposeView.getSemanticsOwner();
        if (semanticsOwner == null || (unmergedRootSemanticsNode = semanticsOwner.getUnmergedRootSemanticsNode()) == null) {
            return null;
        }
        SemanticsConfiguration config = unmergedRootSemanticsNode.getConfig();
        String str = config.contains(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey) ? (String) config.get(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey) : "";
        return captureChildren(unmergedRootSemanticsNode, f, ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str), ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str));
    }

    private SessionReplayViewThingyInterface captureChildren(SemanticsNode semanticsNode, float f, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (SemanticsNode semanticsNode2 : semanticsNode.getChildren()) {
            SemanticsConfiguration config = semanticsNode2.getConfig();
            String str = config.contains(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey) ? (String) config.get(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey) : "";
            boolean zEquals = ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str);
            boolean zEquals2 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str);
            boolean z3 = true;
            boolean z4 = false;
            if (!zEquals) {
                if (zEquals2 && !z) {
                    config.set(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                } else if (z) {
                    config.set(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey, ComposeSessionReplayConstants.PrivacyTags.MASK);
                } else if (z2) {
                    config.set(NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                } else {
                    z3 = false;
                }
                z4 = true;
                z3 = false;
            }
            arrayList.add(captureChildren(semanticsNode2, f, z3, z4));
        }
        SessionReplayViewThingyInterface sessionReplayViewThingyInterfaceRecordView = this.recorder.recordView(semanticsNode, f);
        sessionReplayViewThingyInterfaceRecordView.setSubviews(arrayList);
        return sessionReplayViewThingyInterfaceRecordView;
    }

    private boolean shouldRecordView(SemanticsNode semanticsNode) {
        if (semanticsNode == null) {
            return false;
        }
        try {
            LayoutNode layoutNode = ReflectionUtils.getLayoutNode(semanticsNode);
            return layoutNode != null && layoutNode.isPlaced();
        } catch (Exception unused) {
            return false;
        }
    }
}
