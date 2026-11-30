package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facilityui.fragments.o3;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/PhoneNumber;", "Ljava/io/Serializable;", OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "", o3.RESORT_ID_IPC_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPhone", "()Ljava/lang/String;", "getResortId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PhoneNumber implements Serializable {

    @Nullable
    private final String phone;

    @Nullable
    private final String resortId;

    /* JADX WARN: Illegal instructions before constructor call */
    public PhoneNumber() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ PhoneNumber copy$default(PhoneNumber phoneNumber, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = phoneNumber.getPhone();
        }
        if ((i & 2) != 0) {
            str2 = phoneNumber.getResortId();
        }
        return phoneNumber.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getPhone();
    }

    @Nullable
    public final String component2() {
        return getResortId();
    }

    @NotNull
    public final PhoneNumber copy(@Nullable String phone, @Nullable String resortId) {
        return new PhoneNumber(phone, resortId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneNumber)) {
            return false;
        }
        PhoneNumber phoneNumber = (PhoneNumber) other;
        return Intrinsics.areEqual(getPhone(), phoneNumber.getPhone()) && Intrinsics.areEqual(getResortId(), phoneNumber.getResortId());
    }

    @Nullable
    public String getPhone() {
        return this.phone;
    }

    @Nullable
    public String getResortId() {
        return this.resortId;
    }

    public int hashCode() {
        return ((getPhone() == null ? 0 : getPhone().hashCode()) * 31) + (getResortId() != null ? getResortId().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhoneNumber(phone=" + getPhone() + ", resortId=" + getResortId() + ")";
    }

    public PhoneNumber(@Nullable String str, @Nullable String str2) {
        this.phone = str;
        this.resortId = str2;
    }

    public /* synthetic */ PhoneNumber(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
