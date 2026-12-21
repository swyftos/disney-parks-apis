package com.newrelic.agent.android.sessionReplay;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.newrelic.agent.android.AgentConfiguration;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayThingyRecorder {
    private static String SessionReplayKey = "NewRelicSessionReplayKey";
    private AgentConfiguration agentConfiguration;
    private float density;

    public SessionReplayThingyRecorder(float f, AgentConfiguration agentConfiguration) {
        this.density = f;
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
        if (view instanceof TextView) {
            return new SessionReplayTextViewThingy(viewDetails, (TextView) view, this.agentConfiguration);
        }
        return new SessionReplayViewThingy(viewDetails);
    }
}
