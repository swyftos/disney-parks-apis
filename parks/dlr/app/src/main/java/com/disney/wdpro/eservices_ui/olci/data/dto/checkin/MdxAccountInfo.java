package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/MdxAccountInfo;", "", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "", "address", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;)V", "getEmail", "()Ljava/lang/String;", "getAddress", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MdxAccountInfo {
    public static final int $stable = 0;

    @Nullable
    private final GuestAddress address;

    @Nullable
    private final String email;

    public MdxAccountInfo(@Nullable String str, @Nullable GuestAddress guestAddress) {
        this.email = str;
        this.address = guestAddress;
    }

    public static /* synthetic */ MdxAccountInfo copy$default(MdxAccountInfo mdxAccountInfo, String str, GuestAddress guestAddress, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mdxAccountInfo.email;
        }
        if ((i & 2) != 0) {
            guestAddress = mdxAccountInfo.address;
        }
        return mdxAccountInfo.copy(str, guestAddress);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestAddress getAddress() {
        return this.address;
    }

    @NotNull
    public final MdxAccountInfo copy(@Nullable String email, @Nullable GuestAddress address) {
        return new MdxAccountInfo(email, address);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MdxAccountInfo)) {
            return false;
        }
        MdxAccountInfo mdxAccountInfo = (MdxAccountInfo) other;
        return Intrinsics.areEqual(this.email, mdxAccountInfo.email) && Intrinsics.areEqual(this.address, mdxAccountInfo.address);
    }

    @Nullable
    public final GuestAddress getAddress() {
        return this.address;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GuestAddress guestAddress = this.address;
        return iHashCode + (guestAddress != null ? guestAddress.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MdxAccountInfo(email=" + this.email + ", address=" + this.address + ")";
    }
}
