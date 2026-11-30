package androidx.camera.core.processing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class TargetUtils {
    private TargetUtils() {
    }

    public static void checkSupportedTargets(Collection<Integer> collection, int i6) {
        x4.j.b(collection.contains(Integer.valueOf(i6)), String.format(Locale.US, "Effects target %s is not in the supported list %s.", getHumanReadableName(i6), getHumanReadableNames(collection)));
    }

    public static String getHumanReadableName(int i6) {
        ArrayList arrayList = new ArrayList();
        if ((i6 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i6 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i6 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    private static String getHumanReadableNames(Collection<Integer> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(getHumanReadableName(it.next().intValue()));
        }
        return "[" + String.join(", ", arrayList) + "]";
    }

    public static int getNumberOfTargets(int i6) {
        int i7 = 0;
        while (i6 != 0) {
            i7 += i6 & 1;
            i6 >>= 1;
        }
        return i7;
    }

    public static boolean isSuperset(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}
