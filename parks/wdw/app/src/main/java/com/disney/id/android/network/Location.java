package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/network/Location;", C4Constants.LogDomain.DEFAULT, "line", C4Constants.LogDomain.DEFAULT, "column", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getLine", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getColumn", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/id/android/network/Location;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Location {
    public static final int $stable = 0;

    @SerializedName("column")
    @Nullable
    private final Integer column;

    @SerializedName("line")
    @Nullable
    private final Integer line;

    public Location(@Nullable Integer num, @Nullable Integer num2) {
        this.line = num;
        this.column = num2;
    }

    public static /* synthetic */ Location copy$default(Location location, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = location.line;
        }
        if ((i & 2) != 0) {
            num2 = location.column;
        }
        return location.copy(num, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLine() {
        return this.line;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getColumn() {
        return this.column;
    }

    @NotNull
    public final Location copy(@Nullable Integer line, @Nullable Integer column) {
        return new Location(line, column);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Intrinsics.areEqual(this.line, location.line) && Intrinsics.areEqual(this.column, location.column);
    }

    @Nullable
    public final Integer getColumn() {
        return this.column;
    }

    @Nullable
    public final Integer getLine() {
        return this.line;
    }

    public int hashCode() {
        Integer num = this.line;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.column;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Location(line=" + this.line + ", column=" + this.column + ")";
    }
}
