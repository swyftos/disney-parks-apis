package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d61 implements b31 {
    public final /* synthetic */ boolean a;

    public d61(boolean z) {
        this.a = z;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        return ((Boolean) obj).booleanValue() != this.a;
    }
}
