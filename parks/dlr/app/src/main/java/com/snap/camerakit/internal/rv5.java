package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rv5 {
    public static final Comparator h = new Comparator() { // from class: com.snap.camerakit.internal.pv5
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return rv5.a((nl5) obj, (nl5) obj2);
        }
    };
    public static final Comparator i = new Comparator() { // from class: com.snap.camerakit.internal.qv5
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((nl5) obj).c, ((nl5) obj2).c);
        }
    };
    public final int a;
    public int e;
    public int f;
    public int g;
    public final nl5[] c = new nl5[5];
    public final ArrayList b = new ArrayList();
    public int d = -1;

    public rv5(int i2) {
        this.a = i2;
    }

    public static /* synthetic */ int a(nl5 nl5Var, nl5 nl5Var2) {
        return nl5Var.a - nl5Var2.a;
    }
}
