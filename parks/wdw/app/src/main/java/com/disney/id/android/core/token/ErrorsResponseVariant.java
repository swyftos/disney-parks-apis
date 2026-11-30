package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/token/ErrorsResponseVariant;", C4Constants.LogDomain.DEFAULT, "errors", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/token/ErrorResponsesList;", "<init>", "(Ljava/util/List;)V", "getErrors", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ErrorsResponseVariant {
    public static final int $stable = 8;

    @SerializedName("errors")
    @Nullable
    private final List<ErrorResponsesList> errors;

    public ErrorsResponseVariant(@Nullable List<ErrorResponsesList> list) {
        this.errors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorsResponseVariant copy$default(ErrorsResponseVariant errorsResponseVariant, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = errorsResponseVariant.errors;
        }
        return errorsResponseVariant.copy(list);
    }

    @Nullable
    public final List<ErrorResponsesList> component1() {
        return this.errors;
    }

    @NotNull
    public final ErrorsResponseVariant copy(@Nullable List<ErrorResponsesList> errors) {
        return new ErrorsResponseVariant(errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorsResponseVariant) && Intrinsics.areEqual(this.errors, ((ErrorsResponseVariant) other).errors);
    }

    @Nullable
    public final List<ErrorResponsesList> getErrors() {
        return this.errors;
    }

    public int hashCode() {
        List<ErrorResponsesList> list = this.errors;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorsResponseVariant(errors=" + this.errors + ")";
    }
}
