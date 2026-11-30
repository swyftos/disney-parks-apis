package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "", "<init>", "()V", "conflicts", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "getConflicts", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "screenTitle", "", "getScreenTitle", "()Ljava/lang/String;", "setScreenTitle", "(Ljava/lang/String;)V", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class NotSoFastData {

    @NotNull
    public static final String KEY = "notSoFastScreen";

    @NotNull
    private List<ConflictData> conflicts = CollectionsKt.emptyList();

    @NotNull
    private String screenTitle = "";

    @NotNull
    public final List<ConflictData> getConflicts() {
        return this.conflicts;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    public final void setConflicts(@NotNull List<ConflictData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.conflicts = list;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }
}
