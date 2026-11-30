package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/PreferenceCategory;", "", "preferenceId", "", "displayName", RecommenderConstants.PREFERENCES_DOCUMENT, "", "Lcom/disney/wdpro/recommender/core/model/PreferenceExperience;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPreferenceId", "()Ljava/lang/String;", "getDisplayName", "getPreferences", "()Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreferenceCategory {
    public static final int $stable = 8;

    @NotNull
    private final String displayName;

    @NotNull
    private final String preferenceId;

    @NotNull
    private final List<PreferenceExperience> preferences;

    public PreferenceCategory(@NotNull String str, @NotNull String str2, @NotNull List<PreferenceExperience> list) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        Intrinsics.checkNotNullParameter(list, RecommenderConstants.PREFERENCES_DOCUMENT);
        this.preferenceId = str;
        this.displayName = str2;
        this.preferences = list;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @NotNull
    public final List<PreferenceExperience> getPreferences() {
        return this.preferences;
    }
}
