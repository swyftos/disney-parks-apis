package com.disney.wdpro.support.accessibility.delegate;

import android.content.Context;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.ExpandableView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandableViewCustomA11yActionDelegate.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/accessibility/delegate/ExpandableViewCustomA11yActionDelegate;", "Landroidx/core/view/AccessibilityDelegateCompat;", "expandableView", "Lcom/disney/wdpro/support/widget/ExpandableView;", "(Lcom/disney/wdpro/support/widget/ExpandableView;)V", "getActionSuffix", "", "onInitializeAccessibilityNodeInfo", "", "host", "Landroid/view/View;", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ExpandableViewCustomA11yActionDelegate extends AccessibilityDelegateCompat {
    private final ExpandableView expandableView;

    public ExpandableViewCustomA11yActionDelegate(ExpandableView expandableView) {
        Intrinsics.checkNotNullParameter(expandableView, "expandableView");
        this.expandableView = expandableView;
    }

    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        info.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, getActionSuffix()));
    }

    private final CharSequence getActionSuffix() {
        Context context = this.expandableView.getContext();
        String string = this.expandableView.isExpanded() ? context.getString(R.string.accessibility_expandable_custom_action_collapse) : context.getString(R.string.accessibility_expandable_custom_action_expand);
        Intrinsics.checkNotNullExpressionValue(string, "expandableView.context.r…ion_expand)\n            }");
        return string;
    }
}
