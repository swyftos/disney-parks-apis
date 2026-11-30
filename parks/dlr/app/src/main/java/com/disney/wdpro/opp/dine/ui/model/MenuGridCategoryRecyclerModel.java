package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/MenuGridCategoryRecyclerModel;", OppStringUtils.EMPTY_STRING, "title", OppStringUtils.EMPTY_STRING, "categoryPosition", OppStringUtils.EMPTY_STRING, "lottieUrl", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCategoryPosition", "()I", "getLottieUrl", "getId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuGridCategoryRecyclerModel {
    public static final int $stable = 0;
    private final int categoryPosition;

    @NotNull
    private final String id;

    @Nullable
    private final String lottieUrl;

    @NotNull
    private final String title;

    public MenuGridCategoryRecyclerModel(@NotNull String str, int i, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str3, "id");
        this.title = str;
        this.categoryPosition = i;
        this.lottieUrl = str2;
        this.id = str3;
    }

    public final int getCategoryPosition() {
        return this.categoryPosition;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
