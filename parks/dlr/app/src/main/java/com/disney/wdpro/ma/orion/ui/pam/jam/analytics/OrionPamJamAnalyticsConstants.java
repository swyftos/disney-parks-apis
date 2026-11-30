package com.disney.wdpro.ma.orion.ui.pam.jam.analytics;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/analytics/OrionPamJamAnalyticsConstants;", "", "<init>", "()V", "STORE_KEY", "", "STORE_VALUE", "BWGS_SINGLE_PASS_LOAD_STATE", "BWGS_MULTI_PASS_LOAD_STATE", "BWGS_PREMIER_PASS_LOAD_STATE", "ACTION_LIGHTNING_LANE_TEMPLATE", "ACTION_PREMIER_TEMPLATE", "getAction", "resortPrefix", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamJamAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    private static final String ACTION_LIGHTNING_LANE_TEMPLATE = "%s_lightninglane_%smodification_selectpartyconflict_click";

    @NotNull
    private static final String ACTION_PREMIER_TEMPLATE = "%s_premierpass_modification_selectpartyconflict_click";

    @NotNull
    public static final String BWGS_MULTI_PASS_LOAD_STATE = "modification/experience/lightninglane/multipassmodification/selectpartyconflict";

    @NotNull
    public static final String BWGS_PREMIER_PASS_LOAD_STATE = "modification/experience/premierpass/modification/selectpartyconflict";

    @NotNull
    public static final String BWGS_SINGLE_PASS_LOAD_STATE = "modification/experience/lightninglane/singlepassmodification/selectpartyconflict";

    @NotNull
    public static final OrionPamJamAnalyticsConstants INSTANCE = new OrionPamJamAnalyticsConstants();

    @NotNull
    public static final String STORE_KEY = "store";

    @NotNull
    public static final String STORE_VALUE = "Experience";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModifyState.values().length];
            try {
                iArr[ModifyState.PREMIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModifyState.MULTI_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModifyState.SINGLE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private OrionPamJamAnalyticsConstants() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getAction(@NotNull String resortPrefix, @NotNull ModifyState modifyState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(resortPrefix, "resortPrefix");
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        int i = WhenMappings.$EnumSwitchMapping$0[modifyState.ordinal()];
        if (i == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(ACTION_PREMIER_TEMPLATE, Arrays.copyOf(new Object[]{resortPrefix}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i == 2) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(ACTION_LIGHTNING_LANE_TEMPLATE, Arrays.copyOf(new Object[]{resortPrefix, "multipass"}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(ACTION_LIGHTNING_LANE_TEMPLATE, Arrays.copyOf(new Object[]{resortPrefix, OrionDeepLinkConstants.PAM_MODIFY_PASS}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
