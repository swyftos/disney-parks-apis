package com.disney.wdpro.park.helpers;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/helpers/c;", "", "<init>", "()V", "", "color", "transparency", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "totalRange", "verticalOffset", "startColor", "endColor", "Lcom/disney/wdpro/park/helpers/q;", "b", "(IILjava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/park/helpers/q;", "", "percentage", "kotlin.jvm.PlatformType", "c", "(D)Ljava/lang/String;", "lightStatusBarDisabled", "I", "lightStatusBarEnabled", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 0;
    private static final int MAX_HEX_DEC_VALUE = 255;
    private final int lightStatusBarDisabled = 1280;
    private final int lightStatusBarEnabled = 9472;

    @Inject
    public c() {
    }

    private final String a(String color, String transparency) {
        String string = new StringBuilder(color).insert(1, transparency).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final StatusBarAnimationData b(int totalRange, int verticalOffset, @NotNull String startColor, @NotNull String endColor) {
        Intrinsics.checkNotNullParameter(startColor, "startColor");
        Intrinsics.checkNotNullParameter(endColor, "endColor");
        double dAbs = ((double) Math.abs(verticalOffset)) / ((double) totalRange);
        if (dAbs < 0.05d) {
            return new StatusBarAnimationData(startColor, this.lightStatusBarDisabled);
        }
        if (dAbs >= 0.9d) {
            return new StatusBarAnimationData(endColor, this.lightStatusBarEnabled);
        }
        String strC = c(dAbs);
        Intrinsics.checkNotNullExpressionValue(strC, "getOpacityLevelInHex(...)");
        return new StatusBarAnimationData(a(endColor, strC), this.lightStatusBarEnabled);
    }

    public final String c(double percentage) {
        String hexString = Integer.toHexString((int) (percentage * ((double) MAX_HEX_DEC_VALUE)));
        if (hexString.length() != 1) {
            return hexString;
        }
        return "0" + hexString;
    }
}
