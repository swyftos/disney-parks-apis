package com.disney.wdpro.park.model;

import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0017\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003Ju\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0001J\u0013\u0010)\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/disney/wdpro/park/model/ContactUs;", "", "url", "Lcom/disney/wdpro/park/model/ZendeskUrl;", "errorTitle", "", "emailUnavailableMessage", "emailUnavailableTitle", "errorMessage", "errorCancelCTA", "Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "errorAcceptCTA", "variants", "", "<init>", "(Lcom/disney/wdpro/park/model/ZendeskUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;Ljava/util/Map;)V", "getUrl", "()Lcom/disney/wdpro/park/model/ZendeskUrl;", "getErrorTitle", "()Ljava/lang/String;", "getEmailUnavailableMessage", "getEmailUnavailableTitle", "getErrorMessage", "getErrorCancelCTA", "()Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "getErrorAcceptCTA", "getVariants", "()Ljava/util/Map;", "isNotValidModel", "", "validator", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContactUs {
    public static final int $stable = 8;

    @Nullable
    private final String emailUnavailableMessage;

    @Nullable
    private final String emailUnavailableTitle;

    @Nullable
    private final LinkToAccountRowItem errorAcceptCTA;

    @Nullable
    private final LinkToAccountRowItem errorCancelCTA;

    @Nullable
    private final String errorMessage;

    @Nullable
    private final String errorTitle;

    @Nullable
    private final ZendeskUrl url;

    @Nullable
    private final Map<String, ZendeskUrl> variants;

    public ContactUs() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactUs copy$default(ContactUs contactUs, ZendeskUrl zendeskUrl, String str, String str2, String str3, String str4, LinkToAccountRowItem linkToAccountRowItem, LinkToAccountRowItem linkToAccountRowItem2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            zendeskUrl = contactUs.url;
        }
        if ((i & 2) != 0) {
            str = contactUs.errorTitle;
        }
        if ((i & 4) != 0) {
            str2 = contactUs.emailUnavailableMessage;
        }
        if ((i & 8) != 0) {
            str3 = contactUs.emailUnavailableTitle;
        }
        if ((i & 16) != 0) {
            str4 = contactUs.errorMessage;
        }
        if ((i & 32) != 0) {
            linkToAccountRowItem = contactUs.errorCancelCTA;
        }
        if ((i & 64) != 0) {
            linkToAccountRowItem2 = contactUs.errorAcceptCTA;
        }
        if ((i & 128) != 0) {
            map = contactUs.variants;
        }
        LinkToAccountRowItem linkToAccountRowItem3 = linkToAccountRowItem2;
        Map map2 = map;
        String str5 = str4;
        LinkToAccountRowItem linkToAccountRowItem4 = linkToAccountRowItem;
        return contactUs.copy(zendeskUrl, str, str2, str3, str5, linkToAccountRowItem4, linkToAccountRowItem3, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ZendeskUrl getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailUnavailableMessage() {
        return this.emailUnavailableMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmailUnavailableTitle() {
        return this.emailUnavailableTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LinkToAccountRowItem getErrorCancelCTA() {
        return this.errorCancelCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LinkToAccountRowItem getErrorAcceptCTA() {
        return this.errorAcceptCTA;
    }

    @Nullable
    public final Map<String, ZendeskUrl> component8() {
        return this.variants;
    }

    @NotNull
    public final ContactUs copy(@Nullable ZendeskUrl url, @Nullable String errorTitle, @Nullable String emailUnavailableMessage, @Nullable String emailUnavailableTitle, @Nullable String errorMessage, @Nullable LinkToAccountRowItem errorCancelCTA, @Nullable LinkToAccountRowItem errorAcceptCTA, @Nullable Map<String, ZendeskUrl> variants) {
        return new ContactUs(url, errorTitle, emailUnavailableMessage, emailUnavailableTitle, errorMessage, errorCancelCTA, errorAcceptCTA, variants);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactUs)) {
            return false;
        }
        ContactUs contactUs = (ContactUs) other;
        return Intrinsics.areEqual(this.url, contactUs.url) && Intrinsics.areEqual(this.errorTitle, contactUs.errorTitle) && Intrinsics.areEqual(this.emailUnavailableMessage, contactUs.emailUnavailableMessage) && Intrinsics.areEqual(this.emailUnavailableTitle, contactUs.emailUnavailableTitle) && Intrinsics.areEqual(this.errorMessage, contactUs.errorMessage) && Intrinsics.areEqual(this.errorCancelCTA, contactUs.errorCancelCTA) && Intrinsics.areEqual(this.errorAcceptCTA, contactUs.errorAcceptCTA) && Intrinsics.areEqual(this.variants, contactUs.variants);
    }

    @Nullable
    public final String getEmailUnavailableMessage() {
        return this.emailUnavailableMessage;
    }

    @Nullable
    public final String getEmailUnavailableTitle() {
        return this.emailUnavailableTitle;
    }

    @Nullable
    public final LinkToAccountRowItem getErrorAcceptCTA() {
        return this.errorAcceptCTA;
    }

    @Nullable
    public final LinkToAccountRowItem getErrorCancelCTA() {
        return this.errorCancelCTA;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @Nullable
    public final ZendeskUrl getUrl() {
        return this.url;
    }

    @Nullable
    public final Map<String, ZendeskUrl> getVariants() {
        return this.variants;
    }

    public int hashCode() {
        ZendeskUrl zendeskUrl = this.url;
        int iHashCode = (zendeskUrl == null ? 0 : zendeskUrl.hashCode()) * 31;
        String str = this.errorTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emailUnavailableMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.emailUnavailableTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorMessage;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LinkToAccountRowItem linkToAccountRowItem = this.errorCancelCTA;
        int iHashCode6 = (iHashCode5 + (linkToAccountRowItem == null ? 0 : linkToAccountRowItem.hashCode())) * 31;
        LinkToAccountRowItem linkToAccountRowItem2 = this.errorAcceptCTA;
        int iHashCode7 = (iHashCode6 + (linkToAccountRowItem2 == null ? 0 : linkToAccountRowItem2.hashCode())) * 31;
        Map<String, ZendeskUrl> map = this.variants;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final boolean isNotValidModel(@NotNull ContactUsValidator validator) {
        Intrinsics.checkNotNullParameter(validator, "validator");
        return validator.isNotValidModel(this);
    }

    @NotNull
    public String toString() {
        return "ContactUs(url=" + this.url + ", errorTitle=" + this.errorTitle + ", emailUnavailableMessage=" + this.emailUnavailableMessage + ", emailUnavailableTitle=" + this.emailUnavailableTitle + ", errorMessage=" + this.errorMessage + ", errorCancelCTA=" + this.errorCancelCTA + ", errorAcceptCTA=" + this.errorAcceptCTA + ", variants=" + this.variants + ")";
    }

    public ContactUs(@Nullable ZendeskUrl zendeskUrl, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable LinkToAccountRowItem linkToAccountRowItem, @Nullable LinkToAccountRowItem linkToAccountRowItem2, @Nullable Map<String, ZendeskUrl> map) {
        this.url = zendeskUrl;
        this.errorTitle = str;
        this.emailUnavailableMessage = str2;
        this.emailUnavailableTitle = str3;
        this.errorMessage = str4;
        this.errorCancelCTA = linkToAccountRowItem;
        this.errorAcceptCTA = linkToAccountRowItem2;
        this.variants = map;
    }

    public /* synthetic */ ContactUs(ZendeskUrl zendeskUrl, String str, String str2, String str3, String str4, LinkToAccountRowItem linkToAccountRowItem, LinkToAccountRowItem linkToAccountRowItem2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : zendeskUrl, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : linkToAccountRowItem, (i & 64) != 0 ? null : linkToAccountRowItem2, (i & 128) != 0 ? null : map);
    }
}
