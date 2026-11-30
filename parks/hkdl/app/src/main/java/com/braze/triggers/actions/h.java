package com.braze.triggers.actions;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class h extends g {
    public HashMap f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        this.f = new LinkedHashMap();
    }
}
