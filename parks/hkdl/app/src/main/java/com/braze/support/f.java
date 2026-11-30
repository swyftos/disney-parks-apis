package com.braze.support;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements Function0 {
    public final /* synthetic */ String a;

    public f(String str) {
        this.a = str;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Failed to parse JSON list: '" + this.a + "'";
    }
}
