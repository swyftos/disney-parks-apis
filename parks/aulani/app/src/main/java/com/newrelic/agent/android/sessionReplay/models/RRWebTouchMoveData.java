package com.newrelic.agent.android.sessionReplay.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebTouchMoveData implements RRWebTouchData {
    public ArrayList<Position> positions;
    public int source;

    public static class Position {
        public int id;
        public long timeOffset;
        public float x;
        public float y;

        public Position(int i, float f, float f2, long j) {
            this.id = i;
            this.x = f;
            this.y = f2;
            this.timeOffset = j;
        }
    }

    public RRWebTouchMoveData(int i, ArrayList<Position> arrayList) {
        this.source = 1;
        new ArrayList();
        this.source = i;
        this.positions = arrayList;
    }
}
