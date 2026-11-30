package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f91 extends rc1 {
    public final Collection f;

    public f91(ik3 ik3Var, Collection collection) {
        super(ik3Var);
        this.f = collection;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        if (this.e != 0) {
            this.a.a((Object) null);
            return;
        }
        try {
            Objects.requireNonNull(obj, "The keySelector returned a null key");
            if (this.f.add(obj)) {
                this.a.a(obj);
            }
        } catch (Throwable th) {
            lc4.a(th);
            this.b.c();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.rc1, com.snap.camerakit.internal.t83
    public final void clear() {
        this.f.clear();
        super.clear();
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        Object objPoll;
        do {
            objPoll = this.c.poll();
            if (objPoll == null) {
                break;
            }
        } while (!this.f.add(objPoll));
        return objPoll;
    }

    @Override // com.snap.camerakit.internal.rc1, com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
            return;
        }
        this.d = true;
        this.f.clear();
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.rc1, com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.f.clear();
        this.a.a();
    }
}
