package com.disney.wdpro.sag.find_merchandise.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.configuration.FindMerchandiseConfiguration;
import com.disney.wdpro.sag.find_merchandise.analytics.FindMerchProductDetailsPageAnalyticsManager;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 72\u00020\u0001:\u0003897B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0016H\u0007¢\u0006\u0004\b$\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u00106\u001a\b\u0012\u0004\u0012\u000200038F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006:"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "findMerchandiseConfiguration", "Lcom/disney/wdpro/commons/utils/e;", "locationUtils", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/find_merchandise/analytics/FindMerchProductDetailsPageAnalyticsManager;", "findMerchProductDetailsPageAnalyticsManager", "<init>", "(Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;Lcom/disney/wdpro/commons/utils/e;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/find_merchandise/analytics/FindMerchProductDetailsPageAnalyticsManager;)V", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseParameters;", "findMerchandiseParameters", "Lfq/a;", "getConfiguration", "(Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseParameters;)Lfq/a;", "", "checkIfGuestIsOnProperty", "()V", "", "requestLogin", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "typeToken", "fetchToken", "(ZLcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;)V", "cancelLogin", "(Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;)V", "", "stateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Ljava/lang/String;Ljava/util/Map;)V", "type", "navigateToLogin", "Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "getFindMerchandiseConfiguration", "()Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "Lcom/disney/wdpro/commons/utils/e;", "getLocationUtils", "()Lcom/disney/wdpro/commons/utils/e;", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/find_merchandise/analytics/FindMerchProductDetailsPageAnalyticsManager;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "_viewState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getViewState", "()Landroidx/lifecycle/m0;", "viewState", "Companion", "ScreenState", "SSOType", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FindMerchandiseFragmentViewModel extends r1 {

    @NotNull
    private final r0<ScreenState> _viewState;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final FindMerchProductDetailsPageAnalyticsManager findMerchProductDetailsPageAnalyticsManager;

    @NotNull
    private final FindMerchandiseConfiguration findMerchandiseConfiguration;

    @NotNull
    private final com.disney.wdpro.commons.utils.e locationUtils;
    public static final int $stable = 8;
    private static final String TAG = FindMerchandiseFragmentViewModel.class.getSimpleName();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "", "<init>", "(Ljava/lang/String;I)V", "ONE_ID_ACCESS_TOKEN", "JWT", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum SSOType {
        ONE_ID_ACCESS_TOKEN,
        JWT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<SSOType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "", "NotifyGuestOnProperty", "NavigateToLogin", "NotifyReadyForSSO", "NotifyReadyForSSOWithOneIDAccessToken", "CancelLogin", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$CancelLogin;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NavigateToLogin;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NotifyGuestOnProperty;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NotifyReadyForSSO;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NotifyReadyForSSOWithOneIDAccessToken;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ScreenState {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$CancelLogin;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "type", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "<init>", "(Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;)V", "getType", "()Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class CancelLogin implements ScreenState {
            public static final int $stable = 0;

            @NotNull
            private final SSOType type;

            public CancelLogin(@NotNull SSOType sSOType) {
                Intrinsics.checkNotNullParameter(sSOType, "type");
                this.type = sSOType;
            }

            public static /* synthetic */ CancelLogin copy$default(CancelLogin cancelLogin, SSOType sSOType, int i, Object obj) {
                if ((i & 1) != 0) {
                    sSOType = cancelLogin.type;
                }
                return cancelLogin.copy(sSOType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SSOType getType() {
                return this.type;
            }

            @NotNull
            public final CancelLogin copy(@NotNull SSOType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new CancelLogin(type);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CancelLogin) && this.type == ((CancelLogin) other).type;
            }

            @NotNull
            public final SSOType getType() {
                return this.type;
            }

            public int hashCode() {
                return this.type.hashCode();
            }

            @NotNull
            public String toString() {
                return "CancelLogin(type=" + this.type + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NavigateToLogin;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "type", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "<init>", "(Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;)V", "getType", "()Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class NavigateToLogin implements ScreenState {
            public static final int $stable = 0;

            @NotNull
            private final SSOType type;

            public NavigateToLogin(@NotNull SSOType sSOType) {
                Intrinsics.checkNotNullParameter(sSOType, "type");
                this.type = sSOType;
            }

            public static /* synthetic */ NavigateToLogin copy$default(NavigateToLogin navigateToLogin, SSOType sSOType, int i, Object obj) {
                if ((i & 1) != 0) {
                    sSOType = navigateToLogin.type;
                }
                return navigateToLogin.copy(sSOType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SSOType getType() {
                return this.type;
            }

            @NotNull
            public final NavigateToLogin copy(@NotNull SSOType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return new NavigateToLogin(type);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigateToLogin) && this.type == ((NavigateToLogin) other).type;
            }

            @NotNull
            public final SSOType getType() {
                return this.type;
            }

            public int hashCode() {
                return this.type.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavigateToLogin(type=" + this.type + ")";
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NotifyGuestOnProperty;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", FindMerchHybridPlugin.KEY_MESSAGE_IS_ON_PROPERTY, "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class NotifyGuestOnProperty implements ScreenState {
            public static final int $stable = 0;
            private final boolean isOnProperty;

            public NotifyGuestOnProperty(boolean z) {
                this.isOnProperty = z;
            }

            public static /* synthetic */ NotifyGuestOnProperty copy$default(NotifyGuestOnProperty notifyGuestOnProperty, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = notifyGuestOnProperty.isOnProperty;
                }
                return notifyGuestOnProperty.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsOnProperty() {
                return this.isOnProperty;
            }

            @NotNull
            public final NotifyGuestOnProperty copy(boolean isOnProperty) {
                return new NotifyGuestOnProperty(isOnProperty);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotifyGuestOnProperty) && this.isOnProperty == ((NotifyGuestOnProperty) other).isOnProperty;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isOnProperty);
            }

            public final boolean isOnProperty() {
                return this.isOnProperty;
            }

            @NotNull
            public String toString() {
                return "NotifyGuestOnProperty(isOnProperty=" + this.isOnProperty + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NotifyReadyForSSO;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "jwt", "", com.disney.wdpro.ref_unify_messaging.model.b.EXTRA_SWID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getJwt", "()Ljava/lang/String;", "getSwid", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class NotifyReadyForSSO implements ScreenState {
            public static final int $stable = 0;

            @Nullable
            private final String jwt;

            @Nullable
            private final String swid;

            public NotifyReadyForSSO(@Nullable String str, @Nullable String str2) {
                this.jwt = str;
                this.swid = str2;
            }

            public static /* synthetic */ NotifyReadyForSSO copy$default(NotifyReadyForSSO notifyReadyForSSO, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = notifyReadyForSSO.jwt;
                }
                if ((i & 2) != 0) {
                    str2 = notifyReadyForSSO.swid;
                }
                return notifyReadyForSSO.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getJwt() {
                return this.jwt;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSwid() {
                return this.swid;
            }

            @NotNull
            public final NotifyReadyForSSO copy(@Nullable String jwt, @Nullable String swid) {
                return new NotifyReadyForSSO(jwt, swid);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotifyReadyForSSO)) {
                    return false;
                }
                NotifyReadyForSSO notifyReadyForSSO = (NotifyReadyForSSO) other;
                return Intrinsics.areEqual(this.jwt, notifyReadyForSSO.jwt) && Intrinsics.areEqual(this.swid, notifyReadyForSSO.swid);
            }

            @Nullable
            public final String getJwt() {
                return this.jwt;
            }

            @Nullable
            public final String getSwid() {
                return this.swid;
            }

            public int hashCode() {
                String str = this.jwt;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.swid;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NotifyReadyForSSO(jwt=" + this.jwt + ", swid=" + this.swid + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState$NotifyReadyForSSOWithOneIDAccessToken;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "accessToken", "", "guestData", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getGuestData", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class NotifyReadyForSSOWithOneIDAccessToken implements ScreenState {
            public static final int $stable = 0;

            @Nullable
            private final String accessToken;

            @Nullable
            private final String guestData;

            public NotifyReadyForSSOWithOneIDAccessToken(@Nullable String str, @Nullable String str2) {
                this.accessToken = str;
                this.guestData = str2;
            }

            public static /* synthetic */ NotifyReadyForSSOWithOneIDAccessToken copy$default(NotifyReadyForSSOWithOneIDAccessToken notifyReadyForSSOWithOneIDAccessToken, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = notifyReadyForSSOWithOneIDAccessToken.accessToken;
                }
                if ((i & 2) != 0) {
                    str2 = notifyReadyForSSOWithOneIDAccessToken.guestData;
                }
                return notifyReadyForSSOWithOneIDAccessToken.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getGuestData() {
                return this.guestData;
            }

            @NotNull
            public final NotifyReadyForSSOWithOneIDAccessToken copy(@Nullable String accessToken, @Nullable String guestData) {
                return new NotifyReadyForSSOWithOneIDAccessToken(accessToken, guestData);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotifyReadyForSSOWithOneIDAccessToken)) {
                    return false;
                }
                NotifyReadyForSSOWithOneIDAccessToken notifyReadyForSSOWithOneIDAccessToken = (NotifyReadyForSSOWithOneIDAccessToken) other;
                return Intrinsics.areEqual(this.accessToken, notifyReadyForSSOWithOneIDAccessToken.accessToken) && Intrinsics.areEqual(this.guestData, notifyReadyForSSOWithOneIDAccessToken.guestData);
            }

            @Nullable
            public final String getAccessToken() {
                return this.accessToken;
            }

            @Nullable
            public final String getGuestData() {
                return this.guestData;
            }

            public int hashCode() {
                String str = this.accessToken;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.guestData;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NotifyReadyForSSOWithOneIDAccessToken(accessToken=" + this.accessToken + ", guestData=" + this.guestData + ")";
            }
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SSOType.values().length];
            try {
                iArr[SSOType.ONE_ID_ACCESS_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SSOType.JWT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public FindMerchandiseFragmentViewModel(@NotNull FindMerchandiseConfiguration findMerchandiseConfiguration, @NotNull com.disney.wdpro.commons.utils.e eVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull FindMerchProductDetailsPageAnalyticsManager findMerchProductDetailsPageAnalyticsManager) {
        Intrinsics.checkNotNullParameter(findMerchandiseConfiguration, "findMerchandiseConfiguration");
        Intrinsics.checkNotNullParameter(eVar, "locationUtils");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(findMerchProductDetailsPageAnalyticsManager, "findMerchProductDetailsPageAnalyticsManager");
        this.findMerchandiseConfiguration = findMerchandiseConfiguration;
        this.locationUtils = eVar;
        this.authenticationManager = fVar;
        this.findMerchProductDetailsPageAnalyticsManager = findMerchProductDetailsPageAnalyticsManager;
        this._viewState = new r0<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void fetchToken$default(FindMerchandiseFragmentViewModel findMerchandiseFragmentViewModel, boolean z, SSOType sSOType, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            sSOType = SSOType.JWT;
        }
        findMerchandiseFragmentViewModel.fetchToken(z, sSOType);
    }

    public final void cancelLogin(@NotNull SSOType typeToken) {
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        this._viewState.postValue(new ScreenState.CancelLogin(typeToken));
    }

    public final void checkIfGuestIsOnProperty() {
        this._viewState.postValue(new ScreenState.NotifyGuestOnProperty(com.disney.wdpro.commons.utils.e.b(this.locationUtils, false, false, 3, (Object) null)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fetchToken(boolean requestLogin, @NotNull SSOType typeToken) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        if (!this.authenticationManager.isUserAuthenticated()) {
            if (requestLogin) {
                navigateToLogin(typeToken);
                return;
            }
            return;
        }
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[typeToken.ordinal()];
            if (i == 1) {
                this._viewState.postValue(new ScreenState.NotifyReadyForSSOWithOneIDAccessToken(this.authenticationManager.getAccessToken(), this.authenticationManager.e()));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this._viewState.postValue(new ScreenState.NotifyReadyForSSO(this.authenticationManager.j("standard"), this.authenticationManager.getUserSwid()));
            }
        } catch (Exception e) {
            String localizedMessage = e.getLocalizedMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error retrieving auth tokens: ");
            sb.append(localizedMessage);
            cancelLogin(typeToken);
        }
    }

    @NotNull
    public final com.disney.wdpro.httpclient.authentication.f getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    public final fq.a getConfiguration(@Nullable FindMerchandiseParameters findMerchandiseParameters) {
        String strBuildStartUrl;
        if (findMerchandiseParameters != null) {
            String startUrl = this.findMerchandiseConfiguration.getStartUrl();
            if (startUrl == null) {
                startUrl = "";
            }
            strBuildStartUrl = findMerchandiseParameters.buildStartUrl(startUrl);
        } else {
            strBuildStartUrl = null;
        }
        return new fq.a(MapsKt.mapOf(TuplesKt.to("START_URL", strBuildStartUrl != null ? strBuildStartUrl : "")), CollectionsKt.mutableListOf(new PluginConfig[]{new PluginConfig(FindMerchHybridPlugin.ID, (Map) null)}), CollectionsKt.arrayListOf(new Class[]{FindMerchHybridPlugin.class}));
    }

    @NotNull
    public final FindMerchandiseConfiguration getFindMerchandiseConfiguration() {
        return this.findMerchandiseConfiguration;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.e getLocationUtils() {
        return this.locationUtils;
    }

    @NotNull
    public final m0<ScreenState> getViewState() {
        return this._viewState;
    }

    public final void navigateToLogin(@NotNull SSOType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this._viewState.postValue(new ScreenState.NavigateToLogin(type));
    }

    public final void onReceivedTrackStateData(@Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        if (stateTitle == null || stateTitle.length() == 0 || !this.findMerchProductDetailsPageAnalyticsManager.isProductDetailPageStateEvent(stateTitle)) {
            return;
        }
        this.findMerchProductDetailsPageAnalyticsManager.trackProductDetailPageState(stateTitle, contextDataMap);
    }
}
