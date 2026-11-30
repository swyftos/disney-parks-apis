package com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.a;
import com.coroutines.MMEConstants;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.util.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/ExpandedCollapsedAccessibilityDelegate;", "Landroidx/core/view/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityEvent;", MMEConstants.CUSTOM_INFO_LOG, "", "onInitializeAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "titleTv", "Ljava/lang/String;", "getTitleTv", "()Ljava/lang/String;", "setTitleTv", "(Ljava/lang/String;)V", "", "isExpanded", "Z", "()Z", "setExpanded", "(Z)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpandedCollapsedAccessibilityDelegate extends a {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private boolean isExpanded;

    @Nullable
    private String titleTv;

    public ExpandedCollapsedAccessibilityDelegate(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isExpanded = true;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final String getTitleTv() {
        return this.titleTv;
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public void onInitializeAccessibilityEvent(@NotNull View host, @NotNull AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onInitializeAccessibilityEvent(host, event);
        if (event.getEventType() == 32768) {
            d dVar = new d(this.context);
            dVar.m(this.titleTv);
            b.h(host, dVar.toString());
        }
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public final void setTitleTv(@Nullable String str) {
        this.titleTv = str;
    }
}
