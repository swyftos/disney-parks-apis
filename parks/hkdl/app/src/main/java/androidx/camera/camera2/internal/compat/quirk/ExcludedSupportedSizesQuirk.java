package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Quirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ExcludedSupportedSizesQuirk implements Quirk {
    private static final String TAG = "ExcludedSupportedSizesQuirk";

    private List<Size> getOnePlus6ExcludedSizes(String str, int i6) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i6 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    private List<Size> getOnePlus6TExcludedSizes(String str, int i6) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i6 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    private static boolean isOnePlus6() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean isOnePlus6T() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    static boolean load() {
        return isOnePlus6() || isOnePlus6T();
    }

    public List<Size> getExcludedSizes(String str, int i6) {
        if (isOnePlus6()) {
            return getOnePlus6ExcludedSizes(str, i6);
        }
        if (isOnePlus6T()) {
            return getOnePlus6TExcludedSizes(str, i6);
        }
        Logger.w(TAG, "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }
}
