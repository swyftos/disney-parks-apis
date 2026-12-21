package com.braze.storage;

import android.content.Context;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y2 f24810a;

    public w2(Context context, String userId, String apiKey) {
        C4448t.f(context, "context");
        C4448t.f(userId, "userId");
        C4448t.f(apiKey, "apiKey");
        this.f24810a = new y2(context, userId, apiKey);
    }
}
