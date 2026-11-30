package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.ui.interfaces.ItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/CategoryHeader;", "Lcom/disney/wdpro/recommender/ui/interfaces/ItemType;", "categoryTitle", "", "categoryDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCategoryTitle", "()Ljava/lang/String;", "setCategoryTitle", "(Ljava/lang/String;)V", "getCategoryDescription", "setCategoryDescription", RecommenderThemerConstants.TYPE, "", "getType", "()I", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CategoryHeader implements ItemType {
    public static final int CATEGORY_TYPE = 3000;

    @NotNull
    private String categoryDescription;

    @NotNull
    private String categoryTitle;
    private final int type;
    public static final int $stable = 8;

    public CategoryHeader(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "categoryTitle");
        Intrinsics.checkNotNullParameter(str2, "categoryDescription");
        this.categoryTitle = str;
        this.categoryDescription = str2;
        this.type = 3000;
    }

    @NotNull
    public final String getCategoryDescription() {
        return this.categoryDescription;
    }

    @NotNull
    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public int getType() {
        return this.type;
    }

    public final void setCategoryDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryDescription = str;
    }

    public final void setCategoryTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryTitle = str;
    }
}
