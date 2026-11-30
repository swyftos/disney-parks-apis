package org.chromium.net.impl;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class f0 extends org.chromium.net.i {
    @Override // org.chromium.net.i
    /* JADX INFO: renamed from: d */
    public org.chromium.net.k.a b(String str, org.chromium.net.j0.b bVar, Executor executor) {
        return new u1(str, bVar, executor, this);
    }

    protected abstract org.chromium.net.k f(String str, org.chromium.net.j0.b bVar, Executor executor, int i, Collection<Object> collection, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5, int i3, org.chromium.net.f0.a aVar, int i4, long j, String str2, ArrayList<Map.Entry<String, String>> arrayList, org.chromium.net.h0 h0Var, Executor executor2, byte[] bArr, ByteBuffer byteBuffer, String str3);
}
