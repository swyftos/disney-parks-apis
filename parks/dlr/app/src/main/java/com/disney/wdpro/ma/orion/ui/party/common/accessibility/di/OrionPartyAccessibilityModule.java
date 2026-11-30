package com.disney.wdpro.ma.orion.ui.party.common.accessibility.di;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyAccessibilityGenieGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyAccessibilityGenieGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MADefaultPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0014H\u0001¢\u0006\u0002\b\u0015J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0018H\u0001¢\u0006\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/di/OrionPartyAccessibilityModule;", "", "<init>", "()V", "provideMAAccessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "context", "Landroid/content/Context;", "provideMAAccessibilityManager$orion_ui_release", "provideOrionPartyAccessibilityEligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "helper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityEligibleGuestHelper;", "provideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_release", "provideOrionPartyAccessibilityGenieGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyAccessibilityGenieGuestHelper;", "provideOrionPartyAccessibilityGenieGuestHelper$orion_ui_release", "provideOrionPartyAccessibilityNotEligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityNotEligibleGuestHelper;", "provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release", "provideMAPartyAccessibilityGuestOnClickHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper;", "provideMAPartyAccessibilityGuestOnClickHelper$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartyAccessibilityModule {
    public static final int $stable = 0;

    @NotNull
    public final MAAccessibilityManager provideMAAccessibilityManager$orion_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    @NotNull
    public final MAPartyAccessibilityGuestOnClickHelper provideMAPartyAccessibilityGuestOnClickHelper$orion_ui_release(@NotNull MADefaultPartyAccessibilityGuestOnClickHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionPartyAccessibilityEligibleGuestHelper provideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_release(@NotNull OrionDefaultPartyAccessibilityEligibleGuestHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionPartyAccessibilityGenieGuestHelper provideOrionPartyAccessibilityGenieGuestHelper$orion_ui_release(@NotNull OrionDefaultPartyAccessibilityGenieGuestHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final OrionPartyAccessibilityNotEligibleGuestHelper provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(@NotNull OrionDefaultPartyAccessibilityNotEligibleGuestHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }
}
