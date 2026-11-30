package com.disney.wdpro.ma.das.services.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityResponseV2;", _UrlKt.FRAGMENT_ENCODE_SET, "experiences", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityV2;", "<init>", "(Ljava/util/List;)V", "getExperiences", "()Ljava/util/List;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailabilityResponseV2 {

    @NotNull
    private final List<ExperienceAvailabilityV2> experiences;

    public ExperienceAvailabilityResponseV2(@NotNull List<ExperienceAvailabilityV2> list) {
        Intrinsics.checkNotNullParameter(list, "experiences");
        this.experiences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExperienceAvailabilityResponseV2 copy$default(ExperienceAvailabilityResponseV2 experienceAvailabilityResponseV2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = experienceAvailabilityResponseV2.experiences;
        }
        return experienceAvailabilityResponseV2.copy(list);
    }

    @NotNull
    public final List<ExperienceAvailabilityV2> component1() {
        return this.experiences;
    }

    @NotNull
    public final ExperienceAvailabilityResponseV2 copy(@NotNull List<ExperienceAvailabilityV2> experiences) {
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        return new ExperienceAvailabilityResponseV2(experiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExperienceAvailabilityResponseV2) && Intrinsics.areEqual(this.experiences, ((ExperienceAvailabilityResponseV2) other).experiences);
    }

    @NotNull
    public final List<ExperienceAvailabilityV2> getExperiences() {
        return this.experiences;
    }

    public int hashCode() {
        return this.experiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailabilityResponseV2(experiences=" + this.experiences + ")";
    }
}
