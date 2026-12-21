package com.braze.models.outgoing.event.push;

import com.braze.enums.d;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends com.braze.models.outgoing.event.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f24284j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f24285i;

    public a(JSONObject jSONObject, String str) {
        super(d.PUSH_ACTION_BUTTON_CLICKED, jSONObject, 0.0d, 12);
        this.f24285i = C4448t.a(str, "ab_none");
    }
}
