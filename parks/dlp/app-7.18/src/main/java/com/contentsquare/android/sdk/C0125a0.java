package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nBitmapHash.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapHash.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/BitmapHash\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,106:1\n117#2:107\n125#2:108\n133#2:109\n141#2:110\n*S KotlinDebug\n*F\n+ 1 BitmapHash.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/BitmapHash\n*L\n101#1:107\n102#1:108\n103#1:109\n104#1:110\n*E\n"})
public final class C0125a0 {

    @NotNull
    public final M3 a;
    public final int b;
    public final int c;
    public final boolean d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    /* JADX WARN: Multi-variable type inference failed */
    public C0125a0(@NotNull M3 m3, @NotNull ViewLight viewLight, @NotNull Bitmap bitmap) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(m3, "perceptualHash");
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Intrinsics.checkNotNullParameter(bitmap, "viewBitmap");
        this.a = m3;
        boolean isMasked = viewLight.getIsMasked();
        this.d = isMasked;
        int width = bitmap.getWidth();
        this.b = width;
        int height = bitmap.getHeight();
        this.c = height;
        String hexString = Integer.toHexString((((((m3.hashCode() * 31) + width) * 31) + height) * 31) + (isMasked ? 1 : 0));
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Object[] objArr = viewLight.getVisibilityPercentage() == 1.0f ? (char) 1 : (char) 2;
        if (objArr == 1) {
            str = "wpm";
        } else {
            if (objArr != 2) {
                throw null;
            }
            str = "wpl";
        }
        this.e = str;
        CharSequence text = viewLight.getText();
        String string = text != null ? text.toString() : null;
        string = string == null ? "" : string;
        this.f = string;
        if (string.length() == 0) {
            str2 = hexString + CoreConstants.DOT + str;
        } else {
            str2 = hexString + CoreConstants.DOT + str + CoreConstants.DOT + Integer.toHexString(string.hashCode());
        }
        this.g = str2;
    }
}
