package y1;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a9\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a=\u0010\u000e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aD\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0014\u001a\u00020\t2!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\u001d\"\u0018\u0010%\u001a\u00060\"j\u0002`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$\"$\u0010(\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"0\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018@X\u0080\u0004¢\u0006\f\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"T", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lkotlin/Function1;", "", "", "block", "k", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lkotlin/jvm/functions/Function1;)Z", "Ly1/y;", "", "currentModification", "Lq1/e;", "newList", "structural", "f", "(Ly1/y;ILq1/e;Z)Z", "list", "Ly1/b0;", "l", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lq1/e;)Ly1/b0;", "size", "Lkotlin/ParameterName;", "name", "index", "init", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "j", "()Ljava/lang/Void;", "", "m", "(II)V", "i", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "sync", "h", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)I", "structure", "g", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)Ly1/y;", "getReadable$annotations", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)V", "readable", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateListKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n121#1,5:522\n126#1:528\n115#1:529\n127#1,9:531\n111#1:540\n137#1,3:549\n115#1:553\n111#1:555\n163#1,6:565\n169#1:572\n115#1:573\n170#1,9:575\n111#1:584\n179#1,6:593\n163#1,7:599\n115#1:606\n170#1,9:608\n111#1:617\n179#1,6:625\n111#1:631\n115#1:642\n111#1:644\n115#1:655\n111#1:657\n115#1:667\n2364#2,2:512\n1893#2:514\n2366#2,4:516\n2474#2:521\n2474#2:530\n2364#2,2:541\n1893#2:543\n2366#2,4:544\n2474#2:554\n2364#2,2:556\n1893#2:558\n2366#2,4:560\n2474#2:574\n2364#2,2:585\n1893#2:587\n2366#2,4:588\n2474#2:607\n2364#2,2:618\n1893#2:620\n2366#2,4:621\n2364#2,2:632\n1893#2:634\n2366#2,2:636\n2369#2:639\n2474#2:643\n2364#2,2:645\n1893#2:647\n2366#2,4:649\n2474#2:656\n2364#2,2:658\n1893#2:660\n2366#2,4:662\n2474#2:668\n33#3:515\n33#3:527\n33#3:552\n33#3:559\n33#3:571\n33#3:635\n33#3:638\n33#3:641\n33#3:648\n33#3:654\n33#3:661\n33#3:666\n25#3,5:669\n1#4:520\n1#4:548\n1#4:564\n1#4:592\n1#4:640\n1#4:653\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateListKt\n*L\n118#1:522,5\n118#1:528\n118#1:529\n118#1:531,9\n118#1:540\n118#1:549,3\n126#1:553\n135#1:555\n146#1:565,6\n146#1:572\n146#1:573\n146#1:575,9\n146#1:584\n146#1:593,6\n146#1:599,7\n146#1:606\n146#1:608,9\n146#1:617\n146#1:625,6\n151#1:631\n169#1:642\n178#1:644\n169#1:655\n178#1:657\n211#1:667\n111#1:512,2\n111#1:514\n111#1:516,4\n115#1:521\n118#1:530\n118#1:541,2\n118#1:543\n118#1:544,4\n126#1:554\n135#1:556,2\n135#1:558\n135#1:560,4\n146#1:574\n146#1:585,2\n146#1:587\n146#1:588,4\n146#1:607\n146#1:618,2\n146#1:620\n146#1:621,4\n151#1:632,2\n151#1:634\n151#1:636,2\n151#1:639\n169#1:643\n178#1:645,2\n178#1:647\n178#1:649,4\n169#1:656\n178#1:658,2\n178#1:660\n178#1:662,4\n211#1:668\n111#1:515\n118#1:527\n125#1:552\n135#1:559\n146#1:571\n151#1:635\n152#1:638\n168#1:641\n178#1:648\n168#1:654\n178#1:661\n192#1:666\n271#1:669,5\n111#1:520\n118#1:548\n135#1:564\n146#1:592\n151#1:640\n178#1:653\n*E\n"})
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Object f22879a = new Object();

    @NotNull
    public static final <T> SnapshotStateList<T> a(int i6, @NotNull Function1<? super Integer, ? extends T> function1) {
        if (i6 == 0) {
            return new SnapshotStateList<>();
        }
        q1.e.a aVarBuilder = q1.a.a().builder();
        for (int i7 = 0; i7 < i6; i7++) {
            aVarBuilder.add(function1.invoke(Integer.valueOf(i7)));
        }
        return new SnapshotStateList<>(aVarBuilder.build());
    }

    public static final <T> boolean f(@NotNull y<T> yVar, int i6, @NotNull q1.e<? extends T> eVar, boolean z5) {
        boolean z6;
        synchronized (f22879a) {
            try {
                if (yVar.k() == i6) {
                    yVar.m(eVar);
                    z6 = true;
                    if (z5) {
                        yVar.o(yVar.l() + 1);
                    }
                    yVar.n(yVar.k() + 1);
                } else {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @NotNull
    public static final <T> y<T> g(@NotNull SnapshotStateList<T> snapshotStateList) {
        b0 firstStateRecord = snapshotStateList.getFirstStateRecord();
        Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (y) androidx.compose.runtime.snapshots.j.e0((y) firstStateRecord, snapshotStateList);
    }

    public static final <T> int h(@NotNull SnapshotStateList<T> snapshotStateList) {
        b0 firstStateRecord = snapshotStateList.getFirstStateRecord();
        Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((y) androidx.compose.runtime.snapshots.j.K((y) firstStateRecord)).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void j() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final <T> boolean k(@NotNull SnapshotStateList<T> snapshotStateList, @NotNull Function1<? super List<T>, Boolean> function1) {
        int iK;
        q1.e<T> eVarJ;
        Object objInvoke;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (f22879a) {
                b0 firstStateRecord = snapshotStateList.getFirstStateRecord();
                Intrinsics.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                y yVar = (y) androidx.compose.runtime.snapshots.j.K((y) firstStateRecord);
                iK = yVar.k();
                eVarJ = yVar.j();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(eVarJ);
            q1.e.a<T> aVarBuilder = eVarJ.builder();
            objInvoke = function1.invoke(aVarBuilder);
            q1.e<T> eVarBuild = aVarBuilder.build();
            if (Intrinsics.areEqual(eVarBuild, eVarJ)) {
                break;
            }
            b0 firstStateRecord2 = snapshotStateList.getFirstStateRecord();
            Intrinsics.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            y yVar2 = (y) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.O()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = f((y) androidx.compose.runtime.snapshots.j.p0(yVar2, snapshotStateList, gVarC), iK, eVarBuild, true);
            }
            androidx.compose.runtime.snapshots.j.X(gVarC, snapshotStateList);
        } while (!zF);
        return ((Boolean) objInvoke).booleanValue();
    }

    @NotNull
    public static final <T> b0 l(@NotNull SnapshotStateList<T> snapshotStateList, @NotNull q1.e<? extends T> eVar) {
        androidx.compose.runtime.snapshots.g gVarM = androidx.compose.runtime.snapshots.j.M();
        y yVar = new y(gVarM.getSnapshotId(), eVar);
        if (!(gVarM instanceof androidx.compose.runtime.snapshots.a)) {
            yVar.h(new y(i.c(1), eVar));
        }
        return yVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(int i6, int i7) {
        if (i6 < 0 || i6 >= i7) {
            throw new IndexOutOfBoundsException("index (" + i6 + ") is out of bound of [0, " + i7 + ')');
        }
    }
}
