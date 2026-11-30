package com.disney.wdpro.eservices_ui.commons.ui.fragments.accessibility;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.a;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate;", "Landroidx/core/view/a;", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate$AccessibilityListener;", "listener", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate$AccessibilityListener;)V", "Landroid/view/ViewGroup;", "host", "Landroid/view/View;", CheckInServiceConstantsKt.PROPERTY_CHILD, "Landroid/view/accessibility/AccessibilityEvent;", "event", "", "onRequestSendAccessibilityEvent", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate$AccessibilityListener;", "AccessibilityListener", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EservicesAccessibilityDelegate extends a {

    @NotNull
    private final AccessibilityListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/accessibility/EservicesAccessibilityDelegate$AccessibilityListener;", "", "setRecyclerViewAsImportantForAccessibility", "", "isImportant", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AccessibilityListener {
        void setRecyclerViewAsImportantForAccessibility(boolean isImportant);
    }

    public EservicesAccessibilityDelegate(@NotNull AccessibilityListener accessibilityListener) {
        Intrinsics.checkNotNullParameter(accessibilityListener, "listener");
        this.listener = accessibilityListener;
    }

    public boolean onRequestSendAccessibilityEvent(@NotNull ViewGroup host, @NotNull View child, @NotNull AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(child, CheckInServiceConstantsKt.PROPERTY_CHILD);
        Intrinsics.checkNotNullParameter(event, "event");
        if (host.getId() == R.id.snowball_header && event.getEventType() == 65536) {
            this.listener.setRecyclerViewAsImportantForAccessibility(true);
        }
        return super.onRequestSendAccessibilityEvent(host, child, event);
    }
}
