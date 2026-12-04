package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class Y4 implements L0.a {

    @NotNull
    public final E1 a;

    @NotNull
    public final C0184j b;

    @NotNull
    public final DeviceInfo c;

    @NotNull
    public final Logger d;

    public Y4(@NotNull E1 e1, @NotNull C0184j c0184j, @NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(c0184j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.a = e1;
        this.b = c0184j;
        this.c = deviceInfo;
        this.d = new Logger("ScreenOrientationChangeHandler");
    }

    @Override // com.contentsquare.android.sdk.L0.a
    public final void a(int i, int i2) {
        int iPixelsToDp = this.c.pixelsToDp(i);
        int iPixelsToDp2 = this.c.pixelsToDp(i2);
        this.d.d("Screen dimensions: " + i + 'x' + i2 + ", " + iPixelsToDp + 'x' + iPixelsToDp2 + "dp");
        H4.a aVar = (H4.a) E1.a(this.a, 5);
        aVar.k = iPixelsToDp;
        aVar.l = iPixelsToDp2;
        this.b.a(aVar);
        Logger logger = this.d;
        StringBuilder sb = new StringBuilder("message sent to the reservoir: [ ");
        sb.append(aVar);
        sb.append(" ]");
        logger.d(sb.toString());
    }
}
