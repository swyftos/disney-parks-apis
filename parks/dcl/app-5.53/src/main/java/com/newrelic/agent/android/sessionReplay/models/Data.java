package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
