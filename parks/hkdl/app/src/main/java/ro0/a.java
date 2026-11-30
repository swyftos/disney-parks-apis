package ro0;

import dp0.g;
import ep0.c;
import ep0.d;
import ep0.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import no0.e;
import yo0.f;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lro0/a;", "Lqo0/a;", "", "useSafeLinks", "absolutizeAnchorLinks", "<init>", "(ZZ)V", "a", "Z", "getUseSafeLinks", "()Z", "b", "getAbsolutizeAnchorLinks", "Lyo0/f;", "c", "Lyo0/f;", "getMarkerProcessorFactory", "()Lyo0/f;", "markerProcessorFactory", "Ldp0/g;", "d", "Ldp0/g;", "getSequentialParserManager", "()Ldp0/g;", "sequentialParserManager", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class a implements qo0.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean useSafeLinks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean absolutizeAnchorLinks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f markerProcessorFactory = b.a.a;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final g sequentialParserManager = new C0099a();

    /* JADX INFO: renamed from: ro0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ro0/a$a", "Ldp0/g;", "", "Ldp0/f;", "a", "()Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class C0099a extends g {
        C0099a() {
        }

        @Override // dp0.g
        public List<dp0.f> a() {
            return CollectionsKt.listOf((Object[]) new dp0.f[]{new ep0.a(CollectionsKt.listOf(e.J)), new ep0.b(), new d(), new ep0.e(), new h(), new dp0.b(new c())});
        }
    }

    public a(boolean z, boolean z2) {
        this.useSafeLinks = z;
        this.absolutizeAnchorLinks = z2;
    }
}
