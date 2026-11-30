package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/MagicLinkData;", C4Constants.LogDomain.DEFAULT, "url", C4Constants.LogDomain.DEFAULT, "expirationTime", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/util/Date;)V", "getUrl", "()Ljava/lang/String;", "getExpirationTime", "()Ljava/util/Date;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MagicLinkData {
    public static final int $stable = 8;

    @SerializedName("expirationTime")
    @NotNull
    private final Date expirationTime;

    @SerializedName("url")
    @NotNull
    private final String url;

    public MagicLinkData(@NotNull String str, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(date, "expirationTime");
        this.url = str;
        this.expirationTime = date;
    }

    public static /* synthetic */ MagicLinkData copy$default(MagicLinkData magicLinkData, String str, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = magicLinkData.url;
        }
        if ((i & 2) != 0) {
            date = magicLinkData.expirationTime;
        }
        return magicLinkData.copy(str, date);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getExpirationTime() {
        return this.expirationTime;
    }

    @NotNull
    public final MagicLinkData copy(@NotNull String url, @NotNull Date expirationTime) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(expirationTime, "expirationTime");
        return new MagicLinkData(url, expirationTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicLinkData)) {
            return false;
        }
        MagicLinkData magicLinkData = (MagicLinkData) other;
        return Intrinsics.areEqual(this.url, magicLinkData.url) && Intrinsics.areEqual(this.expirationTime, magicLinkData.expirationTime);
    }

    @NotNull
    public final Date getExpirationTime() {
        return this.expirationTime;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.expirationTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "MagicLinkData(url=" + this.url + ", expirationTime=" + this.expirationTime + ")";
    }
}
