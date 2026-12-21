package com.newrelic.agent.android.sessionReplay.models;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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

    public RRWebElementNode(Attributes attributes, String str, int i, List<RRWebNode> list) {
        this.attributes = attributes;
        this.tagName = str;
        this.id = i;
        this.childNodes = list;
    }
}
