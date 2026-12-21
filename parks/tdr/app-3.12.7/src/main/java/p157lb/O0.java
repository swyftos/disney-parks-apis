package p157lb;

import Qa.d;
import Ua.s;
import java.util.Map;
import p104hb.b;
import p130jb.e;
import p130jb.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\"\b\b\u0000\u0010\u000b*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"(\u0010\u0012\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"", "serialName", "Ljb/e;", "kind", "Ljb/f;", "a", "(Ljava/lang/String;Ljb/e;)Ljb/f;", "Lza/G;", "c", "(Ljava/lang/String;)V", "", "T", "LQa/d;", "Lhb/b;", "b", "(LQa/d;)Lhb/b;", "", "Ljava/util/Map;", "BUILTIN_SERIALIZERS", "kotlinx-serialization-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<d<?>, b<?>> f47529a = A0.i();

    public static final f a(String serialName, e kind) {
        C4448t.f(serialName, "serialName");
        C4448t.f(kind, "kind");
        c(serialName);
        return new PrimitiveDescriptor(serialName, kind);
    }

    public static final <T> b<T> b(d<T> dVar) {
        C4448t.f(dVar, "<this>");
        return (b) f47529a.get(dVar);
    }

    public static final void c(String serialName) {
        C4448t.f(serialName, "serialName");
        for (b<?> bVar : f47529a.values()) {
            if (C4448t.a(serialName, bVar.getDescriptor().getSerialName())) {
                throw new IllegalArgumentException(s.j("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + serialName + " there already exists " + O.b(bVar.getClass()).getSimpleName() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
