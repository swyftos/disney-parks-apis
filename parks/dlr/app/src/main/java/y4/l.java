package y4;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityRecord f22953a;

    @Deprecated
    public l(Object obj) {
        this.f22953a = (AccessibilityRecord) obj;
    }

    @Deprecated
    public static void b(AccessibilityRecord accessibilityRecord, int i6) {
        accessibilityRecord.setMaxScrollX(i6);
    }

    @Deprecated
    public static void c(AccessibilityRecord accessibilityRecord, int i6) {
        accessibilityRecord.setMaxScrollY(i6);
    }

    @Deprecated
    public static void e(AccessibilityRecord accessibilityRecord, View view, int i6) {
        accessibilityRecord.setSource(view, i6);
    }

    @Deprecated
    public void a(CharSequence charSequence) {
        this.f22953a.setContentDescription(charSequence);
    }

    @Deprecated
    public void d(boolean z5) {
        this.f22953a.setScrollable(z5);
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        AccessibilityRecord accessibilityRecord = this.f22953a;
        if (accessibilityRecord == null) {
            return lVar.f22953a == null;
        }
        return accessibilityRecord.equals(lVar.f22953a);
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f22953a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }
}
