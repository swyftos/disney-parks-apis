package ak;

import android.net.Uri;
import com.contentsquare.proto.replayproperties.v1.ReplayPropertiesV1$ReplayProperties;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class oa {

    @NotNull
    public final gj.t a;

    @NotNull
    public final pl b;

    public oa(@NotNull gj.t tVar, @NotNull pl plVar) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(plVar, "sessionReplayProperties");
        this.a = tVar;
        this.b = plVar;
    }

    @NotNull
    public final synchronized String a() {
        String string;
        ReplayPropertiesV1$ReplayProperties replayPropertiesV1$ReplayPropertiesA = this.b.a(this.a.a());
        Uri.Builder builderBuildUpon = Uri.parse("https://app.contentsquare.com/quick-playback/index.html").buildUpon();
        builderBuildUpon.appendQueryParameter("uu", replayPropertiesV1$ReplayPropertiesA.i());
        builderBuildUpon.appendQueryParameter("recordingType", "cs");
        builderBuildUpon.appendQueryParameter("pid", String.valueOf(replayPropertiesV1$ReplayPropertiesA.g()));
        builderBuildUpon.appendQueryParameter("sn", String.valueOf(replayPropertiesV1$ReplayPropertiesA.h()));
        string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "sessionReplayProperties.….build().toString()\n    }");
        return string;
    }
}
