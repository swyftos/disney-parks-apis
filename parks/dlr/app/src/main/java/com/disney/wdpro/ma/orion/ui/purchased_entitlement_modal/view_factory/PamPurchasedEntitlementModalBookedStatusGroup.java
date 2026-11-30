package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fB\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "", "guestHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getGuestHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestAvatars", "()Ljava/util/List;", "CanBookNow", "CanBookAfter", "NotAvailable", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup$CanBookAfter;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup$CanBookNow;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup$NotAvailable;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PamPurchasedEntitlementModalBookedStatusGroup {
    public static final int $stable = 8;

    @NotNull
    private final List<MAAssetType> guestAvatars;

    @NotNull
    private final TextWithAccessibility guestHeader;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup$CanBookAfter;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "guestHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "entitlementName", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getGuestHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestAvatars", "()Ljava/util/List;", "getEntitlementName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CanBookAfter extends PamPurchasedEntitlementModalBookedStatusGroup {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility entitlementName;

        @NotNull
        private final List<MAAssetType> guestAvatars;

        @NotNull
        private final TextWithAccessibility guestHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CanBookAfter(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MAAssetType> list, @NotNull TextWithAccessibility textWithAccessibility2) {
            super(textWithAccessibility, list, null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "guestHeader");
            Intrinsics.checkNotNullParameter(list, "guestAvatars");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "entitlementName");
            this.guestHeader = textWithAccessibility;
            this.guestAvatars = list;
            this.entitlementName = textWithAccessibility2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CanBookAfter copy$default(CanBookAfter canBookAfter, TextWithAccessibility textWithAccessibility, List list, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = canBookAfter.guestHeader;
            }
            if ((i & 2) != 0) {
                list = canBookAfter.guestAvatars;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = canBookAfter.entitlementName;
            }
            return canBookAfter.copy(textWithAccessibility, list, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getGuestHeader() {
            return this.guestHeader;
        }

        @NotNull
        public final List<MAAssetType> component2() {
            return this.guestAvatars;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getEntitlementName() {
            return this.entitlementName;
        }

        @NotNull
        public final CanBookAfter copy(@NotNull TextWithAccessibility guestHeader, @NotNull List<? extends MAAssetType> guestAvatars, @NotNull TextWithAccessibility entitlementName) {
            Intrinsics.checkNotNullParameter(guestHeader, "guestHeader");
            Intrinsics.checkNotNullParameter(guestAvatars, "guestAvatars");
            Intrinsics.checkNotNullParameter(entitlementName, "entitlementName");
            return new CanBookAfter(guestHeader, guestAvatars, entitlementName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CanBookAfter)) {
                return false;
            }
            CanBookAfter canBookAfter = (CanBookAfter) other;
            return Intrinsics.areEqual(this.guestHeader, canBookAfter.guestHeader) && Intrinsics.areEqual(this.guestAvatars, canBookAfter.guestAvatars) && Intrinsics.areEqual(this.entitlementName, canBookAfter.entitlementName);
        }

        @NotNull
        public final TextWithAccessibility getEntitlementName() {
            return this.entitlementName;
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup
        @NotNull
        public List<MAAssetType> getGuestAvatars() {
            return this.guestAvatars;
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup
        @NotNull
        public TextWithAccessibility getGuestHeader() {
            return this.guestHeader;
        }

        public int hashCode() {
            return (((this.guestHeader.hashCode() * 31) + this.guestAvatars.hashCode()) * 31) + this.entitlementName.hashCode();
        }

        @NotNull
        public String toString() {
            return "CanBookAfter(guestHeader=" + this.guestHeader + ", guestAvatars=" + this.guestAvatars + ", entitlementName=" + this.entitlementName + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup$CanBookNow;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "guestHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getGuestHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestAvatars", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CanBookNow extends PamPurchasedEntitlementModalBookedStatusGroup {
        public static final int $stable = 8;

        @NotNull
        private final List<MAAssetType> guestAvatars;

        @NotNull
        private final TextWithAccessibility guestHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CanBookNow(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MAAssetType> list) {
            super(textWithAccessibility, list, null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "guestHeader");
            Intrinsics.checkNotNullParameter(list, "guestAvatars");
            this.guestHeader = textWithAccessibility;
            this.guestAvatars = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CanBookNow copy$default(CanBookNow canBookNow, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = canBookNow.guestHeader;
            }
            if ((i & 2) != 0) {
                list = canBookNow.guestAvatars;
            }
            return canBookNow.copy(textWithAccessibility, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getGuestHeader() {
            return this.guestHeader;
        }

        @NotNull
        public final List<MAAssetType> component2() {
            return this.guestAvatars;
        }

        @NotNull
        public final CanBookNow copy(@NotNull TextWithAccessibility guestHeader, @NotNull List<? extends MAAssetType> guestAvatars) {
            Intrinsics.checkNotNullParameter(guestHeader, "guestHeader");
            Intrinsics.checkNotNullParameter(guestAvatars, "guestAvatars");
            return new CanBookNow(guestHeader, guestAvatars);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CanBookNow)) {
                return false;
            }
            CanBookNow canBookNow = (CanBookNow) other;
            return Intrinsics.areEqual(this.guestHeader, canBookNow.guestHeader) && Intrinsics.areEqual(this.guestAvatars, canBookNow.guestAvatars);
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup
        @NotNull
        public List<MAAssetType> getGuestAvatars() {
            return this.guestAvatars;
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup
        @NotNull
        public TextWithAccessibility getGuestHeader() {
            return this.guestHeader;
        }

        public int hashCode() {
            return (this.guestHeader.hashCode() * 31) + this.guestAvatars.hashCode();
        }

        @NotNull
        public String toString() {
            return "CanBookNow(guestHeader=" + this.guestHeader + ", guestAvatars=" + this.guestAvatars + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup$NotAvailable;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotAvailable extends PamPurchasedEntitlementModalBookedStatusGroup {

        @NotNull
        public static final NotAvailable INSTANCE = new NotAvailable();
        public static final int $stable = 8;

        private NotAvailable() {
            super(new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.emptyList(), null);
        }
    }

    public /* synthetic */ PamPurchasedEntitlementModalBookedStatusGroup(TextWithAccessibility textWithAccessibility, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, list);
    }

    @NotNull
    public List<MAAssetType> getGuestAvatars() {
        return this.guestAvatars;
    }

    @NotNull
    public TextWithAccessibility getGuestHeader() {
        return this.guestHeader;
    }

    private PamPurchasedEntitlementModalBookedStatusGroup(TextWithAccessibility textWithAccessibility, List<? extends MAAssetType> list) {
        this.guestHeader = textWithAccessibility;
        this.guestAvatars = list;
    }
}
