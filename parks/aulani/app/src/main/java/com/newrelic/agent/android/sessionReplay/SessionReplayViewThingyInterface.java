package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface SessionReplayViewThingyInterface {
    boolean equals(Object obj);

    List<RRWebMutationData.AddRecord> generateAdditionNodes(int i);

    String generateCssDescription();

    List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface);

    String generateInlineCss();

    RRWebElementNode generateRRWebNode();

    String getCssSelector();

    int getParentViewId();

    List<? extends SessionReplayViewThingyInterface> getSubviews();

    Object getViewDetails();

    int getViewId();

    boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface);

    int hashCode();

    void setSubviews(List<? extends SessionReplayViewThingyInterface> list);

    boolean shouldRecordSubviews();
}
