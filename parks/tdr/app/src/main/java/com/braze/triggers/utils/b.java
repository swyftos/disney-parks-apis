package com.braze.triggers.utils;

import com.braze.triggers.actions.g;
import com.braze.triggers.utils.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f15488b = new Comparator() { // from class: h3.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b.a((com.braze.triggers.actions.a) obj, (com.braze.triggers.actions.a) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PriorityQueue f15489a;

    public b(ArrayList arrayList) {
        t.f(arrayList, "fallbackActions");
        PriorityQueue priorityQueue = new PriorityQueue(12, f15488b);
        this.f15489a = priorityQueue;
        priorityQueue.addAll(arrayList);
    }

    public static final int a(com.braze.triggers.actions.a aVar, com.braze.triggers.actions.a aVar2) {
        t.f(aVar, "actionA");
        t.f(aVar2, "actionB");
        g gVar = (g) aVar;
        int i5 = gVar.f15399b.f15425c;
        g gVar2 = (g) aVar2;
        int i6 = gVar2.f15399b.f15425c;
        if (i5 > i6) {
            return -1;
        }
        if (i5 < i6) {
            return 1;
        }
        return gVar.f15398a.compareTo(gVar2.f15398a);
    }
}
