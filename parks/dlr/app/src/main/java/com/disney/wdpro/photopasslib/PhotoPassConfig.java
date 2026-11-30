package com.disney.wdpro.photopasslib;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "", "builder", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig$Builder;", "<init>", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig$Builder;)V", "entitlementInfo", "Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "getEntitlementInfo", "()Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "photoPassPlusNavigation", "Lcom/disney/wdpro/photopasslib/PhotoPassPlusNavigation;", "getPhotoPassPlusNavigation", "()Lcom/disney/wdpro/photopasslib/PhotoPassPlusNavigation;", "linkPassesNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getLinkPassesNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "parkAffiliation", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "getParkAffiliation", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "photoPassServicesConfig", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Builder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassConfig {
    public static final int $stable = 8;

    @NotNull
    private final PurchaseFlowEntitlement entitlementInfo;

    @NotNull
    private final NavigationEntry<?> linkPassesNavigationEntry;

    @NotNull
    private final PhotoPassPark parkAffiliation;

    @NotNull
    private final PhotoPassPlusNavigation photoPassPlusNavigation;

    @JvmField
    @NotNull
    public final PhotoPassServicesConfig photoPassServicesConfig;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010 \u001a\u00020\u00002\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015J\u0006\u0010!\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopasslib/PhotoPassConfig$Builder;", "", "photoPassServicesConfig", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "<init>", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "getPhotoPassServicesConfig", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "entitlementInfo", "Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "getEntitlementInfo$photopass_release", "()Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "setEntitlementInfo$photopass_release", "(Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;)V", "photoPassPlusNavigation", "Lcom/disney/wdpro/photopasslib/PhotoPassPlusNavigation;", "getPhotoPassPlusNavigation", "()Lcom/disney/wdpro/photopasslib/PhotoPassPlusNavigation;", "setPhotoPassPlusNavigation", "(Lcom/disney/wdpro/photopasslib/PhotoPassPlusNavigation;)V", "linkPassesNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getLinkPassesNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "setLinkPassesNavigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "park", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "getPark", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "withEntitlementInfo", "withPhotoPassPlusNavigation", "withLinkPassesNavigationEntry", "build", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public PurchaseFlowEntitlement entitlementInfo;
        public NavigationEntry<?> linkPassesNavigationEntry;

        @NotNull
        private final PhotoPassPark park;
        public PhotoPassPlusNavigation photoPassPlusNavigation;

        @NotNull
        private final PhotoPassServicesConfig photoPassServicesConfig;

        public Builder(@NotNull PhotoPassServicesConfig photoPassServicesConfig) {
            Intrinsics.checkNotNullParameter(photoPassServicesConfig, "photoPassServicesConfig");
            this.photoPassServicesConfig = photoPassServicesConfig;
            this.park = photoPassServicesConfig.getParkAffiliation();
        }

        @NotNull
        public final PhotoPassConfig build() {
            return new PhotoPassConfig(this, null);
        }

        @NotNull
        public final PurchaseFlowEntitlement getEntitlementInfo$photopass_release() {
            PurchaseFlowEntitlement purchaseFlowEntitlement = this.entitlementInfo;
            if (purchaseFlowEntitlement != null) {
                return purchaseFlowEntitlement;
            }
            Intrinsics.throwUninitializedPropertyAccessException("entitlementInfo");
            return null;
        }

        @NotNull
        public final NavigationEntry<?> getLinkPassesNavigationEntry() {
            NavigationEntry<?> navigationEntry = this.linkPassesNavigationEntry;
            if (navigationEntry != null) {
                return navigationEntry;
            }
            Intrinsics.throwUninitializedPropertyAccessException("linkPassesNavigationEntry");
            return null;
        }

        @NotNull
        public final PhotoPassPark getPark() {
            return this.park;
        }

        @NotNull
        public final PhotoPassPlusNavigation getPhotoPassPlusNavigation() {
            PhotoPassPlusNavigation photoPassPlusNavigation = this.photoPassPlusNavigation;
            if (photoPassPlusNavigation != null) {
                return photoPassPlusNavigation;
            }
            Intrinsics.throwUninitializedPropertyAccessException("photoPassPlusNavigation");
            return null;
        }

        @NotNull
        public final PhotoPassServicesConfig getPhotoPassServicesConfig() {
            return this.photoPassServicesConfig;
        }

        public final void setEntitlementInfo$photopass_release(@NotNull PurchaseFlowEntitlement purchaseFlowEntitlement) {
            Intrinsics.checkNotNullParameter(purchaseFlowEntitlement, "<set-?>");
            this.entitlementInfo = purchaseFlowEntitlement;
        }

        public final void setLinkPassesNavigationEntry(@NotNull NavigationEntry<?> navigationEntry) {
            Intrinsics.checkNotNullParameter(navigationEntry, "<set-?>");
            this.linkPassesNavigationEntry = navigationEntry;
        }

        public final void setPhotoPassPlusNavigation(@NotNull PhotoPassPlusNavigation photoPassPlusNavigation) {
            Intrinsics.checkNotNullParameter(photoPassPlusNavigation, "<set-?>");
            this.photoPassPlusNavigation = photoPassPlusNavigation;
        }

        @NotNull
        public final Builder withEntitlementInfo(@NotNull PurchaseFlowEntitlement entitlementInfo) {
            Intrinsics.checkNotNullParameter(entitlementInfo, "entitlementInfo");
            setEntitlementInfo$photopass_release(entitlementInfo);
            return this;
        }

        @NotNull
        public final Builder withLinkPassesNavigationEntry(@NotNull NavigationEntry<?> linkPassesNavigationEntry) {
            Intrinsics.checkNotNullParameter(linkPassesNavigationEntry, "linkPassesNavigationEntry");
            setLinkPassesNavigationEntry(linkPassesNavigationEntry);
            return this;
        }

        @NotNull
        public final Builder withPhotoPassPlusNavigation(@NotNull PhotoPassPlusNavigation photoPassPlusNavigation) {
            Intrinsics.checkNotNullParameter(photoPassPlusNavigation, "photoPassPlusNavigation");
            setPhotoPassPlusNavigation(photoPassPlusNavigation);
            return this;
        }
    }

    public /* synthetic */ PhotoPassConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public final PurchaseFlowEntitlement getEntitlementInfo() {
        return this.entitlementInfo;
    }

    @NotNull
    public final NavigationEntry<?> getLinkPassesNavigationEntry() {
        return this.linkPassesNavigationEntry;
    }

    @NotNull
    public final PhotoPassPark getParkAffiliation() {
        return this.parkAffiliation;
    }

    @NotNull
    public final PhotoPassPlusNavigation getPhotoPassPlusNavigation() {
        return this.photoPassPlusNavigation;
    }

    private PhotoPassConfig(Builder builder) {
        this.entitlementInfo = builder.getEntitlementInfo$photopass_release();
        this.photoPassPlusNavigation = builder.getPhotoPassPlusNavigation();
        this.linkPassesNavigationEntry = builder.getLinkPassesNavigationEntry();
        this.parkAffiliation = builder.getPark();
        this.photoPassServicesConfig = builder.getPhotoPassServicesConfig();
    }
}
