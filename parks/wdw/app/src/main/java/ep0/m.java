package ep0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import okio.a0;
import okio.g0;
import okio.o0;
import okio.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 @2\u00020\u0001:\u00017B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010-J\u001f\u00100\u001a\u00020/2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020/2\u0006\u0010)\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020/2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u00101J\u001f\u00106\u001a\u00020/2\u0006\u0010)\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R-\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lep0/m;", "Lokio/k;", "Ljava/lang/ClassLoader;", "classLoader", _UrlKt.FRAGMENT_ENCODE_SET, "indexEagerly", "systemFileSystem", "<init>", "(Ljava/lang/ClassLoader;ZLokio/k;)V", "Lokio/g0;", "path", "q", "(Lokio/g0;)Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "U", "(Lokio/g0;)Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "Lkotlin/Pair;", "H", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "Ljava/net/URL;", "K", "(Ljava/net/URL;)Lkotlin/Pair;", "M", "canonicalize", "dir", "list", "(Lokio/g0;)Ljava/util/List;", "listOrNull", "file", "Lokio/i;", "openReadOnly", "(Lokio/g0;)Lokio/i;", "mustCreate", "mustExist", "openReadWrite", "(Lokio/g0;ZZ)Lokio/i;", "Lokio/j;", "metadataOrNull", "(Lokio/g0;)Lokio/j;", "Lokio/q0;", "source", "(Lokio/g0;)Lokio/q0;", "Lokio/o0;", "sink", "(Lokio/g0;Z)Lokio/o0;", "appendingSink", _UrlKt.FRAGMENT_ENCODE_SET, "createDirectory", "(Lokio/g0;Z)V", "target", "atomicMove", "(Lokio/g0;Lokio/g0;)V", "delete", "createSymlink", "a", "Ljava/lang/ClassLoader;", "b", "Lokio/k;", "c", "Lkotlin/Lazy;", "E", "()Ljava/util/List;", "roots", "d", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n774#2:216\n865#2,2:217\n1563#2:219\n1634#2,3:220\n774#2:223\n865#2,2:224\n1563#2:226\n1634#2,3:227\n1617#2,9:230\n1869#2:239\n1870#2:241\n1626#2:242\n1617#2,9:243\n1869#2:252\n1870#2:254\n1626#2:255\n1#3:240\n1#3:253\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n*L\n75#1:216\n75#1:217,2\n76#1:219\n76#1:220,3\n91#1:223\n91#1:224,2\n92#1:226\n92#1:227,3\n178#1:230,9\n178#1:239\n178#1:241\n178#1:242\n179#1:243,9\n179#1:252\n179#1:254\n179#1:255\n178#1:240\n179#1:253\n*E\n"})
public final class m extends okio.k {

    @NotNull
    private static final a d = new a(null);

    @NotNull
    private static final g0 e = g0.Companion.f(g0.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ClassLoader classLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final okio.k systemFileSystem;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Lazy roots;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lep0/m$a;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Lokio/g0;", "path", _UrlKt.FRAGMENT_ENCODE_SET, "c", "(Lokio/g0;)Z", "base", "d", "(Lokio/g0;Lokio/g0;)Lokio/g0;", "ROOT", "Lokio/g0;", "b", "()Lokio/g0;", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(g0 path) {
            return !StringsKt.endsWith(path.g(), ".class", true);
        }

        @NotNull
        public final g0 b() {
            return m.e;
        }

        @NotNull
        public final g0 d(@NotNull g0 g0Var, @NotNull g0 g0Var2) {
            Intrinsics.checkNotNullParameter(g0Var, "<this>");
            Intrinsics.checkNotNullParameter(g0Var2, "base");
            return b().k(StringsKt.replace$default(StringsKt.removePrefix(g0Var.toString(), g0Var2.toString()), '\\', '/', false, 4, (Object) null));
        }

