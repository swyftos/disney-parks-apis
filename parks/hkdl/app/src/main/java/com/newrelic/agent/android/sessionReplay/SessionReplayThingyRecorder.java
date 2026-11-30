package com.newrelic.agent.android.sessionReplay;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeEditTextThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import d3.a0;
import d3.v;
import w2.j0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SessionReplayThingyRecorder {
    private final AgentConfiguration agentConfiguration;

    public SessionReplayThingyRecorder(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
    }

    public SessionReplayViewThingyInterface recordView(View view) {
        ViewDetails viewDetails = new ViewDetails(view);
        if (view instanceof EditText) {
            return new SessionReplayEditTextThingy(viewDetails, (EditText) view, this.agentConfiguration);
        }
        if (view instanceof ImageView) {
            return new SessionReplayImageViewThingy(viewDetails, (ImageView) view, this.agentConfiguration);
        }
        return view instanceof TextView ? new SessionReplayTextViewThingy(viewDetails, (TextView) view, this.agentConfiguration) : new SessionReplayViewThingy(viewDetails);
    }

    public SessionReplayViewThingyInterface recordView(v vVar, float f) {
        j0 layoutNode = ReflectionUtils.getLayoutNode(vVar);
        if (layoutNode.Z() != null) {
            return recordView(layoutNode.Z());
        }
        ComposeViewDetails composeViewDetails = new ComposeViewDetails(vVar, f);
        d3.o oVarP = vVar.p();
        a0 a0Var = a0.a;
        if (oVarP.f(a0Var.g())) {
            return new ComposeEditTextThingy(composeViewDetails, vVar, this.agentConfiguration);
        }
        if (vVar.p().f(a0Var.J())) {
            return new ComposeTextViewThingy(composeViewDetails, vVar, this.agentConfiguration);
        }
        if (vVar.p().f(a0Var.D())) {
            String string = ((d3.j) vVar.p().i(a0Var.D())).toString();
            string.getClass();
            if (string.equals("Image")) {
                return new ComposeImageThingy(composeViewDetails, vVar, this.agentConfiguration);
            }
        }
        return new SessionReplayComposeViewThingy(composeViewDetails, vVar, this.agentConfiguration);
    }
}
