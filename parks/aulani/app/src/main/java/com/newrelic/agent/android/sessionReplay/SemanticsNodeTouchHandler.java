package com.newrelic.agent.android.sessionReplay;

import android.util.Log;
import android.view.View;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsNode;
import com.newrelic.agent.android.sessionReplay.compose.ComposePrivacyUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class SemanticsNodeTouchHandler {
    private static final int MASKED_TOUCH_ID = 0;
    private static final String TAG = "SemanticsNodeTouchHandler";
    private final SessionReplayConfiguration sessionReplayConfiguration;

    public SemanticsNodeTouchHandler(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    public Object getComposeSemanticsNode(View view, int i, int i2) {
        if (view != null && view.getParent() != null) {
            try {
                if (view instanceof AndroidComposeView) {
                    return findNodeAtPosition(((AndroidComposeView) view).getSemanticsOwner().getUnmergedRootSemanticsNode(), i, i2);
                }
                if (view.getParent() instanceof AndroidComposeView) {
                    return findNodeAtPosition(view.getParent().getSemanticsOwner().getUnmergedRootSemanticsNode(), i, i2);
                }
                return null;
            } catch (Exception e) {
                Log.w(TAG, "Failed to access Compose SemanticsNode", e);
            }
        }
        return null;
    }

    public Object findNodeAtPosition(SemanticsNode semanticsNode, int i, int i2) {
        Rect boundsInRoot;
        if (semanticsNode == null || (boundsInRoot = semanticsNode.getBoundsInRoot()) == null || !isNodeContainsPoint(boundsInRoot, i, i2)) {
            return null;
        }
        List children = semanticsNode.getChildren();
        if (!children.isEmpty()) {
            Iterator it = children.iterator();
            while (it.hasNext()) {
                Object objFindNodeAtPosition = findNodeAtPosition((SemanticsNode) it.next(), i, i2);
                if (objFindNodeAtPosition != null) {
                    return objFindNodeAtPosition;
                }
            }
        }
        return semanticsNode;
    }

    public int getSemanticsNodeStableId(SemanticsNode semanticsNode) {
        if (semanticsNode == null) {
            return -1;
        }
        if (shouldMaskTouch(semanticsNode)) {
            Log.d(TAG, "Touch masked for node: " + semanticsNode.getId());
            return 0;
        }
        return semanticsNode.getId();
    }

    private boolean shouldMaskTouch(SemanticsNode semanticsNode) {
        if (this.sessionReplayConfiguration.isMaskAllUserTouches()) {
            return true;
        }
        return ComposeSessionReplayConstants.Modes.CUSTOM.equals(this.sessionReplayConfiguration.getMode()) && ComposeSessionReplayConstants.PrivacyTags.MASK.equals(ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(semanticsNode));
    }

    private boolean isNodeContainsPoint(Rect rect, int i, int i2) {
        float f = i;
        if (f < rect.getLeft() || f > rect.getRight()) {
            return false;
        }
        float f2 = i2;
        return f2 >= rect.getTop() && f2 <= rect.getBottom();
    }
}
