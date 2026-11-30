package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/NewslettersResult;", C4Constants.LogDomain.DEFAULT, "optedIn", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/List;)V", "getOptedIn", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NewslettersResult {
    public static final int $stable = 8;

    @SerializedName("optIn")
    @NotNull
    private final List<String> optedIn;

    public NewslettersResult(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "optedIn");
        this.optedIn = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewslettersResult copy$default(NewslettersResult newslettersResult, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = newslettersResult.optedIn;
        }
        return newslettersResult.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.optedIn;
    }

    @NotNull
    public final NewslettersResult copy(@NotNull List<String> optedIn) {
        Intrinsics.checkNotNullParameter(optedIn, "optedIn");
        return new NewslettersResult(optedIn);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NewslettersResult) && Intrinsics.areEqual(this.optedIn, ((NewslettersResult) other).optedIn);
    }

    @NotNull
    public final List<String> getOptedIn() {
        return this.optedIn;
    }

    public int hashCode() {
        return this.optedIn.hashCode();
    }

    @NotNull
    public String toString() {
        return "NewslettersResult(optedIn=" + this.optedIn + ")";
    }
}
