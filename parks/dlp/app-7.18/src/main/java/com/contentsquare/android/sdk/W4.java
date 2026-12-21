package com.contentsquare.android.sdk;

import android.view.View;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class W4 {
    public final boolean a;
    public final boolean b;

    @Nullable
    public final View c;

    public W4(@Nullable View view, boolean z) {
        this.a = z;
        if (z) {
            this.b = false;
        } else {
            this.b = true;
            view = null;
        }
        this.c = view;
    }
}
