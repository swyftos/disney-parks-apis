package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SessionReplayViewThingy implements SessionReplayViewThingyInterface {
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    ViewDetails viewDetails;

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return true;
    }

    public SessionReplayViewThingy(ViewDetails viewDetails) {
        this.viewDetails = viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateCssDescription() {
        return this.viewDetails.generateCssDescription();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        return this.viewDetails.generateInlineCSS();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCSSSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayViewThingy)) {
            return null;
        }
        HashMap map = new HashMap();
        if (!this.viewDetails.frame.equals(sessionReplayViewThingyInterface.getViewDetails().frame)) {
            map.put("left", sessionReplayViewThingyInterface.getViewDetails().frame.left + "px");
            map.put("top", sessionReplayViewThingyInterface.getViewDetails().frame.top + "px");
            map.put("width", sessionReplayViewThingyInterface.getViewDetails().frame.width() + "px");
            map.put("height", sessionReplayViewThingyInterface.getViewDetails().frame.height() + "px");
        }
        if (!this.viewDetails.backgroundColor.equals(sessionReplayViewThingyInterface.getViewDetails().backgroundColor)) {
            map.put("background-color", sessionReplayViewThingyInterface.getViewDetails().backgroundColor);
        }
        Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
        attributes.setMetadata(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        rRWebElementNodeGenerateRRWebNode.attributes.metadata.put("style", generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }
}
