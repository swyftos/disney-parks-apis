package com.disney.wdpro.ma.support.list_ui.adapter.accessibility;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/accessibility/MAAccessibilityFocusableTitleViewType;", "", "accessibilityFocusId", "", "getAccessibilityFocusId", "()I", "Companion", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAAccessibilityFocusableTitleViewType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int NO_ACCESSIBILITY_FOCUS_ID = -1;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/accessibility/MAAccessibilityFocusableTitleViewType$Companion;", "", "<init>", "()V", "NO_ACCESSIBILITY_FOCUS_ID", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int NO_ACCESSIBILITY_FOCUS_ID = -1;

        private Companion() {
        }
    }

    int getAccessibilityFocusId();
}
