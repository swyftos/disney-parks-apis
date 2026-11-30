package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i extends View.AccessibilityDelegate {
    public final /* synthetic */ j.a a;

    public i(j.a aVar) {
        this.a = aVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.a.b.isChecked());
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(((RecyclerView.ViewHolder) this.a).itemView.getContext()) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        CheckBox checkBox = this.a.b;
        checkBox.setChecked(!checkBox.isChecked());
        return true;
    }
}
