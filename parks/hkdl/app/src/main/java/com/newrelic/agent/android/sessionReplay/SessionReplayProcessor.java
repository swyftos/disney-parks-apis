package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.Data;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebIncrementalEvent;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.InitialOffset;
import com.newrelic.agent.android.sessionReplay.models.Node;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebFullSnapshotEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebMetaEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SessionReplayProcessor {
    public static int RRWEB_TYPE_FULL_SNAPSHOT = 2;
    public static int RRWEB_TYPE_INCREMENTAL_SNAPSHOT = 3;
    private SessionReplayFrame lastFrame;

    private void addFullFrameSnapshot(ArrayList<RRWebEvent> arrayList, SessionReplayFrame sessionReplayFrame) {
        arrayList.add(createMetaEvent(sessionReplayFrame));
        arrayList.add(processFullFrame(sessionReplayFrame));
    }

    private List<SessionReplayViewThingyInterface> flattenTree(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(sessionReplayViewThingyInterface);
        while (!arrayList2.isEmpty()) {
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 = (SessionReplayViewThingyInterface) arrayList2.remove(arrayList2.size() - 1);
            arrayList.add(sessionReplayViewThingyInterface2);
            arrayList2.addAll(sessionReplayViewThingyInterface2.getSubviews());
        }
        return arrayList;
    }

    private RRWebIncrementalEvent processIncrementalFrame(SessionReplayFrame sessionReplayFrame, SessionReplayFrame sessionReplayFrame2) {
        List<SessionReplayViewThingyInterface> listFlattenTree = flattenTree(sessionReplayFrame.rootThingy);
        ExperimentalDiffGenerator.DiffResult diffResultFindAddedAndRemovedItems = ExperimentalDiffGenerator.findAddedAndRemovedItems(listFlattenTree, flattenTree(sessionReplayFrame2.rootThingy));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface : diffResultFindAddedAndRemovedItems.getAddedItems()) {
            arrayList.addAll(sessionReplayViewThingyInterface.generateAdditionNodes(sessionReplayViewThingyInterface.getParentViewId()));
        }
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface2 : diffResultFindAddedAndRemovedItems.getRemovedItems()) {
            arrayList2.add(new RRWebMutationData.RemoveRecord(sessionReplayViewThingyInterface2.getParentViewId(), sessionReplayViewThingyInterface2.getViewId()));
        }
        HashMap map = new HashMap();
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface3 : listFlattenTree) {
            map.put(Integer.valueOf(sessionReplayViewThingyInterface3.getViewId()), sessionReplayViewThingyInterface3);
        }
        for (SessionReplayViewThingyInterface sessionReplayViewThingyInterface4 : diffResultFindAddedAndRemovedItems.getUpdatedItems()) {
            SessionReplayViewThingyInterface sessionReplayViewThingyInterface5 = (SessionReplayViewThingyInterface) map.get(Integer.valueOf(sessionReplayViewThingyInterface4.getViewId()));
            if (sessionReplayViewThingyInterface5 != null) {
                for (MutationRecord mutationRecord : sessionReplayViewThingyInterface5.generateDifferences(sessionReplayViewThingyInterface4)) {
                    if (mutationRecord instanceof RRWebMutationData.TextRecord) {
                        arrayList3.add((RRWebMutationData.TextRecord) mutationRecord);
                    } else if (mutationRecord instanceof RRWebMutationData.AttributeRecord) {
                        arrayList4.add((RRWebMutationData.AttributeRecord) mutationRecord);
                    }
                }
            }
        }
        RRWebMutationData rRWebMutationData = new RRWebMutationData();
        rRWebMutationData.adds = arrayList;
        rRWebMutationData.removes = arrayList2;
        rRWebMutationData.texts = arrayList3;
        rRWebMutationData.attributes = arrayList4;
        return new RRWebIncrementalEvent(sessionReplayFrame2.timestamp, rRWebMutationData);
    }

    private RRWebNode recursivelyProcessThingy(SessionReplayViewThingyInterface sessionReplayViewThingyInterface, StringBuilder sb) {
        sb.append(sessionReplayViewThingyInterface.generateCssDescription());
        sb.append(" }");
        ArrayList arrayList = new ArrayList();
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = sessionReplayViewThingyInterface.generateRRWebNode();
        Iterator<? extends SessionReplayViewThingyInterface> it = sessionReplayViewThingyInterface.getSubviews().iterator();
        while (it.hasNext()) {
            arrayList.add(recursivelyProcessThingy(it.next(), sb));
        }
        rRWebElementNodeGenerateRRWebNode.childNodes.addAll(arrayList);
        return rRWebElementNodeGenerateRRWebNode;
    }

    RRWebMetaEvent createMetaEvent(SessionReplayFrame sessionReplayFrame) {
        return new RRWebMetaEvent(new RRWebMetaEvent.RRWebMetaEventData("https://newrelic.com", sessionReplayFrame.width, sessionReplayFrame.height), sessionReplayFrame.timestamp);
    }

    public void onNewScreen() {
        this.lastFrame = null;
    }

    public List<RRWebEvent> processFrames(List<SessionReplayFrame> list, boolean z) {
        ArrayList<RRWebEvent> arrayList = new ArrayList<>();
        for (SessionReplayFrame sessionReplayFrame : list) {
            if (z || this.lastFrame == null) {
                addFullFrameSnapshot(arrayList, sessionReplayFrame);
            } else if (sessionReplayFrame.rootThingy.getViewId() == this.lastFrame.rootThingy.getViewId()) {
                arrayList.add(processIncrementalFrame(this.lastFrame, sessionReplayFrame));
            } else {
                int i = sessionReplayFrame.width;
                SessionReplayFrame sessionReplayFrame2 = this.lastFrame;
                if (i == sessionReplayFrame2.width && sessionReplayFrame.height == sessionReplayFrame2.height) {
                    addFullFrameSnapshot(arrayList, sessionReplayFrame);
                } else {
                    addFullFrameSnapshot(arrayList, sessionReplayFrame);
                }
            }
            this.lastFrame = sessionReplayFrame;
        }
        return arrayList;
    }

    RRWebFullSnapshotEvent processFullFrame(SessionReplayFrame sessionReplayFrame) {
        StringBuilder sb = new StringBuilder();
        RRWebNode rRWebNodeRecursivelyProcessThingy = recursivelyProcessThingy(sessionReplayFrame.rootThingy, sb);
        return new RRWebFullSnapshotEvent(sessionReplayFrame.timestamp, new Data(new InitialOffset(0, 0), new Node(0, NewRelicIdGenerator.generateId(), Collections.singletonList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_HTML, NewRelicIdGenerator.generateId(), new ArrayList(Arrays.asList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_HEAD, NewRelicIdGenerator.generateId(), new ArrayList(Collections.singletonList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_STYLE, NewRelicIdGenerator.generateId(), new ArrayList(Collections.singletonList(new RRWebTextNode(sb.toString(), Boolean.TRUE, NewRelicIdGenerator.generateId()))))))), new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_BODY, NewRelicIdGenerator.generateId(), new ArrayList(Collections.singletonList(rRWebNodeRecursivelyProcessThingy))))))))));
    }
}
