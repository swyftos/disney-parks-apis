package x1;

import android.os.Bundle;
import androidx.lifecycle.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000bH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00150\u0014H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010$\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001a\u0010)\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lx1/y;", "Lx1/t;", "Ln9/j;", "base", "<init>", "(Lx1/t;)V", "", "key", "", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Lx1/t$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lx1/t$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "", "", "d", "()Ljava/util/Map;", "Ln9/i;", "Ln9/i;", "getController", "()Ln9/i;", "controller", "Landroidx/lifecycle/g0;", "c", "Landroidx/lifecycle/g0;", "getLifecycle", "()Landroidx/lifecycle/g0;", "getLifecycle$annotations", "()V", "lifecycle", "Ln9/g;", "Ln9/g;", "getSavedStateRegistry", "()Ln9/g;", "savedStateRegistry", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateRegistryWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,83:1\n27#2:84\n46#2:85\n32#2,4:86\n31#2,7:96\n126#3:90\n153#3,3:91\n37#4,2:94\n1#5:103\n106#6:104\n90#6:106\n46#7:105\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n*L\n73#1:84\n73#1:85\n73#1:86,4\n73#1:96,7\n73#1:90\n73#1:91,3\n73#1:94,2\n73#1:103\n73#1:104\n75#1:106\n73#1:105\n*E\n"})
public final class y implements t, n9.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ t f22716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n9.i controller;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g0 lifecycle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n9.g savedStateRegistry;

    public y(@NotNull t tVar) {
        this.f22716a = tVar;
        n9.i iVarB = n9.i.c.b(this);
        this.controller = iVarB;
        this.lifecycle = g0.k.a(this);
        this.savedStateRegistry = iVarB.b();
        Object objF = f("androidx.savedstate.SavedStateRegistry");
        iVarB.d(objF instanceof Bundle ? (Bundle) objF : null);
        b("androidx.savedstate.SavedStateRegistry", new Function0() { // from class: x1.x
            public final Object invoke() {
                return y.e(this.f22715a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(y yVar) {
        Pair[] pairArr;
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = t4.e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        n9.k.a(bundleA);
        yVar.controller.e(bundleA);
        if (n9.c.x(n9.c.a(bundleA))) {
            return null;
        }
        return bundleA;
    }

    @Override // x1.t
    public boolean a(@NotNull Object value) {
        return this.f22716a.a(value);
    }

    @Override // x1.t
    @NotNull
    public t.a b(@NotNull String key, @NotNull Function0<? extends Object> valueProvider) {
        return this.f22716a.b(key, valueProvider);
    }

    @Override // x1.t
    @NotNull
    public Map<String, List<Object>> d() {
        return this.f22716a.d();
    }

    @Override // x1.t
    @Nullable
    public Object f(@NotNull String key) {
        return this.f22716a.f(key);
    }

    @NotNull
    public n9.g getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    @NotNull
    /* JADX INFO: renamed from: getLifecycle, reason: from getter and merged with bridge method [inline-methods] */
    public g0 m72getLifecycle() {
        return this.lifecycle;
    }
}
