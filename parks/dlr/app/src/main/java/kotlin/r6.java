package kotlin;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lc1/r6;", "", "Lc1/f2;", "drawerState", "Lc1/g7;", "snackbarHostState", "<init>", "(Lc1/f2;Lc1/g7;)V", "a", "Lc1/f2;", "()Lc1/f2;", "b", "Lc1/g7;", "()Lc1/g7;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f2 drawerState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g7 snackbarHostState;

    public r6(@NotNull f2 f2Var, @NotNull g7 g7Var) {
        this.drawerState = f2Var;
        this.snackbarHostState = g7Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final f2 getDrawerState() {
        return this.drawerState;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final g7 getSnackbarHostState() {
        return this.snackbarHostState;
    }
}
