package a2;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.SlotReader;
import p008n1.SlotWriter;
import p008n1.a4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u000f2#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ln1/d4;", "", "child", "", "group", "parent", "", "La2/c;", "b", "(Ln1/d4;Ljava/lang/Object;ILjava/lang/Integer;)Ljava/util/List;", "Ln1/z3;", "a", "(Ln1/z3;)Ljava/util/List;", "g", "(Ln1/z3;ILjava/lang/Object;)Ljava/util/List;", "Ln1/a4;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "filter", "La2/r;", "d", "(Ln1/a4;Lkotlin/jvm/functions/Function1;)La2/r;", "Ln1/y;", "context", "e", "(Ln1/a4;Ln1/y;)Ljava/lang/Integer;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeStackTraceBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilderKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,311:1\n159#2,7:312\n159#2,7:319\n*S KotlinDebug\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilderKt\n*L\n260#1:312,7\n282#1:319,7\n*E\n"})
public final class b {
    @NotNull
    public static final List<ComposeStackTraceFrame> a(@NotNull SlotReader z3Var) {
        if (z3Var.getClosed() || z3Var.getGroupsSize() == 0) {
            return CollectionsKt.emptyList();
        }
        v vVar = new v(z3Var);
        int iU = z3Var.getParent();
        Object objValueOf = Integer.valueOf(z3Var.y());
        while (iU >= 0) {
            vVar.f(z3Var.getTable().D(iU), objValueOf);
            objValueOf = z3Var.a(iU);
            iU = z3Var.Q(iU);
        }
        return vVar.i();
    }

    @NotNull
    public static final List<ComposeStackTraceFrame> b(@NotNull SlotWriter slotWriter, @Nullable Object obj, int i6, @Nullable Integer num) {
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

    @Nullable
    public static final ObjectLocation d(@NotNull a4 a4Var, @NotNull Function1<Object, Boolean> function1) {
        SlotReader z3VarY = a4Var.y();
        try {
            Ref.IntRef intRef = new Ref.IntRef();
            while (intRef.element < a4Var.getGroupsSize()) {
                if (z3VarY.K(intRef.element) && ((Boolean) function1.invoke(z3VarY.M(intRef.element))).booleanValue()) {
                    ObjectLocation objectLocation = new ObjectLocation(intRef.element, null);
                    z3VarY.d();
                    return objectLocation;
                }
                int iV = z3VarY.V(intRef.element);
                for (int i6 = 0; i6 < iV; i6++) {
                    if (((Boolean) function1.invoke(z3VarY.C(intRef.element, i6))).booleanValue()) {
                        ObjectLocation objectLocation2 = new ObjectLocation(intRef.element, Integer.valueOf(i6));
                        z3VarY.d();
                        return objectLocation2;
                    }
                }
                intRef.element++;
            }
            Unit unit = Unit.INSTANCE;
            z3VarY.d();
            return null;
        } catch (Throwable th) {
            z3VarY.d();
            throw th;
        }
    }

    @Nullable
    public static final Integer e(@NotNull a4 a4Var, @NotNull p008n1.y yVar) {
        SlotReader z3VarY = a4Var.y();
        try {
            return f(z3VarY, yVar, 0, z3VarY.getGroupsSize());
        } finally {
            z3VarY.d();
        }
    }

    private static final Integer f(SlotReader z3Var, p008n1.y yVar, int i6, int i7) {
        Integer numF;
        while (true) {
            if (i6 >= i7) {
                return null;
            }
            int iF = z3Var.F(i6) + i6;
            if (z3Var.G(i6) && z3Var.D(i6) == 206 && Intrinsics.areEqual(z3Var.E(i6), p008n1.w.L())) {
                Object objC = z3Var.C(i6, 0);
                n1.s.a aVar = objC instanceof n1.s.a ? (n1.s.a) objC : null;
                if (aVar != null && Intrinsics.areEqual(aVar.getRef(), yVar)) {
                    return Integer.valueOf(i6);
                }
            }
            if (z3Var.e(i6) && (numF = f(z3Var, yVar, i6 + 1, iF)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i6 = iF;
        }
    }

    @NotNull
    public static final List<ComposeStackTraceFrame> g(@NotNull SlotReader z3Var, int i6, @Nullable Object obj) {
        v vVar = new v(z3Var);
        i6 = z3Var.Q(i6);
        p008n1.b bVarA = z3Var.a(i6);
        while (i6 >= 0) {
            vVar.f(z3Var.getTable().D(i6), obj);
            if (i6 >= 0) {
                p008n1.b bVar = bVarA;
                bVarA = z3Var.a(i6);
                i6 = z3Var.Q(i6);
                obj = bVar;
            } else {
                obj = bVarA;
            }
        }
        return vVar.i();
    }
}
