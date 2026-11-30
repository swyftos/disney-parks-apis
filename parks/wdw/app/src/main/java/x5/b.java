package x5;

import android.os.Bundle;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n9.g;
import n9.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import t4.e;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0087\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\rR%\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00190\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R(\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R+\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b0\u00138\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\"\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b\u001d\u0010!¨\u0006#"}, d2 = {"Lx5/b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "initialState", "<init>", "(Ljava/util/Map;)V", "key", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Ljava/lang/String;)Z", "T", "c", "(Ljava/lang/String;)Ljava/lang/Object;", "value", ResidentOffersDataFactory.EMPTY_STRING, "g", "(Ljava/lang/String;Ljava/lang/Object;)V", "e", ResidentOffersDataFactory.EMPTY_STRING, "a", "Ljava/util/Map;", "getRegular", "()Ljava/util/Map;", "regular", "Ln9/g$b;", "providers", "Lpo0/d0;", "flows", "d", "getMutableFlows", "mutableFlows", "Ln9/g$b;", "()Ln9/g$b;", "savedStateProvider", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateHandleImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleImpl.kt\nandroidx/lifecycle/internal/SavedStateHandleImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 8 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,131:1\n381#2,7:132\n381#2,7:139\n27#3:146\n47#3:147\n32#3,4:148\n31#3,8:158\n126#4:152\n153#4,3:153\n37#5,2:156\n1#6:166\n106#7:167\n47#8:168\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleImpl.kt\nandroidx/lifecycle/internal/SavedStateHandleImpl\n*L\n60#1:132,7\n77#1:139,7\n47#1:146\n47#1:147\n47#1:148,4\n47#1:158,8\n47#1:152\n47#1:153,3\n47#1:156,2\n47#1:166\n47#1:167\n47#1:168\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Object> regular;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, g.b> providers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<String, d0<Object>> flows;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Map<String, d0<Object>> mutableFlows;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final g.b savedStateProvider;

    public b(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "initialState");
        this.regular = MapsKt.toMutableMap(map);
        this.providers = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.mutableFlows = new LinkedHashMap();
        this.savedStateProvider = new g.b() { // from class: x5.a
            @Override // n9.g.b
            public final Bundle saveState() {
                return b.f(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle f(b bVar) {
        Pair[] pairArr;
        for (Map.Entry entry : MapsKt.toMap(bVar.mutableFlows).entrySet()) {
            bVar.g((String) entry.getKey(), ((d0) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : MapsKt.toMap(bVar.providers).entrySet()) {
            bVar.g((String) entry2.getKey(), ((g.b) entry2.getValue()).saveState());
        }
        Map<String, Object> map = bVar.regular;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                arrayList.add(TuplesKt.to(entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        k.a(bundleA);
        return bundleA;
    }

    public final boolean b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.regular.containsKey(key);
    }

    @Nullable
    public final <T> T c(@NotNull String key) {
        T t;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            d0<Object> d0Var = this.mutableFlows.get(key);
            if (d0Var != null && (t = (T) d0Var.getValue()) != null) {
                return t;
            }
            return (T) this.regular.get(key);
        } catch (ClassCastException unused) {
            e(key);
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final g.b getSavedStateProvider() {
        return this.savedStateProvider;
    }

    @Nullable
    public final <T> T e(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t = (T) this.regular.remove(key);
        this.flows.remove(key);
        this.mutableFlows.remove(key);
        return t;
    }

    public final <T> void g(@NotNull String key, @Nullable T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.regular.put(key, value);
        d0<Object> d0Var = this.flows.get(key);
        if (d0Var != null) {
            d0Var.setValue(value);
        }
        d0<Object> d0Var2 = this.mutableFlows.get(key);
        if (d0Var2 != null) {
            d0Var2.setValue(value);
        }
    }

    public /* synthetic */ b(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map);
    }
}
