package com.disney.wdpro.photopasslib.activation.ui;

import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "", "<init>", "()V", "NavigateBack", "NavigateToFinishActivationSuccessful", "NavigateToPurchaseFlow", "NavigateToEntitlementActivation", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateBack;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateToEntitlementActivation;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateToFinishActivationSuccessful;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateToPurchaseFlow;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EntitlementActivationNavigation {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateBack;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateBack extends EntitlementActivationNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateBack INSTANCE = new NavigateBack();

        private NavigateBack() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateToEntitlementActivation;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "clickedEntitlement", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "<init>", "(Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;)V", "getClickedEntitlement", "()Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToEntitlementActivation extends EntitlementActivationNavigation {
        public static final int $stable = 8;

        @NotNull
        private final EntitlementUI clickedEntitlement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToEntitlementActivation(@NotNull EntitlementUI entitlementUI) {
            super(null);
            Intrinsics.checkNotNullParameter(entitlementUI, "clickedEntitlement");
            this.clickedEntitlement = entitlementUI;
        }

        public static /* synthetic */ NavigateToEntitlementActivation copy$default(NavigateToEntitlementActivation navigateToEntitlementActivation, EntitlementUI entitlementUI, int i, Object obj) {
            if ((i & 1) != 0) {
                entitlementUI = navigateToEntitlementActivation.clickedEntitlement;
            }
            return navigateToEntitlementActivation.copy(entitlementUI);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EntitlementUI getClickedEntitlement() {
            return this.clickedEntitlement;
        }

        @NotNull
        public final NavigateToEntitlementActivation copy(@NotNull EntitlementUI clickedEntitlement) {
            Intrinsics.checkNotNullParameter(clickedEntitlement, "clickedEntitlement");
            return new NavigateToEntitlementActivation(clickedEntitlement);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToEntitlementActivation) && Intrinsics.areEqual(this.clickedEntitlement, ((NavigateToEntitlementActivation) other).clickedEntitlement);
        }

        @NotNull
        public final EntitlementUI getClickedEntitlement() {
            return this.clickedEntitlement;
        }

        public int hashCode() {
            return this.clickedEntitlement.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToEntitlementActivation(clickedEntitlement=" + this.clickedEntitlement + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateToFinishActivationSuccessful;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToFinishActivationSuccessful extends EntitlementActivationNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToFinishActivationSuccessful INSTANCE = new NavigateToFinishActivationSuccessful();

        private NavigateToFinishActivationSuccessful() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation$NavigateToPurchaseFlow;", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationNavigation;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToPurchaseFlow extends EntitlementActivationNavigation {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToPurchaseFlow INSTANCE = new NavigateToPurchaseFlow();

        private NavigateToPurchaseFlow() {
            super(null);
        }
    }

    public /* synthetic */ EntitlementActivationNavigation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EntitlementActivationNavigation() {
    }
}
