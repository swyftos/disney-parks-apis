package p008k1;

import androidx.collection.a1;
import androidx.collection.f1;
import androidx.collection.g1;
import androidx.collection.q0;
import androidx.collection.t0;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.d;
import androidx.compose.runtime.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00000\u000b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lk1/j1;", "", "Landroidx/compose/runtime/t;", "slotTable", "<init>", "(Landroidx/compose/runtime/t;)V", "Lk1/c;", "applier", "Landroidx/collection/a1;", "Lk1/k1;", "references", "Landroidx/collection/f1;", "e", "(Lk1/c;Landroidx/collection/a1;)Landroidx/collection/f1;", "a", "Landroidx/compose/runtime/t;", "f", "()Landroidx/compose/runtime/t;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/MovableContentState\n+ 2 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 5 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,5012:1\n29#2,8:5013\n37#2:5027\n287#3,6:5021\n287#3,6:5034\n919#4,2:5028\n175#5,4:5030\n180#5,3:5041\n1#6:5040\n4788#7,4:5044\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/MovableContentState\n*L\n423#1:5013,8\n423#1:5027\n423#1:5021,6\n446#1:5034,6\n423#1:5028,2\n427#1:5030,4\n427#1:5041,3\n427#1:5040\n443#1:5044,4\n*E\n"})
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t slotTable;

    public j1(t tVar) {
        this.slotTable = tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer b(j1 j1Var, k1 k1Var) {
        return Integer.valueOf(j1Var.slotTable.d(k1Var.getAnchor()));
    }

    private static final void c(SlotWriter slotWriter, int i6) {
        while (slotWriter.getParent() >= 0 && slotWriter.getCurrentGroupEnd() <= i6) {
            slotWriter.Z0();
            slotWriter.R();
        }
    }

    private static final void d(SlotWriter slotWriter, int i6) {
        c(slotWriter, i6);
        while (slotWriter.getCurrentGroup() != i6 && !slotWriter.r0()) {
            if (i6 < d.I(slotWriter)) {
                slotWriter.i1();
            } else {
                slotWriter.Y0();
            }
        }
        if (!(slotWriter.getCurrentGroup() == i6)) {
            d.v("Unexpected slot table structure");
        }
        slotWriter.i1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final f1<k1, j1> e(c<?> applier, a1<k1> references) {
        Object[] objArr = references.content;
        int i6 = references._size;
        Object[] objArr2 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z6 = false;
        int i9 = 0;
        while (true) {
            boolean z7 = true;
            char c7 = 1;
            if (i9 >= i6) {
                break;
            }
            if (!this.slotTable.B(((k1) objArr[i9]).getAnchor())) {
                q0 q0Var = new q0(objArr2 == true ? 1 : 0, c7 == true ? 1 : 0, null);
                Object[] objArr3 = references.content;
                int i10 = references._size;
                for (int i11 = i7; i11 < i10; i11++) {
                    Object obj = objArr3[i11];
                    if (this.slotTable.B(((k1) obj).getAnchor())) {
                        q0Var.n(obj);
                    }
                }
                references = q0Var;
                break;
            }
            i9++;
        }
        a1 a1VarD = a.d(references, new Function1() { // from class: k1.i1
            public final Object invoke(Object obj2) {
                return j1.b(this.f19078a, (k1) obj2);
            }
        });
        if (a1VarD.g()) {
            return g1.a();
        }
        t0 t0VarC = g1.c();
        SlotWriter slotWriterA = this.slotTable.A();
        try {
            Object[] objArr4 = a1VarD.content;
            int i12 = a1VarD._size;
            for (int i13 = i8; i13 < i12; i13++) {
                k1 k1Var = (k1) objArr4[i13];
                int iC = slotWriterA.C(k1Var.getAnchor());
                int iH0 = slotWriterA.H0(iC);
                c(slotWriterA, iH0);
                d(slotWriterA, iH0);
                slotWriterA.A(iC - slotWriterA.getCurrentGroup());
                t0VarC.x(k1Var, d.A(k1Var.getComposition(), k1Var, slotWriterA, applier));
            }
            c(slotWriterA, Integer.MAX_VALUE);
            Unit unit = Unit.INSTANCE;
            return t0VarC;
        } finally {
            slotWriterA.J(z6);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final t getSlotTable() {
        return this.slotTable;
    }
}
