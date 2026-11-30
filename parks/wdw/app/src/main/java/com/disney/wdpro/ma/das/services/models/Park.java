package com.disney.wdpro.ma.das.services.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/Park;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "includedExperienceIds", _UrlKt.FRAGMENT_ENCODE_SET, "excludedExperienceIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getIncludedExperienceIds", "()Ljava/util/List;", "getExcludedExperienceIds", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Park {

    @NotNull
    private final List<String> excludedExperienceIds;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> includedExperienceIds;

    public Park(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "includedExperienceIds");
        Intrinsics.checkNotNullParameter(list2, "excludedExperienceIds");
        this.id = str;
        this.includedExperienceIds = list;
        this.excludedExperienceIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Park copy$default(Park park, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = park.id;
        }
        if ((i & 2) != 0) {
            list = park.includedExperienceIds;
        }
        if ((i & 4) != 0) {
            list2 = park.excludedExperienceIds;
        }
        return park.copy(str, list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> component2() {
        return this.includedExperienceIds;
    }

    @NotNull
    public final List<String> component3() {
        return this.excludedExperienceIds;
    }

    @NotNull
    public final Park copy(@NotNull String id, @NotNull List<String> includedExperienceIds, @NotNull List<String> excludedExperienceIds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(includedExperienceIds, "includedExperienceIds");
        Intrinsics.checkNotNullParameter(excludedExperienceIds, "excludedExperienceIds");
        return new Park(id, includedExperienceIds, excludedExperienceIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Park)) {
            return false;
        }
        Park park = (Park) other;
        return Intrinsics.areEqual(this.id, park.id) && Intrinsics.areEqual(this.includedExperienceIds, park.includedExperienceIds) && Intrinsics.areEqual(this.excludedExperienceIds, park.excludedExperienceIds);
    }

    @NotNull
    public final List<String> getExcludedExperienceIds() {
        return this.excludedExperienceIds;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getIncludedExperienceIds() {
        return this.includedExperienceIds;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.includedExperienceIds.hashCode()) * 31) + this.excludedExperienceIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "Park(id=" + this.id + ", includedExperienceIds=" + this.includedExperienceIds + ", excludedExperienceIds=" + this.excludedExperienceIds + ")";
    }
}
