package com.braze.triggers.actions;

import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class h extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f24881f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(JSONObject json) {
        super(json);
        C4448t.f(json, "json");
        this.f24881f = new LinkedHashMap();
    }
}
