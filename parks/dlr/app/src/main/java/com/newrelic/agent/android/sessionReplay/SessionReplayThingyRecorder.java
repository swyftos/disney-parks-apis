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
import g3.a0;
import g3.v;
import z2.j0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
        g3.o oVarP = vVar.p();
        a0 a0Var = a0.a;
        if (oVarP.g(a0Var.g())) {
            return new ComposeEditTextThingy(composeViewDetails, vVar, this.agentConfiguration);
        }
        if (vVar.p().g(a0Var.J())) {
            return new ComposeTextViewThingy(composeViewDetails, vVar, this.agentConfiguration);
        }
        if (vVar.p().g(a0Var.D())) {
            String string = ((g3.j) vVar.p().j(a0Var.D())).toString();
            string.getClass();
            if (string.equals("Image")) {
                return new ComposeImageThingy(composeViewDetails, vVar, this.agentConfiguration);
            }
        }
        return new SessionReplayComposeViewThingy(composeViewDetails, vVar, this.agentConfiguration);
    }
}
