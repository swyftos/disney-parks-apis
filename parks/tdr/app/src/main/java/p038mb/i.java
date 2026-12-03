package p038mb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p025ib.a;
import p028jb.f;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p032kotlin.jvm.internal.U;
import p035lb.T;
import p041nb.G;
import p041nb.J;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0011\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0014\u001a\u00020\u0002*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0018\u001a\u00020\u0015*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010 \u001a\u0004\u0018\u00010\u001d*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u0017\u0010#\u001a\u0004\u0018\u00010\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"", "value", "Lmb/C;", "a", "(Ljava/lang/String;)Lmb/C;", "Lmb/h;", "element", "", "b", "(Lmb/h;Ljava/lang/String;)Ljava/lang/Void;", "", "i", "(Lmb/C;)J", "Ljb/f;", "Ljb/f;", "h", "()Ljb/f;", "jsonUnquotedLiteralDescriptor", "g", "(Lmb/h;)Lmb/C;", "jsonPrimitive", "", "e", "(Lmb/C;)D", "double", "", "f", "(Lmb/C;)F", "float", "", "c", "(Lmb/C;)Ljava/lang/Boolean;", "booleanOrNull", "d", "(Lmb/C;)Ljava/lang/String;", "contentOrNull", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i {
    private static final f a = T.a("kotlinx.serialization.json.JsonUnquotedLiteral", a.E(U.a));

    public static final C a(String str) {
        return str == null ? x.INSTANCE : new t(str, true, null, 4, null);
    }

    private static final Void b(h hVar, String str) {
        throw new IllegalArgumentException("Element " + O.b(hVar.getClass()) + " is not a " + str);
    }

    public static final Boolean c(C c) {
        C1346t.f(c, "<this>");
        return J.d(c.getContent());
    }

    public static final String d(C c) {
        C1346t.f(c, "<this>");
        if (c instanceof x) {
            return null;
        }
        return c.getContent();
    }

    public static final double e(C c) {
        C1346t.f(c, "<this>");
        return Double.parseDouble(c.getContent());
    }

    public static final float f(C c) {
        C1346t.f(c, "<this>");
        return Float.parseFloat(c.getContent());
    }

    public static final C g(h hVar) {
        C1346t.f(hVar, "<this>");
        C c = hVar instanceof C ? (C) hVar : null;
        if (c != null) {
            return c;
        }
        b(hVar, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final f h() {
        return a;
    }

    public static final long i(C c) {
        C1346t.f(c, "<this>");
        return new G(c.getContent()).p();
    }
}
