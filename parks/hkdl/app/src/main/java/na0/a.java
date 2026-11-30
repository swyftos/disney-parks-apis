package na0;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.StateSet;
import com.newrelic.agent.android.instrumentation.Instrumented;
import i4.d;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Instrumented
public class a {
    private static final int[] a = {R.attr.state_pressed};
    private static final int[] b = {R.attr.state_focused};
    private static final int[] c = {R.attr.state_selected, R.attr.state_pressed};
    private static final int[] d = {R.attr.state_selected};
    private static final int[] e = {R.attr.state_enabled, R.attr.state_pressed};
    static final String f = a.class.getSimpleName();

    private a() {
    }

    public static ColorStateList a(ColorStateList colorStateList) {
        int[] iArr = b;
        return new ColorStateList(new int[][]{d, iArr, StateSet.NOTHING}, new int[]{c(colorStateList, c), c(colorStateList, iArr), c(colorStateList, a)});
    }

    private static int b(int i) {
        return d.l(i, Math.min(Color.alpha(i) * 2, 255));
    }

    private static int c(ColorStateList colorStateList, int[] iArr) {
        return b(colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0);
    }

    public static ColorStateList d(ColorStateList colorStateList) {
        return colorStateList != null ? colorStateList : ColorStateList.valueOf(0);
    }

    public static boolean e(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }
}
