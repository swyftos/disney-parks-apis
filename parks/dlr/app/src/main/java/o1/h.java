package o1;

import a2.ComposeStackTraceFrame;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008n1.SlotWriter;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\u00020\u0010*\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017*\f\b\u0000\u0010\u0018\"\u00020\u00052\u00020\u0005¨\u0006\u0019"}, d2 = {"Ln1/d4;", "slots", "Ln1/d;", "", "applier", "", "index", "", "j", "(Ln1/d4;Ln1/d;I)V", "h", "(Ln1/d4;)I", "Ln1/b;", "anchor", "i", "(Ln1/d4;Ln1/b;Ln1/d;)I", "", "Lo1/f;", "errorContext", "writer", "f", "(Ljava/lang/Throwable;Lo1/f;Ln1/d4;Ln1/b;)Ljava/lang/Throwable;", "k", "(Lo1/f;Ln1/d4;)Lo1/f;", "IntParameter", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1151:1\n4809#2:1152\n4788#2,4:1153\n4809#2:1157\n4788#2,4:1158\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n*L\n1078#1:1152\n1078#1:1153,4\n1094#1:1157\n1094#1:1158,4\n*E\n"})
public final class h {

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"o1/h$a", "Lo1/f;", "", "currentOffset", "", "La2/c;", "e", "(Ljava/lang/Integer;)Ljava/util/List;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f20203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SlotWriter f20204b;

        a(f fVar, SlotWriter slotWriter) {
            this.f20203a = fVar;
            this.f20204b = slotWriter;
        }

        @Override // o1.f
        public List<ComposeStackTraceFrame> e(Integer currentOffset) {
            List<ComposeStackTraceFrame> listE = this.f20203a.e(null);
            int parent = this.f20204b.getParent();
            if (parent < 0) {
                return listE;
            }
            SlotWriter slotWriter = this.f20204b;
            return CollectionsKt.plus(a2.b.b(slotWriter, currentOffset, parent, Integer.valueOf(slotWriter.H0(parent))), listE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final f fVar, final SlotWriter slotWriter, final p008n1.b bVar) {
        return fVar == null ? th : a2.d.b(th, new Function0() { // from class: o1.g
            public final Object invoke() {
                return h.g(bVar, slotWriter, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(p008n1.b bVar, SlotWriter slotWriter, f fVar) {
        if (bVar != null) {
            slotWriter.U0(bVar);
        }
        List listC = a2.b.c(slotWriter, null, 0, null, 7, null);
        ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) CollectionsKt.lastOrNull(listC);
        Integer groupOffset = composeStackTraceFrame != null ? composeStackTraceFrame.getGroupOffset() : null;
        List<ComposeStackTraceFrame> listE = fVar.e(groupOffset);
        if (groupOffset != null && !listE.isEmpty()) {
            listE = CollectionsKt.plus(CollectionsKt.listOf(ComposeStackTraceFrame.b((ComposeStackTraceFrame) CollectionsKt.first(listE), null, groupOffset, 1, null)), CollectionsKt.drop(listE, 1));
        }
        return CollectionsKt.plus(listC, listE);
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
    public static final int i(SlotWriter slotWriter, p008n1.b bVar, p008n1.d<Object> dVar) {
        int iC = slotWriter.C(bVar);
        if (!(slotWriter.getCurrentGroup() < iC)) {
            w.v("Check failed");
        }
        j(slotWriter, dVar, iC);
        int iH = h(slotWriter);
        while (slotWriter.getCurrentGroup() < iC) {
            if (slotWriter.m0(iC)) {
                if (slotWriter.s0()) {
                    dVar.j(slotWriter.D0(slotWriter.getCurrentGroup()));
                    iH = 0;
                }
                slotWriter.i1();
            } else {
                iH += slotWriter.Y0();
            }
        }
        if (!(slotWriter.getCurrentGroup() == iC)) {
            w.v("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(SlotWriter slotWriter, p008n1.d<Object> dVar, int i6) {
        while (!slotWriter.o0(i6)) {
            slotWriter.Z0();
            if (slotWriter.t0(slotWriter.getParent())) {
                dVar.k();
            }
            slotWriter.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k(f fVar, SlotWriter slotWriter) {
        return new a(fVar, slotWriter);
    }
}
