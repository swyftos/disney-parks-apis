package p004i1;

import androidx.compose.ui.e;
import androidx.compose.ui.window.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p008n1.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B9\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0018"}, d2 = {"Li1/i0;", "", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/window/j;", "properties", "content", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function2;)V", "a", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "b", "Landroidx/compose/ui/e;", "()Landroidx/compose/ui/e;", "Landroidx/compose/ui/window/j;", "d", "()Landroidx/compose/ui/window/j;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> onDismissRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e modifier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j properties;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<m, Integer, Unit> content;

    /* JADX WARN: Multi-variable type inference failed */
    public i0(@NotNull Function0<Unit> function0, @NotNull e eVar, @NotNull j jVar, @NotNull Function2<? super m, ? super Integer, Unit> function2) {
        this.onDismissRequest = function0;
        this.modifier = eVar;
        this.properties = jVar;
        this.content = function2;
    }

    @NotNull
    public final Function2<m, Integer, Unit> a() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getModifier() {
        return this.modifier;
    }

    @NotNull
    public final Function0<Unit> c() {
        return this.onDismissRequest;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final j getProperties() {
        return this.properties;
    }
}
