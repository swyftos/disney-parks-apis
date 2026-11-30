package com.disney.wdpro.dinecheckin.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/QuestionnaireDependency;", "", "sectionId", "", "optionIds", "", "isNested", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getSectionId", "()Ljava/lang/String;", "getOptionIds", "()Ljava/util/List;", "()Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireDependency {
    public static final int $stable = 8;
    private final boolean isNested;

    @Nullable
    private final List<String> optionIds;

    @NotNull
    private final String sectionId;

    public QuestionnaireDependency(@NotNull String str, @Nullable List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "sectionId");
        this.sectionId = str;
        this.optionIds = list;
        this.isNested = z;
    }

    @Nullable
    public final List<String> getOptionIds() {
        return this.optionIds;
    }

    @NotNull
    public final String getSectionId() {
        return this.sectionId;
    }

    /* JADX INFO: renamed from: isNested, reason: from getter */
    public final boolean getIsNested() {
        return this.isNested;
    }

    public /* synthetic */ QuestionnaireDependency(String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? false : z);
    }
}
