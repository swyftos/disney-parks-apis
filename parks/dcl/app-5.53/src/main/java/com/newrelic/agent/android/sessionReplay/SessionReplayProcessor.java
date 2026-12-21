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
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayProcessor {
    public static int RRWEB_TYPE_FULL_SNAPSHOT = 2;
    public static int RRWEB_TYPE_INCREMENTAL_SNAPSHOT = 3;
    private SessionReplayFrame lastFrame;

    public List<RRWebEvent> processFrames(List<SessionReplayFrame> list) {
        ArrayList arrayList = new ArrayList();
        for (SessionReplayFrame sessionReplayFrame : list) {
            if (this.lastFrame == null) {
                arrayList.add(createMetaEvent(sessionReplayFrame));
                arrayList.add(processFullFrame(sessionReplayFrame));
            } else if (sessionReplayFrame.rootThingy.getViewId() == this.lastFrame.rootThingy.getViewId()) {
                arrayList.add(processIncrementalFrame(this.lastFrame, sessionReplayFrame));
            } else {
                int i = sessionReplayFrame.width;
                SessionReplayFrame sessionReplayFrame2 = this.lastFrame;
                if (i != sessionReplayFrame2.width || sessionReplayFrame.height != sessionReplayFrame2.height) {
                    arrayList.add(createMetaEvent(sessionReplayFrame));
                    arrayList.add(processFullFrame(sessionReplayFrame));
                } else {
                    arrayList.add(processFullFrame(sessionReplayFrame));
                }
            }
            this.lastFrame = sessionReplayFrame;
        }
        return arrayList;
    }

    RRWebFullSnapshotEvent processFullFrame(SessionReplayFrame sessionReplayFrame) {
        StringBuilder sb = new StringBuilder();
        RRWebNode rRWebNodeRecursivelyProcessThingy = recursivelyProcessThingy(sessionReplayFrame.rootThingy, sb);
        return new RRWebFullSnapshotEvent(sessionReplayFrame.timestamp, new Data(new InitialOffset(0, 0), new Node(0, NewRelicIdGenerator.generateId(), Collections.singletonList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_HTML, NewRelicIdGenerator.generateId(), Arrays.asList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_HEAD, NewRelicIdGenerator.generateId(), Collections.singletonList(new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_STYLE, NewRelicIdGenerator.generateId(), Collections.singletonList(new RRWebTextNode(sb.toString(), Boolean.TRUE, NewRelicIdGenerator.generateId()))))), new RRWebElementNode(null, RRWebElementNode.TAG_TYPE_BODY, NewRelicIdGenerator.generateId(), Collections.singletonList(rRWebNodeRecursivelyProcessThingy))))))));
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

    private RRWebIncrementalEvent processIncrementalFrame(SessionReplayFrame sessionReplayFrame, SessionReplayFrame sessionReplayFrame2) {
        List<IncrementalDiffGenerator.Operation> listGenerateDiff = IncrementalDiffGenerator.generateDiff(flattenTree(sessionReplayFrame.rootThingy), flattenTree(sessionReplayFrame2.rootThingy));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (IncrementalDiffGenerator.Operation operation : listGenerateDiff) {
            int i = AnonymousClass1.$SwitchMap$com$newrelic$agent$android$sessionReplay$IncrementalDiffGenerator$Operation$Type[operation.getType().ordinal()];
            if (i == 1) {
                arrayList.addAll(operation.getAddChange().getNode().generateAdditionNodes(operation.getAddChange().getParentId()));
            } else if (i == 2) {
                arrayList2.add(new RRWebMutationData.RemoveRecord(operation.getRemoveChange().getParentId(), operation.getRemoveChange().getId()));
            } else if (i == 3) {
                for (MutationRecord mutationRecord : operation.getUpdateChange().getOldElement().generateDifferences(operation.getUpdateChange().getNewElement())) {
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

    /* JADX INFO: renamed from: com.newrelic.agent.android.sessionReplay.SessionReplayProcessor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$sessionReplay$IncrementalDiffGenerator$Operation$Type;

        static {
            int[] iArr = new int[IncrementalDiffGenerator.Operation.Type.values().length];
            $SwitchMap$com$newrelic$agent$android$sessionReplay$IncrementalDiffGenerator$Operation$Type = iArr;
            try {
                iArr[IncrementalDiffGenerator.Operation.Type.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$sessionReplay$IncrementalDiffGenerator$Operation$Type[IncrementalDiffGenerator.Operation.Type.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$sessionReplay$IncrementalDiffGenerator$Operation$Type[IncrementalDiffGenerator.Operation.Type.UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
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

    RRWebMetaEvent createMetaEvent(SessionReplayFrame sessionReplayFrame) {
        return new RRWebMetaEvent(new RRWebMetaEvent.RRWebMetaEventData("https://newrelic.com", sessionReplayFrame.width, sessionReplayFrame.height), sessionReplayFrame.timestamp);
    }

    public void onNewScreen() {
        this.lastFrame = null;
    }
}
