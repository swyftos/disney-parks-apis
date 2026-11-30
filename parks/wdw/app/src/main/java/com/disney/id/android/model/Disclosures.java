package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/Disclosures;", C4Constants.LogDomain.DEFAULT, "disclosures", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/LegalDisclosure;", "<init>", "(Ljava/util/List;)V", "getDisclosures", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Disclosures {
    public static final int $stable = 8;

    @SerializedName("disclosures")
    @Nullable
    private final List<LegalDisclosure> disclosures;

    public Disclosures(@Nullable List<LegalDisclosure> list) {
        this.disclosures = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Disclosures copy$default(Disclosures disclosures, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = disclosures.disclosures;
        }
        return disclosures.copy(list);
    }

    @Nullable
    public final List<LegalDisclosure> component1() {
        return this.disclosures;
    }

    @NotNull
    public final Disclosures copy(@Nullable List<LegalDisclosure> disclosures) {
        return new Disclosures(disclosures);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Disclosures) && Intrinsics.areEqual(this.disclosures, ((Disclosures) other).disclosures);
    }

    @Nullable
    public final List<LegalDisclosure> getDisclosures() {
        return this.disclosures;
    }

    public int hashCode() {
        List<LegalDisclosure> list = this.disclosures;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "Disclosures(disclosures=" + this.disclosures + ")";
    }
}
