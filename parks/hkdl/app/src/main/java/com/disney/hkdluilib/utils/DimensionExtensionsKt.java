package com.disney.hkdluilib.utils;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Landroid/content/res/Resources;", "resources", "defaultDimensionRes", "Lu3/h;", "convertDimensionResToDp", "(ILandroid/content/res/Resources;Ljava/lang/Integer;Landroidx/compose/runtime/Composer;II)F", "Lu3/v;", "convertDimensionResToSp", "(ILandroid/content/res/Resources;Ljava/lang/Integer;Landroidx/compose/runtime/Composer;II)J", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDimensionExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DimensionExtensions.kt\ncom/disney/hkdluilib/utils/DimensionExtensionsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n113#2:48\n75#3:49\n75#3:51\n1#4:50\n*S KotlinDebug\n*F\n+ 1 DimensionExtensions.kt\ncom/disney/hkdluilib/utils/DimensionExtensionsKt\n*L\n22#1:48\n26#1:49\n45#1:51\n*E\n"})
public final class DimensionExtensionsKt {
    public static final float convertDimensionResToDp(int i, Resources resources, Integer num, Composer composer, int i2, int i3) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(resources, "resources");
        composer.v(444403357);
        if ((i3 & 2) != 0) {
            num = null;
        }
        if (d.P()) {
            d.Y(444403357, i2, -1, "com.disney.hkdluilib.utils.convertDimensionResToDp (DimensionExtensions.kt:14)");
        }
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Float.valueOf(resources.getDimension(i)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            if (num == null) {
                float fH = h.h(0);
                if (d.P()) {
                    d.X();
                }
                composer.t();
                return fH;
            }
            objValueOf = Float.valueOf(resources.getDimension(num.intValue()));
        }
        float fA0 = ((u3.d) composer.p(g1.f())).A0(((Number) objValueOf).floatValue());
        if (d.P()) {
            d.X();
        }
        composer.t();
        return fA0;
    }

    public static final long convertDimensionResToSp(int i, Resources resources, Integer num, Composer composer, int i2, int i3) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(resources, "resources");
        composer.v(1009295561);
        if ((i3 & 2) != 0) {
            num = null;
        }
        if (d.P()) {
            d.Y(1009295561, i2, -1, "com.disney.hkdluilib.utils.convertDimensionResToSp (DimensionExtensions.kt:33)");
        }
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Float.valueOf(resources.getDimension(i)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            if (num == null) {
                long jF = w.f(0);
                if (d.P()) {
                    d.X();
                }
                composer.t();
                return jF;
            }
            objValueOf = Float.valueOf(resources.getDimension(num.intValue()));
        }
        long jQ = ((u3.d) composer.p(g1.f())).Q(((Number) objValueOf).floatValue());
        if (d.P()) {
            d.X();
        }
        composer.t();
        return jQ;
    }
}