        private a() {
        }
    }

    public m(@NotNull ClassLoader classLoader, boolean z, @NotNull okio.k kVar) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(kVar, "systemFileSystem");
        this.classLoader = classLoader;
        this.systemFileSystem = kVar;
        this.roots = LazyKt.lazy(new Function0() { // from class: ep0.k
            public final Object invoke() {
                return m.F(this.a);
            }
        });
        if (z) {
            E().size();
        }
    }

    private final List<Pair<okio.k, g0>> E() {
        return (List) this.roots.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List F(m mVar) {
        return mVar.H(mVar.classLoader);
    }

    private final List<Pair<okio.k, g0>> H(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources(_UrlKt.FRAGMENT_ENCODE_SET);
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            Intrinsics.checkNotNull(url);
            Pair<okio.k, g0> pairK = K(url);
            if (pairK != null) {
                arrayList.add(pairK);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            Intrinsics.checkNotNull(url2);
            Pair<okio.k, g0> pairM = M(url2);
            if (pairM != null) {
                arrayList2.add(pairM);
            }
        }
        return CollectionsKt.plus(arrayList, arrayList2);
    }

    private final Pair<okio.k, g0> K(URL url) {
        if (Intrinsics.areEqual(url.getProtocol(), "file")) {
            return TuplesKt.to(this.systemFileSystem, g0.Companion.e(g0.INSTANCE, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    private final Pair<okio.k, g0> M(URL url) {
        int iLastIndexOf$default;
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt.startsWith$default(string, "jar:file:", false, 2, (Object) null) || (iLastIndexOf$default = StringsKt.lastIndexOf$default(string, "!", 0, false, 6, (Object) null)) == -1) {
            return null;
        }
        g0.Companion companion = g0.INSTANCE;
        String strSubstring = string.substring(4, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return TuplesKt.to(t.i(g0.Companion.e(companion, new File(URI.create(strSubstring)), false, 1, null), this.systemFileSystem, new Function1() { // from class: ep0.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(m.Q((o) obj));
            }
        }), e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "entry");
        return d.c(oVar.getCanonicalPath());
    }

    private final String U(g0 g0Var) {
        return q(g0Var).j(e).toString();
    }

    private final g0 q(g0 path) {
        return e.o(path, true);
    }

    @Override // okio.k
    @NotNull
    public o0 appendingSink(@NotNull g0 file, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.k
    public void atomicMove(@NotNull g0 source, @NotNull g0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.k
    @NotNull
    public g0 canonicalize(@NotNull g0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return q(path);
    }

    @Override // okio.k
    public void createDirectory(@NotNull g0 dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.k
    public void createSymlink(@NotNull g0 source, @NotNull g0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.k
    public void delete(@NotNull g0 path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.k
    @NotNull
    public List<g0> list(@NotNull g0 dir) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strU = U(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair<okio.k, g0> pair : E()) {
            okio.k kVar = (okio.k) pair.component1();
            g0 g0Var = (g0) pair.component2();
            try {
                List<g0> list = kVar.list(g0Var.k(strU));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (d.c((g0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(d.d((g0) it.next(), g0Var));
                }
                CollectionsKt.addAll(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt.toList(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // okio.k
    @Nullable
    public List<g0> listOrNull(@NotNull g0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strU = U(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Pair<okio.k, g0>> it = E().iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair<okio.k, g0> next = it.next();
            okio.k kVar = (okio.k) next.component1();
            g0 g0Var = (g0) next.component2();
            List<g0> listListOrNull = kVar.listOrNull(g0Var.k(strU));
            if (listListOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOrNull) {
                    if (d.c((g0) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(d.d((g0) it2.next(), g0Var));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                CollectionsKt.addAll(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return CollectionsKt.toList(linkedHashSet);
        }
        return null;
    }

    @Override // okio.k
    @Nullable
    public okio.j metadataOrNull(@NotNull g0 path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!d.c(path)) {
            return null;
        }
        String strU = U(path);
        for (Pair<okio.k, g0> pair : E()) {
            okio.j jVarMetadataOrNull = ((okio.k) pair.component1()).metadataOrNull(((g0) pair.component2()).k(strU));
            if (jVarMetadataOrNull != null) {
                return jVarMetadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.k
    @NotNull
    public okio.i openReadOnly(@NotNull g0 file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!d.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strU = U(file);
        Iterator<Pair<okio.k, g0>> it = E().iterator();
        while (it.hasNext()) {
            Pair<okio.k, g0> next = it.next();
            try {
                return ((okio.k) next.component1()).openReadOnly(((g0) next.component2()).k(strU));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // okio.k
    @NotNull
    public okio.i openReadWrite(@NotNull g0 file, boolean mustCreate, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.k
    @NotNull
    public o0 sink(@NotNull g0 file, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.k
    @NotNull
    public q0 source(@NotNull g0 file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!d.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        g0 g0Var = e;
        URL resource = this.classLoader.getResource(g0.p(g0Var, file, false, 2, null).j(g0Var).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(resource.openConnection());
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return a0.j(inputStream);
    }

    public /* synthetic */ m(ClassLoader classLoader, boolean z, okio.k kVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z, (i & 4) != 0 ? okio.k.SYSTEM : kVar);
    }
}
