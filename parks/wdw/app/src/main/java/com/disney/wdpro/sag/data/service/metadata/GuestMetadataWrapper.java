package com.disney.wdpro.sag.data.service.metadata;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager;
import com.disney.wdpro.sag.data.service.model.CartItem;
import com.disney.wdpro.service.model.Profile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J^\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0014J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u0018R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\b8\u0010 ¨\u00069"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/GuestMetadataWrapper;", "", "", "orderId", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/service/model/Profile;", "profile", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "cartItems", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "scanAndGoTrustDefenderManager", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/service/model/Profile;Ljava/util/List;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/facility/model/Facility;", "component3", "()Lcom/disney/wdpro/service/model/Profile;", "component4", "()Ljava/util/List;", "component5", "()Lcom/disney/wdpro/commons/x;", "component6", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "component7", "()Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/service/model/Profile;Ljava/util/List;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;)Lcom/disney/wdpro/sag/data/service/metadata/GuestMetadataWrapper;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrderId", "Lcom/disney/wdpro/facility/model/Facility;", "getFacility", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "Ljava/util/List;", "getCartItems", "Lcom/disney/wdpro/commons/x;", "getTime", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "getScanAndGoTrustDefenderManager", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestMetadataWrapper {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final List<CartItem> cartItems;

    @NotNull
    private final Facility facility;

    @NotNull
    private final String orderId;

    @Nullable
    private final Profile profile;

    @NotNull
    private final ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager;

    @NotNull
    private final x time;

    public GuestMetadataWrapper(@NotNull String str, @NotNull Facility facility, @Nullable Profile profile, @NotNull List<CartItem> list, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager) {
        Intrinsics.checkNotNullParameter(str, "orderId");
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        Intrinsics.checkNotNullParameter(list, "cartItems");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(scanAndGoTrustDefenderManager, "scanAndGoTrustDefenderManager");
        this.orderId = str;
        this.facility = facility;
        this.profile = profile;
        this.cartItems = list;
        this.time = xVar;
        this.authenticationManager = authenticationManager;
        this.scanAndGoTrustDefenderManager = scanAndGoTrustDefenderManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestMetadataWrapper copy$default(GuestMetadataWrapper guestMetadataWrapper, String str, Facility facility, Profile profile, List list, x xVar, AuthenticationManager authenticationManager, ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestMetadataWrapper.orderId;
        }
        if ((i & 2) != 0) {
            facility = guestMetadataWrapper.facility;
        }
        if ((i & 4) != 0) {
            profile = guestMetadataWrapper.profile;
        }
        if ((i & 8) != 0) {
            list = guestMetadataWrapper.cartItems;
        }
        if ((i & 16) != 0) {
            xVar = guestMetadataWrapper.time;
        }
        if ((i & 32) != 0) {
            authenticationManager = guestMetadataWrapper.authenticationManager;
        }
        if ((i & 64) != 0) {
            scanAndGoTrustDefenderManager = guestMetadataWrapper.scanAndGoTrustDefenderManager;
        }
        AuthenticationManager authenticationManager2 = authenticationManager;
        ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager2 = scanAndGoTrustDefenderManager;
        x xVar2 = xVar;
        Profile profile2 = profile;
        return guestMetadataWrapper.copy(str, facility, profile2, list, xVar2, authenticationManager2, scanAndGoTrustDefenderManager2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    @NotNull
    public final List<CartItem> component4() {
        return this.cartItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final x getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ScanAndGoTrustDefenderManager getScanAndGoTrustDefenderManager() {
        return this.scanAndGoTrustDefenderManager;
    }

    @NotNull
    public final GuestMetadataWrapper copy(@NotNull String orderId, @NotNull Facility facility, @Nullable Profile profile, @NotNull List<CartItem> cartItems, @NotNull x time, @NotNull AuthenticationManager authenticationManager, @NotNull ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(facility, ScanAndGoApiPathConstants.PATH_FACILITY);
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(scanAndGoTrustDefenderManager, "scanAndGoTrustDefenderManager");
        return new GuestMetadataWrapper(orderId, facility, profile, cartItems, time, authenticationManager, scanAndGoTrustDefenderManager);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestMetadataWrapper)) {
            return false;
        }
        GuestMetadataWrapper guestMetadataWrapper = (GuestMetadataWrapper) other;
        return Intrinsics.areEqual(this.orderId, guestMetadataWrapper.orderId) && Intrinsics.areEqual(this.facility, guestMetadataWrapper.facility) && Intrinsics.areEqual(this.profile, guestMetadataWrapper.profile) && Intrinsics.areEqual(this.cartItems, guestMetadataWrapper.cartItems) && Intrinsics.areEqual(this.time, guestMetadataWrapper.time) && Intrinsics.areEqual(this.authenticationManager, guestMetadataWrapper.authenticationManager) && Intrinsics.areEqual(this.scanAndGoTrustDefenderManager, guestMetadataWrapper.scanAndGoTrustDefenderManager);
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    public final List<CartItem> getCartItems() {
        return this.cartItems;
    }

    @NotNull
    public final Facility getFacility() {
        return this.facility;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final Profile getProfile() {
        return this.profile;
    }

    @NotNull
    public final ScanAndGoTrustDefenderManager getScanAndGoTrustDefenderManager() {
        return this.scanAndGoTrustDefenderManager;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    public int hashCode() {
        int iHashCode = ((this.orderId.hashCode() * 31) + this.facility.hashCode()) * 31;
        Profile profile = this.profile;
        return ((((((((iHashCode + (profile == null ? 0 : profile.hashCode())) * 31) + this.cartItems.hashCode()) * 31) + this.time.hashCode()) * 31) + this.authenticationManager.hashCode()) * 31) + this.scanAndGoTrustDefenderManager.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestMetadataWrapper(orderId=" + this.orderId + ", facility=" + this.facility + ", profile=" + this.profile + ", cartItems=" + this.cartItems + ", time=" + this.time + ", authenticationManager=" + this.authenticationManager + ", scanAndGoTrustDefenderManager=" + this.scanAndGoTrustDefenderManager + ")";
    }
}
