package com.newrelic.agent.android.sessionReplay.models;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class Node {
    public List<RRWebElementNode> childNodes;
    public int id;
    public int type;

    public Node(int i, int i2, List<RRWebElementNode> list) {
        this.type = i;
        this.id = i2;
        this.childNodes = list;
    }

    public List<RRWebElementNode> getChildNodes() {
        return this.childNodes;
    }

    public int getId() {
        return this.id;
    }

    public int getType() {
        return this.type;
    }

    public void setChildNodes(ArrayList<RRWebElementNode> arrayList) {
        this.childNodes = arrayList;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setType(int i) {
        this.type = i;
    }
}
