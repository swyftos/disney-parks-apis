package l1;

import androidx.compose.runtime.SlotWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import x1.ComposeStackTraceFrame;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\u00020\u0010*\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017*\f\b\u0000\u0010\u0018\"\u00020\u00052\u00020\u0005¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/v;", "slots", "Lk1/c;", "", "applier", "", "index", "", "j", "(Landroidx/compose/runtime/v;Lk1/c;I)V", "h", "(Landroidx/compose/runtime/v;)I", "Lk1/b;", "anchor", "i", "(Landroidx/compose/runtime/v;Lk1/b;Lk1/c;)I", "", "Ll1/f;", "errorContext", "writer", "f", "(Ljava/lang/Throwable;Ll1/f;Landroidx/compose/runtime/v;Lk1/b;)Ljava/lang/Throwable;", "k", "(Ll1/f;Landroidx/compose/runtime/v;)Ll1/f;", "IntParameter", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1151:1\n4809#2:1152\n4788#2,4:1153\n4809#2:1157\n4788#2,4:1158\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n*L\n1078#1:1152\n1078#1:1153,4\n1094#1:1157\n1094#1:1158,4\n*E\n"})
public final class h {

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"l1/h$a", "Ll1/f;", "", "currentOffset", "", "Lx1/c;", "d", "(Ljava/lang/Integer;)Ljava/util/List;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f19581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SlotWriter f19582b;

        a(f fVar, SlotWriter slotWriter) {
            this.f19581a = fVar;
            this.f19582b = slotWriter;
        }

        @Override // l1.f
        public List<ComposeStackTraceFrame> d(Integer currentOffset) {
            List<ComposeStackTraceFrame> listD = this.f19581a.d(null);
            int parent = this.f19582b.getParent();
            if (parent < 0) {
                return listD;
            }
            SlotWriter slotWriter = this.f19582b;
            return CollectionsKt.plus(x1.b.b(slotWriter, currentOffset, parent, Integer.valueOf(slotWriter.H0(parent))), listD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final f fVar, final SlotWriter slotWriter, final p008k1.b bVar) {
        return fVar == null ? th : x1.d.b(th, new Function0() { // from class: l1.g
            public final Object invoke() {
                return h.g(bVar, slotWriter, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(p008k1.b bVar, SlotWriter slotWriter, f fVar) {
        if (bVar != null) {
            slotWriter.U0(bVar);
        }
        List listC = x1.b.c(slotWriter, null, 0, null, 7, null);
        ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) CollectionsKt.lastOrNull(listC);
        Integer groupOffset = composeStackTraceFrame != null ? composeStackTraceFrame.getGroupOffset() : null;
        List<ComposeStackTraceFrame> listD = fVar.d(groupOffset);
        if (groupOffset != null && !listD.isEmpty()) {
            listD = CollectionsKt.plus(CollectionsKt.listOf(ComposeStackTraceFrame.b((ComposeStackTraceFrame) CollectionsKt.first(listD), null, groupOffset, 1, null)), CollectionsKt.drop(listD, 1));
        }
        return CollectionsKt.plus(listC, listD);
    }

    private static final int h(SlotWriter slotWriter) {
        int currentGroup = slotWriter.getCurrentGroup();
        int parent = slotWriter.getParent();
        while (parent >= 0 && !slotWriter.t0(parent)) {
            parent = slotWriter.H0(parent);
        }
        int iK0 = parent + 1;
        int iF0 = 0;
        while (iK0 < currentGroup) {
            if (slotWriter.n0(currentGroup, iK0)) {
                if (slotWriter.t0(iK0)) {
                    iF0 = 0;
                }
                iK0++;
            } else {
                iF0 += slotWriter.t0(iK0) ? 1 : slotWriter.F0(iK0);
                iK0 += slotWriter.k0(iK0);
            }
        }
        return iF0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(SlotWriter slotWriter, p008k1.b bVar, p008k1.c<Object> cVar) {
        int iC = slotWriter.C(bVar);
        if (!(slotWriter.getCurrentGroup() < iC)) {
            androidx.compose.runtime.d.v("Check failed");
        }
        j(slotWriter, cVar, iC);
        int iH = h(slotWriter);
        while (slotWriter.getCurrentGroup() < iC) {
            if (slotWriter.m0(iC)) {
                if (slotWriter.s0()) {
                    cVar.j(slotWriter.D0(slotWriter.getCurrentGroup()));
                    iH = 0;
                }
                slotWriter.i1();
            } else {
                iH += slotWriter.Y0();
            }
        }
        if (!(slotWriter.getCurrentGroup() == iC)) {
            androidx.compose.runtime.d.v("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(SlotWriter slotWriter, p008k1.c<Object> cVar, int i6) {
        while (!slotWriter.o0(i6)) {
            slotWriter.Z0();
            if (slotWriter.t0(slotWriter.getParent())) {
                cVar.k();
            }
            slotWriter.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k(f fVar, SlotWriter slotWriter) {
        return new a(fVar, slotWriter);
    }
}
