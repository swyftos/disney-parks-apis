package com.braze.coroutine;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements Function0 {
    public final /* synthetic */ Throwable a;

    public a(Throwable th2) {
        this.a = th2;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Child job of BrazeCoroutineScope got exception: " + this.a;
    }
}
