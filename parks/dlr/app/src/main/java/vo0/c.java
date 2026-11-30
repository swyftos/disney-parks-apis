package vo0;

import gp0.g;
import hp0.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lvo0/c;", "Luo0/a;", "", "useSafeLinks", "absolutizeAnchorLinks", "makeHttpsAutoLinks", "<init>", "(ZZZ)V", "Lap0/c;", "c", "()Lap0/c;", "e", "Z", "Lbp0/f;", "f", "Lbp0/f;", "b", "()Lbp0/f;", "markerProcessorFactory", "Lgp0/g;", "g", "Lgp0/g;", "a", "()Lgp0/g;", "sequentialParserManager", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class c extends uo0.a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean makeHttpsAutoLinks;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final bp0.f markerProcessorFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final g sequentialParserManager;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"vo0/c$a", "Lgp0/g;", "", "Lgp0/f;", "a", "()Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a extends g {
        a() {
        }

        @Override // gp0.g
        public List<gp0.f> a() {
            return CollectionsKt.listOf(new gp0.f[]{new hp0.a(CollectionsKt.listOf(new qo0.a[]{qo0.e.J, e.GFM_AUTOLINK})), new hp0.b(), new hp0.g(), new hp0.d(), new hp0.e(), new h(), new gp0.b(new hp0.c(), new f())});
        }
    }

    public /* synthetic */ c(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    @Override // to0.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public g getSequentialParserManager() {
        return this.sequentialParserManager;
    }

    @Override // to0.a
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public bp0.f getMarkerProcessorFactory() {
        return this.markerProcessorFactory;
    }

    @Override // to0.a
    @NotNull
    public ap0.c c() {
        return new ap0.c(new wo0.a());
    }

    public c(boolean z, boolean z2, boolean z3) {
        super(z, z2);
        this.makeHttpsAutoLinks = z3;
        this.markerProcessorFactory = d.a.a;
        this.sequentialParserManager = new a();
    }
}
