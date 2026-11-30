package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ff1 extends wi0 {
    public final /* synthetic */ tl4 e;
    public final /* synthetic */ gb0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff1(String str, tl4 tl4Var, gb0 gb0Var) {
        super(str, true);
        this.e = tl4Var;
        this.f = gb0Var;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        try {
            this.e.a.a(this.f);
            return -1L;
        } catch (IOException e) {
            u21 u21Var = u21.a;
            u21 u21Var2 = u21.a;
            String str = "Http2Connection.Listener failure for " + this.e.c;
            u21Var2.getClass();
            u21.d(str, 4, e);
            try {
                this.f.d(ql2.PROTOCOL_ERROR, e);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
