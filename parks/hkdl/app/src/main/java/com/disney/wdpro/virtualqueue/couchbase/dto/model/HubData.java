package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.disney.wdpro.service.business.APIConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b*\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\t¨\u00068"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HubData;", "", "<init>", "()V", "bgEndColor", "", "getBgEndColor", "()Ljava/lang/String;", "setBgEndColor", "(Ljava/lang/String;)V", "bgStartColor", "getBgStartColor", "setBgStartColor", "backgroundImageUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getBackgroundImageUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setBackgroundImageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "thumbUrlData", "getThumbUrlData", "setThumbUrlData", APIConstants.JsonKeys.DESCRIPTION, "getDescription", "setDescription", "headerColor", "getHeaderColor", "setHeaderColor", "infoLinkText", "getInfoLinkText", "setInfoLinkText", "infoLinkUrl", "getInfoLinkUrl", "setInfoLinkUrl", "mainCta", "getMainCta", "setMainCta", "noQueuesDetail", "getNoQueuesDetail", "setNoQueuesDetail", "locatedAt", "getLocatedAt", "setLocatedAt", "subpark", "getSubpark", "setSubpark", "thumbIcon", "getThumbIcon", "setThumbIcon", "thumbUrl", "getThumbUrl", "setThumbUrl", "backButtonAccessibility", "getBackButtonAccessibility", "setBackButtonAccessibility", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class HubData {
    public static final String BACKGROUND_IMAGE_KEY = "backgroundImageUrl";
    public static final String KEY = "hub";
    public static final String THUMB_URL_KEY = "thumbUrl";
    private String backButtonAccessibility;
    private ImageUrlData backgroundImageUrlData;
    private String bgEndColor;
    private String bgStartColor;
    private String description;
    private String headerColor;
    private String infoLinkText;
    private String infoLinkUrl;
    private String locatedAt;
    private String mainCta;
    private String noQueuesDetail;
    private String subpark;
    private String thumbIcon;
    private String thumbUrl;
    private ImageUrlData thumbUrlData;
    public static final int $stable = 8;

    public final String getBackButtonAccessibility() {
        return this.backButtonAccessibility;
    }

    public final ImageUrlData getBackgroundImageUrlData() {
        return this.backgroundImageUrlData;
    }

    public final String getBgEndColor() {
        return this.bgEndColor;
    }

    public final String getBgStartColor() {
        return this.bgStartColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHeaderColor() {
        return this.headerColor;
    }

    public final String getInfoLinkText() {
        return this.infoLinkText;
    }

    public final String getInfoLinkUrl() {
        return this.infoLinkUrl;
    }

    public final String getLocatedAt() {
        return this.locatedAt;
    }

    public final String getMainCta() {
        return this.mainCta;
    }

    public final String getNoQueuesDetail() {
        return this.noQueuesDetail;
    }

    public final String getSubpark() {
        return this.subpark;
    }

    public final String getThumbIcon() {
        return this.thumbIcon;
    }

    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    public final ImageUrlData getThumbUrlData() {
        return this.thumbUrlData;
    }

    public final void setBackButtonAccessibility(String str) {
        this.backButtonAccessibility = str;
    }

    public final void setBackgroundImageUrlData(ImageUrlData imageUrlData) {
        this.backgroundImageUrlData = imageUrlData;
    }

    public final void setBgEndColor(String str) {
        this.bgEndColor = str;
    }

    public final void setBgStartColor(String str) {
        this.bgStartColor = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setHeaderColor(String str) {
        this.headerColor = str;
    }

    public final void setInfoLinkText(String str) {
        this.infoLinkText = str;
    }

    public final void setInfoLinkUrl(String str) {
        this.infoLinkUrl = str;
    }

    public final void setLocatedAt(String str) {
        this.locatedAt = str;
    }

    public final void setMainCta(String str) {
        this.mainCta = str;
    }

    public final void setNoQueuesDetail(String str) {
        this.noQueuesDetail = str;
    }

    public final void setSubpark(String str) {
        this.subpark = str;
    }

    public final void setThumbIcon(String str) {
        this.thumbIcon = str;
    }

    public final void setThumbUrl(String str) {
        this.thumbUrl = str;
    }

    public final void setThumbUrlData(ImageUrlData imageUrlData) {
        this.thumbUrlData = imageUrlData;
    }
}
