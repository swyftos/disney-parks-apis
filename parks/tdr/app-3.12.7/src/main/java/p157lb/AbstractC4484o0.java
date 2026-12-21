package p157lb;

import p130jb.f;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Llb/o0;", "Llb/Z0;", "", "<init>", "()V", "Ljb/f;", "", "index", "h0", "(Ljb/f;I)Ljava/lang/String;", "nestedName", "i0", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "g0", "parentName", "childName", "f0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "j0", "()Ljava/lang/String;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4484o0 extends Z0<String> {
    protected abstract String f0(String parentName, String childName);

    protected String g0(f descriptor, int index) {
        C4448t.f(descriptor, "descriptor");
        return descriptor.e(index);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z0
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final String a0(f fVar, int i10) {
        C4448t.f(fVar, "<this>");
        return i0(g0(fVar, i10));
    }

    protected final String i0(String nestedName) {
        C4448t.f(nestedName, "nestedName");
        String strZ = Z();
        if (strZ == null) {
            strZ = "";
        }
        return f0(strZ, nestedName);
    }

    protected final String j0() {
        return b0().isEmpty() ? "$" : C4423q.v0(b0(), ".", "$.", null, 0, null, null, 60, null);
    }
}
