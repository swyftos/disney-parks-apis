package p275v0;

import Ka.l;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0011B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lv0/n;", "T", "Lv0/D;", "Lv0/z;", "serializer", "Lkotlin/Function1;", "Ljava/io/File;", "Lv0/s;", "coordinatorProducer", "Lkotlin/Function0;", "produceFile", "<init>", "(Lv0/z;LKa/l;LKa/a;)V", "Lv0/E;", "a", "()Lv0/E;", "Lv0/z;", "b", "LKa/l;", "c", "LKa/a;", "d", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class n<T> implements D<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<String> f57022e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f57023f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z<T> serializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<File, s> coordinatorProducer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<File> produceFile;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ljava/io/File;", "it", "Lv0/s;", "a", "(Ljava/io/File;)Lv0/s;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    public static final class a extends AbstractC4450v implements l<File, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f57027a = new a();

        a() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke(File it) {
            C4448t.f(it, "it");
            return u.a(it);
        }
    }

    /* JADX INFO: renamed from: v0.n$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lv0/n$b;", "", "<init>", "()V", "", "", "activeFiles", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Set<String> a() {
            return n.f57022e;
        }

        public final Object b() {
            return n.f57023f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FileStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lza/G;", "a", "()V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class c extends AbstractC4450v implements Ka.a<G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f57028a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.f57028a = file;
        }

        public final void a() {
            Companion companion = n.INSTANCE;
            Object objB = companion.b();
            File file = this.f57028a;
            synchronized (objB) {
                companion.a().remove(file.getAbsolutePath());
                G g10 = G.f62060a;
            }
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() {
            a();
            return G.f62060a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(z<T> serializer, l<? super File, ? extends s> coordinatorProducer, Ka.a<? extends File> produceFile) {
        C4448t.f(serializer, "serializer");
        C4448t.f(coordinatorProducer, "coordinatorProducer");
        C4448t.f(produceFile, "produceFile");
        this.serializer = serializer;
        this.coordinatorProducer = coordinatorProducer;
        this.produceFile = produceFile;
    }

    @Override // p275v0.D
    public E<T> a() throws IOException {
        File file = this.produceFile.invoke().getCanonicalFile();
        synchronized (f57023f) {
            String path = file.getAbsolutePath();
            Set<String> set = f57022e;
            if (set.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            C4448t.e(path, "path");
            set.add(path);
        }
        C4448t.e(file, "file");
        return new o(file, this.serializer, this.coordinatorProducer.invoke(file), new c(file));
    }

    public /* synthetic */ n(z zVar, l lVar, Ka.a aVar, int i10, C4440k c4440k) {
        this(zVar, (i10 & 2) != 0 ? a.f57027a : lVar, aVar);
    }
}
