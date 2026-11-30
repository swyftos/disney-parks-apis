package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BackgroundImageRawContent;", "", "transcodeTemplate", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "url", "src", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTranscodeTemplate", "()Ljava/lang/String;", "getType", "getUrl", "getSrc", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BackgroundImageRawContent {

    @Nullable
    private final String src;

    @Nullable
    private final String transcodeTemplate;

    @Nullable
    private final String type;

    @Nullable
    private final String url;

    public BackgroundImageRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.transcodeTemplate = str;
        this.type = str2;
        this.url = str3;
        this.src = str4;
    }

    public static /* synthetic */ BackgroundImageRawContent copy$default(BackgroundImageRawContent backgroundImageRawContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backgroundImageRawContent.transcodeTemplate;
        }
        if ((i & 2) != 0) {
            str2 = backgroundImageRawContent.type;
        }
        if ((i & 4) != 0) {
            str3 = backgroundImageRawContent.url;
        }
        if ((i & 8) != 0) {
            str4 = backgroundImageRawContent.src;
        }
        return backgroundImageRawContent.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @NotNull
    public final BackgroundImageRawContent copy(@Nullable String transcodeTemplate, @Nullable String type, @Nullable String url, @Nullable String src) {
        return new BackgroundImageRawContent(transcodeTemplate, type, url, src);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundImageRawContent)) {
            return false;
        }
        BackgroundImageRawContent backgroundImageRawContent = (BackgroundImageRawContent) other;
        return Intrinsics.areEqual(this.transcodeTemplate, backgroundImageRawContent.transcodeTemplate) && Intrinsics.areEqual(this.type, backgroundImageRawContent.type) && Intrinsics.areEqual(this.url, backgroundImageRawContent.url) && Intrinsics.areEqual(this.src, backgroundImageRawContent.src);
    }

    @Nullable
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    public final String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.transcodeTemplate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.src;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BackgroundImageRawContent(transcodeTemplate=" + this.transcodeTemplate + ", type=" + this.type + ", url=" + this.url + ", src=" + this.src + ")";
    }
}
