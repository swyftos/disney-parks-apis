package bo.app;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t6 extends r6 {
    private Map h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected t6(JSONObject json) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
        this.h = new LinkedHashMap();
    }

    @Override // bo.app.z2
    public void a(Map remoteAssetToLocalAssetPaths) {
        Intrinsics.checkNotNullParameter(remoteAssetToLocalAssetPaths, "remoteAssetToLocalAssetPaths");
        this.h = new HashMap(remoteAssetToLocalAssetPaths);
    }

    public Map y() {
        return MapsKt.toMap(this.h);
    }
}
