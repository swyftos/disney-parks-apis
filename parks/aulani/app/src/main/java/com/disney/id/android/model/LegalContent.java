package com.disney.id.android.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/model/LegalContent;", "", MessagingConstants.ContentCard.UIKeys.TEXT, "", OTUXParamsKeys.OT_UX_LINKS, "", "Lcom/disney/id/android/model/PlainTextLink;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getLinks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class LegalContent {
    public static final int $stable = 8;
    private final List<PlainTextLink> links;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegalContent copy$default(LegalContent legalContent, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = legalContent.text;
        }
        if ((i & 2) != 0) {
            list = legalContent.links;
        }
        return legalContent.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<PlainTextLink> component2() {
        return this.links;
    }

    public final LegalContent copy(String text, List<PlainTextLink> links) {
        return new LegalContent(text, links);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalContent)) {
            return false;
        }
        LegalContent legalContent = (LegalContent) other;
        return Intrinsics.areEqual(this.text, legalContent.text) && Intrinsics.areEqual(this.links, legalContent.links);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PlainTextLink> list = this.links;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "LegalContent(text=" + this.text + ", links=" + this.links + ")";
    }

    public LegalContent(String str, List<PlainTextLink> list) {
        this.text = str;
        this.links = list;
    }

    public final String getText() {
        return this.text;
    }

    public final List<PlainTextLink> getLinks() {
        return this.links;
    }
}
