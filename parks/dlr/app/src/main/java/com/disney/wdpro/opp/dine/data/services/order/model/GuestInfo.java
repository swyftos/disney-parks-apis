package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/GuestInfo;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", GuestMetadata.FIRST_NAME, "", GuestMetadata.MIDDLE_INITIAL, GuestMetadata.LAST_NAME, GuestMetadata.PHONE, "email", GuestMetadata.ADDRESS, "Lcom/disney/wdpro/opp/dine/data/services/order/model/ProfileAddress;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/ProfileAddress;)V", "getFirstName", "()Ljava/lang/String;", "getMiddleInitial", "getLastName", "getPhone", "getEmail", "getAddress", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/ProfileAddress;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestInfo implements OppSerializable {
    public static final int $stable = 0;

    @NotNull
    private final ProfileAddress address;

    @NotNull
    private final String email;

    @NotNull
    private final String firstName;

    @NotNull
    private final String lastName;

    @Nullable
    private final String middleInitial;

    @NotNull
    private final String phone;

    public GuestInfo(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ProfileAddress profileAddress) {
        Intrinsics.checkNotNullParameter(str, GuestMetadata.FIRST_NAME);
        Intrinsics.checkNotNullParameter(str3, GuestMetadata.LAST_NAME);
        Intrinsics.checkNotNullParameter(str4, GuestMetadata.PHONE);
        Intrinsics.checkNotNullParameter(str5, "email");
        Intrinsics.checkNotNullParameter(profileAddress, GuestMetadata.ADDRESS);
        this.firstName = str;
        this.middleInitial = str2;
        this.lastName = str3;
        this.phone = str4;
        this.email = str5;
        this.address = profileAddress;
    }

    @NotNull
    public final ProfileAddress getAddress() {
        return this.address;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getMiddleInitial() {
        return this.middleInitial;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }
}
