package p061ua;

import android.os.Parcel;
import android.os.Parcelable;
import io.realm.W;
import java.util.ArrayList;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ua.C, reason: from toString */
/* JADX INFO: compiled from: UseDateSelectTicketInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b \u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b%\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010)\u001a\u0004\b#\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lua/C;", "Landroid/os/Parcelable;", "", "ticketName", "nickName", "ageDivName", "ticketNo", "", "parkEnterSecurityFlg", "Lua/B;", "availableParks", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLua/B;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", "d", "f", "Z", "()Z", "Lua/B;", "()Lua/B;", "setAvailableParks", "(Lua/B;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class UseDateSelectTicketInfo implements Parcelable {
    public static final Parcelable.Creator<UseDateSelectTicketInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String ticketName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String nickName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String ageDivName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String ticketNo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean parkEnterSecurityFlg;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private UseDateSelectAvailablePark availableParks;

    /* JADX INFO: renamed from: ua.C$a */
    /* JADX INFO: compiled from: UseDateSelectTicketInfo.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements Parcelable.Creator<UseDateSelectTicketInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UseDateSelectTicketInfo createFromParcel(Parcel parcel) {
            C1346t.f(parcel, "parcel");
            return new UseDateSelectTicketInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : UseDateSelectAvailablePark.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UseDateSelectTicketInfo[] newArray(int i) {
            return new UseDateSelectTicketInfo[i];
        }
    }

    public UseDateSelectTicketInfo(String str, String str2, String str3, String ticketNo, boolean z, UseDateSelectAvailablePark useDateSelectAvailablePark) {
        C1346t.f(ticketNo, "ticketNo");
        this.ticketName = str;
        this.nickName = str2;
        this.ageDivName = str3;
        this.ticketNo = ticketNo;
        this.parkEnterSecurityFlg = z;
        this.availableParks = useDateSelectAvailablePark;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAgeDivName() {
        return this.ageDivName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final UseDateSelectAvailablePark getAvailableParks() {
        return this.availableParks;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getParkEnterSecurityFlg() {
        return this.parkEnterSecurityFlg;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTicketName() {
        return this.ticketName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UseDateSelectTicketInfo)) {
            return false;
        }
        UseDateSelectTicketInfo useDateSelectTicketInfo = (UseDateSelectTicketInfo) other;
        return C1346t.a(this.ticketName, useDateSelectTicketInfo.ticketName) && C1346t.a(this.nickName, useDateSelectTicketInfo.nickName) && C1346t.a(this.ageDivName, useDateSelectTicketInfo.ageDivName) && C1346t.a(this.ticketNo, useDateSelectTicketInfo.ticketNo) && this.parkEnterSecurityFlg == useDateSelectTicketInfo.parkEnterSecurityFlg && C1346t.a(this.availableParks, useDateSelectTicketInfo.availableParks);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTicketNo() {
        return this.ticketNo;
    }

    public int hashCode() {
        String str = this.ticketName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ageDivName;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.ticketNo.hashCode()) * 31) + Boolean.hashCode(this.parkEnterSecurityFlg)) * 31;
        UseDateSelectAvailablePark useDateSelectAvailablePark = this.availableParks;
        return iHashCode3 + (useDateSelectAvailablePark != null ? useDateSelectAvailablePark.hashCode() : 0);
    }

    public String toString() {
        return "UseDateSelectTicketInfo(ticketName=" + this.ticketName + ", nickName=" + this.nickName + ", ageDivName=" + this.ageDivName + ", ticketNo=" + this.ticketNo + ", parkEnterSecurityFlg=" + this.parkEnterSecurityFlg + ", availableParks=" + this.availableParks + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C1346t.f(dest, "dest");
        dest.writeString(this.ticketName);
        dest.writeString(this.nickName);
        dest.writeString(this.ageDivName);
        dest.writeString(this.ticketNo);
        dest.writeInt(this.parkEnterSecurityFlg ? 1 : 0);
        UseDateSelectAvailablePark useDateSelectAvailablePark = this.availableParks;
        if (useDateSelectAvailablePark == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            useDateSelectAvailablePark.writeToParcel(dest, flags);
        }
    }

    public UseDateSelectTicketInfo(TicketInfoV7 ticketInfo) {
        C1346t.f(ticketInfo, "ticketInfo");
        String strOe = ticketInfo.oe();
        String strGi = ticketInfo.Gi();
        String strXj = ticketInfo.Xj();
        String strEh = ticketInfo.eh();
        Boolean boolKn = ticketInfo.kn();
        boolean zBooleanValue = boolKn != null ? boolKn.booleanValue() : false;
        W<AvailablePark> wCn = ticketInfo.cn();
        ArrayList arrayList = new ArrayList(C1321q.v(wCn, 10));
        for (AvailablePark availablePark : wCn) {
            C1346t.c(availablePark);
            arrayList.add(new UseDateSelectAvailablePark(availablePark));
        }
        this(strOe, strGi, strXj, strEh, zBooleanValue, (UseDateSelectAvailablePark) C1321q.n0(arrayList));
    }
}
