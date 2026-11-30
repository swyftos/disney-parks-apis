package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/ExperienceAnalyticsCategory;", "", "categoryName", "", RecommenderConstants.EXPERIENCES_DOCUMENT, "", "Lcom/disney/wdpro/recommender/core/model/ExperienceAnalyticsItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCategoryName", "()Ljava/lang/String;", "getExperiences", "()Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExperienceAnalyticsCategory {
    public static final int $stable = 8;

    @NotNull
    private final String categoryName;

    @NotNull
    private final List<ExperienceAnalyticsItem> experiences;

    public ExperienceAnalyticsCategory(@NotNull String str, @NotNull List<ExperienceAnalyticsItem> list) {
        Intrinsics.checkNotNullParameter(str, "categoryName");
        Intrinsics.checkNotNullParameter(list, RecommenderConstants.EXPERIENCES_DOCUMENT);
        this.categoryName = str;
        this.experiences = list;
    }

    @NotNull
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    public final List<ExperienceAnalyticsItem> getExperiences() {
        return this.experiences;
    }
}
