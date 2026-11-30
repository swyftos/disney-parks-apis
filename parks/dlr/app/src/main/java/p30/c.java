package p30;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lp30/c;", "", "Lp30/s;", "ui", "Lp30/k;", "items", "Lp30/f;", "completedList", "Lp30/i;", "exploreList", "<init>", "(Lp30/s;Lp30/k;Lp30/f;Lp30/i;)V", "Lp30/s;", "d", "()Lp30/s;", "Lp30/k;", "c", "()Lp30/k;", "Lp30/f;", "a", "()Lp30/f;", "Lp30/i;", "b", "()Lp30/i;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 8;

    @NotNull
    private final CompletedItemsDto completedList;

    @NotNull
    private final ExploreListDto exploreList;

    @NotNull
    private final ItemsDto items;

    @NotNull
    private final UiDto ui;

    public c(@NotNull UiDto uiDto, @NotNull ItemsDto itemsDto, @NotNull CompletedItemsDto completedItemsDto, @NotNull ExploreListDto exploreListDto) {
        Intrinsics.checkNotNullParameter(uiDto, "ui");
        Intrinsics.checkNotNullParameter(itemsDto, "items");
        Intrinsics.checkNotNullParameter(completedItemsDto, "completedList");
        Intrinsics.checkNotNullParameter(exploreListDto, "exploreList");
        this.ui = uiDto;
        this.items = itemsDto;
        this.completedList = completedItemsDto;
        this.exploreList = exploreListDto;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CompletedItemsDto getCompletedList() {
        return this.completedList;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExploreListDto getExploreList() {
        return this.exploreList;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ItemsDto getItems() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final UiDto getUi() {
        return this.ui;
    }
}
