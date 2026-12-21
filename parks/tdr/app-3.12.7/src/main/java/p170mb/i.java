package p170mb;

import p117ib.a;
import p130jb.f;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p144kotlin.jvm.internal.U;
import p157lb.T;
import p182nb.G;
import p182nb.J;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0011\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0014\u001a\u00020\u0002*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0018\u001a\u00020\u0015*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010 \u001a\u0004\u0018\u00010\u001d*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u0017\u0010#\u001a\u0004\u0018\u00010\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"", "value", "Lmb/C;", "a", "(Ljava/lang/String;)Lmb/C;", "Lmb/h;", "element", "", "b", "(Lmb/h;Ljava/lang/String;)Ljava/lang/Void;", "", "i", "(Lmb/C;)J", "Ljb/f;", "Ljb/f;", "h", "()Ljb/f;", "jsonUnquotedLiteralDescriptor", "g", "(Lmb/h;)Lmb/C;", "jsonPrimitive", "", "e", "(Lmb/C;)D", "double", "", "f", "(Lmb/C;)F", "float", "", "c", "(Lmb/C;)Ljava/lang/Boolean;", "booleanOrNull", "d", "(Lmb/C;)Ljava/lang/String;", "contentOrNull", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f48039a = T.a("kotlinx.serialization.json.JsonUnquotedLiteral", a.E(U.f47262a));

    public static final C a(String str) {
        return str == null ? x.INSTANCE : new t(str, true, null, 4, null);
    }

    private static final Void b(h hVar, String str) {
        throw new IllegalArgumentException("Element " + O.b(hVar.getClass()) + " is not a " + str);
    }

    public static final Boolean c(C c10) {
        C4448t.f(c10, "<this>");
        return J.d(c10.getContent());
    }

    public static final String d(C c10) {
        C4448t.f(c10, "<this>");
        if (c10 instanceof x) {
            return null;
        }
        return c10.getContent();
    }

    public static final double e(C c10) {
        C4448t.f(c10, "<this>");
        return Double.parseDouble(c10.getContent());
    }

    public static final float f(C c10) {
        C4448t.f(c10, "<this>");
        return Float.parseFloat(c10.getContent());
    }

    public static final C g(h hVar) {
        C4448t.f(hVar, "<this>");
        C c10 = hVar instanceof C ? (C) hVar : null;
        if (c10 != null) {
            return c10;
        }
        b(hVar, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final f h() {
        return f48039a;
    }

    public static final long i(C c10) {
        C4448t.f(c10, "<this>");
        return new G(c10.getContent()).p();
    }
}
