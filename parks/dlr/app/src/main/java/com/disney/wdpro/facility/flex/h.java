package com.disney.wdpro.facility.flex;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.core.content.a;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/util/h;", "", "<init>", "()V", "", "hexColor", "", "defaultColor", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "c", "(Ljava/lang/String;ILcom/disney/wdpro/analytics/o;)I", "Landroid/view/View;", "outerCardContent", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundGradient", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "backgroundGradientDirection", "", "e", "(Landroid/view/View;Lcom/disney/wdpro/support/flex/ColorUI;Landroid/graphics/drawable/GradientDrawable$Orientation;)V", "Landroid/content/Context;", "context", "color", "a", "(Landroid/content/Context;I)Ljava/lang/String;", "angle", "b", "(I)Landroid/graphics/drawable/GradientDrawable$Orientation;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    public static final int $stable = 0;

    @NotNull
    public static final h INSTANCE = new h();

    private h() {
    }

    public static /* synthetic */ int d(h hVar, String str, int i, o oVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            oVar = null;
        }
        return hVar.c(str, i, oVar);
    }

    public static /* synthetic */ void f(h hVar, View view, ColorUI colorUI, GradientDrawable.Orientation orientation, int i, Object obj) {
        if ((i & 4) != 0) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        hVar.e(view, colorUI, orientation);
    }

    @NotNull
    public final String a(@NotNull Context context, int color) {
        Intrinsics.checkNotNullParameter(context, "context");
        int color2 = a.getColor(context, color);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(color2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final GradientDrawable.Orientation b(int angle) {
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
        if (angle != 270) {
            return angle != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TR_BL;
        }
        return GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public final int c(@Nullable String hexColor, int defaultColor, @Nullable o crashHelper) {
        Object obj;
        int color;
        try {
            Result.Companion companion = Result.Companion;
            if (hexColor != null) {
                color = Color.parseColor("#" + StringsKt.removePrefix(hexColor, "#"));
            } else {
                color = defaultColor;
            }
            obj = Result.constructor-impl(Integer.valueOf(color));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            g gVar = new g("Failed to parse hex color string: " + hexColor, th2);
            if (crashHelper != null) {
                crashHelper.recordHandledException(gVar);
            }
        }
        Integer numValueOf = Integer.valueOf(defaultColor);
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        return ((Number) obj).intValue();
    }

    public final void e(@NotNull View outerCardContent, @Nullable ColorUI backgroundGradient, @Nullable GradientDrawable.Orientation backgroundGradientDirection) {
        Intrinsics.checkNotNullParameter(outerCardContent, "outerCardContent");
        GradientDrawable gradientDrawable = null;
        if (backgroundGradient != null) {
            Context context = outerCardContent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gradientDrawable = new GradientDrawable(backgroundGradientDirection, ColorUI.getColorArray$default(backgroundGradient, context, 0, 2, null));
        }
        outerCardContent.setBackground(gradientDrawable);
    }
}
