package com.disney.wdpro.photopass_plus.accessibility;

import android.view.View;
import androidx.core.view.a;
import com.google.common.base.y;
import java.util.HashMap;
import java.util.Map;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class AccessibilityDelegateManager extends a {
    private String onInitializeAccessibilityInfoText;
    private boolean isSelected = false;
    private boolean isFocusable = false;
    private Map<Integer, String> addedActions = new HashMap();
    private Map<Integer, String> removedActions = new HashMap();

    private void configureActionsAdded(j jVar) {
        for (Integer num : this.addedActions.keySet()) {
            jVar.b(new j.a(num.intValue(), this.addedActions.get(num)));
        }
    }

    private void configureActionsRemoved(j jVar) {
        for (Integer num : this.removedActions.keySet()) {
            jVar.h0(new j.a(num.intValue(), this.removedActions.get(num)));
        }
    }

    private void configureFocusableNode(j jVar) {
        jVar.B0(this.isFocusable);
    }

    private void configureSelectionNode(j jVar) {
        jVar.V0(this.isSelected);
    }

    private void configureTextForAccessibilityInitialization(j jVar) {
        if (y.b(this.onInitializeAccessibilityInfoText)) {
            return;
        }
        jVar.a1(this.onInitializeAccessibilityInfoText);
    }

    private String getOnInitializeNodeInfoText() {
        return this.onInitializeAccessibilityInfoText;
    }

    public void addAction(int i, String str) {
        this.addedActions.put(Integer.valueOf(i), str);
        this.removedActions.remove(Integer.valueOf(i));
    }

    public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        configureActionsAdded(jVar);
        configureActionsRemoved(jVar);
        configureTextForAccessibilityInitialization(jVar);
        configureSelectionNode(jVar);
        configureFocusableNode(jVar);
        jVar.B0(true);
    }

    public void removeAction(int i, String str) {
        this.removedActions.put(Integer.valueOf(i), str);
        this.addedActions.remove(Integer.valueOf(i));
    }

    public void setIsFocusable(boolean z) {
        this.isFocusable = z;
    }

    public void setIsSelected(boolean z) {
        this.isSelected = z;
    }

    public void setOnInitializeNodeInfoText(String str) {
        this.onInitializeAccessibilityInfoText = str;
    }
}
