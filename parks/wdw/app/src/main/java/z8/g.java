package z8;

import android.os.Bundle;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u001aB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0015\b\u0010\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u0013\u0010\f\u001a\u00060\bj\u0002`\tH\u0000¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\"\u0010\u0012\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001a\u0010\rR\u001e\u0010%\u001a\u00060\bj\u0002`\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b$\u0010\r¨\u0006&"}, d2 = {"Lz8/g;", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/f0;", "entry", ResidentOffersDataFactory.EMPTY_STRING, "destId", "<init>", "(Lu8/f0;I)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "(Landroid/os/Bundle;)V", "e", "()Landroid/os/Bundle;", "Lz8/h;", "context", "Lu8/k1;", "destination", "args", "Landroidx/lifecycle/u$b;", "hostLifecycleState", "Lu8/s0;", "viewModel", "d", "(Lz8/h;Lu8/k1;Landroid/os/Bundle;Landroidx/lifecycle/u$b;Lu8/s0;)Lu8/f0;", ResidentOffersDataFactory.EMPTY_STRING, "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "id", "b", "I", "()I", "destinationId", "Landroid/os/Bundle;", "getSavedState$navigation_runtime_release", "savedState", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryStateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,82:1\n27#2:83\n46#2:84\n32#2,4:85\n31#2,7:95\n27#2:109\n46#2:110\n32#2,4:111\n31#2,7:121\n27#2:130\n46#2:131\n32#2,4:132\n31#2,7:142\n126#3:89\n153#3,3:90\n126#3:115\n153#3,3:116\n126#3:136\n153#3,3:137\n37#4,2:93\n37#4,2:119\n37#4,2:140\n1#5:102\n1#5:128\n1#5:149\n106#6:103\n90#6:105\n90#6:106\n90#6:107\n90#6:108\n106#6:129\n106#6:150\n46#7:104\n46#7:151\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n*L\n37#1:83\n37#1:84\n37#1:85,4\n37#1:95,7\n49#1:109\n49#1:110\n49#1:111,4\n49#1:121,7\n52#1:130\n52#1:131\n52#1:132,4\n52#1:142,7\n37#1:89\n37#1:90,3\n49#1:115\n49#1:116,3\n52#1:136\n52#1:137,3\n37#1:93,2\n49#1:119,2\n52#1:140,2\n37#1:102\n49#1:128\n52#1:149\n37#1:103\n42#1:105\n43#1:106\n44#1:107\n45#1:108\n49#1:129\n52#1:150\n37#1:104\n52#1:151\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int destinationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Bundle args;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Bundle savedState;

    public g(@NotNull f0 f0Var, int i) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        this.id = f0Var.getId();
        this.destinationId = i;
        this.args = f0Var.b();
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
        this.savedState = bundleA;
        f0Var.l(bundleA);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getArgs() {
        return this.args;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final f0 d(@NotNull h context, @NotNull k1 destination, @Nullable Bundle args, @NotNull androidx.lifecycle.u.b hostLifecycleState, @Nullable s0 viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
        return f0.INSTANCE.a(context, destination, args, hostLifecycleState, viewModel, this.id, this.savedState);
    }

    @NotNull
    public final Bundle e() {
        Pair[] pairArr;
        Pair[] pairArr2;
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
        Bundle bundleA2 = n9.k.a(bundleA);
        n9.k.r(bundleA2, "nav-entry-state:id", this.id);
        n9.k.i(bundleA2, "nav-entry-state:destination-id", this.destinationId);
        Bundle bundleA3 = this.args;
        if (bundleA3 == null) {
            Map mapEmptyMap2 = MapsKt.emptyMap();
            if (mapEmptyMap2.isEmpty()) {
                pairArr2 = new Pair[0];
            } else {
                ArrayList arrayList2 = new ArrayList(mapEmptyMap2.size());
                for (Map.Entry entry2 : mapEmptyMap2.entrySet()) {
                    arrayList2.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                }
                pairArr2 = (Pair[]) arrayList2.toArray(new Pair[0]);
            }
            bundleA3 = t4.e.a((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            n9.k.a(bundleA3);
        }
        n9.k.p(bundleA2, "nav-entry-state:args", bundleA3);
        n9.k.p(bundleA2, "nav-entry-state:saved-state", this.savedState);
        return bundleA;
    }

    public g(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        this.id = n9.c.t(n9.c.a(bundle), "nav-entry-state:id");
        this.destinationId = n9.c.l(n9.c.a(bundle), "nav-entry-state:destination-id");
        this.args = n9.c.q(n9.c.a(bundle), "nav-entry-state:args");
        this.savedState = n9.c.q(n9.c.a(bundle), "nav-entry-state:saved-state");
    }
}
