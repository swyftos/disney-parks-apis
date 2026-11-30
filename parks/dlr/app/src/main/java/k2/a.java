package k2;

import androidx.collection.i1;
import androidx.collection.u0;
import androidx.compose.ui.graphics.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lk2/a;", "", "<init>", "()V", "Lk2/c;", "graphicsLayer", "", "i", "(Lk2/c;)Z", "a", "Lk2/c;", "dependency", "b", "oldDependency", "Landroidx/collection/u0;", "c", "Landroidx/collection/u0;", "dependenciesSet", "d", "oldDependenciesSet", "e", "Z", "trackingInProgress", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChildLayerDependenciesTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,114:1\n1#2:115\n231#3,3:116\n200#3,7:119\n211#3,3:127\n214#3,9:131\n234#3:140\n231#3,3:145\n200#3,7:148\n211#3,3:156\n214#3,9:160\n234#3:169\n1399#4:126\n1270#4:130\n1399#4:155\n1270#4:159\n34#5,4:141\n*S KotlinDebug\n*F\n+ 1 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n*L\n63#1:116,3\n63#1:119,7\n63#1:127,3\n63#1:131,9\n63#1:140\n109#1:145,3\n109#1:148,7\n109#1:156,3\n109#1:160,9\n109#1:169\n63#1:126\n63#1:130\n109#1:155\n109#1:159\n71#1:141,4\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private c dependency;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private c oldDependency;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u0<c> dependenciesSet;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u0<c> oldDependenciesSet;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean trackingInProgress;

    public final boolean i(@NotNull c graphicsLayer) {
        if (!this.trackingInProgress) {
            c1.a("Only add dependencies during a tracking");
        }
        u0<c> u0Var = this.dependenciesSet;
        if (u0Var != null) {
            Intrinsics.checkNotNull(u0Var);
            u0Var.h(graphicsLayer);
        } else if (this.dependency != null) {
            u0<c> u0VarB = i1.b();
            c cVar = this.dependency;
            Intrinsics.checkNotNull(cVar);
            u0VarB.h(cVar);
            u0VarB.h(graphicsLayer);
            this.dependenciesSet = u0VarB;
            this.dependency = null;
        } else {
            this.dependency = graphicsLayer;
        }
        u0<c> u0Var2 = this.oldDependenciesSet;
        if (u0Var2 != null) {
            Intrinsics.checkNotNull(u0Var2);
            return !u0Var2.y(graphicsLayer);
        }
        if (this.oldDependency != graphicsLayer) {
            return true;
        }
        this.oldDependency = null;
        return false;
    }
}
