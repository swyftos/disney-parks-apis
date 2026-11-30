package ep0;

import java.io.EOFException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import okio.g0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0015\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b\"\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001b\"\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001b\"\u0018\u0010&\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0003\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "o", "(Lokio/g0;)I", _UrlKt.FRAGMENT_ENCODE_SET, "n", "(Lokio/g0;)Z", "child", "normalize", "j", "(Lokio/g0;Lokio/g0;Z)Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "k", "(Ljava/lang/String;Z)Lokio/g0;", "Lokio/e;", "q", "(Lokio/e;Z)Lokio/g0;", "Lokio/g;", "s", "(Ljava/lang/String;)Lokio/g;", _UrlKt.FRAGMENT_ENCODE_SET, "r", "(B)Lokio/g;", "slash", "p", "(Lokio/e;Lokio/g;)Z", "a", "Lokio/g;", "SLASH", "b", "BACKSLASH", "c", "ANY_SLASH", "d", "DOT", "e", "DOT_DOT", "l", "indexOfLastSlash", "m", "(Lokio/g0;)Lokio/g;", "okio"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "-Path")
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/internal/-Path\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n53#1,22:406\n203#1:432\n203#1:433\n1563#2:428\n1634#2,3:429\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/internal/-Path\n*L\n47#1:406,22\n193#1:432\n198#1:433\n47#1:428\n47#1:429,3\n*E\n"})
public final class e {

    @NotNull
    private static final okio.g a;

    @NotNull
    private static final okio.g b;

    @NotNull
    private static final okio.g c;

    @NotNull
    private static final okio.g d;

    @NotNull
    private static final okio.g e;

    static {
        okio.g.Companion companion = okio.g.INSTANCE;
        a = companion.d("/");
        b = companion.d("\\");
        c = companion.d("/\\");
        d = companion.d(".");
        e = companion.d("..");
    }

    @NotNull
    public static final g0 j(@NotNull g0 g0Var, @NotNull g0 g0Var2, boolean z) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(g0Var2, "child");
        if (g0Var2.isAbsolute() || g0Var2.r() != null) {
            return g0Var2;
        }
        okio.g gVarM = m(g0Var);
        if (gVarM == null && (gVarM = m(g0Var2)) == null) {
            gVarM = s(g0.c);
        }
        okio.e eVar = new okio.e();
        eVar.t0(g0Var.getBytes());
        if (eVar.getSize() > 0) {
            eVar.t0(gVarM);
        }
        eVar.t0(g0Var2.getBytes());
        return q(eVar, z);
    }

    @NotNull
    public static final g0 k(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return q(new okio.e().a1(str), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(g0 g0Var) {
        int iW = okio.g.w(g0Var.getBytes(), a, 0, 2, null);
        return iW != -1 ? iW : okio.g.w(g0Var.getBytes(), b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final okio.g m(g0 g0Var) {
        okio.g gVarD = g0Var.getBytes();
        okio.g gVar = a;
        if (okio.g.r(gVarD, gVar, 0, 2, null) != -1) {
            return gVar;
        }
        okio.g gVarD2 = g0Var.getBytes();
        okio.g gVar2 = b;
        if (okio.g.r(gVarD2, gVar2, 0, 2, null) != -1) {
            return gVar2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(g0 g0Var) {
        return g0Var.getBytes().g(e) && (g0Var.getBytes().size() == 2 || g0Var.getBytes().z(g0Var.getBytes().size() + (-3), a, 0, 1) || g0Var.getBytes().z(g0Var.getBytes().size() + (-3), b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(g0 g0Var) {
        if (g0Var.getBytes().size() == 0) {
            return -1;
        }
        if (g0Var.getBytes().h(0) == 47) {
            return 1;
        }
        if (g0Var.getBytes().h(0) == 92) {
            if (g0Var.getBytes().size() <= 2 || g0Var.getBytes().h(1) != 92) {
                return 1;
            }
            int iP = g0Var.getBytes().p(b, 2);
            return iP == -1 ? g0Var.getBytes().size() : iP;
        }
        if (g0Var.getBytes().size() > 2 && g0Var.getBytes().h(1) == 58 && g0Var.getBytes().h(2) == 92) {
            char cH = (char) g0Var.getBytes().h(0);
            if ('a' <= cH && cH < '{') {
                return 3;
            }
            if ('A' <= cH && cH < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean p(okio.e eVar, okio.g gVar) {
        if (!Intrinsics.areEqual(gVar, b) || eVar.getSize() < 2 || eVar.U(1L) != 58) {
            return false;
        }
        char cU = (char) eVar.U(0L);
        if ('a' > cU || cU >= '{') {
            return 'A' <= cU && cU < '[';
        }
        return true;
    }

    @NotNull
    public static final g0 q(@NotNull okio.e eVar, boolean z) throws EOFException {
        okio.g gVar;
        okio.g gVarO;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        okio.e eVar2 = new okio.e();
        okio.g gVarR = null;
        int i = 0;
        while (true) {
            if (!eVar.B(0L, a)) {
                gVar = b;
                if (!eVar.B(0L, gVar)) {
                    break;
                }
            }
            byte b2 = eVar.readByte();
            if (gVarR == null) {
                gVarR = r(b2);
            }
            i++;
        }
        boolean z2 = i >= 2 && Intrinsics.areEqual(gVarR, gVar);
        if (z2) {
            Intrinsics.checkNotNull(gVarR);
            eVar2.t0(gVarR);
            eVar2.t0(gVarR);
        } else if (i > 0) {
            Intrinsics.checkNotNull(gVarR);
            eVar2.t0(gVarR);
        } else {
            long jY = eVar.y(c);
            if (gVarR == null) {
                gVarR = jY == -1 ? s(g0.c) : r(eVar.U(jY));
            }
            if (p(eVar, gVarR)) {
                if (jY == 2) {
                    eVar2.write(eVar, 3L);
                } else {
                    eVar2.write(eVar, 2L);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        boolean z3 = eVar2.getSize() > 0;
        ArrayList arrayList = new ArrayList();
        while (!eVar.x1()) {
            long jY2 = eVar.y(c);
            if (jY2 == -1) {
                gVarO = eVar.k0();
            } else {
                gVarO = eVar.O(jY2);
                eVar.readByte();
            }
            okio.g gVar2 = e;
            if (Intrinsics.areEqual(gVarO, gVar2)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || Intrinsics.areEqual(CollectionsKt.last(arrayList), gVar2)))) {
                        arrayList.add(gVarO);
                    } else if (!z2 || arrayList.size() != 1) {
                        CollectionsKt.removeLastOrNull(arrayList);
                    }
                }
            } else if (!Intrinsics.areEqual(gVarO, d) && !Intrinsics.areEqual(gVarO, okio.g.e)) {
                arrayList.add(gVarO);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                eVar2.t0(gVarR);
            }
            eVar2.t0((okio.g) arrayList.get(i2));
        }
        if (eVar2.getSize() == 0) {
            eVar2.t0(d);
        }
        return new g0(eVar2.k0());
    }

    private static final okio.g r(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final okio.g s(String str) {
        if (Intrinsics.areEqual(str, "/")) {
            return a;
        }
        if (Intrinsics.areEqual(str, "\\")) {
            return b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
