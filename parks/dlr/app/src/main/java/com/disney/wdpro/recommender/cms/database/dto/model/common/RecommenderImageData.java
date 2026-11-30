package com.disney.wdpro.recommender.cms.database.dto.model.common;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderImageData;", "", "transcodeTemplate", "", RecommenderThemerConstants.TYPE, "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTranscodeTemplate", "()Ljava/lang/String;", "getType", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final /* data */ class RecommenderImageData {

    @NotNull
    private final String transcodeTemplate;

    @NotNull
    private final String type;

    @NotNull
    private final String url;

    public RecommenderImageData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RecommenderImageData copy$default(RecommenderImageData recommenderImageData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderImageData.transcodeTemplate;
        }
        if ((i & 2) != 0) {
            str2 = recommenderImageData.type;
        }
        if ((i & 4) != 0) {
            str3 = recommenderImageData.url;
        }
        return recommenderImageData.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final RecommenderImageData copy(@NotNull String transcodeTemplate, @NotNull String type, @NotNull String url) {
        Intrinsics.checkNotNullParameter(transcodeTemplate, "transcodeTemplate");
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(url, "url");
        return new RecommenderImageData(transcodeTemplate, type, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderImageData)) {
            return false;
        }
        RecommenderImageData recommenderImageData = (RecommenderImageData) other;
        return Intrinsics.areEqual(this.transcodeTemplate, recommenderImageData.transcodeTemplate) && Intrinsics.areEqual(this.type, recommenderImageData.type) && Intrinsics.areEqual(this.url, recommenderImageData.url);
    }

    @NotNull
    public final String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.transcodeTemplate.hashCode() * 31) + this.type.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderImageData(transcodeTemplate=" + this.transcodeTemplate + ", type=" + this.type + ", url=" + this.url + ")";
    }

    public RecommenderImageData(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "transcodeTemplate");
        Intrinsics.checkNotNullParameter(str2, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(str3, "url");
        this.transcodeTemplate = str;
        this.type = str2;
        this.url = str3;
    }

    public /* synthetic */ RecommenderImageData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
