package com.newrelic.agent.android.sessionReplay;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeEditTextThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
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
        if (view instanceof TextView) {
            return new SessionReplayTextViewThingy(viewDetails, (TextView) view, this.agentConfiguration);
        }
        return new SessionReplayViewThingy(viewDetails);
    }

    public SessionReplayViewThingyInterface recordView(SemanticsNode semanticsNode, float f) {
        LayoutNode layoutNode = ReflectionUtils.getLayoutNode(semanticsNode);
        if (layoutNode.getInteropView() != null) {
            return recordView(layoutNode.getInteropView());
        }
        ComposeViewDetails composeViewDetails = new ComposeViewDetails(semanticsNode, f);
        if (semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getEditableText())) {
            return new ComposeEditTextThingy(composeViewDetails, semanticsNode, this.agentConfiguration);
        }
        if (semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getText())) {
            return new ComposeTextViewThingy(composeViewDetails, semanticsNode, this.agentConfiguration);
        }
        if (semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getRole())) {
            String string = ((Role) semanticsNode.getConfig().get(SemanticsProperties.INSTANCE.getRole())).toString();
            string.hashCode();
            if (string.equals("Image")) {
                return new ComposeImageThingy(composeViewDetails, semanticsNode, this.agentConfiguration);
            }
        }
        return new SessionReplayComposeViewThingy(composeViewDetails, semanticsNode, this.agentConfiguration);
    }
}
