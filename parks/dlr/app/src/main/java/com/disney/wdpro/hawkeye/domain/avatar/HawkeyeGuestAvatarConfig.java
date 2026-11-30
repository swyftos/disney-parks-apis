package com.disney.wdpro.hawkeye.domain.avatar;

import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import fu.GuestResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.avatar.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/avatar/d;", StringUtils.EMPTY, "Lfu/q;", "guestResponse", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "maAvatars", StringUtils.EMPTY, "Lmt/b;", "mbpBondedDevicesBasedOnGuestStatus", "<init>", "(Lfu/q;Ljava/util/Map;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lfu/q;", "a", "()Lfu/q;", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "Ljava/util/List;", "c", "()Ljava/util/List;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGuestAvatarConfig {

    @NotNull
    private final GuestResponse guestResponse;

    @NotNull
    private final Map<String, MAAvatarDTO> maAvatars;

    @Nullable
    private final List<HawkeyeDevice> mbpBondedDevicesBasedOnGuestStatus;

    public HawkeyeGuestAvatarConfig(@NotNull GuestResponse guestResponse, @NotNull Map<String, MAAvatarDTO> map, @Nullable List<HawkeyeDevice> list) {
        Intrinsics.checkNotNullParameter(guestResponse, "guestResponse");
        Intrinsics.checkNotNullParameter(map, "maAvatars");
        this.guestResponse = guestResponse;
        this.maAvatars = map;
        this.mbpBondedDevicesBasedOnGuestStatus = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final GuestResponse getGuestResponse() {
        return this.guestResponse;
    }

    @NotNull
    public final Map<String, MAAvatarDTO> b() {
        return this.maAvatars;
    }

    @Nullable
    public final List<HawkeyeDevice> c() {
        return this.mbpBondedDevicesBasedOnGuestStatus;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGuestAvatarConfig)) {
            return false;
        }
        HawkeyeGuestAvatarConfig hawkeyeGuestAvatarConfig = (HawkeyeGuestAvatarConfig) other;
        return Intrinsics.areEqual(this.guestResponse, hawkeyeGuestAvatarConfig.guestResponse) && Intrinsics.areEqual(this.maAvatars, hawkeyeGuestAvatarConfig.maAvatars) && Intrinsics.areEqual(this.mbpBondedDevicesBasedOnGuestStatus, hawkeyeGuestAvatarConfig.mbpBondedDevicesBasedOnGuestStatus);
    }

    public int hashCode() {
        int iHashCode = ((this.guestResponse.hashCode() * 31) + this.maAvatars.hashCode()) * 31;
        List<HawkeyeDevice> list = this.mbpBondedDevicesBasedOnGuestStatus;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeGuestAvatarConfig(guestResponse=" + this.guestResponse + ", maAvatars=" + this.maAvatars + ", mbpBondedDevicesBasedOnGuestStatus=" + this.mbpBondedDevicesBasedOnGuestStatus + ")";
    }
}
