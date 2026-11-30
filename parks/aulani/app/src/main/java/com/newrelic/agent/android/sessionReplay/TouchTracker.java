package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.RRWebRRWebTouchUpDownData;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouch;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouchMoveData;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class TouchTracker {
    private RecordedTouchData endTouch;
    private ArrayList<RecordedTouchData> moveTouches = new ArrayList<>();
    private RecordedTouchData startTouch;

    public TouchTracker(RecordedTouchData recordedTouchData) {
        this.startTouch = recordedTouchData;
    }

    public void addMoveTouch(RecordedTouchData recordedTouchData) {
        this.moveTouches.add(recordedTouchData);
    }

    public void addEndTouch(RecordedTouchData recordedTouchData) {
        this.endTouch = recordedTouchData;
    }

    public ArrayList<RRWebTouch> processTouchData() {
        ArrayList<RRWebTouch> arrayList = new ArrayList<>();
        arrayList.add(new RRWebTouch(this.startTouch.timestamp, 3, new RRWebRRWebTouchUpDownData(2, 7, this.startTouch.originatingViewId, this.startTouch.xCoordinate, this.startTouch.yCoordinate)));
        if (!this.moveTouches.isEmpty()) {
            ArrayList<RecordedTouchData> arrayList2 = this.moveTouches;
            long j = arrayList2.get(arrayList2.size() - 1).timestamp;
            ArrayList arrayList3 = new ArrayList();
            for (RecordedTouchData recordedTouchData : this.moveTouches) {
                arrayList3.add(new RRWebTouchMoveData.Position(recordedTouchData.originatingViewId, recordedTouchData.xCoordinate, recordedTouchData.yCoordinate, recordedTouchData.timestamp - j));
            }
            arrayList.add(new RRWebTouch(j, 3, new RRWebTouchMoveData(1, arrayList3)));
        }
        arrayList.add(new RRWebTouch(this.endTouch.timestamp, 3, new RRWebRRWebTouchUpDownData(2, 9, this.endTouch.originatingViewId, this.endTouch.xCoordinate, this.endTouch.yCoordinate)));
        return arrayList;
    }
}
