package com.braze.models.outgoing.event.push;

import com.braze.enums.d;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends com.braze.models.outgoing.event.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f14806j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f14807i;

    public a(JSONObject jSONObject, String str) {
        super(d.PUSH_ACTION_BUTTON_CLICKED, jSONObject, 0.0d, 12);
        this.f14807i = t.a(str, "ab_none");
    }
}
