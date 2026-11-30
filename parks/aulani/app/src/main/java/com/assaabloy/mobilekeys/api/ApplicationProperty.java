package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ApplicationProperty {
    private final Key key;
    private final String value;

    public enum Key {
        PUSH_ID
    }

    public ApplicationProperty(Key key, String str) {
        this.key = key;
        this.value = str;
    }

    public Key key() {
        return this.key;
    }

    public String value() {
        return this.value;
    }
}
