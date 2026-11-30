package com.disney.wdpro.sag.data.service.metadata.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/model/GuestInfo;", "Ljava/io/Serializable;", GuestMetadata.FIRST_NAME, "", GuestMetadata.MIDDLE_INITIAL, GuestMetadata.LAST_NAME, GuestMetadata.PHONE, GuestMetadata.EMAIL, GuestMetadata.ADDRESS, "Lcom/disney/wdpro/sag/data/service/metadata/model/ProfileAddress;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/metadata/model/ProfileAddress;)V", "getFirstName", "()Ljava/lang/String;", "getMiddleInitial", "getLastName", "getPhone", "getEmail", "getAddress", "()Lcom/disney/wdpro/sag/data/service/metadata/model/ProfileAddress;", "buildJson", "Lcom/google/gson/JsonObject;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GuestInfo implements Serializable {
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
        Intrinsics.checkNotNullParameter(str5, GuestMetadata.EMAIL);
        Intrinsics.checkNotNullParameter(profileAddress, GuestMetadata.ADDRESS);
        this.firstName = str;
        this.middleInitial = str2;
        this.lastName = str3;
        this.phone = str4;
        this.email = str5;
        this.address = profileAddress;
    }

    @Nullable
    public final JsonObject buildJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(GuestMetadata.FIRST_NAME, this.firstName);
        String str = this.middleInitial;
        if (str != null) {
            jsonObject.addProperty(GuestMetadata.MIDDLE_INITIAL, str);
        } else {
            jsonObject.add(GuestMetadata.MIDDLE_INITIAL, JsonNull.INSTANCE);
        }
        jsonObject.addProperty(GuestMetadata.LAST_NAME, this.lastName);
        jsonObject.addProperty(GuestMetadata.PHONE, this.phone);
        jsonObject.addProperty(GuestMetadata.EMAIL, this.email);
        ProfileAddress profileAddress = this.address;
        JsonObject jsonObject2 = new JsonObject();
        String line1 = profileAddress.getLine1();
        if (line1 == null || line1.length() == 0) {
            jsonObject2.add(GuestMetadata.STREET_ADDRESS_ONE, JsonNull.INSTANCE);
        } else {
            jsonObject2.addProperty(GuestMetadata.STREET_ADDRESS_ONE, profileAddress.getLine1());
        }
        String line2 = profileAddress.getLine2();
        if (line2 == null || line2.length() == 0) {
            jsonObject2.add(GuestMetadata.STREET_ADDRESS_TWO, JsonNull.INSTANCE);
        } else {
            jsonObject2.addProperty(GuestMetadata.STREET_ADDRESS_TWO, profileAddress.getLine2());
        }
        String line3 = profileAddress.getLine3();
        if (line3 == null || line3.length() == 0) {
            jsonObject2.add(GuestMetadata.STREET_ADDRESS_THREE, JsonNull.INSTANCE);
        } else {
            jsonObject2.addProperty(GuestMetadata.STREET_ADDRESS_THREE, profileAddress.getLine3());
        }
        jsonObject2.addProperty("city", profileAddress.getCity());
        jsonObject2.addProperty("state", profileAddress.getStateProvince());
        jsonObject2.addProperty(GuestMetadata.POSTAL_CODE, profileAddress.getPostalCode());
        jsonObject2.addProperty("country", profileAddress.getCountry());
        jsonObject.add(GuestMetadata.ADDRESS, jsonObject2);
        return jsonObject;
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
