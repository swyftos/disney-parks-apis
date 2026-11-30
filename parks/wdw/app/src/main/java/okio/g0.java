package okio;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u000b\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$R\u0013\u0010'\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00101\u001a\u0004\u0018\u00010.8G¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b2\u0010$R\u0011\u00105\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b4\u0010!R\u0013\u00107\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b6\u0010&¨\u00069"}, d2 = {"Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "Lokio/g;", "bytes", "<init>", "(Lokio/g;)V", _UrlKt.FRAGMENT_ENCODE_SET, "child", "k", "(Ljava/lang/String;)Lokio/g0;", "n", "(Lokio/g0;)Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "normalize", "o", "(Lokio/g0;Z)Lokio/g0;", "other", "j", "Ljava/io/File;", "toFile", "()Ljava/io/File;", "Ljava/nio/file/Path;", "q", "()Ljava/nio/file/Path;", _UrlKt.FRAGMENT_ENCODE_SET, "a", "(Lokio/g0;)I", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lokio/g;", "d", "()Lokio/g;", "e", "()Lokio/g0;", "root", _UrlKt.FRAGMENT_ENCODE_SET, "f", "()Ljava/util/List;", "segmentsBytes", "isAbsolute", "()Z", _UrlKt.FRAGMENT_ENCODE_SET, "r", "()Ljava/lang/Character;", "volumeLetter", "h", "nameBytes", "g", "name", "i", "parent", "b", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/Path\n+ 2 Path.kt\nokio/internal/-Path\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n39#2,3:133\n47#2,28:136\n53#2,22:168\n106#2:190\n111#2:191\n116#2,6:192\n133#2,5:198\n143#2:203\n148#2,25:204\n188#2:229\n193#2,11:230\n198#2,6:241\n193#2,11:247\n198#2,6:258\n222#2,41:264\n267#2:305\n281#2:306\n286#2:307\n291#2:308\n296#2:309\n1563#3:164\n1634#3,3:165\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/Path\n*L\n44#1:133,3\n47#1:136,28\n50#1:168,22\n53#1:190\n56#1:191\n60#1:192,6\n64#1:198,5\n68#1:203\n72#1:204,25\n75#1:229\n78#1:230,11\n81#1:241,6\n87#1:247,11\n90#1:258,6\n95#1:264,41\n97#1:305\n104#1:306\n106#1:307\n108#1:308\n110#1:309\n47#1:164\n47#1:165,3\n*E\n"})
public final class g0 implements Comparable<g0> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final String c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g bytes;

    /* JADX INFO: renamed from: okio.g0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokio/g0$a;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "normalize", "Lokio/g0;", "c", "(Ljava/lang/String;Z)Lokio/g0;", "Ljava/io/File;", "b", "(Ljava/io/File;Z)Lokio/g0;", "Ljava/nio/file/Path;", "d", "(Ljava/nio/file/Path;Z)Lokio/g0;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g0 e(Companion companion, File file, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.b(file, z);
        }

        public static /* synthetic */ g0 f(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.c(str, z);
        }

        public static /* synthetic */ g0 g(Companion companion, Path path, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.d(path, z);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final g0 a(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            return e(this, file, false, 1, null);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final g0 b(@NotNull File file, boolean z) {
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return c(string, z);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final g0 c(@NotNull String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return ep0.e.k(str, z);
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        @JvmOverloads
        public final g0 d(@NotNull Path path, boolean z) {
            Intrinsics.checkNotNullParameter(path, "<this>");
            return c(path.toString(), z);
        }

        private Companion() {
        }
    }

    static {
        String str = File.separator;
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        c = str;
    }

    public g0(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "bytes");
        this.bytes = gVar;
    }

    @JvmStatic
    @JvmName(name = "get")
    @NotNull
    @JvmOverloads
    public static final g0 c(@NotNull File file) {
        return INSTANCE.a(file);
    }

    public static /* synthetic */ g0 p(g0 g0Var, g0 g0Var2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return g0Var.o(g0Var2, z);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull g0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return getBytes().compareTo(other.getBytes());
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final g getBytes() {
        return this.bytes;
    }

    @Nullable
    public final g0 e() {
        int iO = ep0.e.o(this);
        if (iO == -1) {
            return null;
        }
        return new g0(getBytes().H(0, iO));
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof g0) && Intrinsics.areEqual(((g0) other).getBytes(), getBytes());
    }

    @NotNull
    public final List<g> f() {
        ArrayList arrayList = new ArrayList();
        int iO = ep0.e.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < getBytes().size() && getBytes().h(iO) == 92) {
            iO++;
        }
        int size = getBytes().size();
        int i = iO;
        while (iO < size) {
            if (getBytes().h(iO) == 47 || getBytes().h(iO) == 92) {
                arrayList.add(getBytes().H(i, iO));
                i = iO + 1;
            }
            iO++;
        }
        if (i < getBytes().size()) {
            arrayList.add(getBytes().H(i, getBytes().size()));
        }
        return arrayList;
    }

    @JvmName(name = "name")
    @NotNull
    public final String g() {
        return h().L();
    }

    @JvmName(name = "nameBytes")
    @NotNull
    public final g h() {
        int iL = ep0.e.l(this);
        if (iL != -1) {
            return g.I(getBytes(), iL + 1, 0, 2, null);
        }
        return (r() == null || getBytes().size() != 2) ? getBytes() : g.e;
    }

    public int hashCode() {
        return getBytes().hashCode();
    }

    @JvmName(name = "parent")
    @Nullable
    public final g0 i() {
        if (Intrinsics.areEqual(getBytes(), ep0.e.d) || Intrinsics.areEqual(getBytes(), ep0.e.a) || Intrinsics.areEqual(getBytes(), ep0.e.b) || ep0.e.n(this)) {
            return null;
        }
        int iL = ep0.e.l(this);
        if (iL == 2 && r() != null) {
            if (getBytes().size() == 3) {
                return null;
            }
            return new g0(g.I(getBytes(), 0, 3, 1, null));
        }
        if (iL == 1 && getBytes().F(ep0.e.b)) {
            return null;
        }
        if (iL != -1 || r() == null) {
            if (iL == -1) {
                return new g0(ep0.e.d);
            }
            return iL == 0 ? new g0(g.I(getBytes(), 0, 1, 1, null)) : new g0(g.I(getBytes(), 0, iL, 1, null));
        }
        if (getBytes().size() == 2) {
            return null;
        }
        return new g0(g.I(getBytes(), 0, 2, 1, null));
    }

    public final boolean isAbsolute() {
        return ep0.e.o(this) != -1;
    }

    @NotNull
    public final g0 j(@NotNull g0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(e(), other.e())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<g> listF = f();
        List<g> listF2 = other.f();
        int iMin = Math.min(listF.size(), listF2.size());
        int i = 0;
        while (i < iMin && Intrinsics.areEqual(listF.get(i), listF2.get(i))) {
            i++;
        }
        if (i == iMin && getBytes().size() == other.getBytes().size()) {
            return Companion.f(INSTANCE, ".", false, 1, null);
        }
        if (listF2.subList(i, listF2.size()).indexOf(ep0.e.e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.areEqual(other.getBytes(), ep0.e.d)) {
            return this;
        }
        e eVar = new e();
        g gVarM = ep0.e.m(other);
        if (gVarM == null && (gVarM = ep0.e.m(this)) == null) {
            gVarM = ep0.e.s(c);
        }
        int size = listF2.size();
        for (int i2 = i; i2 < size; i2++) {
            eVar.t0(ep0.e.e);
            eVar.t0(gVarM);
        }
        int size2 = listF.size();
        while (i < size2) {
            eVar.t0(listF.get(i));
            eVar.t0(gVarM);
            i++;
        }
        return ep0.e.q(eVar, false);
    }

    @JvmName(name = "resolve")
    @NotNull
    public final g0 k(@NotNull String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return ep0.e.j(this, ep0.e.q(new e().a1(child), false), false);
    }

    @JvmName(name = "resolve")
    @NotNull
    public final g0 n(@NotNull g0 child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return ep0.e.j(this, child, false);
    }

    @NotNull
    public final g0 o(@NotNull g0 child, boolean normalize) {
        Intrinsics.checkNotNullParameter(child, "child");
        return ep0.e.j(this, child, normalize);
    }

    @NotNull
    public final Path q() {
        Path path = Paths.get(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    @JvmName(name = "volumeLetter")
    @Nullable
    public final Character r() {
        if (g.r(getBytes(), ep0.e.a, 0, 2, null) != -1 || getBytes().size() < 2 || getBytes().h(1) != 58) {
            return null;
        }
        char cH = (char) getBytes().h(0);
        if (('a' > cH || cH >= '{') && ('A' > cH || cH >= '[')) {
            return null;
        }
        return Character.valueOf(cH);
    }

    @NotNull
    public final File toFile() {
        return new File(toString());
    }

    @NotNull
    public String toString() {
        return getBytes().L();
    }
}
