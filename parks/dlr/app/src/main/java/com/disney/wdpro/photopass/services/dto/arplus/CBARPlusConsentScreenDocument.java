package com.disney.wdpro.photopass.services.dto.arplus;

import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/arplus/CBARPlusConsentScreenDocument;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "body", "termsCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "acceptCTA", "declineCTA", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getBody", "getTermsCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getAcceptCTA", "getDeclineCTA", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBARPlusConsentScreenDocument implements Serializable {

    @Nullable
    private final CBCta acceptCTA;

    @Nullable
    private final CBText body;

    @Nullable
    private final CBCta declineCTA;

    @Nullable
    private final CBCta termsCTA;

    @Nullable
    private final CBText title;

    public CBARPlusConsentScreenDocument() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CBARPlusConsentScreenDocument copy$default(CBARPlusConsentScreenDocument cBARPlusConsentScreenDocument, CBText cBText, CBText cBText2, CBCta cBCta, CBCta cBCta2, CBCta cBCta3, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBARPlusConsentScreenDocument.title;
        }
        if ((i & 2) != 0) {
            cBText2 = cBARPlusConsentScreenDocument.body;
        }
        if ((i & 4) != 0) {
            cBCta = cBARPlusConsentScreenDocument.termsCTA;
        }
        if ((i & 8) != 0) {
            cBCta2 = cBARPlusConsentScreenDocument.acceptCTA;
        }
        if ((i & 16) != 0) {
            cBCta3 = cBARPlusConsentScreenDocument.declineCTA;
        }
        CBCta cBCta4 = cBCta3;
        CBCta cBCta5 = cBCta;
        return cBARPlusConsentScreenDocument.copy(cBText, cBText2, cBCta5, cBCta2, cBCta4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCta getTermsCTA() {
        return this.termsCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCta getAcceptCTA() {
        return this.acceptCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBCta getDeclineCTA() {
        return this.declineCTA;
    }

    @NotNull
    public final CBARPlusConsentScreenDocument copy(@Nullable CBText title, @Nullable CBText body, @Nullable CBCta termsCTA, @Nullable CBCta acceptCTA, @Nullable CBCta declineCTA) {
        return new CBARPlusConsentScreenDocument(title, body, termsCTA, acceptCTA, declineCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBARPlusConsentScreenDocument)) {
            return false;
        }
        CBARPlusConsentScreenDocument cBARPlusConsentScreenDocument = (CBARPlusConsentScreenDocument) other;
        return Intrinsics.areEqual(this.title, cBARPlusConsentScreenDocument.title) && Intrinsics.areEqual(this.body, cBARPlusConsentScreenDocument.body) && Intrinsics.areEqual(this.termsCTA, cBARPlusConsentScreenDocument.termsCTA) && Intrinsics.areEqual(this.acceptCTA, cBARPlusConsentScreenDocument.acceptCTA) && Intrinsics.areEqual(this.declineCTA, cBARPlusConsentScreenDocument.declineCTA);
    }

    @Nullable
    public final CBCta getAcceptCTA() {
        return this.acceptCTA;
    }

    @Nullable
    public final CBText getBody() {
        return this.body;
    }

    @Nullable
    public final CBCta getDeclineCTA() {
        return this.declineCTA;
    }

    @Nullable
    public final CBCta getTermsCTA() {
        return this.termsCTA;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.body;
        int iHashCode2 = (iHashCode + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBCta cBCta = this.termsCTA;
        int iHashCode3 = (iHashCode2 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.acceptCTA;
        int iHashCode4 = (iHashCode3 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBCta cBCta3 = this.declineCTA;
        return iHashCode4 + (cBCta3 != null ? cBCta3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBARPlusConsentScreenDocument(title=" + this.title + ", body=" + this.body + ", termsCTA=" + this.termsCTA + ", acceptCTA=" + this.acceptCTA + ", declineCTA=" + this.declineCTA + ")";
    }

    public CBARPlusConsentScreenDocument(@Nullable CBText cBText, @Nullable CBText cBText2, @Nullable CBCta cBCta, @Nullable CBCta cBCta2, @Nullable CBCta cBCta3) {
        this.title = cBText;
        this.body = cBText2;
        this.termsCTA = cBCta;
        this.acceptCTA = cBCta2;
        this.declineCTA = cBCta3;
    }

    public /* synthetic */ CBARPlusConsentScreenDocument(CBText cBText, CBText cBText2, CBCta cBCta, CBCta cBCta2, CBCta cBCta3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : cBCta, (i & 8) != 0 ? null : cBCta2, (i & 16) != 0 ? null : cBCta3);
    }
}
