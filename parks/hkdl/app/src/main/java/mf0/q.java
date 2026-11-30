package mf0;

import com.launchdarkly.sdk.AttributeRef;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class q {
    final boolean a;
    final int b;
    final long c;
    final i d;
    final n e;
    final int f;
    final URI g;
    final long h;
    final boolean i;
    final boolean j;
    final List<AttributeRef> k;
    final boolean l;

    public q(boolean z, int i, k kVar, long j, i iVar, n nVar, int i2, URI uri, long j2, boolean z2, boolean z3, Collection<AttributeRef> collection, boolean z4) {
        this.a = z;
        this.b = i < 0 ? 1 : i;
        this.c = j;
        this.d = iVar;
        this.e = nVar;
        this.f = i2 < 0 ? 5 : i2;
        this.g = uri;
        this.h = j2;
        this.i = z2;
        this.j = z3;
        this.k = collection == null ? Collections.EMPTY_LIST : new ArrayList<>(collection);
        this.l = z4;
    }
}
