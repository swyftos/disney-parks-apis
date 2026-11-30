package fu;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.j, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lfu/j;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "publicId", "Ljava/lang/String;", "getPublicId", "bandId", "getBandId", "guestBleOptIn", "Ljava/lang/Boolean;", "getGuestBleOptIn", "()Ljava/lang/Boolean;", StringUtils.EMPTY, "expiration", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", StringUtils.EMPTY, "Lfu/a0;", "tokens", "Ljava/util/List;", "b", "()Ljava/util/List;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetBleTokenStateResponse {

    @Nullable
    private final String bandId;

    @Nullable
    private final Long expiration;

    @Nullable
    private final Boolean guestBleOptIn;

    @Nullable
    private final String publicId;

    @Nullable
    private final List<TokenResponse> tokens;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getExpiration() {
        return this.expiration;
    }

    @Nullable
    public final List<TokenResponse> b() {
        return this.tokens;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetBleTokenStateResponse)) {
            return false;
        }
        GetBleTokenStateResponse getBleTokenStateResponse = (GetBleTokenStateResponse) other;
        return Intrinsics.areEqual(this.publicId, getBleTokenStateResponse.publicId) && Intrinsics.areEqual(this.bandId, getBleTokenStateResponse.bandId) && Intrinsics.areEqual(this.guestBleOptIn, getBleTokenStateResponse.guestBleOptIn) && Intrinsics.areEqual(this.expiration, getBleTokenStateResponse.expiration) && Intrinsics.areEqual(this.tokens, getBleTokenStateResponse.tokens);
    }

    public int hashCode() {
        String str = this.publicId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bandId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.guestBleOptIn;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.expiration;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        List<TokenResponse> list = this.tokens;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetBleTokenStateResponse(publicId=" + this.publicId + ", bandId=" + this.bandId + ", guestBleOptIn=" + this.guestBleOptIn + ", expiration=" + this.expiration + ", tokens=" + this.tokens + ")";
    }
}
