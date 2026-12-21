package com.newrelic.agent.android.sessionReplay;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.widget.EditText;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayEditTextThingy extends SessionReplayTextViewThingy implements SessionReplayViewThingyInterface {
    private String hint;
    public boolean shouldRecordSubviews;
    private List<? extends SessionReplayViewThingyInterface> subviews;
    private ViewDetails viewDetails;

    public SessionReplayEditTextThingy(ViewDetails viewDetails, EditText editText, AgentConfiguration agentConfiguration) {
        super(viewDetails, editText, agentConfiguration);
        this.subviews = new ArrayList();
        this.shouldRecordSubviews = false;
        this.viewDetails = viewDetails;
        this.hint = getMaskedTextIfNeeded(editText, editText.getHint() != null ? editText.getHint().toString() : "", editText.getInputType() != 0 ? this.sessionReplayConfiguration.isMaskUserInputText() : this.sessionReplayConfiguration.isMaskApplicationText());
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @SuppressLint({"DefaultLocale"})
    public String generateCssDescription() {
        return new StringBuilder(super.generateCssDescription()).toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        return super.generateInlineCss();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        RRWebTextNode rRWebTextNode;
        if (super.getLabelText().isEmpty() && !this.hint.isEmpty()) {
            rRWebTextNode = new RRWebTextNode(this.hint, Boolean.FALSE, NewRelicIdGenerator.generateId());
        } else {
            rRWebTextNode = new RRWebTextNode(super.getLabelText(), Boolean.FALSE, NewRelicIdGenerator.generateId());
        }
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.setType("text");
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, Collections.singletonList(rRWebTextNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayEditTextThingy)) {
            return null;
        }
        HashMap map = new HashMap();
        if (!this.viewDetails.frame.equals(sessionReplayViewThingyInterface.getViewDetails().frame)) {
            map.put("left", sessionReplayViewThingyInterface.getViewDetails().frame.left + "px");
            map.put("top", sessionReplayViewThingyInterface.getViewDetails().frame.top + "px");
            map.put(OTUXParamsKeys.OT_UX_WIDTH, sessionReplayViewThingyInterface.getViewDetails().frame.width() + "px");
            map.put(OTUXParamsKeys.OT_UX_HEIGHT, sessionReplayViewThingyInterface.getViewDetails().frame.height() + "px");
            map.put("line-height", sessionReplayViewThingyInterface.getViewDetails().frame.height() + "px");
        }
        if (this.viewDetails.backgroundColor != null && sessionReplayViewThingyInterface.getViewDetails().backgroundColor != null) {
            if (!this.viewDetails.backgroundColor.equals(sessionReplayViewThingyInterface.getViewDetails().backgroundColor)) {
                map.put("background-color", sessionReplayViewThingyInterface.getViewDetails().backgroundColor);
            }
        } else if (sessionReplayViewThingyInterface.getViewDetails().backgroundColor != null) {
            map.put("background-color", sessionReplayViewThingyInterface.getViewDetails().backgroundColor);
        }
        if (super.getTextColor() != null) {
            SessionReplayTextViewThingy sessionReplayTextViewThingy = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
            if (sessionReplayTextViewThingy.getTextColor() != null) {
                String textColor = sessionReplayTextViewThingy.getTextColor();
                if (!super.getTextColor().equals(textColor)) {
                    map.put("color", textColor);
                }
            }
        }
        Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
        attributes.setMetadata(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        SessionReplayTextViewThingy sessionReplayTextViewThingy2 = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
        if (!super.getLabelText().equals(sessionReplayTextViewThingy2.getLabelText())) {
            arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, sessionReplayTextViewThingy2.getLabelText()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    private String getFontFamily(Typeface typeface) {
        if (typeface.equals(Typeface.DEFAULT)) {
            return "roboto, sans-serif";
        }
        if (typeface.equals(Typeface.DEFAULT_BOLD)) {
            return "sans-serif-bold";
        }
        if (typeface.equals(Typeface.MONOSPACE)) {
            return "monospace";
        }
        if (typeface.equals(Typeface.SANS_SERIF)) {
            return "sans-serif";
        }
        return typeface.equals(Typeface.SERIF) ? "serif" : "roboto, sans-serif";
    }
}
