package sj0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oj0.DatabaseOptionItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lsj0/h;", "", "Lsj0/f;", "base", "", "Loj0/i;", "selectedOptions", "<init>", "(Lsj0/f;Ljava/util/List;)V", "a", "Lsj0/f;", "()Lsj0/f;", "b", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final List<DatabaseOptionItem> selectedOptions;

    public h(@NotNull f fVar, @NotNull List<DatabaseOptionItem> list) {
        Intrinsics.checkNotNullParameter(fVar, "base");
        Intrinsics.checkNotNullParameter(list, "selectedOptions");
        this.base = fVar;
        this.selectedOptions = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final f getBase() {
        return this.base;
    }

    @NotNull
    public final List<DatabaseOptionItem> b() {
        return this.selectedOptions;
    }
}
