package com.snap.camerakit.internal;

import android.content.Context;
import android.net.Uri;
import com.looksery.sdk.io.ResourceResolver;
import com.looksery.sdk.media.VideoStream;
import com.looksery.sdk.media.VideoStreamFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i40 implements VideoStreamFactory {
    public final Context a;
    public final fw4 b;
    public final cu4 c;

    public i40(Context context, ResourceResolver resourceResolver, boolean z) {
        fw4 fw4VarA = q81.a(context, z);
        cu4 cu4Var = new cu4(new lt1(resourceResolver), q81.d());
        vc0.j(context, "context");
        vc0.j(fw4VarA, "renderersFactory");
        this.a = context;
        this.b = fw4VarA;
        this.c = cu4Var;
    }

    public final VideoStream createVideoStream(String str) {
        vc0.j(str, "trackUri");
        c45 c45VarB = this.c.b(Uri.parse(str));
        t22 t22Var = new t22(this.a, this.b);
        x0.a(100, 0, "bufferForPlaybackMs", "0");
        x0.a(n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER, 0, "bufferForPlaybackAfterRebufferMs", "0");
        x0.a(1000, 100, "minBufferMs", "bufferForPlaybackMs");
        x0.a(1000, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        x0.a(5000, 1000, "maxBufferMs", "minBufferMs");
        t22 t22VarF = t22Var.f(new x0(new pa3(), 1000, 5000, 100, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER, true));
        if (t22VarF.q) {
            throw new IllegalStateException();
        }
        t22VarF.q = true;
        return new rt(new le2(t22VarF), c45VarB);
    }
}
