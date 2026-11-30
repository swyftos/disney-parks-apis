package ak;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nMutationDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1#2:153\n2624#3,3:154\n*S KotlinDebug\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector\n*L\n142#1:154,3\n*E\n"})
public final class sm {

    @Nullable
    public yi.c a;
    public boolean b;

    @NotNull
    public final synchronized ArrayList a(@NotNull yi.c cVar, long j) {
        ArrayList arrayList;
        try {
            Intrinsics.checkNotNullParameter(cVar, "currentTreeLight");
            yi.c cVar2 = this.a;
            ArrayList arrayList2 = new ArrayList();
            if (cVar2 == null) {
                arrayList2.add(new en(j, -1L, -1, cVar));
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                b(cVar2, cVar, j, arrayList);
            }
            yi.c cVar3 = this.a;
            this.a = cVar;
            if (cVar3 != null) {
                yi.c.INSTANCE.d(cVar3);
            }
            this.b = false;
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final void b(yi.c cVar, yi.c cVar2, long j, ArrayList arrayList) {
        if (cVar.getRecordingId() != cVar2.getRecordingId() || this.b) {
            arrayList.add(new e(j, cVar.getRecordingId()));
            arrayList.add(new en(j, cVar2.getParentId(), cVar2.getIndexInParent(), cVar2));
            return;
        }
        if (yi.c.INSTANCE.b(cVar, cVar2)) {
            arrayList.add(new n(j, cVar2.getRecordingId(), cVar2));
        }
        List<yi.c> listH = cVar2.h();
        List<yi.c> listH2 = cVar.h();
        for (yi.c cVar3 : listH) {
            if (!(listH2 instanceof Collection) || !listH2.isEmpty()) {
                Iterator<T> it = listH2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((yi.c) it.next()).getRecordingId() != cVar3.getRecordingId());
            }
            arrayList.add(new en(j, cVar3.getParentId(), cVar3.getIndexInParent(), cVar3));
        }
        for (yi.c cVar4 : listH2) {
            Iterator<yi.c> it2 = listH.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList.add(new e(j, cVar4.getRecordingId()));
                    break;
                }
                yi.c next = it2.next();
                if (cVar4.getRecordingId() == next.getRecordingId()) {
                    b(cVar4, next, j, arrayList);
                    break;
                }
            }
        }
    }
}
