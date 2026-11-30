package com.braze.triggers.utils;

import com.braze.triggers.actions.g;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public static final Comparator b = new Comparator() { // from class: bg.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return com.braze.triggers.utils.b.a((com.braze.triggers.actions.a) obj, (com.braze.triggers.actions.a) obj2);
        }
    };
    public final PriorityQueue a;

    public b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "fallbackActions");
        PriorityQueue priorityQueue = new PriorityQueue(12, b);
        this.a = priorityQueue;
        priorityQueue.addAll(arrayList);
    }

    public static final int a(com.braze.triggers.actions.a aVar, com.braze.triggers.actions.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "actionA");
        Intrinsics.checkNotNullParameter(aVar2, "actionB");
        g gVar = (g) aVar;
        int i = gVar.b.c;
        g gVar2 = (g) aVar2;
        int i2 = gVar2.b.c;
        if (i > i2) {
            return -1;
        }
        if (i < i2) {
            return 1;
        }
        return gVar.a.compareTo(gVar2.a);
    }
}
