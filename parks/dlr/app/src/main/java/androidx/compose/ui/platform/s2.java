package androidx.compose.ui.platform;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/s2;", "", "Lg3/v;", "semanticsNode", "Landroidx/collection/r;", "Lg3/x;", "currentSemanticsNodes", "<init>", "(Lg3/v;Landroidx/collection/r;)V", "Lg3/o;", "a", "Lg3/o;", "b", "()Lg3/o;", "unmergedConfig", "Landroidx/collection/k0;", "Landroidx/collection/k0;", "()Landroidx/collection/k0;", "children", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,123:1\n35#2,3:124\n39#2:128\n425#3:127\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n*L\n46#1:124,3\n46#1:128\n47#1:127\n*E\n"})
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p002g3.o unmergedConfig;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.k0 children;

    public s2(@NotNull p002g3.v vVar, @NotNull androidx.collection.r<p002g3.x> rVar) {
        this.unmergedConfig = vVar.getUnmergedConfig();
        this.children = new androidx.collection.k0(vVar.v().size());
        List<p002g3.v> listV = vVar.v();
        int size = listV.size();
        for (int i6 = 0; i6 < size; i6++) {
            p002g3.v vVar2 = listV.get(i6);
            if (rVar.a(vVar2.getId())) {
                this.children.g(vVar2.getId());
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final androidx.collection.k0 getChildren() {
        return this.children;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final p002g3.o getUnmergedConfig() {
        return this.unmergedConfig;
    }
}
