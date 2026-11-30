package com.snap.camerakit.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.looksery.sdk.audio.AudioTrack;
import com.looksery.sdk.audio.AudioTrackFactory;
import com.looksery.sdk.io.ResourceResolver;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ww2 implements AudioTrackFactory {
    public final Context a;
    public final cu4 b;

    public ww2(Context context, ResourceResolver resourceResolver) {
        cu4 cu4Var = new cu4(new lt1(resourceResolver), new x() { // from class: com.snap.camerakit.internal.uw2
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return ww2.b();
            }
        });
        vc0.j(context, "context");
        this.a = context;
        this.b = cu4Var;
    }

    public static final k80[] a(k80 k80Var, Handler handler, ya4 ya4Var, r03 r03Var, k90 k90Var, oa2 oa2Var) {
        vc0.j(k80Var, "$audioRenderer");
        vc0.j(handler, "<anonymous parameter 0>");
        vc0.j(ya4Var, "<anonymous parameter 1>");
        vc0.j(r03Var, "<anonymous parameter 2>");
        vc0.j(k90Var, "<anonymous parameter 3>");
        vc0.j(oa2Var, "<anonymous parameter 4>");
        return new k80[]{k80Var};
    }

    public static final f95[] b() {
        return new f95[]{new nr1(), new kr1(), new yt5()};
    }

    public final AudioTrack newTrack(String str) {
        vc0.j(str, "trackUri");
        final e33 e33Var = new e33(this.a, gl4.a, null, null);
        t22 t22Var = new t22(this.a, new fw4() { // from class: com.snap.camerakit.internal.vw2
            @Override // com.snap.camerakit.internal.fw4
            public final k80[] a(Handler handler, ya4 ya4Var, r03 r03Var, k90 k90Var, oa2 oa2Var) {
                return ww2.a(e33Var, handler, ya4Var, r03Var, k90Var, oa2Var);
            }
        });
        x0.a(50, 0, "bufferForPlaybackMs", "0");
        x0.a(100, 0, "bufferForPlaybackAfterRebufferMs", "0");
        x0.a(10000, 50, "minBufferMs", "bufferForPlaybackMs");
        x0.a(10000, 100, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        x0.a(20000, 10000, "maxBufferMs", "minBufferMs");
        t22 t22VarF = t22Var.f(new x0(new pa3(), 10000, 20000, 50, 100, true));
        if (t22VarF.q) {
            throw new IllegalStateException();
        }
        t22VarF.q = true;
        return new pm2(this.b.b(Uri.parse(str)), e33Var, new le2(t22VarF));
    }
}
