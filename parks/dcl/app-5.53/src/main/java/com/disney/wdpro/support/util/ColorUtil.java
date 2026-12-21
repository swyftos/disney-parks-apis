package com.disney.wdpro.support.util;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import androidx.core.content.ContextCompat;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ColorUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/util/ColorUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "color", "", "getARGBColorString", "(Landroid/content/Context;I)Ljava/lang/String;", "angle", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "getGradientDrawableOrientation", "(I)Landroid/graphics/drawable/GradientDrawable$Orientation;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    public final String getARGBColorString(Context context, int color) {
        Intrinsics.checkNotNullParameter(context, "context");
        int color2 = ContextCompat.getColor(context, color);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(color2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final GradientDrawable.Orientation getGradientDrawableOrientation(int angle) {
        if (angle == 0) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        if (angle == 45) {
            return GradientDrawable.Orientation.BL_TR;
        }
        if (angle == 90) {
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        if (angle == 135) {
            return GradientDrawable.Orientation.TL_BR;
        }
        if (angle == 180) {
            return GradientDrawable.Orientation.RIGHT_LEFT;
        }
        if (angle == 225) {
            return GradientDrawable.Orientation.BR_TL;
        }
        if (angle == 270) {
            return GradientDrawable.Orientation.BOTTOM_TOP;
        }
        if (angle == 315) {
            return GradientDrawable.Orientation.TR_BL;
        }
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }
}
