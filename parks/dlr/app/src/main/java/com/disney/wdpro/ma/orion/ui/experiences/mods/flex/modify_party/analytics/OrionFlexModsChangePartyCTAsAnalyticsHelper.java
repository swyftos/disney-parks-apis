package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "isSelected", "", "trackSelectAll", "(Z)V", "trackSelectGuest", "trackConfirm", "()V", "", "", "contextMap", "Ljava/util/Map;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsChangePartyCTAsAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_CONFIRM_PARTY = "ConfirmParty_Confirm";

    @NotNull
    private static final String ACTION_DESELECT_ALL = "ConfirmParty_DeselectAll";

    @NotNull
    private static final String ACTION_DESELECT_GUEST = "ConfirmParty_DeselectGuest";

    @NotNull
    private static final String ACTION_SELECT_ALL = "ConfirmParty_SelectAll";

    @NotNull
    private static final String ACTION_SELECT_GUEST = "ConfirmParty_SelectGuest";

    @NotNull
    private static final String VALUE_FLOW_NAME = "Genie_Plus_Modification";

    @NotNull
    private static final String VALUE_LINK_CATEGORY = "GeniePlusModify";

    @NotNull
    private final Map<String, String> contextMap;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyCTAsAnalyticsHelper$Companion;", "", "<init>", "()V", "ACTION_CONFIRM_PARTY", "", "ACTION_SELECT_ALL", "ACTION_DESELECT_ALL", "ACTION_SELECT_GUEST", "ACTION_DESELECT_GUEST", "VALUE_LINK_CATEGORY", "VALUE_FLOW_NAME", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionFlexModsChangePartyCTAsAnalyticsHelper(@NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.contextMap = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusModify"), TuplesKt.to("flow.name", "Genie_Plus_Modification")});
    }

    public final void trackConfirm() {
        getAnalyticsHelper().b("ConfirmParty_Confirm", this.contextMap);
    }

    public final void trackSelectAll(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? "ConfirmParty_SelectAll" : "ConfirmParty_DeselectAll", this.contextMap);
    }

    public final void trackSelectGuest(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? "ConfirmParty_SelectGuest" : "ConfirmParty_DeselectGuest", this.contextMap);
    }
}
