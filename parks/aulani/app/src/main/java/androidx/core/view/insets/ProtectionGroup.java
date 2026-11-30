package androidx.core.view.insets;

import android.graphics.RectF;
import androidx.core.graphics.Insets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class ProtectionGroup implements SystemBarStateMonitor.Callback {
    private int mAnimationCount;
    private boolean mDisposed;
    private Insets mInsets;
    private Insets mInsetsIgnoringVisibility;
    private final SystemBarStateMonitor mMonitor;
    private final ArrayList<Protection> mProtections;

    ProtectionGroup(SystemBarStateMonitor r2, List<Protection> r3) {
        this.mProtections = new ArrayList();
        this.mInsets = Insets.NONE;
        this.mInsetsIgnoringVisibility = Insets.NONE;
        addProtections(r3, false);
        addProtections(r3, true);
        r2.addCallback(this);
        this.mMonitor = r2;
    }

    private void addProtections(List<Protection> r5, boolean r6) {
        int r0 = r5.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L13;
        Protection r2 = r5.get(r1);
        if (r2.occupiesCorners() != r6) goto L10;
        Object r3 = r2.getController();
        if (r3 != null) goto L12;
        r2.setController(this);
        this.mProtections.add(r2);
        goto L10
    L12:
        throw new IllegalStateException(r2 + " is already controlled by " + r3);
    L10:
        r1 = r1 + 1;
        goto L3
    }

    private void updateInsets() {
        Insets r0 = Insets.NONE;
        int r1 = this.mProtections.size() - 1;
    L3:
        if (r1 < 0) goto L5;
        r0 = Insets.max(r0, this.mProtections.get(r1).dispatchInsets(this.mInsets, this.mInsetsIgnoringVisibility, r0));
        r1 = r1 - 1;
        goto L3
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.Callback
    public void onInsetsChanged(Insets r1, Insets r2) {
        this.mInsets = r1;
        this.mInsetsIgnoringVisibility = r2;
        updateInsets();
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.Callback
    public void onColorHintChanged(int r3) {
        int r0 = this.mProtections.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        this.mProtections.get(r0).dispatchColorHint(r3);
        r0 = r0 - 1;
        goto L3
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.Callback
    public void onAnimationStart() {
        this.mAnimationCount++;
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.Callback
    public void onAnimationProgress(int r7, Insets r8, RectF r9) {
        Insets r0 = this.mInsetsIgnoringVisibility;
        int r1 = this.mProtections.size() - 1;
    L3:
        if (r1 < 0) goto L33;
        Protection r3 = this.mProtections.get(r1);
        int r4 = r3.getSide();
        if ((r4 & r7) == 0) goto L32;
        r3.setSystemVisible(true);
        if (r4 == 1) goto L29;
        if (r4 == 2) goto L25;
        if (r4 == 4) goto L21;
        if (r4 != 8) goto L32;
        if (r0.bottom <= 0) goto L19;
        r3.setSystemInsetAmount(r8.bottom / r0.bottom);
    L19:
        r3.setSystemAlpha(r9.bottom);
        goto L32
    L21:
        if (r0.right <= 0) goto L23;
        r3.setSystemInsetAmount(r8.right / r0.right);
    L23:
        r3.setSystemAlpha(r9.right);
        goto L32
    L25:
        if (r0.top <= 0) goto L27;
        r3.setSystemInsetAmount(r8.top / r0.top);
    L27:
        r3.setSystemAlpha(r9.top);
        goto L32
    L29:
        if (r0.left <= 0) goto L31;
        r3.setSystemInsetAmount(r8.left / r0.left);
    L31:
        r3.setSystemAlpha(r9.left);
    L32:
        r1 = r1 - 1;
        goto L3
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.Callback
    public void onAnimationEnd() {
        int r0 = this.mAnimationCount;
        if (r0 <= 0) goto L5;
        boolean r2 = true;
    L6:
        int r1 = r0 - 1;
        this.mAnimationCount = r1;
        if (r2 == false) goto L11;
        if (r1 != 0) goto L12;
        updateInsets();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r2 = false;
        goto L6
    }

    int size() {
        return this.mProtections.size();
    }

    Protection getProtection(int r1) {
        return this.mProtections.get(r1);
    }

    void dispose() {
        if (this.mDisposed == false) goto L5;
        return;
    L5:
        this.mDisposed = true;
        this.mMonitor.removeCallback(this);
        int r1 = this.mProtections.size() - 1;
    L6:
        if (r1 < 0) goto L8;
        this.mProtections.get(r1).setController(null);
        r1 = r1 - 1;
        goto L6
    L8:
        this.mProtections.clear();
    }
}
