package com.newrelic.agent.android.sessionReplay.models;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class RRWebElementNode implements RRWebNode {
    public static String TAG_TYPE_BODY = "body";
    public static String TAG_TYPE_DIV = "div";
    public static String TAG_TYPE_HEAD = "head";
    public static String TAG_TYPE_HTML = "html";
    public static String TAG_TYPE_STYLE = "style";
    public Attributes attributes;
    public List<RRWebNode> childNodes;
    public int id;
    public String tagName;
    public int type = 2;

    public RRWebElementNode(Attributes attributes, String str, int i, ArrayList<RRWebNode> arrayList) {
        this.attributes = attributes;
        this.tagName = str;
        this.id = i;
        this.childNodes = arrayList;
    }
}
