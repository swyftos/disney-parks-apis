package ab;

import Ka.l;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import p123z0.e;
import za.G;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0011B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lw0/n;", "T", "Lw0/D;", "Lw0/z;", "serializer", "Lkotlin/Function1;", "Ljava/io/File;", "Lw0/s;", "coordinatorProducer", "Lkotlin/Function0;", "produceFile", "<init>", "(Lw0/z;LKa/l;LKa/a;)V", "Lw0/E;", "a", "()Lw0/E;", "Lw0/z;", "b", "LKa/l;", "c", "LKa/a;", "d", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class n<T> implements D<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<String> f20792e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f20793f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z<T> serializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<File, s> coordinatorProducer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<File> produceFile;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ljava/io/File;", "it", "Lw0/s;", "a", "(Ljava/io/File;)Lw0/s;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    public static final class a extends v implements l<File, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20797a = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke(File file) {
            t.f(file, "it");
            return u.a(file);
        }
    }

    /* JADX INFO: renamed from: w0.n$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lw0/n$b;", "", "<init>", "()V", "", "", "activeFiles", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final Set<String> a() {
            return n.f20792e;
        }

        public final Object b() {
            return n.f20793f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lza/G;", "a", "()V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class c extends v implements Ka.a<G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f20798a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.f20798a = file;
        }

        public final void a() {
            Companion companion = n.INSTANCE;
            Object objB = companion.b();
            File file = this.f20798a;
            synchronized (objB) {
                companion.a().remove(file.getAbsolutePath());
                G g5 = G.a;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return G.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(z<T> zVar, l<? super File, ? extends s> lVar, Ka.a<? extends File> aVar) {
        t.f(zVar, "serializer");
        t.f(lVar, "coordinatorProducer");
        t.f(aVar, "produceFile");
        this.serializer = zVar;
        this.coordinatorProducer = lVar;
        this.produceFile = aVar;
    }

    @Override // ab.D
    public E<T> a() throws IOException {
        File canonicalFile = ((File) this.produceFile.invoke()).getCanonicalFile();
        synchronized (f20793f) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set<String> set = f20792e;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            t.e(absolutePath, "path");
            set.add(absolutePath);
        }
        t.e(canonicalFile, "file");
        return new o(canonicalFile, this.serializer, (s) this.coordinatorProducer.invoke(canonicalFile), new c(canonicalFile));
    }

    public /* synthetic */ n(z zVar, l lVar, Ka.a aVar, int i5, k kVar) {
        this(zVar, (i5 & 2) != 0 ? a.f20797a : lVar, aVar);
    }
}
