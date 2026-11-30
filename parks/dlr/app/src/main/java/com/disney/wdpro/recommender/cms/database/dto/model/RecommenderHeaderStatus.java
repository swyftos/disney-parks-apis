package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderRawTextConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderHeaderStatus;", "", "icon", "", "subtitle", "Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;", "title", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;)V", "getIcon", "()Ljava/lang/String;", "getSubtitle", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderRawTextConfig;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderHeaderStatus {

    @Nullable
    private final String icon;

    @Nullable
    private final RecommenderRawTextConfig subtitle;

    @Nullable
    private final RecommenderRawTextConfig title;

    public RecommenderHeaderStatus() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RecommenderHeaderStatus copy$default(RecommenderHeaderStatus recommenderHeaderStatus, String str, RecommenderRawTextConfig recommenderRawTextConfig, RecommenderRawTextConfig recommenderRawTextConfig2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderHeaderStatus.icon;
        }
        if ((i & 2) != 0) {
            recommenderRawTextConfig = recommenderHeaderStatus.subtitle;
        }
        if ((i & 4) != 0) {
            recommenderRawTextConfig2 = recommenderHeaderStatus.title;
        }
        return recommenderHeaderStatus.copy(str, recommenderRawTextConfig, recommenderRawTextConfig2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommenderRawTextConfig getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecommenderRawTextConfig getTitle() {
        return this.title;
    }

    @NotNull
    public final RecommenderHeaderStatus copy(@Nullable String icon, @Nullable RecommenderRawTextConfig subtitle, @Nullable RecommenderRawTextConfig title) {
        return new RecommenderHeaderStatus(icon, subtitle, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderHeaderStatus)) {
            return false;
        }
        RecommenderHeaderStatus recommenderHeaderStatus = (RecommenderHeaderStatus) other;
        return Intrinsics.areEqual(this.icon, recommenderHeaderStatus.icon) && Intrinsics.areEqual(this.subtitle, recommenderHeaderStatus.subtitle) && Intrinsics.areEqual(this.title, recommenderHeaderStatus.title);
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final RecommenderRawTextConfig getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final RecommenderRawTextConfig getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        RecommenderRawTextConfig recommenderRawTextConfig = this.subtitle;
        int iHashCode2 = (iHashCode + (recommenderRawTextConfig == null ? 0 : recommenderRawTextConfig.hashCode())) * 31;
        RecommenderRawTextConfig recommenderRawTextConfig2 = this.title;
        return iHashCode2 + (recommenderRawTextConfig2 != null ? recommenderRawTextConfig2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderHeaderStatus(icon=" + this.icon + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
    }

    public RecommenderHeaderStatus(@Nullable String str, @Nullable RecommenderRawTextConfig recommenderRawTextConfig, @Nullable RecommenderRawTextConfig recommenderRawTextConfig2) {
        this.icon = str;
        this.subtitle = recommenderRawTextConfig;
        this.title = recommenderRawTextConfig2;
    }

    public /* synthetic */ RecommenderHeaderStatus(String str, RecommenderRawTextConfig recommenderRawTextConfig, RecommenderRawTextConfig recommenderRawTextConfig2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : recommenderRawTextConfig, (i & 4) != 0 ? null : recommenderRawTextConfig2);
    }
}
