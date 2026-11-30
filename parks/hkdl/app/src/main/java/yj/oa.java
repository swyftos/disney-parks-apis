package yj;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.proto.replayproperties.v1.ReplayPropertiesV1$ReplayProperties;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class oa {
    public final ej.t a;
    public final pl b;

    public oa(ej.t tVar, pl plVar) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(plVar, "sessionReplayProperties");
        this.a = tVar;
        this.b = plVar;
    }

    public final synchronized String a() {
        String string;
        ReplayPropertiesV1$ReplayProperties replayPropertiesV1$ReplayPropertiesA = this.b.a(this.a.a());
        Uri.Builder builderBuildUpon = Uri.parse("https://app.contentsquare.com/quick-playback/index.html").buildUpon();
        builderBuildUpon.appendQueryParameter("uu", replayPropertiesV1$ReplayPropertiesA.j());
        builderBuildUpon.appendQueryParameter("recordingType", "cs");
        builderBuildUpon.appendQueryParameter(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, String.valueOf(replayPropertiesV1$ReplayPropertiesA.h()));
        builderBuildUpon.appendQueryParameter("sn", String.valueOf(replayPropertiesV1$ReplayPropertiesA.i()));
        string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "sessionReplayProperties.….build().toString()\n    }");
        return string;
    }
}
