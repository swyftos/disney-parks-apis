package x2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: x2.h0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lx2/h0;", "", "Landroidx/compose/ui/e;", "modifier", "Lx2/r;", "coordinates", "extra", "<init>", "(Landroidx/compose/ui/e;Lx2/r;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/e;", "b", "()Landroidx/compose/ui/e;", "Lx2/r;", "()Lx2/r;", "c", "Ljava/lang/Object;", "getExtra", "()Ljava/lang/Object;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ModifierInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.e modifier;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r coordinates;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object extra;

    public ModifierInfo(@NotNull androidx.compose.ui.e eVar, @NotNull r rVar, @Nullable Object obj) {
        this.modifier = eVar;
        this.coordinates = rVar;
        this.extra = obj;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final r getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final androidx.compose.ui.e getModifier() {
        return this.modifier;
    }

    @NotNull
    public String toString() {
        return "ModifierInfo(" + this.modifier + ", " + this.coordinates + ", " + this.extra + ')';
    }
}
