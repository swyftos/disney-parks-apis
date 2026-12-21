package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseIntArray;
import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nRecyclableViewAppearance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclableViewAppearance.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/RecyclableViewAppearance\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,190:1\n117#2:191\n*S KotlinDebug\n*F\n+ 1 RecyclableViewAppearance.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/RecyclableViewAppearance\n*L\n133#1:191\n*E\n"})
public final class C0328u4 {

    @NotNull
    public final C0308s4 a;

    @NotNull
    public final N3 b;

    @NotNull
    public final C0135b0 c;

    @NotNull
    public final W d;

    @NotNull
    public final C0165e0.a e;

    @NotNull
    public final X f;

    @NotNull
    public final Z g;

    @NotNull
    public final C0283p8 h;

    @NotNull
    public final C0318t4 i;

    public C0328u4() {
        C0308s4 c0308s4 = new C0308s4();
        N3 n3 = new N3();
        C0135b0 c0135b0 = new C0135b0();
        W w = new W(0);
        C0165e0.a aVar = new C0165e0.a();
        X x = new X();
        Z z = new Z();
        C0283p8 c0283p8 = new C0283p8();
        C0318t4 c0318t4 = new C0318t4();
        Intrinsics.checkNotNullParameter(c0308s4, "recyclableBitmapScale");
        Intrinsics.checkNotNullParameter(n3, "perceptualHashGenerator");
        Intrinsics.checkNotNullParameter(c0135b0, "bitmapHashCache");
        Intrinsics.checkNotNullParameter(w, "bitmapChangeDetector");
        Intrinsics.checkNotNullParameter(aVar, "bitmapPixelFactory");
        Intrinsics.checkNotNullParameter(x, "bitmapColorAnalyzer");
        Intrinsics.checkNotNullParameter(z, "bitmapCompressor");
        Intrinsics.checkNotNullParameter(c0283p8, "viewMasker");
        Intrinsics.checkNotNullParameter(c0318t4, "reduceBorderBetweenViews");
        this.a = c0308s4;
        this.b = n3;
        this.c = c0135b0;
        this.d = w;
        this.e = aVar;
        this.f = x;
        this.g = z;
        this.h = c0283p8;
        this.i = c0318t4;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x03d2  */
    public final void a(ViewLight viewLight, T4.d dVar) {
        J4 j4;
        byte[] byteArray;
        int i;
        int i2;
        int i3;
        J4 j5;
        ViewLight viewLight2 = viewLight;
        int i4 = 0;
        if (viewLight.getIsTransparent()) {
            viewLight2.setBackgroundColor(0);
            viewLight2.setViewBitmapHash(null);
            viewLight2.setEncodedBitmap(null);
            return;
        }
        dVar.getClass();
        Intrinsics.checkNotNullParameter(viewLight2, "view");
        int iRoundToInt = MathKt.roundToInt(viewLight.getPosX() / dVar.c);
        int iRoundToInt2 = MathKt.roundToInt(viewLight.getPosY() / dVar.c);
        int iRoundToInt3 = MathKt.roundToInt(viewLight.getWidth() / dVar.c);
        int iRoundToInt4 = MathKt.roundToInt(viewLight.getHeight() / dVar.c);
        J4 j6 = dVar.b;
        Bitmap bitmap = dVar.a.c;
        j6.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmapSource");
        j6.a(iRoundToInt3, iRoundToInt4);
        int i5 = iRoundToInt + iRoundToInt3;
        int i6 = iRoundToInt2 + iRoundToInt4;
        j6.f.set(iRoundToInt, iRoundToInt2, i5, i6);
        j6.g.set(0, 0, iRoundToInt3, iRoundToInt4);
        j6.b.drawBitmap(bitmap, j6.f, j6.g, j6.d);
        J4 j7 = dVar.a;
        j7.b.drawRect(iRoundToInt, iRoundToInt2, i5, i6, j7.e);
        Bitmap bitmap2 = dVar.b.c;
        CharSequence text = viewLight.getText();
        char c = 3;
        int i7 = 1;
        boolean z = text != null && text.length() <= 3;
        int i8 = z ? 4 : 8;
        int i9 = z ? 4 : 8;
        C0308s4 c0308s4 = this.a;
        int iMin = Math.min(i8, bitmap2.getWidth());
        int iMin2 = Math.min(i9, bitmap2.getHeight());
        c0308s4.getClass();
        Intrinsics.checkNotNullParameter(bitmap2, "bitmapSource");
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        c0308s4.c = 0;
        if (width > iMin || height > iMin2) {
            while (true) {
                if (width == iMin && height == iMin2) {
                    break;
                }
                ViewLight viewLight3 = viewLight2;
                char c2 = c;
                width = Math.max(width / 2, iMin);
                height = Math.max(height / 2, iMin2);
                int i10 = c0308s4.c;
                if (c0308s4.b.size() > i10) {
                    j4 = (J4) c0308s4.b.get(i10);
                    j4.a(width, height);
                } else {
                    c0308s4.a.getClass();
                    j4 = new J4(width, height);
                }
                int i11 = c0308s4.c;
                Bitmap bitmap3 = i11 == 0 ? bitmap2 : ((J4) c0308s4.b.get(i11 - 1)).c;
                Paint paint = c0308s4.d;
                Intrinsics.checkNotNullParameter(bitmap3, "bitmapSource");
                Intrinsics.checkNotNullParameter(paint, "paint");
                j4.a(width, height);
                j4.g.set(0, 0, width, height);
                j4.b.drawBitmap(bitmap3, (Rect) null, j4.g, paint);
                int size = c0308s4.b.size();
                int i12 = c0308s4.c;
                if (size > i12) {
                    c0308s4.b.set(i12, j4);
                } else {
                    c0308s4.b.add(j4);
                }
                c0308s4.c++;
                viewLight2 = viewLight3;
                c = c2;
                i4 = 0;
                i7 = 1;
            }
        } else {
            if (c0308s4.b.size() > 0) {
                j5 = (J4) c0308s4.b.get(0);
                j5.a(iMin, iMin2);
            } else {
                c0308s4.a.getClass();
                j5 = new J4(iMin, iMin2);
            }
            Intrinsics.checkNotNullParameter(bitmap2, "bitmapSource");
            Paint paint2 = j5.d;
            Intrinsics.checkNotNullParameter(bitmap2, "bitmapSource");
            Intrinsics.checkNotNullParameter(paint2, "paint");
            j5.a(iMin, iMin2);
            j5.g.set(0, 0, iMin, iMin2);
            j5.b.drawBitmap(bitmap2, (Rect) null, j5.g, paint2);
            int size2 = c0308s4.b.size();
            int i13 = c0308s4.c;
            if (size2 > i13) {
                c0308s4.b.set(i13, j5);
            } else {
                c0308s4.b.add(j5);
            }
            c0308s4.c++;
        }
        C0165e0.a aVar = this.e;
        C0308s4 c0308s5 = this.a;
        Bitmap bitmap4 = ((J4) c0308s5.b.get(c0308s5.c - i7)).c;
        X x = this.f;
        aVar.getClass();
        String str = "bitmap";
        Intrinsics.checkNotNullParameter(bitmap4, "bitmap");
        Intrinsics.checkNotNullParameter(x, "bitmapColorAnalyzer");
        int width2 = bitmap4.getWidth();
        int height2 = bitmap4.getHeight();
        int i14 = width2 * height2;
        int[] iArr = new int[i14];
        bitmap4.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        x.getClass();
        Intrinsics.checkNotNullParameter(iArr, "pixels");
        x.a.clear();
        float f = 0.0f;
        int i15 = i4;
        int i16 = i15;
        int i17 = i16;
        int i18 = i17;
        int i19 = i18;
        int i20 = i19;
        while (i16 < i14) {
            int i21 = iArr[i16];
            int i22 = i21 >>> 24;
            String str2 = str;
            i20 = (((i21 >> 16) & 255) * i22) + i20;
            i19 = (((i21 >> 8) & 255) * i22) + i19;
            i18 += (i21 & 255) * i22;
            i17 += i22;
            i15 += i22;
            if (i22 == 0) {
                f += 1.0f;
            }
            if (i22 == 255) {
                SparseIntArray sparseIntArray = x.a;
                i3 = 1;
                sparseIntArray.put(i21, sparseIntArray.get(i21) + 1);
            } else {
                i3 = 1;
            }
            i16++;
            i7 = i3;
            str = str2;
        }
        String str3 = str;
        int i23 = i7;
        int iMax = Math.max(i15, i23);
        int iMax2 = Math.max(i14, i23);
        int i24 = ((i17 / iMax2) << 24) | ((i20 / iMax) << 16) | ((i19 / iMax) << 8) | (i18 / iMax);
        x.b = f / iMax2;
        C0165e0 c0165e0 = new C0165e0(iArr, i24, x.a.size(), x.b);
        C0318t4 c0318t4 = this.i;
        c0318t4.getClass();
        Intrinsics.checkNotNullParameter(bitmap2, "viewBitmap");
        Intrinsics.checkNotNullParameter(c0165e0, "bitmapPixel");
        int i25 = i24 | (-16777216);
        int i26 = (i24 >> 24) & 255;
        if (i26 != 0 && i26 != 255) {
            J4 j8 = c0318t4.a;
            int width3 = bitmap2.getWidth();
            int height3 = bitmap2.getHeight();
            j8.getClass();
            Intrinsics.checkNotNullParameter(bitmap2, "bitmapSource");
            j8.a(width3, height3);
            j8.c.eraseColor(i25);
            j8.g.set(0, 0, width3, height3);
            j8.b.drawBitmap(bitmap2, (Rect) null, j8.g, j8.d);
            bitmap2 = c0318t4.a.c;
        }
        C0283p8 c0283p8 = this.h;
        C0308s4 c0308s6 = this.a;
        c0283p8.getClass();
        Intrinsics.checkNotNullParameter(bitmap2, "viewBitmap");
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Intrinsics.checkNotNullParameter(c0308s6, "recyclableBitmapScale");
        if (viewLight.getIsMasked()) {
            bitmap2 = ((J4) c0308s6.b.get(Math.min(viewLight.getText() == null ? 4 : 2, c0308s6.c - 1))).c;
        }
        this.b.getClass();
        Intrinsics.checkNotNullParameter(c0165e0, "bitmapPixel");
        int i27 = 255;
        int i28 = ((((i24 >> 16) & 255) + ((i24 >> 8) & 255)) + (i24 & 255)) / 3;
        int i29 = 0;
        long j = 0;
        long j2 = 0;
        while (i29 < i14) {
            int i30 = iArr[i29];
            int i31 = ((((i30 >> 16) & i27) + ((i30 >> 8) & i27)) + (i30 & 255)) / 3;
            j = ULong.constructor-impl(j + (((i30 >> 24) & i27) > i26 ? ULong.constructor-impl(1 << i29) : 0L));
            j2 = ULong.constructor-impl(j2 + (i31 > i28 ? ULong.constructor-impl(1 << i29) : 0L));
            i29++;
            i27 = 255;
        }
        int i32 = c0165e0.a;
        C0125a0 c0125a0 = new C0125a0(new M3(j, j2, i32), viewLight, bitmap2);
        viewLight.setViewBitmapHash(c0125a0.g);
        W w = this.d;
        w.getClass();
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Intrinsics.checkNotNullParameter(c0125a0, "currentBitmapHash");
        C0125a0 c0125a1 = (C0125a0) w.a.get(viewLight.getRecordingId());
        if (c0125a1 != null) {
            Intrinsics.checkNotNullParameter(c0125a0, "otherBitmapHash");
            boolean z2 = c0125a0.d == c0125a1.d;
            if (c0125a1.b != c0125a0.b || c0125a1.c != c0125a0.c) {
                z2 = false;
            }
            int i33 = c0125a1.a.c;
            if (Math.abs(((i33 >> 24) & 255) - ((i32 >> 24) & 255)) > 8 || Math.abs(((i33 >> 16) & 255) - ((i32 >> 16) & 255)) > 8 || Math.abs(((i33 >> 8) & 255) - ((i32 >> 8) & 255)) > 8 || Math.abs((i33 & 255) - (i32 & 255)) > 8) {
                z2 = false;
            }
            if (!Intrinsics.areEqual(c0125a1.f, c0125a0.f) || !Intrinsics.areEqual(c0125a1.e, c0125a0.e)) {
                z2 = false;
            }
            long j3 = c0125a1.a.a;
            int i34 = 0;
            int i35 = 0;
            while (true) {
                if (i34 >= 64) {
                    break;
                }
                i35 += (int) ULong.constructor-impl(ULong.constructor-impl(ULong.constructor-impl(j3 >>> i34) & 1) ^ ULong.constructor-impl(ULong.constructor-impl(j >>> i34) & 1));
                i34++;
            }
            if (i35 <= 16) {
                long j9 = c0125a1.a.b;
                int i36 = 0;
                int i37 = 0;
                for (i2 = 64; i36 < i2; i2 = 64) {
                    i37 += (int) ULong.constructor-impl(ULong.constructor-impl(ULong.constructor-impl(j9 >>> i36) & 1) ^ ULong.constructor-impl(ULong.constructor-impl(j2 >>> i36) & 1));
                    i36++;
                }
                if (i37 > 16) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                c0125a0 = c0125a1;
            } else {
                viewLight.setBitmapHashChanged(true);
            }
        }
        viewLight.setViewBitmapHash(c0125a0.g);
        long recordingId = viewLight.getRecordingId();
        Intrinsics.checkNotNullParameter(c0125a0, "bitmapHash");
        w.b.put(recordingId, c0125a0);
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        Intrinsics.checkNotNullParameter(c0165e0, "bitmapPixel");
        viewLight.setVisibilityPercentage((1.0f - c0165e0.c) * (1.0f - viewLight.getClippedPercentage()));
        if (c0165e0.b == 1) {
            viewLight.setBackgroundColor(c0165e0.a | (-16777216));
            viewLight.setViewBitmapHash(null);
            viewLight.setEncodedBitmap(null);
            return;
        }
        if (((c0165e0.a >> 24) & 255) == 0) {
            viewLight.setBackgroundColor(0);
            viewLight.setViewBitmapHash(null);
            viewLight.setEncodedBitmap(null);
            return;
        }
        String viewBitmapHash = viewLight.getViewBitmapHash();
        if (viewBitmapHash != null) {
            C0135b0 c0135b0 = this.c;
            c0135b0.getClass();
            Intrinsics.checkNotNullParameter(viewBitmapHash, "bitmapHash");
            if (c0135b0.a.get(viewBitmapHash) != null) {
                viewLight.setEncodedBitmap(null);
                return;
            }
            Z z3 = this.g;
            z3.getClass();
            Intrinsics.checkNotNullParameter(viewLight, "viewLight");
            Intrinsics.checkNotNullParameter(bitmap2, str3);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int iA = z8.a(viewLight.getVisibilityPercentage() == 1.0f ? 1 : 2);
            try {
                if (iA != 0) {
                    i = iA == 1 ? 0 : 10;
                    byteArrayOutputStream.flush();
                    byteArray = byteArrayOutputStream.toByteArray();
                    viewLight.setEncodedBitmap(byteArray);
                    C0135b0 c0135b1 = this.c;
                    c0135b1.getClass();
                    Intrinsics.checkNotNullParameter(viewBitmapHash, "bitmapHash");
                    c0135b1.a.put(viewBitmapHash, Boolean.TRUE);
                }
                byteArrayOutputStream.flush();
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                Q2.a(z3.a, "Cannot encode bitmap", e);
                byteArray = null;
            }
            Z.a(bitmap2, i, byteArrayOutputStream);
            viewLight.setEncodedBitmap(byteArray);
            C0135b0 c0135b2 = this.c;
            c0135b2.getClass();
            Intrinsics.checkNotNullParameter(viewBitmapHash, "bitmapHash");
            c0135b2.a.put(viewBitmapHash, Boolean.TRUE);
        }
    }
}
