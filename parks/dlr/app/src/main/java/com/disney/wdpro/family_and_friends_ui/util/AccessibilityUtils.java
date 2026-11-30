package com.disney.wdpro.family_and_friends_ui.util;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0016\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "provider", "Lcom/disney/wdpro/commons/adapter/g;", "viewType", "", "textToAppend", "", "preAnnouncePositionInSection", "(Landroid/view/View;Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;Lcom/disney/wdpro/commons/adapter/g;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "prefix", "", "position", "total", "suffix", "getContentPositionInSection", "(Landroid/content/Context;Ljava/lang/String;IILjava/lang/String;)Ljava/lang/String;", "getViewType", "()I", "FIRST_POSITION", "I", "AccessibilityPositionAwareProvider", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityUtils {
    public static final int FIRST_POSITION = 0;

    @NotNull
    public static final AccessibilityUtils INSTANCE = new AccessibilityUtils();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "", "positionInGroup", "(Lcom/disney/wdpro/commons/adapter/g;)I", "sizeGroup", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AccessibilityPositionAwareProvider {
        int positionInGroup(@NotNull g recyclerViewType);

        int sizeGroup(@NotNull g recyclerViewType);
    }

    private AccessibilityUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String getContentPositionInSection(@Nullable Context context, @Nullable String prefix, int position, int total, @Nullable String suffix) {
        String string = new d(context).f(prefix).m(String.valueOf(position)).g(R.string.cb_accessibility_of_suffix).f(String.valueOf(total)).m(suffix).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getViewType() {
        return 16384;
    }

    @JvmStatic
    public static final void preAnnouncePositionInSection(@NotNull View view, @NotNull final AccessibilityPositionAwareProvider provider, @NotNull final g viewType, @Nullable final String textToAppend) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.preAnnouncePositionInSection.1
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int action, Bundle args) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Object systemService = view2.getContext().getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                if (accessibilityManager.isEnabled() && action == 64) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    AccessibilityPositionAwareProvider accessibilityPositionAwareProvider = provider;
                    g gVar = viewType;
                    String str = textToAppend;
                    accessibilityEventObtain.setSource(view2);
                    accessibilityEventObtain.setEventType(AccessibilityUtils.INSTANCE.getViewType());
                    accessibilityEventObtain.setClassName(accessibilityEventObtain.getClass().getName());
                    accessibilityEventObtain.setPackageName(view2.getContext().getPackageName());
                    accessibilityEventObtain.getText().add(0, AccessibilityUtils.getContentPositionInSection(view2.getContext(), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(view2.getContext(), R.array.fnf_accessibility_invitation, new String[0]), accessibilityPositionAwareProvider.positionInGroup(gVar), accessibilityPositionAwareProvider.sizeGroup(gVar), str));
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
                return super.performAccessibilityAction(view2, action, args);
            }
        });
    }
}
