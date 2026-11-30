package uo0;

import bp0.f;
import gp0.g;
import hp0.c;
import hp0.d;
import hp0.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import qo0.e;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Luo0/a;", "Lto0/a;", "", "useSafeLinks", "absolutizeAnchorLinks", "<init>", "(ZZ)V", "a", "Z", "getUseSafeLinks", "()Z", "b", "getAbsolutizeAnchorLinks", "Lbp0/f;", "c", "Lbp0/f;", "getMarkerProcessorFactory", "()Lbp0/f;", "markerProcessorFactory", "Lgp0/g;", "d", "Lgp0/g;", "getSequentialParserManager", "()Lgp0/g;", "sequentialParserManager", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class a implements to0.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean useSafeLinks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean absolutizeAnchorLinks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final f markerProcessorFactory = b.a.a;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final g sequentialParserManager = new C0091a();

    /* JADX INFO: renamed from: uo0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"uo0/a$a", "Lgp0/g;", "", "Lgp0/f;", "a", "()Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class C0091a extends g {
        C0091a() {
        }

        @Override // gp0.g
        public List<gp0.f> a() {
            return CollectionsKt.listOf(new gp0.f[]{new hp0.a(CollectionsKt.listOf(e.J)), new hp0.b(), new d(), new hp0.e(), new h(), new gp0.b(new c())});
        }
    }

    public a(boolean z, boolean z2) {
        this.useSafeLinks = z;
        this.absolutizeAnchorLinks = z2;
    }
}
