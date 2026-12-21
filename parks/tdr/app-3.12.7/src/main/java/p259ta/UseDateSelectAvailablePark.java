package p259ta;

import L7.EnumC1437e;
import android.os.Parcel;
import android.os.Parcelable;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: ta.B, reason: from toString */
/* JADX INFO: compiled from: UseDateSelectAvailablePark.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0012J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, d2 = {"Lta/B;", "Landroid/os/Parcelable;", "", "day", "LL7/e;", "type", "<init>", "(ILL7/e;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;", "availablePark", "(Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;)V", "Landroid/os/Parcel;", "dest", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getDay", "b", "LL7/e;", "()LL7/e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UseDateSelectAvailablePark implements Parcelable {
    public static final Parcelable.Creator<UseDateSelectAvailablePark> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int day;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1437e type;

    /* JADX INFO: renamed from: ta.B$a */
    /* JADX INFO: compiled from: UseDateSelectAvailablePark.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<UseDateSelectAvailablePark> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UseDateSelectAvailablePark createFromParcel(Parcel parcel) {
            C4448t.f(parcel, "parcel");
            return new UseDateSelectAvailablePark(parcel.readInt(), parcel.readInt() == 0 ? null : EnumC1437e.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UseDateSelectAvailablePark[] newArray(int i10) {
            return new UseDateSelectAvailablePark[i10];
        }
    }

    public UseDateSelectAvailablePark(int i10, EnumC1437e enumC1437e) {
        this.day = i10;
        this.type = enumC1437e;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC1437e getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UseDateSelectAvailablePark)) {
            return false;
        }
        UseDateSelectAvailablePark useDateSelectAvailablePark = (UseDateSelectAvailablePark) other;
        return this.day == useDateSelectAvailablePark.day && this.type == useDateSelectAvailablePark.type;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.day) * 31;
        EnumC1437e enumC1437e = this.type;
        return iHashCode + (enumC1437e == null ? 0 : enumC1437e.hashCode());
    }

    public String toString() {
        return "UseDateSelectAvailablePark(day=" + this.day + ", type=" + this.type + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C4448t.f(dest, "dest");
        dest.writeInt(this.day);
        EnumC1437e enumC1437e = this.type;
        if (enumC1437e == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enumC1437e.name());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UseDateSelectAvailablePark(AvailablePark availablePark) {
        this(availablePark.Hn(), availablePark.Fn());
        C4448t.f(availablePark, "availablePark");
    }
}
