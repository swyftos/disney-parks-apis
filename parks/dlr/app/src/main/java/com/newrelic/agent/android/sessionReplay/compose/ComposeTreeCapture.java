package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.platform.AndroidComposeView;
import com.newrelic.agent.android.sessionReplay.SessionReplayThingyRecorder;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import g3.f0;
import g3.o;
import g3.v;
import g3.y;
import java.util.ArrayList;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class ComposeTreeCapture {
    private final SessionReplayThingyRecorder recorder;

    public ComposeTreeCapture(SessionReplayThingyRecorder sessionReplayThingyRecorder) {
        this.recorder = sessionReplayThingyRecorder;
    }

    private SessionReplayViewThingyInterface captureChildren(v vVar, float f, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (v vVar2 : vVar.m()) {
            o oVarP = vVar2.p();
            f0<String> f0Var = NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey;
            String str = oVarP.g(f0Var) ? (String) oVarP.j(f0Var) : "";
            boolean zEquals = ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str);
            boolean zEquals2 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str);
            boolean z3 = true;
            boolean z4 = false;
            if (!zEquals) {
                if (zEquals2 && !z) {
                    oVarP.d(f0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                } else if (z) {
                    oVarP.d(f0Var, ComposeSessionReplayConstants.PrivacyTags.MASK);
                } else if (z2) {
                    oVarP.d(f0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                } else {
                    z3 = false;
                }
                z4 = true;
                z3 = false;
            }
            arrayList.add(captureChildren(vVar2, f, z3, z4));
        }
        SessionReplayViewThingyInterface sessionReplayViewThingyInterfaceRecordView = this.recorder.recordView(vVar, f);
        sessionReplayViewThingyInterfaceRecordView.setSubviews(arrayList);
        return sessionReplayViewThingyInterfaceRecordView;
    }

    private boolean shouldRecordView(v vVar) {
        if (vVar == null) {
            return false;
        }
        try {
            j0 layoutNode = ReflectionUtils.getLayoutNode(vVar);
            return layoutNode != null && layoutNode.v();
        } catch (Exception unused) {
            return false;
        }
    }

    public SessionReplayViewThingyInterface captureComposeView(AndroidComposeView androidComposeView) {
        v vVarD;
        if (androidComposeView == null) {
            return null;
        }
        float f = androidComposeView.getResources().getDisplayMetrics().density;
        y semanticsOwner = androidComposeView.getSemanticsOwner();
        if (semanticsOwner == null || (vVarD = semanticsOwner.d()) == null) {
            return null;
        }
        o oVarP = vVarD.p();
        f0<String> f0Var = NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey;
        String str = oVarP.g(f0Var) ? (String) oVarP.j(f0Var) : "";
        return captureChildren(vVarD, f, ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str), ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str));
    }
}
