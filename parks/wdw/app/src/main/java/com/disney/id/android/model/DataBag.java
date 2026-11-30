package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/model/DataBag;", C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/JSONValue;", "pageStackExempt", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.REFERRER_KEY, "<init>", "(Ljava/util/Map;ZLjava/lang/String;)V", "getValue", "()Ljava/util/Map;", "getPageStackExempt", "()Z", "getReferrer", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DataBag {
    public static final int $stable = 8;
    private final boolean pageStackExempt;

    @Nullable
    private final String referrer;

    @NotNull
    private final Map<String, JSONValue> value;

    public DataBag() {
        this(null, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataBag copy$default(DataBag dataBag, Map map, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            map = dataBag.value;
        }
        if ((i & 2) != 0) {
            z = dataBag.pageStackExempt;
        }
        if ((i & 4) != 0) {
            str = dataBag.referrer;
        }
        return dataBag.copy(map, z, str);
    }

    @NotNull
    public final Map<String, JSONValue> component1() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPageStackExempt() {
        return this.pageStackExempt;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    @NotNull
    public final DataBag copy(@NotNull Map<String, ? extends JSONValue> value, boolean pageStackExempt, @Nullable String referrer) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new DataBag(value, pageStackExempt, referrer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataBag)) {
            return false;
        }
        DataBag dataBag = (DataBag) other;
        return Intrinsics.areEqual(this.value, dataBag.value) && this.pageStackExempt == dataBag.pageStackExempt && Intrinsics.areEqual(this.referrer, dataBag.referrer);
    }

    public final boolean getPageStackExempt() {
        return this.pageStackExempt;
    }

    @Nullable
    public final String getReferrer() {
        return this.referrer;
    }

    @NotNull
    public final Map<String, JSONValue> getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((this.value.hashCode() * 31) + Boolean.hashCode(this.pageStackExempt)) * 31;
        String str = this.referrer;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DataBag(value=" + this.value + ", pageStackExempt=" + this.pageStackExempt + ", referrer=" + this.referrer + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DataBag(@NotNull Map<String, ? extends JSONValue> map, boolean z, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "value");
        this.value = map;
        this.pageStackExempt = z;
        this.referrer = str;
    }

    public /* synthetic */ DataBag(Map map, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
    }
}
