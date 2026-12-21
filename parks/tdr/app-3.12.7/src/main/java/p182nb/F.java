package p182nb;

import java.util.Set;
import p117ib.a;
import p130jb.f;
import p144kotlin.Metadata;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p170mb.i;
import p337za.B;
import p337za.E;
import p337za.x;
import p337za.z;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0018\u0010\t\u001a\u00020\u0005*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0007¨\u0006\n"}, d2 = {"", "Ljb/f;", "a", "Ljava/util/Set;", "unsignedNumberDescriptors", "", "b", "(Ljb/f;)Z", "isUnsignedNumber", "isUnquotedLiteral", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<f> f49127a = U.g(a.G(z.INSTANCE).getDescriptor(), a.H(B.INSTANCE).getDescriptor(), a.F(x.INSTANCE).getDescriptor(), a.I(E.INSTANCE).getDescriptor());

    public static final boolean a(f fVar) {
        C4448t.f(fVar, "<this>");
        return fVar.getIsInline() && C4448t.a(fVar, i.h());
    }

    public static final boolean b(f fVar) {
        C4448t.f(fVar, "<this>");
        return fVar.getIsInline() && f49127a.contains(fVar);
    }
}
