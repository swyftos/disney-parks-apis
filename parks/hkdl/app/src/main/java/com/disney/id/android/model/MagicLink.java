package com.disney.id.android.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/MagicLink;", "", "url", "", "expirationTime", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/util/Date;)V", "getUrl", "()Ljava/lang/String;", "getExpirationTime", "()Ljava/util/Date;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MagicLink {
    public static final int $stable = 8;
    private final Date expirationTime;
    private final String url;

    public MagicLink(String str, Date date) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(date, "expirationTime");
        this.url = str;
        this.expirationTime = date;
    }

    public static /* synthetic */ MagicLink copy$default(MagicLink magicLink, String str, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = magicLink.url;
        }
        if ((i & 2) != 0) {
            date = magicLink.expirationTime;
        }
        return magicLink.copy(str, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getExpirationTime() {
        return this.expirationTime;
    }

    public final MagicLink copy(String url, Date expirationTime) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(expirationTime, "expirationTime");
        return new MagicLink(url, expirationTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicLink)) {
            return false;
        }
        MagicLink magicLink = (MagicLink) other;
        return Intrinsics.areEqual(this.url, magicLink.url) && Intrinsics.areEqual(this.expirationTime, magicLink.expirationTime);
    }

    public final Date getExpirationTime() {
        return this.expirationTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.expirationTime.hashCode();
    }

    public String toString() {
        return "MagicLink(url=" + this.url + ", expirationTime=" + this.expirationTime + ")";
    }
}
