package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/id/android/model/NewsletterCampaign;", "", "lists", "", PassesResourceConstants.AffiliationConstants.NAME, "", "checked", "", "text", "links", "Lcom/disney/id/android/model/PlainTextLink;", "textId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getLists", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getChecked", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getText", "getLinks", "getTextId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/disney/id/android/model/NewsletterCampaign;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NewsletterCampaign {
    public static final int $stable = 8;

    @SerializedName("checked")
    @Nullable
    private final Boolean checked;

    @SerializedName("links")
    @Nullable
    private final List<PlainTextLink> links;

    @SerializedName("lists")
    @Nullable
    private final List<NewsletterCampaign> lists;

    @SerializedName(PassesResourceConstants.AffiliationConstants.NAME)
    @Nullable
    private final String name;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("textId")
    @Nullable
    private final String textId;

    public NewsletterCampaign(@Nullable List<NewsletterCampaign> list, @Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable List<PlainTextLink> list2, @Nullable String str3) {
        this.lists = list;
        this.name = str;
        this.checked = bool;
        this.text = str2;
        this.links = list2;
        this.textId = str3;
    }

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

    @Nullable
    public final List<NewsletterCampaign> component1() {
        return this.lists;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getChecked() {
        return this.checked;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final List<PlainTextLink> component5() {
        return this.links;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextId() {
        return this.textId;
    }

    @NotNull
    public final NewsletterCampaign copy(@Nullable List<NewsletterCampaign> lists, @Nullable String name, @Nullable Boolean checked, @Nullable String text, @Nullable List<PlainTextLink> links, @Nullable String textId) {
        return new NewsletterCampaign(lists, name, checked, text, links, textId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsletterCampaign)) {
            return false;
        }
        NewsletterCampaign newsletterCampaign = (NewsletterCampaign) other;
        return Intrinsics.areEqual(this.lists, newsletterCampaign.lists) && Intrinsics.areEqual(this.name, newsletterCampaign.name) && Intrinsics.areEqual(this.checked, newsletterCampaign.checked) && Intrinsics.areEqual(this.text, newsletterCampaign.text) && Intrinsics.areEqual(this.links, newsletterCampaign.links) && Intrinsics.areEqual(this.textId, newsletterCampaign.textId);
    }

    @Nullable
    public final Boolean getChecked() {
        return this.checked;
    }

    @Nullable
    public final List<PlainTextLink> getLinks() {
        return this.links;
    }

    @Nullable
    public final List<NewsletterCampaign> getLists() {
        return this.lists;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextId() {
        return this.textId;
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

    @NotNull
    public String toString() {
        return "NewsletterCampaign(lists=" + this.lists + ", name=" + this.name + ", checked=" + this.checked + ", text=" + this.text + ", links=" + this.links + ", textId=" + this.textId + ")";
    }
}
