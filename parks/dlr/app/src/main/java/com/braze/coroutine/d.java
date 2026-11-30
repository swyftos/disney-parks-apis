package com.braze.coroutine;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d implements Function0 {
    public final /* synthetic */ Throwable a;

    public d(Throwable th2) {
        this.a = th2;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Child job of SerialCoroutineScope got exception: " + this.a;
    }
}
