package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.sessionReplay.models.RRWebRRWebTouchUpDownData;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouch;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouchMoveData;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
        RecordedTouchData recordedTouchData = this.startTouch;
        arrayList.add(new RRWebTouch(this.startTouch.timestamp, 3, new RRWebRRWebTouchUpDownData(2, 7, recordedTouchData.originatingViewId, recordedTouchData.xCoordinate, recordedTouchData.yCoordinate)));
        if (!this.moveTouches.isEmpty()) {
            ArrayList<RecordedTouchData> arrayList2 = this.moveTouches;
            long j = arrayList2.get(arrayList2.size() - 1).timestamp;
            ArrayList arrayList3 = new ArrayList();
            for (RecordedTouchData recordedTouchData2 : this.moveTouches) {
                arrayList3.add(new RRWebTouchMoveData.Position(recordedTouchData2.originatingViewId, recordedTouchData2.xCoordinate, recordedTouchData2.yCoordinate, recordedTouchData2.timestamp - j));
            }
            arrayList.add(new RRWebTouch(j, 3, new RRWebTouchMoveData(1, arrayList3)));
        }
        RecordedTouchData recordedTouchData3 = this.endTouch;
        arrayList.add(new RRWebTouch(this.endTouch.timestamp, 3, new RRWebRRWebTouchUpDownData(2, 9, recordedTouchData3.originatingViewId, recordedTouchData3.xCoordinate, recordedTouchData3.yCoordinate)));
        return arrayList;
    }
}
