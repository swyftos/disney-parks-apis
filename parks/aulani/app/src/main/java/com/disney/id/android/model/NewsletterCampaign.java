package com.disney.id.android.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteConfig.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/id/android/model/NewsletterCampaign;", "", "lists", "", "name", "", "checked", "", MessagingConstants.ContentCard.UIKeys.TEXT, OTUXParamsKeys.OT_UX_LINKS, "Lcom/disney/id/android/model/PlainTextLink;", "textId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getLists", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getChecked", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getText", "getLinks", "getTextId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/disney/id/android/model/NewsletterCampaign;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class NewsletterCampaign {
    public static final int $stable = 8;
    private final Boolean checked;
    private final List<PlainTextLink> links;
    private final List<NewsletterCampaign> lists;
    private final String name;
    private final String text;
    private final String textId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewsletterCampaign copy$default(NewsletterCampaign newsletterCampaign, List list, String str, Boolean bool, String str2, List list2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = newsletterCampaign.lists;
        }
        if ((i & 2) != 0) {
            str = newsletterCampaign.name;
        }
        if ((i & 4) != 0) {
            bool = newsletterCampaign.checked;
        }
        if ((i & 8) != 0) {
            str2 = newsletterCampaign.text;
        }
        if ((i & 16) != 0) {
            list2 = newsletterCampaign.links;
        }
        if ((i & 32) != 0) {
            str3 = newsletterCampaign.textId;
        }
        List list3 = list2;
        String str4 = str3;
        return newsletterCampaign.copy(list, str, bool, str2, list3, str4);
    }

    public final List<NewsletterCampaign> component1() {
        return this.lists;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<PlainTextLink> component5() {
        return this.links;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextId() {
        return this.textId;
    }

    public final NewsletterCampaign copy(List<NewsletterCampaign> lists, String name, Boolean checked, String text, List<PlainTextLink> links, String textId) {
        return new NewsletterCampaign(lists, name, checked, text, links, textId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsletterCampaign)) {
            return false;
        }
        NewsletterCampaign newsletterCampaign = (NewsletterCampaign) other;
        return Intrinsics.areEqual(this.lists, newsletterCampaign.lists) && Intrinsics.areEqual(this.name, newsletterCampaign.name) && Intrinsics.areEqual(this.checked, newsletterCampaign.checked) && Intrinsics.areEqual(this.text, newsletterCampaign.text) && Intrinsics.areEqual(this.links, newsletterCampaign.links) && Intrinsics.areEqual(this.textId, newsletterCampaign.textId);
    }

    public int hashCode() {
        List<NewsletterCampaign> list = this.lists;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.checked;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PlainTextLink> list2 = this.links;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.textId;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "NewsletterCampaign(lists=" + this.lists + ", name=" + this.name + ", checked=" + this.checked + ", text=" + this.text + ", links=" + this.links + ", textId=" + this.textId + ")";
    }

    public NewsletterCampaign(List<NewsletterCampaign> list, String str, Boolean bool, String str2, List<PlainTextLink> list2, String str3) {
        this.lists = list;
        this.name = str;
        this.checked = bool;
        this.text = str2;
        this.links = list2;
        this.textId = str3;
    }

    public final List<NewsletterCampaign> getLists() {
        return this.lists;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getChecked() {
        return this.checked;
    }

    public final String getText() {
        return this.text;
    }

    public final List<PlainTextLink> getLinks() {
        return this.links;
    }

    public final String getTextId() {
        return this.textId;
    }
}
