package com.newrelic.agent.android.sessionReplay;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeTreeCapture;
import com.newrelic.agent.android.util.ComposeChecker;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SessionReplayCapture {
    private ComposeTreeCapture composeTreeCapture;
    private SessionReplayThingyRecorder recorder;

    public SessionReplayCapture(AgentConfiguration agentConfiguration) {
        SessionReplayThingyRecorder sessionReplayThingyRecorder = new SessionReplayThingyRecorder(agentConfiguration);
        this.recorder = sessionReplayThingyRecorder;
        this.composeTreeCapture = new ComposeTreeCapture(sessionReplayThingyRecorder);
    }

    private SessionReplayViewThingyInterface recursivelyCapture(View view, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            if (!ComposeChecker.isComposeUsed(view.getContext()) || !(view instanceof AndroidComposeView)) {
                int i = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (i >= viewGroup.getChildCount()) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null && shouldRecordView(childAt)) {
                        Object tag = childAt.getTag(R.id.newrelic_privacy);
                        Object tag2 = childAt.getTag();
                        boolean z3 = true;
                        boolean z4 = (tag != null && ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag)) || (tag2 != null && ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag2));
                        if ((tag == null || !ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag)) && (tag2 == null || !ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag2))) {
                            z3 = false;
                        }
                        if (z && !z3) {
                            childAt.setTag(R.id.newrelic_privacy, ComposeSessionReplayConstants.PrivacyTags.MASK);
                        }
                        if (z2 && !z4) {
                            childAt.setTag(R.id.newrelic_privacy, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                        }
                        arrayList.add(recursivelyCapture(viewGroup.getChildAt(i), z4, z3));
                    }
                    i++;
                }
            } else {
                return this.composeTreeCapture.captureComposeView((AndroidComposeView) view);
            }
        }
        SessionReplayViewThingyInterface sessionReplayViewThingyInterfaceRecordView = this.recorder.recordView(view);
        sessionReplayViewThingyInterfaceRecordView.setSubviews(arrayList);
        return sessionReplayViewThingyInterfaceRecordView;
    }

    private boolean shouldRecordView(View view) {
        return view.getGlobalVisibleRect(new Rect(), new Point()) && view.getVisibility() == 0 && view.getAlpha() > 0.0f;
    }

    public SessionReplayViewThingyInterface capture(View view, AgentConfiguration agentConfiguration) {
        return recursivelyCapture(view, false, false);
    }
}
