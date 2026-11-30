package fl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fl0.a, reason: from toString */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010$\u001a\u0004\b\u001f\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lfl0/a;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "appStore", Utils.Str.EMPTY_STRING, "installBeginTimestampSeconds", "installReferrer", "referrerClickTimestampSeconds", "installBeginTimestampServerSeconds", "referrerClickTimestampServerSeconds", Utils.Str.EMPTY_STRING, "isClickThrough", "<init>", "(Ljava/lang/String;JLjava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Z)V", "toString", "()Ljava/lang/String;", Utils.Str.EMPTY_STRING, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setAppStore", "(Ljava/lang/String;)V", "b", "J", "()J", "setInstallBeginTimestampSeconds", "(J)V", "c", "d", "setInstallReferrer", "e", "setReferrerClickTimestampSeconds", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setInstallBeginTimestampServerSeconds", "(Ljava/lang/Long;)V", "f", "setReferrerClickTimestampServerSeconds", "g", "Z", "()Z", "setClickThrough", "(Z)V", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final /* data */ class InstallReferrerResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private String appStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private long installBeginTimestampSeconds;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private String installReferrer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private long referrerClickTimestampSeconds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private Long installBeginTimestampServerSeconds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private Long referrerClickTimestampServerSeconds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private boolean isClickThrough;

    public InstallReferrerResult(@Nullable String str, long j, @Nullable String str2, long j2, @Nullable Long l, @Nullable Long l2, boolean z) {
        this.appStore = str;
        this.installBeginTimestampSeconds = j;
        this.installReferrer = str2;
        this.referrerClickTimestampSeconds = j2;
        this.installBeginTimestampServerSeconds = l;
        this.referrerClickTimestampServerSeconds = l2;
        this.isClickThrough = z;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppStore() {
        return this.appStore;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getInstallBeginTimestampSeconds() {
        return this.installBeginTimestampSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getInstallBeginTimestampServerSeconds() {
        return this.installBeginTimestampServerSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getInstallReferrer() {
        return this.installReferrer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getReferrerClickTimestampSeconds() {
        return this.referrerClickTimestampSeconds;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstallReferrerResult)) {
            return false;
        }
        InstallReferrerResult installReferrerResult = (InstallReferrerResult) other;
        return Intrinsics.areEqual(this.appStore, installReferrerResult.appStore) && this.installBeginTimestampSeconds == installReferrerResult.installBeginTimestampSeconds && Intrinsics.areEqual(this.installReferrer, installReferrerResult.installReferrer) && this.referrerClickTimestampSeconds == installReferrerResult.referrerClickTimestampSeconds && Intrinsics.areEqual(this.installBeginTimestampServerSeconds, installReferrerResult.installBeginTimestampServerSeconds) && Intrinsics.areEqual(this.referrerClickTimestampServerSeconds, installReferrerResult.referrerClickTimestampServerSeconds) && this.isClickThrough == installReferrerResult.isClickThrough;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getReferrerClickTimestampServerSeconds() {
        return this.referrerClickTimestampServerSeconds;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsClickThrough() {
        return this.isClickThrough;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public int hashCode() {
        String str = this.appStore;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.installBeginTimestampSeconds)) * 31;
        String str2 = this.installReferrer;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.referrerClickTimestampSeconds)) * 31;
        Long l = this.installBeginTimestampServerSeconds;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.referrerClickTimestampServerSeconds;
        int iHashCode4 = (iHashCode3 + (l2 != null ? l2.hashCode() : 0)) * 31;
        boolean z = this.isClickThrough;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iHashCode4 + r4;
    }

    @NotNull
    public String toString() {
        return "InstallReferrerResult(appStore=" + this.appStore + ", installBeginTimestampSeconds=" + this.installBeginTimestampSeconds + ", installReferrer=" + this.installReferrer + ", referrerClickTimestampSeconds=" + this.referrerClickTimestampSeconds + ", installBeginTimestampServerSeconds=" + this.installBeginTimestampServerSeconds + ", referrerClickTimestampServerSeconds=" + this.referrerClickTimestampServerSeconds + ", isClickThrough=" + this.isClickThrough + ')';
    }

    public /* synthetic */ InstallReferrerResult(String str, long j, String str2, long j2, Long l, Long l2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, j2, l, l2, (i & 64) != 0 ? true : z);
    }
}
