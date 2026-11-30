package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.R;
import androidx.core.graphics.Insets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class ProtectionLayout extends FrameLayout {
    private static final Object PROTECTION_VIEW = null;
    private ProtectionGroup mGroup;
    private final List<Protection> mProtections;

    static {
        PROTECTION_VIEW = new Object();
    }

    public ProtectionLayout(Context r1) {
        super(r1);
        this.mProtections = new ArrayList();
    }

    public ProtectionLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ProtectionLayout(Context r2, AttributeSet r3, int r4) {
        this(r2, r3, r4, 0);
    }

    public ProtectionLayout(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        this.mProtections = new ArrayList();
    }

    public ProtectionLayout(Context r1, List<Protection> r2) {
        super(r1);
        this.mProtections = new ArrayList();
        setProtections(r2);
    }

    public void setProtections(List<Protection> r2) {
        this.mProtections.clear();
        this.mProtections.addAll(r2);
        if (isAttachedToWindow() == false) goto L6;
        removeProtectionViews();
        addProtectionViews();
        requestApplyInsets();
        return;
    }

    private SystemBarStateMonitor getOrInstallSystemBarStateMonitor() {
        ViewGroup r2 = (ViewGroup) getRootView();
        Object r0 = r2.getTag(R.id.tag_system_bar_state_monitor);
        if ((r0 instanceof SystemBarStateMonitor) == true) goto L5;
        SystemBarStateMonitor r1 = new SystemBarStateMonitor(r2);
        r2.setTag(R.id.tag_system_bar_state_monitor, r1);
        return r1;
    L5:
        return (SystemBarStateMonitor) r0;
    }

    private void maybeUninstallSystemBarStateMonitor() {
        ViewGroup r2 = (ViewGroup) getRootView();
        Object r0 = r2.getTag(R.id.tag_system_bar_state_monitor);
        if ((r0 instanceof SystemBarStateMonitor) == false) goto L10;
        SystemBarStateMonitor r1 = (SystemBarStateMonitor) r0;
        if (r1.hasCallback() == false) goto L8;
        return;
    L8:
        r1.detachFromWindow();
        r2.setTag(R.id.tag_system_bar_state_monitor, null);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mGroup == null) goto L5;
        removeProtectionViews();
    L5:
        addProtectionViews();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeProtectionViews();
        maybeUninstallSystemBarStateMonitor();
    }

    private void addProtectionViews() {
        if (this.mProtections.isEmpty() == true) goto L8;
        this.mGroup = new ProtectionGroup(getOrInstallSystemBarStateMonitor(), this.mProtections);
        int r0 = getChildCount();
        int r1 = this.mGroup.size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L10;
        Protection r3 = this.mGroup.getProtection(r2);
        addProtectionView(getContext(), r2 + r0, r3);
        r2 = r2 + 1;
        goto L6
    L10:
        return;
    }

    private void removeProtectionViews() {
        if (this.mGroup == null) goto L11;
        removeViews(getChildCount() - this.mGroup.size(), this.mGroup.size());
        int r0 = this.mGroup.size();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        this.mGroup.getProtection(r1).getAttributes().setCallback(null);
        r1 = r1 + 1;
        goto L6
    L8:
        this.mGroup.dispose();
        this.mGroup = null;
        return;
    }

    private void addProtectionView(Context r7, int r8, Protection r9) {
        Protection.Attributes r0 = r9.getAttributes();
        int r1 = r9.getSide();
        int r3 = 4;
        int r4 = -1;
        if (r1 != 1) goto L5;
        int r10 = r0.getWidth();
        int r2 = 3;
    L15:
        r4 = r10;
        int r11 = -1;
    L16:
        final FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(r4, r11, r2);
        Insets r12 = r0.getMargin();
        r5.leftMargin = r12.left;
        r5.topMargin = r12.top;
        r5.rightMargin = r12.right;
        r5.bottomMargin = r12.bottom;
        final View r13 = new View(r7);
        r13.setTag(PROTECTION_VIEW);
        r13.setTranslationX(r0.getTranslationX());
        r13.setTranslationY(r0.getTranslationY());
        r13.setAlpha(r0.getAlpha());
        if (r0.isVisible() == false) goto L19;
        r3 = 0;
    L19:
        r13.setVisibility(r3);
        r13.setBackground(r0.getDrawable());
        r0.setCallback(new AnonymousClass1(this, r5, r13));
        addView(r13, r8, r5);
        return;
    L5:
        if (r1 == 2) goto L13;
        if (r1 != 4) goto L8;
        r10 = r0.getWidth();
        r2 = 5;
        goto L15
    L8:
        if (r1 != 8) goto L11;
        r11 = r0.getHeight();
        r2 = 80;
        goto L16
    L11:
        throw new IllegalArgumentException("Unexpected side: " + r9.getSide());
    L13:
        r11 = r0.getHeight();
        r2 = 48;
        goto L16
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        if (r3 != null) goto L4;
    L13:
        super.addView(r3, r4, r5);
        return;
    L4:
        if (r3.getTag() == PROTECTION_VIEW) goto L13;
        ProtectionGroup r0 = this.mGroup;
        if (r0 == null) goto L8;
        int r1 = r0.size();
    L9:
        int r2 = getChildCount() - r1;
        if (r4 > r2) goto L12;
        if (r4 >= 0) goto L13;
    L12:
        r4 = r2;
        goto L13
    L8:
        r1 = 0;
        goto L9
    }
}
