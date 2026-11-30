package com.disney.wdpro.support.video;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoContentData.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/video/Cta;", "Ljava/io/Serializable;", "ctaText", "", "ctaDeeplink", "(Ljava/lang/String;Ljava/lang/String;)V", "getCtaDeeplink", "()Ljava/lang/String;", "getCtaText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Cta implements Serializable {
    private final String ctaDeeplink;
    private final String ctaText;

    public static /* synthetic */ Cta copy$default(Cta cta, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cta.ctaText;
        }
        if ((i & 2) != 0) {
            str2 = cta.ctaDeeplink;
        }
        return cta.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    public final Cta copy(String ctaText, String ctaDeeplink) {
        return new Cta(ctaText, ctaDeeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cta)) {
            return false;
        }
        Cta cta = (Cta) other;
        return Intrinsics.areEqual(this.ctaText, cta.ctaText) && Intrinsics.areEqual(this.ctaDeeplink, cta.ctaDeeplink);
    }

    public int hashCode() {
        String str = this.ctaText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaDeeplink;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Cta(ctaText=" + this.ctaText + ", ctaDeeplink=" + this.ctaDeeplink + ')';
    }

    public Cta(String str, String str2) {
        this.ctaText = str;
        this.ctaDeeplink = str2;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }
}
