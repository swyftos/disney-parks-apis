package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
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
