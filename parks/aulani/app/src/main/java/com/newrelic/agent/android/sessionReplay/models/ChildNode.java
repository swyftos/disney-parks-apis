package com.newrelic.agent.android.sessionReplay.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ChildNode {
    public Attributes attributes;
    public ArrayList<ChildNode> childNodes;
    public int id;
    public boolean isStyle;
    public String tagName;
    public String textContent;
    public int type;

    public ChildNode(ArrayList<ChildNode> arrayList, int i, String str, int i2, Attributes attributes, String str2, boolean z) {
        this.childNodes = arrayList;
        this.id = i;
        this.tagName = str;
        this.type = i2;
        this.attributes = attributes;
        this.textContent = str2;
        this.isStyle = z;
    }

    public ArrayList<ChildNode> getChildNodes() {
        return this.childNodes;
    }

    public void setChildNodes(ArrayList<ChildNode> arrayList) {
        this.childNodes = arrayList;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setTagName(String str) {
        this.tagName = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public Attributes getAttributes() {
        return this.attributes;
    }

    public void setAttributes(Attributes attributes) {
        this.attributes = attributes;
    }

    public String getTextContent() {
        return this.textContent;
    }

    public void setTextContent(String str) {
        this.textContent = str;
    }

    public boolean isStyle() {
        return this.isStyle;
    }

    public void setStyle(boolean z) {
        this.isStyle = z;
    }
}
