package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface SessionReplayViewThingyInterface {
    boolean equals(Object obj);

    List<RRWebMutationData.AddRecord> generateAdditionNodes(int i);

    String generateCssDescription();

    List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface);

    String generateInlineCss();

    RRWebElementNode generateRRWebNode();

    String getCssSelector();

    List<? extends SessionReplayViewThingyInterface> getSubviews();

    ViewDetails getViewDetails();

    int getViewId();

    int hashCode();

    void setSubviews(List<? extends SessionReplayViewThingyInterface> list);

    boolean shouldRecordSubviews();
}
