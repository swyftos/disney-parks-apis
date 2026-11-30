package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.platform.AndroidComposeView;
import com.newrelic.agent.android.sessionReplay.SessionReplayThingyRecorder;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import d3.e0;
import d3.o;
import d3.v;
import d3.y;
import java.util.ArrayList;
import w2.j0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class ComposeTreeCapture {
    private final SessionReplayThingyRecorder recorder;

    public ComposeTreeCapture(SessionReplayThingyRecorder sessionReplayThingyRecorder) {
        this.recorder = sessionReplayThingyRecorder;
    }

    private SessionReplayViewThingyInterface captureChildren(v vVar, float f, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (v vVar2 : vVar.m()) {
            o oVarP = vVar2.p();
            e0<String> e0Var = NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey;
            String str = oVarP.f(e0Var) ? (String) oVarP.i(e0Var) : "";
            boolean zEquals = ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str);
            boolean zEquals2 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str);
            boolean z3 = true;
            boolean z4 = false;
            if (!zEquals) {
                if (zEquals2 && !z) {
                    oVarP.c(e0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                } else if (z) {
                    oVarP.c(e0Var, ComposeSessionReplayConstants.PrivacyTags.MASK);
                } else if (z2) {
                    oVarP.c(e0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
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
            return layoutNode != null && layoutNode.u();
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
        e0<String> e0Var = NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey;
        String str = oVarP.f(e0Var) ? (String) oVarP.i(e0Var) : "";
        return captureChildren(vVarD, f, ComposeSessionReplayConstants.PrivacyTags.MASK.equals(str), ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(str));
    }
}
