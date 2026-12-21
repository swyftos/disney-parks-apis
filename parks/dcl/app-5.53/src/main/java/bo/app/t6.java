package bo.app;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class t6 extends r6 {
    private Map h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected t6(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        this.h = new LinkedHashMap();
    }

    @Override // bo.app.z2
    public void a(Map map) {
        Intrinsics.checkNotNullParameter(map, "remoteAssetToLocalAssetPaths");
        this.h = new HashMap(map);
    }

    public Map y() {
        return MapsKt.toMap(this.h);
    }
}
