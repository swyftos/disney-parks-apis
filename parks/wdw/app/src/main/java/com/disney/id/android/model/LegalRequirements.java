package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/model/LegalRequirements;", C4Constants.LogDomain.DEFAULT, "cookiePermissions", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "marketingPermissions", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getCookiePermissions", "()Ljava/util/Map;", "getMarketingPermissions", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LegalRequirements {
    public static final int $stable = 8;

    @SerializedName("cookiePermissions")
    @Nullable
    private final Map<String, String> cookiePermissions;

    @SerializedName("marketingPermissions")
    @Nullable
    private final Map<String, String> marketingPermissions;

    public LegalRequirements(@Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        this.cookiePermissions = map;
        this.marketingPermissions = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegalRequirements copy$default(LegalRequirements legalRequirements, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = legalRequirements.cookiePermissions;
        }
        if ((i & 2) != 0) {
            map2 = legalRequirements.marketingPermissions;
        }
        return legalRequirements.copy(map, map2);
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.cookiePermissions;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.marketingPermissions;
    }

    @NotNull
    public final LegalRequirements copy(@Nullable Map<String, String> cookiePermissions, @Nullable Map<String, String> marketingPermissions) {
        return new LegalRequirements(cookiePermissions, marketingPermissions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalRequirements)) {
            return false;
        }
        LegalRequirements legalRequirements = (LegalRequirements) other;
        return Intrinsics.areEqual(this.cookiePermissions, legalRequirements.cookiePermissions) && Intrinsics.areEqual(this.marketingPermissions, legalRequirements.marketingPermissions);
    }

    @Nullable
    public final Map<String, String> getCookiePermissions() {
        return this.cookiePermissions;
    }

    @Nullable
    public final Map<String, String> getMarketingPermissions() {
        return this.marketingPermissions;
    }

    public int hashCode() {
        Map<String, String> map = this.cookiePermissions;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.marketingPermissions;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegalRequirements(cookiePermissions=" + this.cookiePermissions + ", marketingPermissions=" + this.marketingPermissions + ")";
    }
}
