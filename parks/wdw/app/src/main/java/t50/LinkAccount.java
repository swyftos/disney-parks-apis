package t50;

import com.disney.wdpro.qr_core.scan.data.LinkAccountType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: t50.b, reason: from toString */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lt50/b;", "", "Lcom/disney/wdpro/qr_core/scan/data/LinkAccountType;", "type", "", "qrCode", "guid", "<init>", "(Lcom/disney/wdpro/qr_core/scan/data/LinkAccountType;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/qr_core/scan/data/LinkAccountType;", "getType", "()Lcom/disney/wdpro/qr_core/scan/data/LinkAccountType;", "Ljava/lang/String;", "getQrCode", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LinkAccount {

    @Nullable
    private final String guid;

    @NotNull
    private final String qrCode;

    @NotNull
    private final LinkAccountType type;

    public LinkAccount(@NotNull LinkAccountType linkAccountType, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(linkAccountType, "type");
        Intrinsics.checkNotNullParameter(str, "qrCode");
        this.type = linkAccountType;
        this.qrCode = str;
        this.guid = str2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkAccount)) {
            return false;
        }
        LinkAccount linkAccount = (LinkAccount) other;
        return this.type == linkAccount.type && Intrinsics.areEqual(this.qrCode, linkAccount.qrCode) && Intrinsics.areEqual(this.guid, linkAccount.guid);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.qrCode.hashCode()) * 31;
        String str = this.guid;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "LinkAccount(type=" + this.type + ", qrCode=" + this.qrCode + ", guid=" + this.guid + ")";
    }

    public /* synthetic */ LinkAccount(LinkAccountType linkAccountType, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkAccountType, str, (i & 4) != 0 ? null : str2);
    }
}
