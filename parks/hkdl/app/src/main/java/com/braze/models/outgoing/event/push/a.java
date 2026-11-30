package com.braze.models.outgoing.event.push;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends com.braze.models.outgoing.event.b {
    public static final /* synthetic */ int j = 0;
    public final boolean i;

    public a(JSONObject jSONObject, String str) {
        super(com.braze.enums.c.PUSH_ACTION_BUTTON_CLICKED, jSONObject, 0.0d, 12);
        this.i = Intrinsics.areEqual(str, "ab_none");
    }
}
