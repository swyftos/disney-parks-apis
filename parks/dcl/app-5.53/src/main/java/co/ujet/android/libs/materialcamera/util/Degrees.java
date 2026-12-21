package co.ujet.android.libs.materialcamera.util;

import android.content.Context;
import android.view.WindowManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Degrees {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityOrientation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DegreeUnits {
    }

    public static int a(int i, int i2, boolean z) {
        boolean zA = a(i2);
        if (i2 == 0) {
            i2 = 360;
        }
        int i3 = i - i2;
        if (i3 == 360) {
            i3 = 0;
        } else if (i3 > 360) {
            do {
                i3 -= 360;
            } while (i3 > 360);
        } else if (i3 < 0) {
            do {
                i3 += 360;
            } while (i3 < 0);
        }
        if (!zA || !z) {
            return i3;
        }
        if (i3 != 0) {
            if (i3 == 90) {
                return 270;
            }
            if (i3 == 270) {
                return 90;
            }
            if (i3 != 360) {
                return 0;
            }
        }
        return 180;
    }

    public static boolean a(int i) {
        return i == 90 || i == 270;
    }

    public static boolean b(int i) {
        return i == 0 || i == 180 || i == 360;
    }

    public static boolean b(Context context) {
        return a(a(context));
    }

    public static int a(Context context) {
        int rotation = ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }
}
