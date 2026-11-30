package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001c\u0010&\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR\"\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016¨\u0006."}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;", "", "<init>", "()V", FilterData.ACTIVE_IMAGE_URL_KEY, "", "getActiveImageUrl", "()Ljava/lang/String;", "setActiveImageUrl", "(Ljava/lang/String;)V", "activeImageUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getActiveImageUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setActiveImageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "categories", "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CategoryData;", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "imageUrl", "getImageUrl", "setImageUrl", "imageUrlData", "getImageUrlData", "setImageUrlData", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData$FilterDataIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData$FilterDataIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData$FilterDataIcons;)V", "tabContentId", "getTabContentId", "setTabContentId", "title", "getTitle", "setTitle", "hubCategoryKey", "getHubCategoryKey", "setHubCategoryKey", "FilterDataIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class FilterData {

    @NotNull
    public static final String ACTIVE_IMAGE_URL_KEY = "activeImageUrl";

    @NotNull
    public static final String IMAGE_URL_KEY = "imageUrl";

    @NotNull
    public static final String KEY = "queueFilter";

    @Nullable
    private String activeImageUrl;

    @Nullable
    private ImageUrlData activeImageUrlData;

    @Nullable
    private List<CategoryData> categories;

    @Nullable
    private List<CategoryData> hubCategoryKey;

    @NotNull
    private FilterDataIcons icons = new FilterDataIcons();

    @Nullable
    private String imageUrl;

    @Nullable
    private ImageUrlData imageUrlData;

    @Nullable
    private String tabContentId;

    @Nullable
    private String title;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData$FilterDataIcons;", "", "<init>", "()V", "filterIcon", "", "getFilterIcon", "()Ljava/lang/String;", "setFilterIcon", "(Ljava/lang/String;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class FilterDataIcons {
        public static final int $stable = 8;

        @Nullable
        private String filterIcon;

        @Nullable
        public final String getFilterIcon() {
            return this.filterIcon;
        }

        public final void setFilterIcon(@Nullable String str) {
            this.filterIcon = str;
        }
    }

    @Nullable
    public final String getActiveImageUrl() {
        return this.activeImageUrl;
    }

    @Nullable
    public final ImageUrlData getActiveImageUrlData() {
        return this.activeImageUrlData;
    }

    @Nullable
    public final List<CategoryData> getCategories() {
        return this.categories;
    }

    @Nullable
    public final List<CategoryData> getHubCategoryKey() {
        return this.hubCategoryKey;
    }

    @NotNull
    public final FilterDataIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final ImageUrlData getImageUrlData() {
        return this.imageUrlData;
    }

    @Nullable
    public final String getTabContentId() {
        return this.tabContentId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setActiveImageUrl(@Nullable String str) {
        this.activeImageUrl = str;
    }

    public final void setActiveImageUrlData(@Nullable ImageUrlData imageUrlData) {
        this.activeImageUrlData = imageUrlData;
    }

    public final void setCategories(@Nullable List<CategoryData> list) {
        this.categories = list;
    }

    public final void setHubCategoryKey(@Nullable List<CategoryData> list) {
        this.hubCategoryKey = list;
    }

    public final void setIcons(@NotNull FilterDataIcons filterDataIcons) {
        Intrinsics.checkNotNullParameter(filterDataIcons, "<set-?>");
        this.icons = filterDataIcons;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public final void setImageUrlData(@Nullable ImageUrlData imageUrlData) {
        this.imageUrlData = imageUrlData;
    }

    public final void setTabContentId(@Nullable String str) {
        this.tabContentId = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }
}
