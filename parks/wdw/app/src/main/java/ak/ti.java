package ak;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nGestureEventViewMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureEventViewMapper.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/gesture/GestureEventViewMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1855#2,2:39\n288#2,2:41\n*S KotlinDebug\n*F\n+ 1 GestureEventViewMapper.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/gesture/GestureEventViewMapper\n*L\n19#1:39,2\n25#1:41,2\n*E\n"})
public final class ti {
    public static void a(@NotNull ArrayList arrayList, @NotNull yi.c cVar) {
        Object next;
        Intrinsics.checkNotNullParameter(arrayList, "gestureEvents");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        LinkedList<yi.c> linkedListF = cVar.f(gi.l);
        if (CollectionsKt.any(linkedListF)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ih ihVar = (ih) it.next();
                int i = ihVar.d;
                int i2 = ihVar.e;
                Iterator<T> it2 = linkedListF.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    yi.c cVar2 = (yi.c) next;
                    int posX = cVar2.getPosX();
                    int posY = cVar2.getPosY();
                    int width = cVar2.getWidth();
                    int height = cVar2.getHeight();
                    if (i >= posX && i < posX + width && i2 >= posY && i2 < posY + height) {
                        break;
                    }
                }
                ihVar.c = (yi.c) next;
            }
        }
    }
}
