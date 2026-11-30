package com.disney.wdpro.ma.das.ui.booking.jam.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.das.domain.model.DasEligibilityRule;
import com.disney.wdpro.ma.support.jam.MAJamConflictType;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;", "Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", _UrlKt.FRAGMENT_ENCODE_SET, "type", _UrlKt.FRAGMENT_ENCODE_SET, "eligibilityType", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;)V", "getType", "()Ljava/lang/String;", "INVALID_PARK_ADMISSION", "NOT_IN_PARK", "LIMIT_REACHED", "WAIT", "PRIMARY_GUEST_NOT_ELIGIBLE", "RESORT_RESERVATION_NEEDED", "ELIGIBLE", "hasConflict", _UrlKt.FRAGMENT_ENCODE_SET, "cmsKeys", _UrlKt.FRAGMENT_ENCODE_SET, "getCmsKeys", "()Ljava/util/List;", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum DasJamConflictType implements MAJamConflictType {
    INVALID_PARK_ADMISSION("INVALID_PARK_ADMISSION", DasEligibilityRule.Type.INVALID_PARK_ADMISSION),
    NOT_IN_PARK("NOT_IN_PARK", DasEligibilityRule.Type.NOT_IN_PARK),
    LIMIT_REACHED("LIMIT_REACHED", DasEligibilityRule.Type.LIMIT_REACHED),
    WAIT("WAIT", DasEligibilityRule.Type.WAIT),
    PRIMARY_GUEST_NOT_ELIGIBLE("PRIMARY_GUEST_NOT_ELIGIBLE", DasEligibilityRule.Type.PRIMARY_GUEST_NOT_ELIGIBLE),
    RESORT_RESERVATION_NEEDED("RESORT_RESERVATION_NEEDED", DasEligibilityRule.Type.RESORT_RESERVATION_NEEDED),
    ELIGIBLE("ELIGIBLE", DasEligibilityRule.Type.ELIGIBLE);


    @NotNull
    private final DasEligibilityRule.Type eligibilityType;

    @NotNull
    private final String type;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static final Parcelable.Creator<DasJamConflictType> CREATOR = new Parcelable.Creator<DasJamConflictType>() { // from class: com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamConflictType.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamConflictType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return DasJamConflictType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamConflictType[] newArray(int i) {
            return new DasJamConflictType[i];
        }
    };

    DasJamConflictType(String str, DasEligibilityRule.Type type) {
        this.type = str;
        this.eligibilityType = type;
    }

    @NotNull
    public static EnumEntries<DasJamConflictType> getEntries() {
        return $ENTRIES;
    }

    public final int describeContents() {
        return 0;
    }

    @NotNull
    public final List<String> getCmsKeys() {
        return this.eligibilityType.getCmsKeys();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public boolean hasConflict() {
        return this != ELIGIBLE;
    }

    public /* bridge */ boolean hasNoConflict() {
        return super.hasNoConflict();
    }

    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }
}
