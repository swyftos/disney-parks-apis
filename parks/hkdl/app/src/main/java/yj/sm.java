package yj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nMutationDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1#2:153\n2624#3,3:154\n*S KotlinDebug\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector\n*L\n142#1:154,3\n*E\n"})
public final class sm {
    public wi.c a;
    public boolean b;

    public final synchronized ArrayList a(wi.c cVar, long j) {
        ArrayList arrayList;
        try {
            Intrinsics.checkNotNullParameter(cVar, "currentTreeLight");
            wi.c cVar2 = this.a;
            ArrayList arrayList2 = new ArrayList();
            if (cVar2 == null) {
                arrayList2.add(new en(j, -1L, -1, cVar));
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                b(cVar2, cVar, j, arrayList);
            }
            wi.c cVar3 = this.a;
            this.a = cVar;
            if (cVar3 != null) {
                wi.c.INSTANCE.d(cVar3);
            }
            this.b = false;
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final void b(wi.c cVar, wi.c cVar2, long j, ArrayList arrayList) {
        if (cVar.getRecordingId() != cVar2.getRecordingId() || this.b) {
            arrayList.add(new e(j, cVar.getRecordingId()));
            arrayList.add(new en(j, cVar2.getParentId(), cVar2.getIndexInParent(), cVar2));
            return;
        }
        if (wi.c.INSTANCE.b(cVar, cVar2)) {
            arrayList.add(new n(j, cVar2.getRecordingId(), cVar2));
        }
        List<wi.c> listH = cVar2.h();
        List<wi.c> listH2 = cVar.h();
        for (wi.c cVar3 : listH) {
            if (!(listH2 instanceof Collection) || !listH2.isEmpty()) {
                Iterator<T> it = listH2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((wi.c) it.next()).getRecordingId() != cVar3.getRecordingId());
            }
            arrayList.add(new en(j, cVar3.getParentId(), cVar3.getIndexInParent(), cVar3));
        }
        for (wi.c cVar4 : listH2) {
            Iterator<wi.c> it2 = listH.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList.add(new e(j, cVar4.getRecordingId()));
                    break;
                }
                wi.c next = it2.next();
                if (cVar4.getRecordingId() == next.getRecordingId()) {
                    b(cVar4, next, j, arrayList);
                    break;
                }
            }
        }
    }
}
