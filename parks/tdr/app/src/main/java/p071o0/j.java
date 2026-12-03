package p071o0;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* JADX INFO: compiled from: AccessibilityRecordCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j {
    @Deprecated
    public static void a(AccessibilityRecord accessibilityRecord, int i5) {
        accessibilityRecord.setMaxScrollX(i5);
    }

    @Deprecated
    public static void b(AccessibilityRecord accessibilityRecord, int i5) {
        accessibilityRecord.setMaxScrollY(i5);
    }

    @Deprecated
    public static void c(AccessibilityRecord accessibilityRecord, View view, int i5) {
        accessibilityRecord.setSource(view, i5);
    }
}
