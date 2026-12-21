package com.braze.triggers.utils;

import com.braze.triggers.actions.g;
import com.braze.triggers.utils.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f24966b = new Comparator() { // from class: g3.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b.a((com.braze.triggers.actions.a) obj, (com.braze.triggers.actions.a) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PriorityQueue f24967a;

    public b(ArrayList fallbackActions) {
        C4448t.f(fallbackActions, "fallbackActions");
        PriorityQueue priorityQueue = new PriorityQueue(12, f24966b);
        this.f24967a = priorityQueue;
        priorityQueue.addAll(fallbackActions);
    }

    public static final int a(com.braze.triggers.actions.a actionA, com.braze.triggers.actions.a actionB) {
        C4448t.f(actionA, "actionA");
        C4448t.f(actionB, "actionB");
        g gVar = (g) actionA;
        int i10 = gVar.f24877b.f24903c;
        g gVar2 = (g) actionB;
        int i11 = gVar2.f24877b.f24903c;
        if (i10 > i11) {
            return -1;
        }
        if (i10 < i11) {
            return 1;
        }
        return gVar.f24876a.compareTo(gVar2.f24876a);
    }
}
