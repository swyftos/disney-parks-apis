package x1;

import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u000f2#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/v;", "", "child", "", "group", "parent", "", "Lx1/c;", "b", "(Landroidx/compose/runtime/v;Ljava/lang/Object;ILjava/lang/Integer;)Ljava/util/List;", "Landroidx/compose/runtime/s;", "a", "(Landroidx/compose/runtime/s;)Ljava/util/List;", "g", "(Landroidx/compose/runtime/s;ILjava/lang/Object;)Ljava/util/List;", "Landroidx/compose/runtime/t;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "filter", "Lx1/r;", "d", "(Landroidx/compose/runtime/t;Lkotlin/jvm/functions/Function1;)Lx1/r;", "Lk1/t;", "context", "e", "(Landroidx/compose/runtime/t;Lk1/t;)Ljava/lang/Integer;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeStackTraceBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilderKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,311:1\n159#2,7:312\n159#2,7:319\n*S KotlinDebug\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilderKt\n*L\n260#1:312,7\n282#1:319,7\n*E\n"})
public final class b {
    public static final List<ComposeStackTraceFrame> a(SlotReader sVar) {
        if (sVar.getClosed() || sVar.getGroupsSize() == 0) {
            return CollectionsKt.emptyList();
        }
        v vVar = new v(sVar);
        int iU = sVar.getParent();
        Object objValueOf = Integer.valueOf(sVar.y());
        while (iU >= 0) {
            vVar.f(sVar.getTable().E(iU), objValueOf);
            objValueOf = sVar.a(iU);
            iU = sVar.Q(iU);
        }
        return vVar.i();
    }

    public static final List<ComposeStackTraceFrame> b(SlotWriter slotWriter, Object obj, int i6, Integer num) {
        int iH0;
        if (slotWriter.getClosed() || slotWriter.e0() == 0) {
            return CollectionsKt.emptyList();
        }
        z zVar = new z(slotWriter);
        if (num != null) {
            iH0 = num.intValue();
        } else {
            iH0 = slotWriter.getParent() < 0 ? slotWriter.H0(i6) : slotWriter.getParent();
        }
        if (obj == null) {
            obj = Integer.valueOf(slotWriter.l0(i6));
        }
        while (i6 >= 0) {
            zVar.f(slotWriter.g1(i6), obj);
            obj = slotWriter.B(i6);
            if (iH0 >= 0) {
                int i7 = iH0;
                iH0 = slotWriter.H0(iH0);
                i6 = i7;
            } else {
                i6 = iH0;
            }
        }
        return zVar.i();
    }

    public static /* synthetic */ List c(SlotWriter slotWriter, Object obj, int i6, Integer num, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            obj = null;
        }
        if ((i7 & 2) != 0) {
            i6 = slotWriter.getCurrentGroup();
        }
        if ((i7 & 4) != 0) {
            num = null;
        }
        return b(slotWriter, obj, i6, num);
    }

    public static final ObjectLocation d(androidx.compose.runtime.t tVar, Function1<Object, Boolean> function1) {
        SlotReader sVarZ = tVar.z();
        try {
            Ref.IntRef intRef = new Ref.IntRef();
            while (intRef.element < tVar.getGroupsSize()) {
                if (sVarZ.K(intRef.element) && ((Boolean) function1.invoke(sVarZ.M(intRef.element))).booleanValue()) {
                    ObjectLocation objectLocation = new ObjectLocation(intRef.element, null);
                    sVarZ.d();
                    return objectLocation;
                }
                int iV = sVarZ.V(intRef.element);
                for (int i6 = 0; i6 < iV; i6++) {
                    if (((Boolean) function1.invoke(sVarZ.C(intRef.element, i6))).booleanValue()) {
                        ObjectLocation objectLocation2 = new ObjectLocation(intRef.element, Integer.valueOf(i6));
                        sVarZ.d();
                        return objectLocation2;
                    }
                }
                intRef.element++;
            }
            Unit unit = Unit.INSTANCE;
            sVarZ.d();
            return null;
        } catch (Throwable th) {
            sVarZ.d();
            throw th;
        }
    }

    public static final Integer e(androidx.compose.runtime.t tVar, p008k1.t tVar2) {
        SlotReader sVarZ = tVar.z();
        try {
            return f(sVarZ, tVar2, 0, sVarZ.getGroupsSize());
        } finally {
            sVarZ.d();
        }
    }

    private static final Integer f(SlotReader sVar, p008k1.t tVar, int i6, int i7) {
        Integer numF;
        while (true) {
            if (i6 >= i7) {
                return null;
            }
            int iF = sVar.F(i6) + i6;
            if (sVar.G(i6) && sVar.D(i6) == 206 && Intrinsics.areEqual(sVar.E(i6), androidx.compose.runtime.d.L())) {
                Object objC = sVar.C(i6, 0);
                androidx.compose.runtime.b.a aVar = objC instanceof androidx.compose.runtime.b.a ? (androidx.compose.runtime.b.a) objC : null;
                if (aVar != null && Intrinsics.areEqual(aVar.getRef(), tVar)) {
                    return Integer.valueOf(i6);
                }
            }
            if (sVar.e(i6) && (numF = f(sVar, tVar, i6 + 1, iF)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i6 = iF;
        }
    }

    public static final List<ComposeStackTraceFrame> g(SlotReader sVar, int i6, Object obj) {
        v vVar = new v(sVar);
        i6 = sVar.Q(i6);
        p008k1.b bVarA = sVar.a(i6);
        while (i6 >= 0) {
            vVar.f(sVar.getTable().E(i6), obj);
            if (i6 >= 0) {
                p008k1.b bVar = bVarA;
                bVarA = sVar.a(i6);
                i6 = sVar.Q(i6);
                obj = bVar;
            } else {
                obj = bVarA;
            }
        }
        return vVar.i();
    }
}
