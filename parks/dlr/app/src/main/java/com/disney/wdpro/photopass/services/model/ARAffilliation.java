package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/ARAffilliation;", "", "affiliation", "", "affiliationId", "own", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAffiliation", "()Ljava/lang/String;", "getAffiliationId", "getOwn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/photopass/services/model/ARAffilliation;", "equals", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class ARAffilliation {

    @Nullable
    private final String affiliation;

    @Nullable
    private final String affiliationId;

    @Nullable
    private final Boolean own;

    public ARAffilliation() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ARAffilliation copy$default(ARAffilliation aRAffilliation, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aRAffilliation.affiliation;
        }
        if ((i & 2) != 0) {
            str2 = aRAffilliation.affiliationId;
        }
        if ((i & 4) != 0) {
            bool = aRAffilliation.own;
        }
        return aRAffilliation.copy(str, str2, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAffiliationId() {
        return this.affiliationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getOwn() {
        return this.own;
    }

    @NotNull
    public final ARAffilliation copy(@Nullable String affiliation, @Nullable String affiliationId, @Nullable Boolean own) {
        return new ARAffilliation(affiliation, affiliationId, own);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ARAffilliation)) {
            return false;
        }
        ARAffilliation aRAffilliation = (ARAffilliation) other;
        return Intrinsics.areEqual(this.affiliation, aRAffilliation.affiliation) && Intrinsics.areEqual(this.affiliationId, aRAffilliation.affiliationId) && Intrinsics.areEqual(this.own, aRAffilliation.own);
    }

    @Nullable
    public final String getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    public final String getAffiliationId() {
        return this.affiliationId;
    }

    @Nullable
    public final Boolean getOwn() {
        return this.own;
    }

    public int hashCode() {
        String str = this.affiliation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.affiliationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.own;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ARAffilliation(affiliation=" + this.affiliation + ", affiliationId=" + this.affiliationId + ", own=" + this.own + ")";
    }

    public ARAffilliation(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.affiliation = str;
        this.affiliationId = str2;
        this.own = bool;
    }

    public /* synthetic */ ARAffilliation(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
    }
}
