package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iq4 implements mo2 {
    public final /* synthetic */ cl a;

    public iq4(cl clVar) {
        this.a = clVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        this.a.r = Integer.valueOf(iIntValue);
    }
}
