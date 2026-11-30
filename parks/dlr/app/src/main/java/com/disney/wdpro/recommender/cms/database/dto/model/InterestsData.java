package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R6\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u0012j\u0002`\u00140\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u001a\u0010\u001c\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010R\u001a\u0010\u001f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u0010R\u001a\u0010\"\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010\u0010R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010\u0010R\u001a\u0010.\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u0010¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "", "<init>", "()V", ExperienceCategoryData.KEY, "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestCategoryData;", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "continueCta", "", "getContinueCta", "()Ljava/lang/String;", "setContinueCta", "(Ljava/lang/String;)V", "facetMapping", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getFacetMapping", "()Ljava/util/Map;", "setFacetMapping", "(Ljava/util/Map;)V", "skipCta", "getSkipCta", "setSkipCta", "screenTitle", "getScreenTitle", "setScreenTitle", "selectTitle", "getSelectTitle", "setSelectTitle", "selectDescription", "getSelectDescription", "setSelectDescription", "selectionLimit", "", "getSelectionLimit", "()I", "setSelectionLimit", "(I)V", "selectionLimitErrorTitle", "getSelectionLimitErrorTitle", "setSelectionLimitErrorTitle", "selectionLimitErrorBody", "getSelectionLimitErrorBody", "setSelectionLimitErrorBody", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class InterestsData {

    @NotNull
    public static final String KEY = "interestsScreen";

    @NotNull
    private List<InterestCategoryData> categories = CollectionsKt.emptyList();

    @NotNull
    private String continueCta = "";

    @NotNull
    private Map<String, ? extends Map<String, MediaFileData>> facetMapping = MapsKt.emptyMap();

    @NotNull
    private String skipCta = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String selectTitle = "";

    @NotNull
    private String selectDescription = "";
    private int selectionLimit = -1;

    @NotNull
    private String selectionLimitErrorTitle = "";

    @NotNull
    private String selectionLimitErrorBody = "";

    @NotNull
    public final List<InterestCategoryData> getCategories() {
        return this.categories;
    }

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final Map<String, Map<String, MediaFileData>> getFacetMapping() {
        return this.facetMapping;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSelectDescription() {
        return this.selectDescription;
    }

    @NotNull
    public final String getSelectTitle() {
        return this.selectTitle;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    @NotNull
    public final String getSelectionLimitErrorBody() {
        return this.selectionLimitErrorBody;
    }

    @NotNull
    public final String getSelectionLimitErrorTitle() {
        return this.selectionLimitErrorTitle;
    }

    @NotNull
    public final String getSkipCta() {
        return this.skipCta;
    }

    public final void setCategories(@NotNull List<InterestCategoryData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setFacetMapping(@NotNull Map<String, ? extends Map<String, MediaFileData>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.facetMapping = map;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSelectDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectDescription = str;
    }

    public final void setSelectTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTitle = str;
    }

    public final void setSelectionLimit(int i) {
        this.selectionLimit = i;
    }

    public final void setSelectionLimitErrorBody(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectionLimitErrorBody = str;
    }

    public final void setSelectionLimitErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectionLimitErrorTitle = str;
    }

    public final void setSkipCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skipCta = str;
    }
}
