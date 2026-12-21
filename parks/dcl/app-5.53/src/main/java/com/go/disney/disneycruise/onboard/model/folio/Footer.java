package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentCTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Footer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/Footer;", "", "description", "", "title", "ctaButton", "Lcom/go/disney/disneycruise/common/model/ContentCTA;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getCtaButton", "()Lcom/go/disney/disneycruise/common/model/ContentCTA;", "setCtaButton", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Footer {
    private ContentCTA ctaButton;
    private String description;
    private String title;

    public Footer() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Footer copy$default(Footer footer, String str, String str2, ContentCTA contentCTA, int i, Object obj) {
        if ((i & 1) != 0) {
            str = footer.description;
        }
        if ((i & 2) != 0) {
            str2 = footer.title;
        }
        if ((i & 4) != 0) {
            contentCTA = footer.ctaButton;
        }
        return footer.copy(str, str2, contentCTA);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentCTA getCtaButton() {
        return this.ctaButton;
    }

    public final Footer copy(String description, String title, ContentCTA ctaButton) {
        return new Footer(description, title, ctaButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Footer)) {
            return false;
        }
        Footer footer = (Footer) other;
        return Intrinsics.areEqual(this.description, footer.description) && Intrinsics.areEqual(this.title, footer.title) && Intrinsics.areEqual(this.ctaButton, footer.ctaButton);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ContentCTA contentCTA = this.ctaButton;
        return iHashCode2 + (contentCTA != null ? contentCTA.hashCode() : 0);
    }

    public String toString() {
        return "Footer(description=" + this.description + ", title=" + this.title + ", ctaButton=" + this.ctaButton + ")";
    }

    public Footer(String str, String str2, ContentCTA contentCTA) {
        this.description = str;
        this.title = str2;
        this.ctaButton = contentCTA;
    }

    public /* synthetic */ Footer(String str, String str2, ContentCTA contentCTA, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : contentCTA);
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final ContentCTA getCtaButton() {
        return this.ctaButton;
    }

    public final void setCtaButton(ContentCTA contentCTA) {
        this.ctaButton = contentCTA;
    }
}
