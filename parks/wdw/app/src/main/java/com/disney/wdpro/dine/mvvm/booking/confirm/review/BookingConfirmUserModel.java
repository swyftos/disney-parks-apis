package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.service.model.Phone;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010%\u001a\u00020&2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(J\u0012\u0010*\u001a\u00020+2\b\u0010\b\u001a\u0004\u0018\u00010)H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;", "", "firstName", "", "lastName", "swid", "xid", "email", "phone", "countryCode", "avatarId", "age", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "getSwid", "setSwid", "getXid", "setXid", "getEmail", "setEmail", "getPhone", "setPhone", "getCountryCode", "setCountryCode", "getAvatarId", "setAvatarId", "getAge", "()I", "setAge", "(I)V", "populatePhoneDetails", "", "phones", "", "Lcom/disney/wdpro/service/model/Phone;", "isValidPhoneNumber", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingConfirmUserModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmUserModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n777#2:33\n873#2,2:34\n777#2:36\n873#2,2:37\n777#2:39\n873#2,2:40\n*S KotlinDebug\n*F\n+ 1 BookingConfirmUserModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel\n*L\n22#1:33\n22#1:34,2\n23#1:36\n23#1:37,2\n24#1:39\n24#1:40,2\n*E\n"})
public final class BookingConfirmUserModel {
    private int age;

    @NotNull
    private String avatarId;

    @NotNull
    private String countryCode;

    @NotNull
    private String email;

    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @NotNull
    private String phone;

    @NotNull
    private String swid;

    @Nullable
    private String xid;

    public BookingConfirmUserModel() {
        this(null, null, null, null, null, null, null, null, 0, DineAdapterConstants.CHECK_IN_ERROR_TYPE, null);
    }

    private final boolean isValidPhoneNumber(Phone phone) {
        String internationalNumberWithPrefix;
        return (phone == null || (internationalNumberWithPrefix = phone.getInternationalNumberWithPrefix()) == null || internationalNumberWithPrefix.length() <= 0) ? false : true;
    }

    public final int getAge() {
        return this.age;
    }

    @NotNull
    public final String getAvatarId() {
        return this.avatarId;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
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

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00de A[PHI: r0
  0x00de: PHI (r0v10 java.lang.String) = (r0v4 java.lang.String), (r0v13 java.lang.String) binds: [B:65:0x00f0, B:57:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    public final void populatePhoneDetails(@Nullable List<Phone> phones) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String number;
        Phone phone;
        Phone phone2;
        String countryCode;
        Phone phone3;
        Phone phone4;
        Phone phone5;
        Phone phone6;
        String countryCode2 = null;
        if (phones != null) {
            arrayList = new ArrayList();
            for (Object obj : phones) {
                Phone phone7 = (Phone) obj;
                if (Intrinsics.areEqual(phone7.getType(), "MOBILE") && isValidPhoneNumber(phone7)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (phones != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : phones) {
                Phone phone8 = (Phone) obj2;
                if (!Intrinsics.areEqual(phone8.getType(), "MOBILE") && isValidPhoneNumber(phone8)) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (phones != null) {
            arrayList3 = new ArrayList();
            for (Object obj3 : phones) {
                Phone phone9 = (Phone) obj3;
                if (Intrinsics.areEqual(phone9.isPreferred(), Boolean.TRUE) && isValidPhoneNumber(phone9)) {
                    arrayList3.add(obj3);
                }
            }
        } else {
            arrayList3 = null;
        }
        String str = "";
        if (arrayList3 == null || (phone6 = (Phone) CollectionsKt.firstOrNull(arrayList3)) == null || (number = phone6.getNumber()) == null) {
            number = (arrayList == null || (phone2 = (Phone) CollectionsKt.firstOrNull(arrayList)) == null) ? null : phone2.getNumber();
            if (number == null) {
                number = (arrayList2 == null || (phone = (Phone) CollectionsKt.firstOrNull(arrayList2)) == null) ? null : phone.getNumber();
                if (number == null) {
                    number = "";
                }
            }
        }
        this.phone = number;
        if (arrayList3 == null || (phone5 = (Phone) CollectionsKt.firstOrNull(arrayList3)) == null || (countryCode = phone5.getCountryCode()) == null) {
            countryCode = (arrayList == null || (phone4 = (Phone) CollectionsKt.firstOrNull(arrayList)) == null) ? null : phone4.getCountryCode();
            if (countryCode == null) {
                if (arrayList2 != null && (phone3 = (Phone) CollectionsKt.firstOrNull(arrayList2)) != null) {
                    countryCode2 = phone3.getCountryCode();
                }
                if (countryCode2 != null) {
                    str = countryCode2;
                }
            } else {
                str = countryCode;
            }
        } else {
            str = countryCode;
        }
        this.countryCode = str;
    }

    public final void setAge(int i) {
        this.age = i;
    }

    public final void setAvatarId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarId = str;
    }

    public final void setCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setEmail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setLastName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final void setPhone(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phone = str;
    }

    public final void setSwid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    public final void setXid(@Nullable String str) {
        this.xid = str;
    }

    public BookingConfirmUserModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, int i) {
        Intrinsics.checkNotNullParameter(str, "firstName");
        Intrinsics.checkNotNullParameter(str2, "lastName");
        Intrinsics.checkNotNullParameter(str3, "swid");
        Intrinsics.checkNotNullParameter(str5, "email");
        Intrinsics.checkNotNullParameter(str6, "phone");
        Intrinsics.checkNotNullParameter(str7, "countryCode");
        Intrinsics.checkNotNullParameter(str8, "avatarId");
        this.firstName = str;
        this.lastName = str2;
        this.swid = str3;
        this.xid = str4;
        this.email = str5;
        this.phone = str6;
        this.countryCode = str7;
        this.avatarId = str8;
        this.age = i;
    }

    public /* synthetic */ BookingConfirmUserModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0 ? "" : str8, (i2 & 256) != 0 ? 0 : i);
    }
}
