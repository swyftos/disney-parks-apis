package com.disney.wdpro.media_player_lib.banner.util;

import android.app.Activity;
import android.content.res.Resources;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FullScreenUtils {
    public static final FullScreenUtils INSTANCE = new FullScreenUtils();

    private FullScreenUtils() {
    }

    public final void hideSystemBar(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.setFlags(1024, 1024);
        window.getDecorView().setSystemUiVisibility(2566);
    }

    public final boolean isVerticalScree(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getConfiguration().orientation == 1;
    }

    public final void setScreenOrientation(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.setRequestedOrientation(i);
    }

    public final void showSystemBar(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.clearFlags(1024);
        window.getDecorView().setSystemUiVisibility(0);
    }
}
