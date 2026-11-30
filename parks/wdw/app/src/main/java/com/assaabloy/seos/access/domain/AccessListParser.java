package com.assaabloy.seos.access.domain;

/* JADX INFO: loaded from: classes13.dex */
public final class AccessListParser {
    private AccessListParser() {
    }

    public static Parsable<AccessListObject> getParser() {
        return new AccessListObject.Parser(false, false);
    }
}
