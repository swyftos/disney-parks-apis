package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class Data {
    public InitialOffset initialOffset;
    public Node node;

    public Data(InitialOffset initialOffset, Node node) {
        this.initialOffset = initialOffset;
        this.node = node;
    }

    public InitialOffset getInitialOffset() {
        return this.initialOffset;
    }

    public Node getNode() {
        return this.node;
    }

    public void setInitialOffset(InitialOffset initialOffset) {
        this.initialOffset = initialOffset;
    }

    public void setNode(Node node) {
        this.node = node;
    }
}
