package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMedia;", "", "webfont", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMediaFont;", "<init>", "(Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMediaFont;)V", "getWebfont", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMediaFont;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASPoliciesConditionsMedia {

    @NotNull
    private final LexVASPoliciesConditionsMediaFont webfont;

    public LexVASPoliciesConditionsMedia(@NotNull LexVASPoliciesConditionsMediaFont lexVASPoliciesConditionsMediaFont) {
        Intrinsics.checkNotNullParameter(lexVASPoliciesConditionsMediaFont, "webfont");
        this.webfont = lexVASPoliciesConditionsMediaFont;
    }

    public static /* synthetic */ LexVASPoliciesConditionsMedia copy$default(LexVASPoliciesConditionsMedia lexVASPoliciesConditionsMedia, LexVASPoliciesConditionsMediaFont lexVASPoliciesConditionsMediaFont, int i, Object obj) {
        if ((i & 1) != 0) {
            lexVASPoliciesConditionsMediaFont = lexVASPoliciesConditionsMedia.webfont;
        }
        return lexVASPoliciesConditionsMedia.copy(lexVASPoliciesConditionsMediaFont);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LexVASPoliciesConditionsMediaFont getWebfont() {
        return this.webfont;
    }

    @NotNull
    public final LexVASPoliciesConditionsMedia copy(@NotNull LexVASPoliciesConditionsMediaFont webfont) {
        Intrinsics.checkNotNullParameter(webfont, "webfont");
        return new LexVASPoliciesConditionsMedia(webfont);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LexVASPoliciesConditionsMedia) && Intrinsics.areEqual(this.webfont, ((LexVASPoliciesConditionsMedia) other).webfont);
    }

    @NotNull
    public final LexVASPoliciesConditionsMediaFont getWebfont() {
        return this.webfont;
    }

    public int hashCode() {
        return this.webfont.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASPoliciesConditionsMedia(webfont=" + this.webfont + ")";
    }
}
