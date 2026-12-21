package androidx.test.uiautomator;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class EventCondition<R> extends Condition<AccessibilityEvent, Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.test.uiautomator.Condition
    public abstract Boolean apply(AccessibilityEvent accessibilityEvent);

    abstract Object getResult();
}
