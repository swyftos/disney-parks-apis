package com.disney.wdpro.recommender.cms.database.dto.model.common;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/common/RecommenderIconData;", "", "accessibility", "", "hexCharacter", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getHexCharacter", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final /* data */ class RecommenderIconData {

    @NotNull
    private final String accessibility;

    @NotNull
    private final String hexCharacter;

    /* JADX WARN: Illegal instructions before constructor call */
    public RecommenderIconData() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ RecommenderIconData copy$default(RecommenderIconData recommenderIconData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderIconData.accessibility;
        }
        if ((i & 2) != 0) {
            str2 = recommenderIconData.hexCharacter;
        }
        return recommenderIconData.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @NotNull
    public final RecommenderIconData copy(@NotNull String accessibility, @NotNull String hexCharacter) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(hexCharacter, "hexCharacter");
        return new RecommenderIconData(accessibility, hexCharacter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderIconData)) {
            return false;
        }
        RecommenderIconData recommenderIconData = (RecommenderIconData) other;
        return Intrinsics.areEqual(this.accessibility, recommenderIconData.accessibility) && Intrinsics.areEqual(this.hexCharacter, recommenderIconData.hexCharacter);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    public int hashCode() {
        return (this.accessibility.hashCode() * 31) + this.hexCharacter.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderIconData(accessibility=" + this.accessibility + ", hexCharacter=" + this.hexCharacter + ")";
    }

    public RecommenderIconData(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "accessibility");
        Intrinsics.checkNotNullParameter(str2, "hexCharacter");
        this.accessibility = str;
        this.hexCharacter = str2;
    }

    public /* synthetic */ RecommenderIconData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
