package com.newrelic.agent.android.sessionReplay;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import com.newrelic.agent.android.sessionReplay.compose.ComposePrivacyUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import d3.v;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SemanticsNodeTouchHandler {
    private static final int MASKED_TOUCH_ID = 0;
    private static final String TAG = "SemanticsNodeTouchHandler";
    private final SessionReplayConfiguration sessionReplayConfiguration;

    public SemanticsNodeTouchHandler(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    private boolean isNodeContainsPoint(e2.g gVar, int i, int i2) {
        float f = i;
        if (f < gVar.i() || f > gVar.j()) {
            return false;
        }
        float f2 = i2;
        return f2 >= gVar.l() && f2 <= gVar.e();
    }

    private boolean shouldMaskTouch(v vVar) {
        if (this.sessionReplayConfiguration.isMaskAllUserTouches()) {
            return true;
        }
        return ComposeSessionReplayConstants.Modes.CUSTOM.equals(this.sessionReplayConfiguration.getMode()) && ComposeSessionReplayConstants.PrivacyTags.MASK.equals(ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(vVar));
    }

    public Object findNodeAtPosition(v vVar, int i, int i2) {
        e2.g gVarK;
        if (vVar == null || (gVarK = vVar.k()) == null || !isNodeContainsPoint(gVarK, i, i2)) {
            return null;
        }
        List listM = vVar.m();
        if (!listM.isEmpty()) {
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                Object objFindNodeAtPosition = findNodeAtPosition((v) it.next(), i, i2);
                if (objFindNodeAtPosition != null) {
                    return objFindNodeAtPosition;
                }
            }
        }
        return vVar;
    }

    public Object getComposeSemanticsNode(View view, int i, int i2) {
        if (view != null && view.getParent() != null) {
            try {
                if (view instanceof AndroidComposeView) {
                    return findNodeAtPosition(((AndroidComposeView) view).getSemanticsOwner().d(), i, i2);
                }
                if (view.getParent() instanceof AndroidComposeView) {
                    return findNodeAtPosition(view.getParent().getSemanticsOwner().d(), i, i2);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public int getSemanticsNodeStableId(v vVar) {
        if (vVar == null) {
            return -1;
        }
        if (!shouldMaskTouch(vVar)) {
            return vVar.q();
        }
        vVar.q();
        return 0;
    }
}
