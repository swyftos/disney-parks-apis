package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RRWebTextNode implements RRWebNode {
    public int id;
    public Boolean isStyle;
    public String textContent;
    public int type = 3;

    public RRWebTextNode(String str, Boolean bool, int i) {
        this.textContent = str;
        this.isStyle = bool;
        this.id = i;
    }
}
