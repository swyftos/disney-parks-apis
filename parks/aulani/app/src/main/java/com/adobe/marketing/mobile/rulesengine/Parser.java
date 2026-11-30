package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: compiled from: TemplateParser.java */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class Parser {
    int index;
    State state;

    Parser(int i, State state) {
        this.index = i;
        this.state = state;
    }

    public void setState(int i, State state) {
        this.state = state;
        this.index = i;
    }
}
