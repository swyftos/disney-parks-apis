package com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.a;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityDelegate;", "Landroidx/core/view/a;", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityActions;", "accessibilityActions", "", "setActions", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityActions;)V", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityEvent;", MMEConstants.CUSTOM_INFO_LOG, "onInitializeAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "", "wasExpectedArrivalDateFocused", "Z", "isArrivalTimeFocused", "wasStandardResortTimeFocused", "actions", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/TimeAccessibilityActions;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimeAccessibilityDelegate extends a {
    public static final int $stable = 8;
    private TimeAccessibilityActions actions;
    private boolean isArrivalTimeFocused;
    private boolean wasExpectedArrivalDateFocused;
    private boolean wasStandardResortTimeFocused;

    public void onInitializeAccessibilityEvent(@NotNull View host, @NotNull AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        int id = host.getId();
        if (id == R.id.txt_expected_arrival_date && event.getEventType() == 65536) {
            this.wasExpectedArrivalDateFocused = true;
        } else if (id == R.id.txt_standard_checkin_time && event.getEventType() == 65536) {
            this.wasStandardResortTimeFocused = true;
        } else {
            TimeAccessibilityActions timeAccessibilityActions = null;
            if (id == R.id.modify_time_button && event.getEventType() == 32768 && !this.isArrivalTimeFocused) {
                this.isArrivalTimeFocused = true;
                if (this.wasExpectedArrivalDateFocused) {
                    this.wasExpectedArrivalDateFocused = false;
                    TimeAccessibilityActions timeAccessibilityActions2 = this.actions;
                    if (timeAccessibilityActions2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("actions");
                    } else {
                        timeAccessibilityActions = timeAccessibilityActions2;
                    }
                    timeAccessibilityActions.goToFirstItem();
                } else if (this.wasStandardResortTimeFocused) {
                    this.wasStandardResortTimeFocused = false;
                    TimeAccessibilityActions timeAccessibilityActions3 = this.actions;
                    if (timeAccessibilityActions3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("actions");
                    } else {
                        timeAccessibilityActions = timeAccessibilityActions3;
                    }
                    timeAccessibilityActions.goToLastItem();
                } else {
                    TimeAccessibilityActions timeAccessibilityActions4 = this.actions;
                    if (timeAccessibilityActions4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("actions");
                    } else {
                        timeAccessibilityActions = timeAccessibilityActions4;
                    }
                    timeAccessibilityActions.goToNextItem(host);
                }
            } else if (id == R.id.modify_time_button && event.getEventType() == 65536 && this.isArrivalTimeFocused) {
                this.isArrivalTimeFocused = false;
            } else if (id == R.id.modify_time_button && event.getEventType() == 1 && this.isArrivalTimeFocused) {
                this.isArrivalTimeFocused = false;
                TimeAccessibilityActions timeAccessibilityActions5 = this.actions;
                if (timeAccessibilityActions5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actions");
                } else {
                    timeAccessibilityActions = timeAccessibilityActions5;
                }
                timeAccessibilityActions.goToResortStandardTime();
            }
        }
        super.onInitializeAccessibilityEvent(host, event);
    }

    public final void setActions(@NotNull TimeAccessibilityActions accessibilityActions) {
        Intrinsics.checkNotNullParameter(accessibilityActions, "accessibilityActions");
        this.actions = accessibilityActions;
    }
}
