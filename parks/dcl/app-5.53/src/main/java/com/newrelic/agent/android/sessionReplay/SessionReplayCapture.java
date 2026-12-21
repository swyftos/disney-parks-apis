package com.newrelic.agent.android.sessionReplay;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayCapture {
    private SessionReplayThingyRecorder recorder;

    public SessionReplayViewThingyInterface capture(View view, AgentConfiguration agentConfiguration) {
        this.recorder = new SessionReplayThingyRecorder(view.getResources().getDisplayMetrics().density, agentConfiguration);
        return recursivelyCapture(view, false, false);
    }

    private SessionReplayViewThingyInterface recursivelyCapture(View view, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if (shouldRecordView(childAt)) {
                    boolean z3 = true;
                    boolean z4 = (childAt.getTag(R.id.newrelic_privacy) != null && childAt.getTag(R.id.newrelic_privacy).equals("nr-mask")) || (childAt.getTag() != null && childAt.getTag().equals("nr-mask"));
                    if ((childAt.getTag(R.id.newrelic_privacy) == null || !childAt.getTag(R.id.newrelic_privacy).equals("nr-unmask")) && (childAt.getTag() == null || !childAt.getTag().equals("nr-unmask"))) {
                        z3 = false;
                    }
                    if (z && !z3) {
                        childAt.setTag(R.id.newrelic_privacy, "nr-mask");
                    }
                    if (z2 && !z4) {
                        childAt.setTag(R.id.newrelic_privacy, "nr-unmask");
                    }
                    arrayList.add(recursivelyCapture(viewGroup.getChildAt(i), z4, z3));
                }
                i++;
            }
        }
        SessionReplayViewThingyInterface sessionReplayViewThingyInterfaceRecordView = this.recorder.recordView(view);
        sessionReplayViewThingyInterfaceRecordView.setSubviews(arrayList);
        return sessionReplayViewThingyInterfaceRecordView;
    }

    private boolean shouldRecordView(View view) {
        return view.getGlobalVisibleRect(new Rect(), new Point()) && view.getVisibility() == 0 && view.getAlpha() > 0.0f;
    }
}
