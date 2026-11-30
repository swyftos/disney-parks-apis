package com.snap.camerakit.internal;

import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ys5 extends cj5 implements ListIterator {
    public final /* synthetic */ z26 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(z26 z26Var) {
        super(z26Var);
        this.d = z26Var;
    }

    public final ListIterator a() {
        this.c.d();
        if (this.c.b == this.b) {
            return (ListIterator) this.a;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean zIsEmpty = this.d.isEmpty();
        a().add(obj);
        z26 z26Var = this.d;
        z26Var.f.e++;
        if (zIsEmpty) {
            z26Var.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return a().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return a().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return a().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(z26 z26Var, int i) {
        super(z26Var, ((List) z26Var.b).listIterator(i));
        this.d = z26Var;
    }
}
