package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getString", "", "internalLink", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "Links", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionInternalDeepLinks {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "", "<init>", "()V", "MyGenieDay", OrionCommonAnalyticsConstants.VALUE_GENIE_PLUS, "Selection", "Flex", "Cancel", "FlexMod", "ModRedeem", "ViewMyMap", "Pam", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Cancel;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Flex;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$FlexMod;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$GeniePlus;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$ModRedeem;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$MyGenieDay;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Selection;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$ViewMyMap;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Links {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Cancel;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "entitlementId", "", "<init>", "(Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Cancel extends Links {
            public static final int $stable = 0;

            @NotNull
            private final String entitlementId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Cancel(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "entitlementId");
                this.entitlementId = str;
            }

            public static /* synthetic */ Cancel copy$default(Cancel cancel, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cancel.entitlementId;
                }
                return cancel.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            public final Cancel copy(@NotNull String entitlementId) {
                Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
                return new Cancel(entitlementId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Cancel) && Intrinsics.areEqual(this.entitlementId, ((Cancel) other).entitlementId);
            }

            @NotNull
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            public int hashCode() {
                return this.entitlementId.hashCode();
            }

            @NotNull
            public String toString() {
                return "Cancel(entitlementId=" + this.entitlementId + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$FlexMod;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "entitlementId", "", "parkId", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "facilityDbId", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Z)V", "getEntitlementId", "()Ljava/lang/String;", "getParkId", "getOnboardedGuestIds", "()Ljava/util/List;", "getFacilityDbId", "getExperienceId", "getShowCloseIcon", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FlexMod extends Links {
            public static final int $stable = 8;

            @NotNull
            private final String entitlementId;

            @NotNull
            private final String experienceId;

            @NotNull
            private final String facilityDbId;

            @NotNull
            private final List<String> onboardedGuestIds;

            @NotNull
            private final String parkId;
            private final boolean showCloseIcon;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FlexMod(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull String str4, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "entitlementId");
                Intrinsics.checkNotNullParameter(str2, "parkId");
                Intrinsics.checkNotNullParameter(list, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
                Intrinsics.checkNotNullParameter(str3, "facilityDbId");
                Intrinsics.checkNotNullParameter(str4, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
                this.entitlementId = str;
                this.parkId = str2;
                this.onboardedGuestIds = list;
                this.facilityDbId = str3;
                this.experienceId = str4;
                this.showCloseIcon = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ FlexMod copy$default(FlexMod flexMod, String str, String str2, List list, String str3, String str4, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = flexMod.entitlementId;
                }
                if ((i & 2) != 0) {
                    str2 = flexMod.parkId;
                }
                if ((i & 4) != 0) {
                    list = flexMod.onboardedGuestIds;
                }
                if ((i & 8) != 0) {
                    str3 = flexMod.facilityDbId;
                }
                if ((i & 16) != 0) {
                    str4 = flexMod.experienceId;
                }
                if ((i & 32) != 0) {
                    z = flexMod.showCloseIcon;
                }
                String str5 = str4;
                boolean z2 = z;
                return flexMod.copy(str, str2, list, str3, str5, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final List<String> component3() {
                return this.onboardedGuestIds;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getFacilityDbId() {
                return this.facilityDbId;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getExperienceId() {
                return this.experienceId;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getShowCloseIcon() {
                return this.showCloseIcon;
            }

            @NotNull
            public final FlexMod copy(@NotNull String entitlementId, @NotNull String parkId, @NotNull List<String> onboardedGuestIds, @NotNull String facilityDbId, @NotNull String experienceId, boolean showCloseIcon) {
                Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                Intrinsics.checkNotNullParameter(onboardedGuestIds, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY);
                Intrinsics.checkNotNullParameter(facilityDbId, "facilityDbId");
                Intrinsics.checkNotNullParameter(experienceId, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
                return new FlexMod(entitlementId, parkId, onboardedGuestIds, facilityDbId, experienceId, showCloseIcon);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FlexMod)) {
                    return false;
                }
                FlexMod flexMod = (FlexMod) other;
                return Intrinsics.areEqual(this.entitlementId, flexMod.entitlementId) && Intrinsics.areEqual(this.parkId, flexMod.parkId) && Intrinsics.areEqual(this.onboardedGuestIds, flexMod.onboardedGuestIds) && Intrinsics.areEqual(this.facilityDbId, flexMod.facilityDbId) && Intrinsics.areEqual(this.experienceId, flexMod.experienceId) && this.showCloseIcon == flexMod.showCloseIcon;
            }

            @NotNull
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            public final String getExperienceId() {
                return this.experienceId;
            }

            @NotNull
            public final String getFacilityDbId() {
                return this.facilityDbId;
            }

            @NotNull
            public final List<String> getOnboardedGuestIds() {
                return this.onboardedGuestIds;
            }

            @NotNull
            public final String getParkId() {
                return this.parkId;
            }

            public final boolean getShowCloseIcon() {
                return this.showCloseIcon;
            }

            public int hashCode() {
                return (((((((((this.entitlementId.hashCode() * 31) + this.parkId.hashCode()) * 31) + this.onboardedGuestIds.hashCode()) * 31) + this.facilityDbId.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + Boolean.hashCode(this.showCloseIcon);
            }

            @NotNull
            public String toString() {
                return "FlexMod(entitlementId=" + this.entitlementId + ", parkId=" + this.parkId + ", onboardedGuestIds=" + this.onboardedGuestIds + ", facilityDbId=" + this.facilityDbId + ", experienceId=" + this.experienceId + ", showCloseIcon=" + this.showCloseIcon + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$ModRedeem;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "entitlementId", "", "<init>", "(Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ModRedeem extends Links {
            public static final int $stable = 0;

            @NotNull
            private final String entitlementId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ModRedeem(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "entitlementId");
                this.entitlementId = str;
            }

            public static /* synthetic */ ModRedeem copy$default(ModRedeem modRedeem, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = modRedeem.entitlementId;
                }
                return modRedeem.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            public final ModRedeem copy(@NotNull String entitlementId) {
                Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
                return new ModRedeem(entitlementId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ModRedeem) && Intrinsics.areEqual(this.entitlementId, ((ModRedeem) other).entitlementId);
            }

            @NotNull
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            public int hashCode() {
                return this.entitlementId.hashCode();
            }

            @NotNull
            public String toString() {
                return "ModRedeem(entitlementId=" + this.entitlementId + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$MyGenieDay;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", OrionDeepLinkConstants.TAB_KEY, "", OrionDeepLinkConstants.REFRESH_PLANS_KEY, "", "<init>", "(Ljava/lang/String;Z)V", "getTab", "()Ljava/lang/String;", "getRefreshPlans", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MyGenieDay extends Links {
            public static final int $stable = 0;

            @NotNull
            public static final String TAB_DAY = "day";

            @NotNull
            public static final String TAB_TIP = "tip";
            private final boolean refreshPlans;

            @NotNull
            private final String tab;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MyGenieDay(@NotNull String str, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.TAB_KEY);
                this.tab = str;
                this.refreshPlans = z;
            }

            public static /* synthetic */ MyGenieDay copy$default(MyGenieDay myGenieDay, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = myGenieDay.tab;
                }
                if ((i & 2) != 0) {
                    z = myGenieDay.refreshPlans;
                }
                return myGenieDay.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTab() {
                return this.tab;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getRefreshPlans() {
                return this.refreshPlans;
            }

            @NotNull
            public final MyGenieDay copy(@NotNull String tab, boolean refreshPlans) {
                Intrinsics.checkNotNullParameter(tab, OrionDeepLinkConstants.TAB_KEY);
                return new MyGenieDay(tab, refreshPlans);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MyGenieDay)) {
                    return false;
                }
                MyGenieDay myGenieDay = (MyGenieDay) other;
                return Intrinsics.areEqual(this.tab, myGenieDay.tab) && this.refreshPlans == myGenieDay.refreshPlans;
            }

            public final boolean getRefreshPlans() {
                return this.refreshPlans;
            }

            @NotNull
            public final String getTab() {
                return this.tab;
            }

            public int hashCode() {
                return (this.tab.hashCode() * 31) + Boolean.hashCode(this.refreshPlans);
            }

            @NotNull
            public String toString() {
                return "MyGenieDay(tab=" + this.tab + ", refreshPlans=" + this.refreshPlans + ")";
            }

            public /* synthetic */ MyGenieDay(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? true : z);
            }
        }

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\r\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\r\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/MAExternalDeepLinkFactory$MADeepLinkConfig;", "Landroid/os/Parcelable;", "<init>", "()V", "PurchaseAll", "PurchasePass", "PurchasePricing", "RollingExperienceSelection", "ModifyBundleProduct", "ModifyBundleExperience", "ModifySinglePass", "ModifyFacilityExperience", "Hub", "PremierPurchase", "ModifyPremier", "PremierTracker", "PremierRedeem", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$Hub;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleProduct;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyFacilityExperience;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyPremier;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PremierPurchase;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PremierRedeem;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PremierTracker;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchaseAll;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePricing;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class Pam extends Links implements MAExternalDeepLinkFactory.MADeepLinkConfig, Parcelable {
            public static final int $stable = 0;

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$Hub;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", "<init>", "()V", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Hub extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final Hub INSTANCE = new Hub();

                @NotNull
                public static final Parcelable.Creator<Hub> CREATOR = new Creator();

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<Hub> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Hub createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        parcel.readInt();
                        return Hub.INSTANCE;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Hub[] newArray(int i) {
                        return new Hub[i];
                    }
                }

                private Hub() {
                    super(null);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(1);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_LL_HUB_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.PLAN_ID_KEY, "", "<init>", "(Ljava/lang/String;)V", "getPlanId", "()Ljava/lang/String;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ModifyBundleExperience extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final Parcelable.Creator<ModifyBundleExperience> CREATOR = new Creator();

                @NotNull
                private final String planId;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<ModifyBundleExperience> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyBundleExperience createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new ModifyBundleExperience(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyBundleExperience[] newArray(int i) {
                        return new ModifyBundleExperience[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifyBundleExperience(@NotNull String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
                    this.planId = str;
                }

                public static /* synthetic */ ModifyBundleExperience copy$default(ModifyBundleExperience modifyBundleExperience, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = modifyBundleExperience.planId;
                    }
                    return modifyBundleExperience.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getPlanId() {
                    return this.planId;
                }

                @NotNull
                public final ModifyBundleExperience copy(@NotNull String planId) {
                    Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
                    return new ModifyBundleExperience(planId);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ModifyBundleExperience) && Intrinsics.areEqual(this.planId, ((ModifyBundleExperience) other).planId);
                }

                @NotNull
                public final String getPlanId() {
                    return this.planId;
                }

                public int hashCode() {
                    return this.planId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ModifyBundleExperience(planId=" + this.planId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.planId);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_MODIFY_EXPERIENCE_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleProduct;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getOnboardedGuestIds", "()Ljava/util/List;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ModifyBundleProduct extends Pam implements Parcelable {
                public static final int $stable = 8;

                @NotNull
                public static final Parcelable.Creator<ModifyBundleProduct> CREATOR = new Creator();

                @Nullable
                private final List<String> onboardedGuestIds;

                @NotNull
                private final String orderId;

                @NotNull
                private final String orderItemId;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<ModifyBundleProduct> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyBundleProduct createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new ModifyBundleProduct(parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyBundleProduct[] newArray(int i) {
                        return new ModifyBundleProduct[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifyBundleProduct(@NotNull String str, @NotNull String str2, @Nullable List<String> list) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    this.orderId = str;
                    this.orderItemId = str2;
                    this.onboardedGuestIds = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ ModifyBundleProduct copy$default(ModifyBundleProduct modifyBundleProduct, String str, String str2, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = modifyBundleProduct.orderId;
                    }
                    if ((i & 2) != 0) {
                        str2 = modifyBundleProduct.orderItemId;
                    }
                    if ((i & 4) != 0) {
                        list = modifyBundleProduct.onboardedGuestIds;
                    }
                    return modifyBundleProduct.copy(str, str2, list);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                @Nullable
                public final List<String> component3() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final ModifyBundleProduct copy(@NotNull String orderId, @NotNull String orderItemId, @Nullable List<String> onboardedGuestIds) {
                    Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(orderItemId, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    return new ModifyBundleProduct(orderId, orderItemId, onboardedGuestIds);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ModifyBundleProduct)) {
                        return false;
                    }
                    ModifyBundleProduct modifyBundleProduct = (ModifyBundleProduct) other;
                    return Intrinsics.areEqual(this.orderId, modifyBundleProduct.orderId) && Intrinsics.areEqual(this.orderItemId, modifyBundleProduct.orderItemId) && Intrinsics.areEqual(this.onboardedGuestIds, modifyBundleProduct.onboardedGuestIds);
                }

                @Nullable
                public final List<String> getOnboardedGuestIds() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                public int hashCode() {
                    int iHashCode = ((this.orderId.hashCode() * 31) + this.orderItemId.hashCode()) * 31;
                    List<String> list = this.onboardedGuestIds;
                    return iHashCode + (list == null ? 0 : list.hashCode());
                }

                @NotNull
                public String toString() {
                    return "ModifyBundleProduct(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", onboardedGuestIds=" + this.onboardedGuestIds + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.orderId);
                    dest.writeString(this.orderItemId);
                    dest.writeStringList(this.onboardedGuestIds);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_MODIFY_PRODUCT_REGISTER;
                }

                public /* synthetic */ ModifyBundleProduct(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, (i & 4) != 0 ? null : list);
                }
            }

            @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001+B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyFacilityExperience;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.PLAN_ID_KEY, "", OrionDeepLinkConstants.ORDER_ID_KEY, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "facilityId", OrionDeepLinkConstants.SELECTED_DATE_KEY, OrionDeepLinkConstants.MODIFY_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyFacilityExperience$ModifyType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyFacilityExperience$ModifyType;)V", "getPlanId", "()Ljava/lang/String;", "getOrderId", "getOrderItemId", "getFacilityId", "getSelectedDate", "getModifyType", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyFacilityExperience$ModifyType;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ModifyType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ModifyFacilityExperience extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final Parcelable.Creator<ModifyFacilityExperience> CREATOR = new Creator();

                @NotNull
                private final String facilityId;

                @NotNull
                private final ModifyType modifyType;

                @NotNull
                private final String orderId;

                @NotNull
                private final String orderItemId;

                @NotNull
                private final String planId;

                @NotNull
                private final String selectedDate;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<ModifyFacilityExperience> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyFacilityExperience createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new ModifyFacilityExperience(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), ModifyType.valueOf(parcel.readString()));
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyFacilityExperience[] newArray(int i) {
                        return new ModifyFacilityExperience[i];
                    }
                }

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyFacilityExperience$ModifyType;", "", "name", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "EA", "FLEX", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public enum ModifyType {
                    EA("EA"),
                    FLEX("FLEX");

                    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

                    ModifyType(String str) {
                    }

                    @NotNull
                    public static EnumEntries<ModifyType> getEntries() {
                        return $ENTRIES;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifyFacilityExperience(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ModifyType modifyType) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
                    Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(str3, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    Intrinsics.checkNotNullParameter(str4, "facilityId");
                    Intrinsics.checkNotNullParameter(str5, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    Intrinsics.checkNotNullParameter(modifyType, OrionDeepLinkConstants.MODIFY_TYPE_KEY);
                    this.planId = str;
                    this.orderId = str2;
                    this.orderItemId = str3;
                    this.facilityId = str4;
                    this.selectedDate = str5;
                    this.modifyType = modifyType;
                }

                public static /* synthetic */ ModifyFacilityExperience copy$default(ModifyFacilityExperience modifyFacilityExperience, String str, String str2, String str3, String str4, String str5, ModifyType modifyType, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = modifyFacilityExperience.planId;
                    }
                    if ((i & 2) != 0) {
                        str2 = modifyFacilityExperience.orderId;
                    }
                    if ((i & 4) != 0) {
                        str3 = modifyFacilityExperience.orderItemId;
                    }
                    if ((i & 8) != 0) {
                        str4 = modifyFacilityExperience.facilityId;
                    }
                    if ((i & 16) != 0) {
                        str5 = modifyFacilityExperience.selectedDate;
                    }
                    if ((i & 32) != 0) {
                        modifyType = modifyFacilityExperience.modifyType;
                    }
                    String str6 = str5;
                    ModifyType modifyType2 = modifyType;
                    return modifyFacilityExperience.copy(str, str2, str3, str4, str6, modifyType2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getPlanId() {
                    return this.planId;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @NotNull
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                @NotNull
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final ModifyType getModifyType() {
                    return this.modifyType;
                }

                @NotNull
                public final ModifyFacilityExperience copy(@NotNull String planId, @NotNull String orderId, @NotNull String orderItemId, @NotNull String facilityId, @NotNull String selectedDate, @NotNull ModifyType modifyType) {
                    Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
                    Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(orderItemId, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    Intrinsics.checkNotNullParameter(facilityId, "facilityId");
                    Intrinsics.checkNotNullParameter(selectedDate, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    Intrinsics.checkNotNullParameter(modifyType, OrionDeepLinkConstants.MODIFY_TYPE_KEY);
                    return new ModifyFacilityExperience(planId, orderId, orderItemId, facilityId, selectedDate, modifyType);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ModifyFacilityExperience)) {
                        return false;
                    }
                    ModifyFacilityExperience modifyFacilityExperience = (ModifyFacilityExperience) other;
                    return Intrinsics.areEqual(this.planId, modifyFacilityExperience.planId) && Intrinsics.areEqual(this.orderId, modifyFacilityExperience.orderId) && Intrinsics.areEqual(this.orderItemId, modifyFacilityExperience.orderItemId) && Intrinsics.areEqual(this.facilityId, modifyFacilityExperience.facilityId) && Intrinsics.areEqual(this.selectedDate, modifyFacilityExperience.selectedDate) && this.modifyType == modifyFacilityExperience.modifyType;
                }

                @NotNull
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @NotNull
                public final ModifyType getModifyType() {
                    return this.modifyType;
                }

                @NotNull
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                @NotNull
                public final String getPlanId() {
                    return this.planId;
                }

                @NotNull
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                public int hashCode() {
                    return (((((((((this.planId.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.orderItemId.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.selectedDate.hashCode()) * 31) + this.modifyType.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ModifyFacilityExperience(planId=" + this.planId + ", orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", facilityId=" + this.facilityId + ", selectedDate=" + this.selectedDate + ", modifyType=" + this.modifyType + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.planId);
                    dest.writeString(this.orderId);
                    dest.writeString(this.orderItemId);
                    dest.writeString(this.facilityId);
                    dest.writeString(this.selectedDate);
                    dest.writeString(this.modifyType.name());
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_MODIFY_FACILITY_EXPERIENCE_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyPremier;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ModifyPremier extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final Parcelable.Creator<ModifyPremier> CREATOR = new Creator();

                @NotNull
                private final String orderId;

                @NotNull
                private final String orderItemId;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<ModifyPremier> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyPremier createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new ModifyPremier(parcel.readString(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifyPremier[] newArray(int i) {
                        return new ModifyPremier[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifyPremier(@NotNull String str, @NotNull String str2) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    this.orderId = str;
                    this.orderItemId = str2;
                }

                public static /* synthetic */ ModifyPremier copy$default(ModifyPremier modifyPremier, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = modifyPremier.orderId;
                    }
                    if ((i & 2) != 0) {
                        str2 = modifyPremier.orderItemId;
                    }
                    return modifyPremier.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                @NotNull
                public final ModifyPremier copy(@NotNull String orderId, @NotNull String orderItemId) {
                    Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(orderItemId, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    return new ModifyPremier(orderId, orderItemId);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ModifyPremier)) {
                        return false;
                    }
                    ModifyPremier modifyPremier = (ModifyPremier) other;
                    return Intrinsics.areEqual(this.orderId, modifyPremier.orderId) && Intrinsics.areEqual(this.orderItemId, modifyPremier.orderItemId);
                }

                @NotNull
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                public int hashCode() {
                    return (this.orderId.hashCode() * 31) + this.orderItemId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ModifyPremier(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.orderId);
                    dest.writeString(this.orderItemId);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PREMIER_PASS_MODIFY_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "facilityId", OrionDeepLinkConstants.SELECTED_DATE_KEY, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getFacilityId", "getSelectedDate", "getOnboardedGuestIds", "()Ljava/util/List;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ModifySinglePass extends Pam implements Parcelable {
                public static final int $stable = 8;

                @NotNull
                public static final Parcelable.Creator<ModifySinglePass> CREATOR = new Creator();

                @NotNull
                private final String facilityId;

                @Nullable
                private final List<String> onboardedGuestIds;

                @NotNull
                private final String orderId;

                @NotNull
                private final String orderItemId;

                @NotNull
                private final String selectedDate;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<ModifySinglePass> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifySinglePass createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new ModifySinglePass(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final ModifySinglePass[] newArray(int i) {
                        return new ModifySinglePass[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifySinglePass(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable List<String> list) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    Intrinsics.checkNotNullParameter(str3, "facilityId");
                    Intrinsics.checkNotNullParameter(str4, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    this.orderId = str;
                    this.orderItemId = str2;
                    this.facilityId = str3;
                    this.selectedDate = str4;
                    this.onboardedGuestIds = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ ModifySinglePass copy$default(ModifySinglePass modifySinglePass, String str, String str2, String str3, String str4, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = modifySinglePass.orderId;
                    }
                    if ((i & 2) != 0) {
                        str2 = modifySinglePass.orderItemId;
                    }
                    if ((i & 4) != 0) {
                        str3 = modifySinglePass.facilityId;
                    }
                    if ((i & 8) != 0) {
                        str4 = modifySinglePass.selectedDate;
                    }
                    if ((i & 16) != 0) {
                        list = modifySinglePass.onboardedGuestIds;
                    }
                    List list2 = list;
                    String str5 = str3;
                    return modifySinglePass.copy(str, str2, str5, str4, list2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                @Nullable
                public final List<String> component5() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final ModifySinglePass copy(@NotNull String orderId, @NotNull String orderItemId, @NotNull String facilityId, @NotNull String selectedDate, @Nullable List<String> onboardedGuestIds) {
                    Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
                    Intrinsics.checkNotNullParameter(orderItemId, OrionDeepLinkConstants.ORDER_ITEM_ID_KEY);
                    Intrinsics.checkNotNullParameter(facilityId, "facilityId");
                    Intrinsics.checkNotNullParameter(selectedDate, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    return new ModifySinglePass(orderId, orderItemId, facilityId, selectedDate, onboardedGuestIds);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ModifySinglePass)) {
                        return false;
                    }
                    ModifySinglePass modifySinglePass = (ModifySinglePass) other;
                    return Intrinsics.areEqual(this.orderId, modifySinglePass.orderId) && Intrinsics.areEqual(this.orderItemId, modifySinglePass.orderItemId) && Intrinsics.areEqual(this.facilityId, modifySinglePass.facilityId) && Intrinsics.areEqual(this.selectedDate, modifySinglePass.selectedDate) && Intrinsics.areEqual(this.onboardedGuestIds, modifySinglePass.onboardedGuestIds);
                }

                @NotNull
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @Nullable
                public final List<String> getOnboardedGuestIds() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final String getOrderId() {
                    return this.orderId;
                }

                @NotNull
                public final String getOrderItemId() {
                    return this.orderItemId;
                }

                @NotNull
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                public int hashCode() {
                    int iHashCode = ((((((this.orderId.hashCode() * 31) + this.orderItemId.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.selectedDate.hashCode()) * 31;
                    List<String> list = this.onboardedGuestIds;
                    return iHashCode + (list == null ? 0 : list.hashCode());
                }

                @NotNull
                public String toString() {
                    return "ModifySinglePass(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", facilityId=" + this.facilityId + ", selectedDate=" + this.selectedDate + ", onboardedGuestIds=" + this.onboardedGuestIds + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.orderId);
                    dest.writeString(this.orderItemId);
                    dest.writeString(this.facilityId);
                    dest.writeString(this.selectedDate);
                    dest.writeStringList(this.onboardedGuestIds);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_MODIFY_PASS_REGISTER;
                }

                public /* synthetic */ ModifySinglePass(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, str4, (i & 16) != 0 ? null : list);
                }
            }

            @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PremierPurchase;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getOnboardedGuestIds", "()Ljava/util/List;", "getDateToSelect", "()Ljava/lang/String;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PremierPurchase extends Pam implements Parcelable {
                public static final int $stable = 8;

                @NotNull
                public static final Parcelable.Creator<PremierPurchase> CREATOR = new Creator();

                @Nullable
                private final String dateToSelect;

                @Nullable
                private final List<String> onboardedGuestIds;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<PremierPurchase> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PremierPurchase createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new PremierPurchase(parcel.createStringArrayList(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PremierPurchase[] newArray(int i) {
                        return new PremierPurchase[i];
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public PremierPurchase() {
                    this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ PremierPurchase copy$default(PremierPurchase premierPurchase, List list, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = premierPurchase.onboardedGuestIds;
                    }
                    if ((i & 2) != 0) {
                        str = premierPurchase.dateToSelect;
                    }
                    return premierPurchase.copy(list, str);
                }

                @Nullable
                public final List<String> component1() {
                    return this.onboardedGuestIds;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getDateToSelect() {
                    return this.dateToSelect;
                }

                @NotNull
                public final PremierPurchase copy(@Nullable List<String> onboardedGuestIds, @Nullable String dateToSelect) {
                    return new PremierPurchase(onboardedGuestIds, dateToSelect);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PremierPurchase)) {
                        return false;
                    }
                    PremierPurchase premierPurchase = (PremierPurchase) other;
                    return Intrinsics.areEqual(this.onboardedGuestIds, premierPurchase.onboardedGuestIds) && Intrinsics.areEqual(this.dateToSelect, premierPurchase.dateToSelect);
                }

                @Nullable
                public final String getDateToSelect() {
                    return this.dateToSelect;
                }

                @Nullable
                public final List<String> getOnboardedGuestIds() {
                    return this.onboardedGuestIds;
                }

                public int hashCode() {
                    List<String> list = this.onboardedGuestIds;
                    int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                    String str = this.dateToSelect;
                    return iHashCode + (str != null ? str.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "PremierPurchase(onboardedGuestIds=" + this.onboardedGuestIds + ", dateToSelect=" + this.dateToSelect + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeStringList(this.onboardedGuestIds);
                    dest.writeString(this.dateToSelect);
                }

                public PremierPurchase(@Nullable List<String> list, @Nullable String str) {
                    super(null);
                    this.onboardedGuestIds = list;
                    this.dateToSelect = str;
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PREMIER_PASS_PURCHASE_REGISTER;
                }

                public /* synthetic */ PremierPurchase(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str);
                }
            }

            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PremierRedeem;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", "entitlementId", "", "<init>", "(Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PremierRedeem extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final Parcelable.Creator<PremierRedeem> CREATOR = new Creator();

                @NotNull
                private final String entitlementId;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<PremierRedeem> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PremierRedeem createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new PremierRedeem(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PremierRedeem[] newArray(int i) {
                        return new PremierRedeem[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public PremierRedeem(@NotNull String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "entitlementId");
                    this.entitlementId = str;
                }

                public static /* synthetic */ PremierRedeem copy$default(PremierRedeem premierRedeem, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = premierRedeem.entitlementId;
                    }
                    return premierRedeem.copy(str);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getEntitlementId() {
                    return this.entitlementId;
                }

                @NotNull
                public final PremierRedeem copy(@NotNull String entitlementId) {
                    Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
                    return new PremierRedeem(entitlementId);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof PremierRedeem) && Intrinsics.areEqual(this.entitlementId, ((PremierRedeem) other).entitlementId);
                }

                @NotNull
                public final String getEntitlementId() {
                    return this.entitlementId;
                }

                public int hashCode() {
                    return this.entitlementId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "PremierRedeem(entitlementId=" + this.entitlementId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.entitlementId);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PREMIER_REDEEM_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PremierTracker;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.SELECTED_DATE_KEY, "", "productId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSelectedDate", "()Ljava/lang/String;", "getProductId", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PremierTracker extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final Parcelable.Creator<PremierTracker> CREATOR = new Creator();

                @NotNull
                private final String productId;

                @NotNull
                private final String selectedDate;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<PremierTracker> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PremierTracker createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new PremierTracker(parcel.readString(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PremierTracker[] newArray(int i) {
                        return new PremierTracker[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public PremierTracker(@NotNull String str, @NotNull String str2) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    Intrinsics.checkNotNullParameter(str2, "productId");
                    this.selectedDate = str;
                    this.productId = str2;
                }

                public static /* synthetic */ PremierTracker copy$default(PremierTracker premierTracker, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = premierTracker.selectedDate;
                    }
                    if ((i & 2) != 0) {
                        str2 = premierTracker.productId;
                    }
                    return premierTracker.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getProductId() {
                    return this.productId;
                }

                @NotNull
                public final PremierTracker copy(@NotNull String selectedDate, @NotNull String productId) {
                    Intrinsics.checkNotNullParameter(selectedDate, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    return new PremierTracker(selectedDate, productId);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PremierTracker)) {
                        return false;
                    }
                    PremierTracker premierTracker = (PremierTracker) other;
                    return Intrinsics.areEqual(this.selectedDate, premierTracker.selectedDate) && Intrinsics.areEqual(this.productId, premierTracker.productId);
                }

                @NotNull
                public final String getProductId() {
                    return this.productId;
                }

                @NotNull
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                public int hashCode() {
                    return (this.selectedDate.hashCode() * 31) + this.productId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "PremierTracker(selectedDate=" + this.selectedDate + ", productId=" + this.productId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.selectedDate);
                    dest.writeString(this.productId);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PREMIER_PASS_TRACKER_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchaseAll;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "parkId", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOnboardedGuestIds", "()Ljava/util/List;", "getDateToSelect", "()Ljava/lang/String;", "getParkId", "getExperienceId", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PurchaseAll extends Pam implements Parcelable {
                public static final int $stable = 8;

                @NotNull
                public static final Parcelable.Creator<PurchaseAll> CREATOR = new Creator();

                @Nullable
                private final String dateToSelect;

                @Nullable
                private final String experienceId;

                @Nullable
                private final List<String> onboardedGuestIds;

                @Nullable
                private final String parkId;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<PurchaseAll> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PurchaseAll createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new PurchaseAll(parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PurchaseAll[] newArray(int i) {
                        return new PurchaseAll[i];
                    }
                }

                public PurchaseAll() {
                    this(null, null, null, null, 15, null);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ PurchaseAll copy$default(PurchaseAll purchaseAll, List list, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = purchaseAll.onboardedGuestIds;
                    }
                    if ((i & 2) != 0) {
                        str = purchaseAll.dateToSelect;
                    }
                    if ((i & 4) != 0) {
                        str2 = purchaseAll.parkId;
                    }
                    if ((i & 8) != 0) {
                        str3 = purchaseAll.experienceId;
                    }
                    return purchaseAll.copy(list, str, str2, str3);
                }

                @Nullable
                public final List<String> component1() {
                    return this.onboardedGuestIds;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getDateToSelect() {
                    return this.dateToSelect;
                }

                @Nullable
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getParkId() {
                    return this.parkId;
                }

                @Nullable
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getExperienceId() {
                    return this.experienceId;
                }

                @NotNull
                public final PurchaseAll copy(@Nullable List<String> onboardedGuestIds, @Nullable String dateToSelect, @Nullable String parkId, @Nullable String experienceId) {
                    return new PurchaseAll(onboardedGuestIds, dateToSelect, parkId, experienceId);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PurchaseAll)) {
                        return false;
                    }
                    PurchaseAll purchaseAll = (PurchaseAll) other;
                    return Intrinsics.areEqual(this.onboardedGuestIds, purchaseAll.onboardedGuestIds) && Intrinsics.areEqual(this.dateToSelect, purchaseAll.dateToSelect) && Intrinsics.areEqual(this.parkId, purchaseAll.parkId) && Intrinsics.areEqual(this.experienceId, purchaseAll.experienceId);
                }

                @Nullable
                public final String getDateToSelect() {
                    return this.dateToSelect;
                }

                @Nullable
                public final String getExperienceId() {
                    return this.experienceId;
                }

                @Nullable
                public final List<String> getOnboardedGuestIds() {
                    return this.onboardedGuestIds;
                }

                @Nullable
                public final String getParkId() {
                    return this.parkId;
                }

                public int hashCode() {
                    List<String> list = this.onboardedGuestIds;
                    int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                    String str = this.dateToSelect;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.parkId;
                    int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.experienceId;
                    return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "PurchaseAll(onboardedGuestIds=" + this.onboardedGuestIds + ", dateToSelect=" + this.dateToSelect + ", parkId=" + this.parkId + ", experienceId=" + this.experienceId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeStringList(this.onboardedGuestIds);
                    dest.writeString(this.dateToSelect);
                    dest.writeString(this.parkId);
                    dest.writeString(this.experienceId);
                }

                public PurchaseAll(@Nullable List<String> list, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                    super(null);
                    this.onboardedGuestIds = list;
                    this.dateToSelect = str;
                    this.parkId = str2;
                    this.experienceId = str3;
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PURCHASE_ALL_REGISTER;
                }

                public /* synthetic */ PurchaseAll(List list, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
                }
            }

            @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", "facilityId", "", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "productId", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "getDateToSelect", "getProductId", "getOnboardedGuestIds", "()Ljava/util/List;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PurchasePass extends Pam implements Parcelable {
                public static final int $stable = 8;

                @NotNull
                public static final Parcelable.Creator<PurchasePass> CREATOR = new Creator();

                @NotNull
                private final String dateToSelect;

                @NotNull
                private final String facilityId;

                @Nullable
                private final List<String> onboardedGuestIds;

                @NotNull
                private final String productId;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<PurchasePass> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PurchasePass createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new PurchasePass(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PurchasePass[] newArray(int i) {
                        return new PurchasePass[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public PurchasePass(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable List<String> list) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "facilityId");
                    Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
                    Intrinsics.checkNotNullParameter(str3, "productId");
                    this.facilityId = str;
                    this.dateToSelect = str2;
                    this.productId = str3;
                    this.onboardedGuestIds = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ PurchasePass copy$default(PurchasePass purchasePass, String str, String str2, String str3, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = purchasePass.facilityId;
                    }
                    if ((i & 2) != 0) {
                        str2 = purchasePass.dateToSelect;
                    }
                    if ((i & 4) != 0) {
                        str3 = purchasePass.productId;
                    }
                    if ((i & 8) != 0) {
                        list = purchasePass.onboardedGuestIds;
                    }
                    return purchasePass.copy(str, str2, str3, list);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getDateToSelect() {
                    return this.dateToSelect;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getProductId() {
                    return this.productId;
                }

                @Nullable
                public final List<String> component4() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final PurchasePass copy(@NotNull String facilityId, @NotNull String dateToSelect, @NotNull String productId, @Nullable List<String> onboardedGuestIds) {
                    Intrinsics.checkNotNullParameter(facilityId, "facilityId");
                    Intrinsics.checkNotNullParameter(dateToSelect, OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    return new PurchasePass(facilityId, dateToSelect, productId, onboardedGuestIds);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PurchasePass)) {
                        return false;
                    }
                    PurchasePass purchasePass = (PurchasePass) other;
                    return Intrinsics.areEqual(this.facilityId, purchasePass.facilityId) && Intrinsics.areEqual(this.dateToSelect, purchasePass.dateToSelect) && Intrinsics.areEqual(this.productId, purchasePass.productId) && Intrinsics.areEqual(this.onboardedGuestIds, purchasePass.onboardedGuestIds);
                }

                @NotNull
                public final String getDateToSelect() {
                    return this.dateToSelect;
                }

                @NotNull
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @Nullable
                public final List<String> getOnboardedGuestIds() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final String getProductId() {
                    return this.productId;
                }

                public int hashCode() {
                    int iHashCode = ((((this.facilityId.hashCode() * 31) + this.dateToSelect.hashCode()) * 31) + this.productId.hashCode()) * 31;
                    List<String> list = this.onboardedGuestIds;
                    return iHashCode + (list == null ? 0 : list.hashCode());
                }

                @NotNull
                public String toString() {
                    return "PurchasePass(facilityId=" + this.facilityId + ", dateToSelect=" + this.dateToSelect + ", productId=" + this.productId + ", onboardedGuestIds=" + this.onboardedGuestIds + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.facilityId);
                    dest.writeString(this.dateToSelect);
                    dest.writeString(this.productId);
                    dest.writeStringList(this.onboardedGuestIds);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PURCHASE_PASS_REGISTER;
                }

                public /* synthetic */ PurchasePass(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, (i & 8) != 0 ? null : list);
                }
            }

            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePricing;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", "<init>", "()V", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class PurchasePricing extends Pam implements Parcelable {
                public static final int $stable = 0;

                @NotNull
                public static final PurchasePricing INSTANCE = new PurchasePricing();

                @NotNull
                public static final Parcelable.Creator<PurchasePricing> CREATOR = new Creator();

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<PurchasePricing> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PurchasePricing createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        parcel.readInt();
                        return PurchasePricing.INSTANCE;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PurchasePricing[] newArray(int i) {
                        return new PurchasePricing[i];
                    }
                }

                private PurchasePricing() {
                    super(null);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(1);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_PURCHASE_PRICING_REGISTER;
                }
            }

            @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam;", "Landroid/os/Parcelable;", "parkId", "", "facilityId", OrionDeepLinkConstants.SELECTED_DATE_KEY, OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getFacilityId", "getSelectedDate", "getOnboardedGuestIds", "()Ljava/util/List;", "getDeepLinkKey", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionPamDeepLinkKey;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class RollingExperienceSelection extends Pam implements Parcelable {
                public static final int $stable = 8;

                @NotNull
                public static final Parcelable.Creator<RollingExperienceSelection> CREATOR = new Creator();

                @Nullable
                private final String facilityId;

                @Nullable
                private final List<String> onboardedGuestIds;

                @Nullable
                private final String parkId;

                @NotNull
                private final String selectedDate;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<RollingExperienceSelection> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final RollingExperienceSelection createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new RollingExperienceSelection(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final RollingExperienceSelection[] newArray(int i) {
                        return new RollingExperienceSelection[i];
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RollingExperienceSelection(@Nullable String str, @Nullable String str2, @NotNull String str3, @Nullable List<String> list) {
                    super(null);
                    Intrinsics.checkNotNullParameter(str3, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    this.parkId = str;
                    this.facilityId = str2;
                    this.selectedDate = str3;
                    this.onboardedGuestIds = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ RollingExperienceSelection copy$default(RollingExperienceSelection rollingExperienceSelection, String str, String str2, String str3, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = rollingExperienceSelection.parkId;
                    }
                    if ((i & 2) != 0) {
                        str2 = rollingExperienceSelection.facilityId;
                    }
                    if ((i & 4) != 0) {
                        str3 = rollingExperienceSelection.selectedDate;
                    }
                    if ((i & 8) != 0) {
                        list = rollingExperienceSelection.onboardedGuestIds;
                    }
                    return rollingExperienceSelection.copy(str, str2, str3, list);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getParkId() {
                    return this.parkId;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                @Nullable
                public final List<String> component4() {
                    return this.onboardedGuestIds;
                }

                @NotNull
                public final RollingExperienceSelection copy(@Nullable String parkId, @Nullable String facilityId, @NotNull String selectedDate, @Nullable List<String> onboardedGuestIds) {
                    Intrinsics.checkNotNullParameter(selectedDate, OrionDeepLinkConstants.SELECTED_DATE_KEY);
                    return new RollingExperienceSelection(parkId, facilityId, selectedDate, onboardedGuestIds);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof RollingExperienceSelection)) {
                        return false;
                    }
                    RollingExperienceSelection rollingExperienceSelection = (RollingExperienceSelection) other;
                    return Intrinsics.areEqual(this.parkId, rollingExperienceSelection.parkId) && Intrinsics.areEqual(this.facilityId, rollingExperienceSelection.facilityId) && Intrinsics.areEqual(this.selectedDate, rollingExperienceSelection.selectedDate) && Intrinsics.areEqual(this.onboardedGuestIds, rollingExperienceSelection.onboardedGuestIds);
                }

                @Nullable
                public final String getFacilityId() {
                    return this.facilityId;
                }

                @Nullable
                public final List<String> getOnboardedGuestIds() {
                    return this.onboardedGuestIds;
                }

                @Nullable
                public final String getParkId() {
                    return this.parkId;
                }

                @NotNull
                public final String getSelectedDate() {
                    return this.selectedDate;
                }

                public int hashCode() {
                    String str = this.parkId;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.facilityId;
                    int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectedDate.hashCode()) * 31;
                    List<String> list = this.onboardedGuestIds;
                    return iHashCode2 + (list != null ? list.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "RollingExperienceSelection(parkId=" + this.parkId + ", facilityId=" + this.facilityId + ", selectedDate=" + this.selectedDate + ", onboardedGuestIds=" + this.onboardedGuestIds + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.parkId);
                    dest.writeString(this.facilityId);
                    dest.writeString(this.selectedDate);
                    dest.writeStringList(this.onboardedGuestIds);
                }

                @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.MAExternalDeepLinkFactory.MADeepLinkConfig
                @NotNull
                public OrionPamDeepLinkKey getDeepLinkKey() {
                    return OrionPamDeepLinkKey.PAM_EXPERIENCES_SELECTION_REGISTER;
                }

                public /* synthetic */ RollingExperienceSelection(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : list);
                }
            }

            public /* synthetic */ Pam(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Pam() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$ViewMyMap;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "entitlementId", "", "<init>", "(Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ViewMyMap extends Links {
            public static final int $stable = 0;

            @NotNull
            private final String entitlementId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewMyMap(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "entitlementId");
                this.entitlementId = str;
            }

            public static /* synthetic */ ViewMyMap copy$default(ViewMyMap viewMyMap, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = viewMyMap.entitlementId;
                }
                return viewMyMap.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            @NotNull
            public final ViewMyMap copy(@NotNull String entitlementId) {
                Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
                return new ViewMyMap(entitlementId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ViewMyMap) && Intrinsics.areEqual(this.entitlementId, ((ViewMyMap) other).entitlementId);
            }

            @NotNull
            public final String getEntitlementId() {
                return this.entitlementId;
            }

            public int hashCode() {
                return this.entitlementId.hashCode();
            }

            @NotNull
            public String toString() {
                return "ViewMyMap(entitlementId=" + this.entitlementId + ")";
            }
        }

        public /* synthetic */ Links(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Links() {
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Flex;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "facility", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/lang/String;)V", "getFacility", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Flex extends Links {
            public static final int $stable = 8;

            @Nullable
            private final LocalTime availTime;

            @Nullable
            private final String completionDeepLink;

            @Nullable
            private final OrionFacilityInfo facility;

            public Flex(@Nullable OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime, @Nullable String str) {
                super(null);
                this.facility = orionFacilityInfo;
                this.availTime = localTime;
                this.completionDeepLink = str;
            }

            public static /* synthetic */ Flex copy$default(Flex flex, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = flex.facility;
                }
                if ((i & 2) != 0) {
                    localTime = flex.availTime;
                }
                if ((i & 4) != 0) {
                    str = flex.completionDeepLink;
                }
                return flex.copy(orionFacilityInfo, localTime, str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacility() {
                return this.facility;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LocalTime getAvailTime() {
                return this.availTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final Flex copy(@Nullable OrionFacilityInfo facility, @Nullable LocalTime availTime, @Nullable String completionDeepLink) {
                return new Flex(facility, availTime, completionDeepLink);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Flex)) {
                    return false;
                }
                Flex flex = (Flex) other;
                return Intrinsics.areEqual(this.facility, flex.facility) && Intrinsics.areEqual(this.availTime, flex.availTime) && Intrinsics.areEqual(this.completionDeepLink, flex.completionDeepLink);
            }

            @Nullable
            public final LocalTime getAvailTime() {
                return this.availTime;
            }

            @Nullable
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @Nullable
            public final OrionFacilityInfo getFacility() {
                return this.facility;
            }

            public int hashCode() {
                OrionFacilityInfo orionFacilityInfo = this.facility;
                int iHashCode = (orionFacilityInfo == null ? 0 : orionFacilityInfo.hashCode()) * 31;
                LocalTime localTime = this.availTime;
                int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
                String str = this.completionDeepLink;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Flex(facility=" + this.facility + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ")";
            }

            public /* synthetic */ Flex(OrionFacilityInfo orionFacilityInfo, LocalTime localTime, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionFacilityInfo, localTime, (i & 4) != 0 ? null : str);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Selection;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "facility", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "", OrionDeepLinkConstants.AVAIL_TIME_KEY, "Ljava/time/LocalTime;", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.FINISH_KEY, "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Z)V", "getFacility", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "()Ljava/lang/String;", "getAvailTime", "()Ljava/time/LocalTime;", "getCompletionDeepLink", "getFinish", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Selection extends Links {
            public static final int $stable = 8;

            @NotNull
            private final LocalTime availTime;

            @Nullable
            private final String completionDeepLink;

            @NotNull
            private final OrionFacilityInfo facility;
            private final boolean finish;

            @NotNull
            private final String productId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Selection(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull LocalTime localTime, @Nullable String str2, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facility");
                Intrinsics.checkNotNullParameter(str, "productId");
                Intrinsics.checkNotNullParameter(localTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
                this.facility = orionFacilityInfo;
                this.productId = str;
                this.availTime = localTime;
                this.completionDeepLink = str2;
                this.finish = z;
            }

            public static /* synthetic */ Selection copy$default(Selection selection, OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionFacilityInfo = selection.facility;
                }
                if ((i & 2) != 0) {
                    str = selection.productId;
                }
                if ((i & 4) != 0) {
                    localTime = selection.availTime;
                }
                if ((i & 8) != 0) {
                    str2 = selection.completionDeepLink;
                }
                if ((i & 16) != 0) {
                    z = selection.finish;
                }
                boolean z2 = z;
                LocalTime localTime2 = localTime;
                return selection.copy(orionFacilityInfo, str, localTime2, str2, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionFacilityInfo getFacility() {
                return this.facility;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final LocalTime getAvailTime() {
                return this.availTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getFinish() {
                return this.finish;
            }

            @NotNull
            public final Selection copy(@NotNull OrionFacilityInfo facility, @NotNull String productId, @NotNull LocalTime availTime, @Nullable String completionDeepLink, boolean finish) {
                Intrinsics.checkNotNullParameter(facility, "facility");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(availTime, OrionDeepLinkConstants.AVAIL_TIME_KEY);
                return new Selection(facility, productId, availTime, completionDeepLink, finish);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Selection)) {
                    return false;
                }
                Selection selection = (Selection) other;
                return Intrinsics.areEqual(this.facility, selection.facility) && Intrinsics.areEqual(this.productId, selection.productId) && Intrinsics.areEqual(this.availTime, selection.availTime) && Intrinsics.areEqual(this.completionDeepLink, selection.completionDeepLink) && this.finish == selection.finish;
            }

            @NotNull
            public final LocalTime getAvailTime() {
                return this.availTime;
            }

            @Nullable
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @NotNull
            public final OrionFacilityInfo getFacility() {
                return this.facility;
            }

            public final boolean getFinish() {
                return this.finish;
            }

            @NotNull
            public final String getProductId() {
                return this.productId;
            }

            public int hashCode() {
                int iHashCode = ((((this.facility.hashCode() * 31) + this.productId.hashCode()) * 31) + this.availTime.hashCode()) * 31;
                String str = this.completionDeepLink;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.finish);
            }

            @NotNull
            public String toString() {
                return "Selection(facility=" + this.facility + ", productId=" + this.productId + ", availTime=" + this.availTime + ", completionDeepLink=" + this.completionDeepLink + ", finish=" + this.finish + ")";
            }

            public /* synthetic */ Selection(OrionFacilityInfo orionFacilityInfo, String str, LocalTime localTime, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionFacilityInfo, str, localTime, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JY\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$GeniePlus;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links;", "onboardedIds", "", "", OrionDeepLinkConstants.HAS_SEEN_INTRO_KEY, "", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, OrionDeepLinkConstants.FINISH_KEY, OrionDeepLinkConstants.COLLAPSE_INFO_SECTION_KEY, OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "Ljava/time/LocalDate;", "<init>", "(Ljava/util/List;ZZLjava/lang/String;ZZLjava/time/LocalDate;)V", "getOnboardedIds", "()Ljava/util/List;", "getHasSeenIntro", "()Z", "getShowCloseIcon", "getCompletionDeepLink", "()Ljava/lang/String;", "getFinish", "getCollapseInfoSection", "getDateToSelect", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlus extends Links {
            public static final int $stable = 8;
            private final boolean collapseInfoSection;

            @Nullable
            private final String completionDeepLink;

            @Nullable
            private final LocalDate dateToSelect;
            private final boolean finish;
            private final boolean hasSeenIntro;

            @NotNull
            private final List<String> onboardedIds;
            private final boolean showCloseIcon;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeniePlus(@NotNull List<String> list, boolean z, boolean z2, @Nullable String str, boolean z3, boolean z4, @Nullable LocalDate localDate) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "onboardedIds");
                this.onboardedIds = list;
                this.hasSeenIntro = z;
                this.showCloseIcon = z2;
                this.completionDeepLink = str;
                this.finish = z3;
                this.collapseInfoSection = z4;
                this.dateToSelect = localDate;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GeniePlus copy$default(GeniePlus geniePlus, List list, boolean z, boolean z2, String str, boolean z3, boolean z4, LocalDate localDate, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = geniePlus.onboardedIds;
                }
                if ((i & 2) != 0) {
                    z = geniePlus.hasSeenIntro;
                }
                if ((i & 4) != 0) {
                    z2 = geniePlus.showCloseIcon;
                }
                if ((i & 8) != 0) {
                    str = geniePlus.completionDeepLink;
                }
                if ((i & 16) != 0) {
                    z3 = geniePlus.finish;
                }
                if ((i & 32) != 0) {
                    z4 = geniePlus.collapseInfoSection;
                }
                if ((i & 64) != 0) {
                    localDate = geniePlus.dateToSelect;
                }
                boolean z5 = z4;
                LocalDate localDate2 = localDate;
                boolean z6 = z3;
                boolean z7 = z2;
                return geniePlus.copy(list, z, z7, str, z6, z5, localDate2);
            }

            @NotNull
            public final List<String> component1() {
                return this.onboardedIds;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getHasSeenIntro() {
                return this.hasSeenIntro;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getShowCloseIcon() {
                return this.showCloseIcon;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getFinish() {
                return this.finish;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getCollapseInfoSection() {
                return this.collapseInfoSection;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final LocalDate getDateToSelect() {
                return this.dateToSelect;
            }

            @NotNull
            public final GeniePlus copy(@NotNull List<String> onboardedIds, boolean hasSeenIntro, boolean showCloseIcon, @Nullable String completionDeepLink, boolean finish, boolean collapseInfoSection, @Nullable LocalDate dateToSelect) {
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                return new GeniePlus(onboardedIds, hasSeenIntro, showCloseIcon, completionDeepLink, finish, collapseInfoSection, dateToSelect);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeniePlus)) {
                    return false;
                }
                GeniePlus geniePlus = (GeniePlus) other;
                return Intrinsics.areEqual(this.onboardedIds, geniePlus.onboardedIds) && this.hasSeenIntro == geniePlus.hasSeenIntro && this.showCloseIcon == geniePlus.showCloseIcon && Intrinsics.areEqual(this.completionDeepLink, geniePlus.completionDeepLink) && this.finish == geniePlus.finish && this.collapseInfoSection == geniePlus.collapseInfoSection && Intrinsics.areEqual(this.dateToSelect, geniePlus.dateToSelect);
            }

            public final boolean getCollapseInfoSection() {
                return this.collapseInfoSection;
            }

            @Nullable
            public final String getCompletionDeepLink() {
                return this.completionDeepLink;
            }

            @Nullable
            public final LocalDate getDateToSelect() {
                return this.dateToSelect;
            }

            public final boolean getFinish() {
                return this.finish;
            }

            public final boolean getHasSeenIntro() {
                return this.hasSeenIntro;
            }

            @NotNull
            public final List<String> getOnboardedIds() {
                return this.onboardedIds;
            }

            public final boolean getShowCloseIcon() {
                return this.showCloseIcon;
            }

            public int hashCode() {
                int iHashCode = ((((this.onboardedIds.hashCode() * 31) + Boolean.hashCode(this.hasSeenIntro)) * 31) + Boolean.hashCode(this.showCloseIcon)) * 31;
                String str = this.completionDeepLink;
                int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.finish)) * 31) + Boolean.hashCode(this.collapseInfoSection)) * 31;
                LocalDate localDate = this.dateToSelect;
                return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "GeniePlus(onboardedIds=" + this.onboardedIds + ", hasSeenIntro=" + this.hasSeenIntro + ", showCloseIcon=" + this.showCloseIcon + ", completionDeepLink=" + this.completionDeepLink + ", finish=" + this.finish + ", collapseInfoSection=" + this.collapseInfoSection + ", dateToSelect=" + this.dateToSelect + ")";
            }

            public /* synthetic */ GeniePlus(List list, boolean z, boolean z2, String str, boolean z3, boolean z4, LocalDate localDate, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, z, z2, (i & 8) != 0 ? null : str, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? null : localDate);
            }
        }
    }

    @Inject
    public OrionInternalDeepLinks(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final String getString(@NotNull Links internalLink) {
        Intrinsics.checkNotNullParameter(internalLink, "internalLink");
        if (internalLink instanceof Links.MyGenieDay) {
            Links.MyGenieDay myGenieDay = (Links.MyGenieDay) internalLink;
            String string = o0.a(this.context, OrionDeepLinkConstants.MY_GENIE_DAY).buildUpon().appendQueryParameter(OrionDeepLinkConstants.TAB_KEY, myGenieDay.getTab()).appendQueryParameter(OrionDeepLinkConstants.REFRESH_PLANS_KEY, String.valueOf(myGenieDay.getRefreshPlans())).build().toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (internalLink instanceof Links.Selection) {
            Links.Selection selection = (Links.Selection) internalLink;
            Uri.Builder builderAppendQueryParameter = o0.a(this.context, OrionDeepLinkConstants.EXPEDITED_ACCESS_SELECTION).buildUpon().appendQueryParameter("facilityId", selection.getFacility().getDbId()).appendQueryParameter("productId", selection.getProductId()).appendQueryParameter(OrionDeepLinkConstants.AVAIL_TIME_KEY, selection.getAvailTime().toString()).appendQueryParameter(OrionDeepLinkConstants.FINISH_KEY, String.valueOf(selection.getFinish()));
            if (selection.getCompletionDeepLink() != null) {
                builderAppendQueryParameter.appendQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, selection.getCompletionDeepLink());
            }
            String string2 = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (internalLink instanceof Links.Flex) {
            Uri.Builder builderBuildUpon = o0.a(this.context, OrionDeepLinkConstants.FLEX_SELECTION).buildUpon();
            Links.Flex flex = (Links.Flex) internalLink;
            OrionFacilityInfo facility = flex.getFacility();
            Uri.Builder builderAppendQueryParameter2 = builderBuildUpon.appendQueryParameter("facilityId", facility != null ? facility.getDbId() : null).appendQueryParameter(OrionDeepLinkConstants.AVAIL_TIME_KEY, String.valueOf(flex.getAvailTime()));
            if (flex.getCompletionDeepLink() != null) {
                builderAppendQueryParameter2.appendQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, flex.getCompletionDeepLink());
            }
            String string3 = builderAppendQueryParameter2.build().toString();
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (internalLink instanceof Links.GeniePlus) {
            Links.GeniePlus geniePlus = (Links.GeniePlus) internalLink;
            Uri.Builder builderAppendQueryParameter3 = o0.a(this.context, OrionDeepLinkConstants.GENIE_PLUS_PURCHASE).buildUpon().appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, CollectionsKt.joinToString$default(geniePlus.getOnboardedIds(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).appendQueryParameter(OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, String.valueOf(geniePlus.getShowCloseIcon())).appendQueryParameter(OrionDeepLinkConstants.FINISH_KEY, String.valueOf(geniePlus.getFinish())).appendQueryParameter(OrionDeepLinkConstants.COLLAPSE_INFO_SECTION_KEY, String.valueOf(geniePlus.getCollapseInfoSection()));
            if (geniePlus.getCompletionDeepLink() != null) {
                builderAppendQueryParameter3.appendQueryParameter(OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, geniePlus.getCompletionDeepLink());
            }
            if (geniePlus.getDateToSelect() != null) {
                builderAppendQueryParameter3.appendQueryParameter(OrionDeepLinkConstants.DATE_TO_SELECT_KEY, geniePlus.getDateToSelect().toString());
            }
            String string4 = builderAppendQueryParameter3.build().toString();
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        if (internalLink instanceof Links.Cancel) {
            String string5 = o0.a(this.context, OrionDeepLinkConstants.CANCEL).buildUpon().appendQueryParameter(OrionDeepLinkConstants.ID_KEY, ((Links.Cancel) internalLink).getEntitlementId()).build().toString();
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        if (internalLink instanceof Links.FlexMod) {
            Links.FlexMod flexMod = (Links.FlexMod) internalLink;
            String string6 = o0.a(this.context, OrionDeepLinkConstants.FLEX_MODS).buildUpon().appendQueryParameter(OrionDeepLinkConstants.ID_KEY, flexMod.getEntitlementId()).appendQueryParameter("facilityId", flexMod.getFacilityDbId()).appendQueryParameter("parkId", flexMod.getParkId()).appendQueryParameter(OrionDeepLinkConstants.EXPERIENCE_ID_KEY, flexMod.getExperienceId()).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, CollectionsKt.joinToString$default(flexMod.getOnboardedGuestIds(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).appendQueryParameter(OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, String.valueOf(flexMod.getShowCloseIcon())).build().toString();
            Intrinsics.checkNotNull(string6);
            return string6;
        }
        if (internalLink instanceof Links.ModRedeem) {
            String string7 = o0.a(this.context, "magicaccess/redeem").buildUpon().appendQueryParameter(OrionDeepLinkConstants.ID_KEY, ((Links.ModRedeem) internalLink).getEntitlementId()).build().toString();
            Intrinsics.checkNotNull(string7);
            return string7;
        }
        if (internalLink instanceof Links.ViewMyMap) {
            String string8 = o0.a(this.context, OrionDeepLinkConstants.MY_RECOMMENDER_MAP).buildUpon().appendQueryParameter(OrionDeepLinkConstants.ID_KEY, ((Links.ViewMyMap) internalLink).getEntitlementId()).build().toString();
            Intrinsics.checkNotNull(string8);
            return string8;
        }
        if (internalLink instanceof Links.Pam.PurchaseAll) {
            Links.Pam.PurchaseAll purchaseAll = (Links.Pam.PurchaseAll) internalLink;
            Uri.Builder builderAppendQueryParameter4 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_PURCHASE).appendPath(OrionDeepLinkConstants.PAM_PURCHASE_ALL).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, ListExtensionsKt.joinWithCommas(purchaseAll.getOnboardedGuestIds()));
            String dateToSelect = purchaseAll.getDateToSelect();
            if (dateToSelect == null) {
                dateToSelect = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter(OrionDeepLinkConstants.DATE_TO_SELECT_KEY, dateToSelect);
            String parkId = purchaseAll.getParkId();
            if (parkId == null) {
                parkId = "";
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("parkId", parkId);
            String experienceId = purchaseAll.getExperienceId();
            String string9 = builderAppendQueryParameter6.appendQueryParameter(OrionDeepLinkConstants.EXPERIENCE_ID_KEY, experienceId != null ? experienceId : "").build().toString();
            Intrinsics.checkNotNull(string9);
            return string9;
        }
        if (internalLink instanceof Links.Pam.PurchasePass) {
            Links.Pam.PurchasePass purchasePass = (Links.Pam.PurchasePass) internalLink;
            String string10 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_PURCHASE).appendPath(OrionDeepLinkConstants.PAM_PURCHASE_PASS).appendQueryParameter("facilityId", purchasePass.getFacilityId()).appendQueryParameter(OrionDeepLinkConstants.DATE_TO_SELECT_KEY, purchasePass.getDateToSelect()).appendQueryParameter("productId", purchasePass.getProductId()).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, ListExtensionsKt.joinWithCommas(purchasePass.getOnboardedGuestIds())).build().toString();
            Intrinsics.checkNotNull(string10);
            return string10;
        }
        if (Intrinsics.areEqual(internalLink, Links.Pam.PurchasePricing.INSTANCE)) {
            String string11 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_PURCHASE).appendPath(OrionDeepLinkConstants.PAM_PURCHASE_PRICING).build().toString();
            Intrinsics.checkNotNull(string11);
            return string11;
        }
        if (internalLink instanceof Links.Pam.RollingExperienceSelection) {
            Uri.Builder builderAppendPath = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_EXPERIENCES).appendPath(OrionDeepLinkConstants.PAM_SELECTION);
            Links.Pam.RollingExperienceSelection rollingExperienceSelection = (Links.Pam.RollingExperienceSelection) internalLink;
            String parkId2 = rollingExperienceSelection.getParkId();
            if (parkId2 == null) {
                parkId2 = "";
            }
            Uri.Builder builderAppendQueryParameter7 = builderAppendPath.appendQueryParameter("parkId", parkId2);
            String facilityId = rollingExperienceSelection.getFacilityId();
            String string12 = builderAppendQueryParameter7.appendQueryParameter("facilityId", facilityId != null ? facilityId : "").appendQueryParameter(OrionDeepLinkConstants.SELECTED_DATE_KEY, rollingExperienceSelection.getSelectedDate()).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, ListExtensionsKt.joinWithCommas(rollingExperienceSelection.getOnboardedGuestIds())).build().toString();
            Intrinsics.checkNotNull(string12);
            return string12;
        }
        if (internalLink instanceof Links.Pam.ModifyBundleProduct) {
            Links.Pam.ModifyBundleProduct modifyBundleProduct = (Links.Pam.ModifyBundleProduct) internalLink;
            String string13 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_MODIFY).appendPath(OrionDeepLinkConstants.PAM_MODIFY_BUNDLE).appendPath(OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, ListExtensionsKt.joinWithCommas(modifyBundleProduct.getOnboardedGuestIds())).appendQueryParameter(OrionDeepLinkConstants.ORDER_ID_KEY, modifyBundleProduct.getOrderId()).appendQueryParameter(OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, modifyBundleProduct.getOrderItemId()).build().toString();
            Intrinsics.checkNotNull(string13);
            return string13;
        }
        if (internalLink instanceof Links.Pam.ModifyBundleExperience) {
            String string14 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_MODIFY).appendPath(OrionDeepLinkConstants.PAM_MODIFY_BUNDLE).appendPath("experience").appendQueryParameter(OrionDeepLinkConstants.PLAN_ID_KEY, ((Links.Pam.ModifyBundleExperience) internalLink).getPlanId()).build().toString();
            Intrinsics.checkNotNull(string14);
            return string14;
        }
        if (internalLink instanceof Links.Pam.ModifySinglePass) {
            Links.Pam.ModifySinglePass modifySinglePass = (Links.Pam.ModifySinglePass) internalLink;
            String string15 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_MODIFY).appendPath(OrionDeepLinkConstants.PAM_MODIFY_PASS).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, ListExtensionsKt.joinWithCommas(modifySinglePass.getOnboardedGuestIds())).appendQueryParameter(OrionDeepLinkConstants.ORDER_ID_KEY, modifySinglePass.getOrderId()).appendQueryParameter(OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, modifySinglePass.getOrderItemId()).appendQueryParameter("facilityId", modifySinglePass.getFacilityId()).appendQueryParameter(OrionDeepLinkConstants.SELECTED_DATE_KEY, modifySinglePass.getSelectedDate()).build().toString();
            Intrinsics.checkNotNull(string15);
            return string15;
        }
        if (internalLink instanceof Links.Pam.ModifyFacilityExperience) {
            Links.Pam.ModifyFacilityExperience modifyFacilityExperience = (Links.Pam.ModifyFacilityExperience) internalLink;
            String string16 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_MODIFY).appendPath("experience").appendQueryParameter(OrionDeepLinkConstants.PLAN_ID_KEY, modifyFacilityExperience.getPlanId()).appendQueryParameter(OrionDeepLinkConstants.ORDER_ID_KEY, modifyFacilityExperience.getOrderId()).appendQueryParameter(OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, modifyFacilityExperience.getOrderItemId()).appendQueryParameter("facilityId", modifyFacilityExperience.getFacilityId()).appendQueryParameter(OrionDeepLinkConstants.SELECTED_DATE_KEY, modifyFacilityExperience.getSelectedDate()).appendQueryParameter(OrionDeepLinkConstants.MODIFY_TYPE_KEY, modifyFacilityExperience.getModifyType().name()).build().toString();
            Intrinsics.checkNotNull(string16);
            return string16;
        }
        if (Intrinsics.areEqual(internalLink, Links.Pam.Hub.INSTANCE)) {
            String string17 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_HUB).build().toString();
            Intrinsics.checkNotNull(string17);
            return string17;
        }
        if (internalLink instanceof Links.Pam.PremierPurchase) {
            Links.Pam.PremierPurchase premierPurchase = (Links.Pam.PremierPurchase) internalLink;
            Uri.Builder builderAppendQueryParameter8 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_PURCHASE).appendPath(OrionDeepLinkConstants.PAM_DEFAULT).appendQueryParameter(OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, ListExtensionsKt.joinWithCommas(premierPurchase.getOnboardedGuestIds()));
            String dateToSelect2 = premierPurchase.getDateToSelect();
            String string18 = builderAppendQueryParameter8.appendQueryParameter(OrionDeepLinkConstants.DATE_TO_SELECT_KEY, dateToSelect2 == null ? "" : dateToSelect2).build().toString();
            Intrinsics.checkNotNull(string18);
            return string18;
        }
        if (internalLink instanceof Links.Pam.ModifyPremier) {
            Links.Pam.ModifyPremier modifyPremier = (Links.Pam.ModifyPremier) internalLink;
            String string19 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_MODIFY).appendPath(OrionDeepLinkConstants.PAM_DEFAULT).appendQueryParameter(OrionDeepLinkConstants.ORDER_ID_KEY, modifyPremier.getOrderId()).appendQueryParameter(OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, modifyPremier.getOrderItemId()).build().toString();
            Intrinsics.checkNotNull(string19);
            return string19;
        }
        if (internalLink instanceof Links.Pam.PremierTracker) {
            Links.Pam.PremierTracker premierTracker = (Links.Pam.PremierTracker) internalLink;
            String string20 = o0.a(this.context, OrionDeepLinkConstants.PAM_PREFIX).buildUpon().appendPath(OrionDeepLinkConstants.PAM_TRACKER).appendPath(OrionDeepLinkConstants.PAM_DEFAULT).appendQueryParameter(OrionDeepLinkConstants.SELECTED_DATE_KEY, premierTracker.getSelectedDate()).appendQueryParameter("productId", premierTracker.getProductId()).build().toString();
            Intrinsics.checkNotNull(string20);
            return string20;
        }
        if (!(internalLink instanceof Links.Pam.PremierRedeem)) {
            throw new NoWhenBranchMatchedException();
        }
        String string21 = o0.a(this.context, "magicaccess/redeem").buildUpon().appendQueryParameter(OrionDeepLinkConstants.ID_KEY, ((Links.Pam.PremierRedeem) internalLink).getEntitlementId()).build().toString();
        Intrinsics.checkNotNull(string21);
        return string21;
    }
}
