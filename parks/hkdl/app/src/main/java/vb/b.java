package vb;

import ab.n;
import ab.v;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import rb.ErrorResult;
import rb.SuccessResult;
import rb.l;
import sb.f;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\rB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lvb/b;", "Lvb/d;", "Lvb/e;", "target", "Lrb/l;", "result", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(Lvb/e;Lrb/l;IZ)V", "", "a", "()V", "Lvb/e;", "b", "Lrb/l;", "c", "I", "()I", "d", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfadeTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadeTransition.kt\ncoil3/transition/CrossfadeTransition\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e target;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l result;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int durationMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean preferExactIntrinsicSize;

    @JvmOverloads
    public b(e eVar, l lVar, int i, boolean z) {
        this.target = eVar;
        this.result = lVar;
        this.durationMillis = i;
        this.preferExactIntrinsicSize = z;
        if (i <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // vb.d
    public void a() throws NoWhenBranchMatchedException {
        Drawable drawableB = this.target.b();
        n image = this.result.getImage();
        Drawable drawableA = image != null ? v.a(image, this.target.getView().getResources()) : null;
        f scale = this.result.getRequest().getScale();
        int i = this.durationMillis;
        l lVar = this.result;
        vb.a aVar = new vb.a(drawableB, drawableA, scale, i, ((lVar instanceof SuccessResult) && ((SuccessResult) lVar).getIsPlaceholderCached()) ? false : true, this.preferExactIntrinsicSize);
        l lVar2 = this.result;
        if (lVar2 instanceof SuccessResult) {
            this.target.c(v.c(aVar));
        } else {
            if (!(lVar2 instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            this.target.d(v.c(aVar));
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPreferExactIntrinsicSize() {
        return this.preferExactIntrinsicSize;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lvb/b$a;", "Lvb/d$a;", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(IZ)V", "Lvb/e;", "target", "Lrb/l;", "result", "Lvb/d;", "a", "(Lvb/e;Lrb/l;)Lvb/d;", "c", "I", "getDurationMillis", "()I", "d", "Z", "getPreferExactIntrinsicSize", "()Z", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCrossfadeTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadeTransition.kt\ncoil3/transition/CrossfadeTransition$Factory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
    public static final class a implements d.a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int durationMillis;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final boolean preferExactIntrinsicSize;

        @JvmOverloads
        public a(int i, boolean z) {
            this.durationMillis = i;
            this.preferExactIntrinsicSize = z;
            if (i <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        @Override // vb.d.a
        public d a(e target, l result) {
            if ((result instanceof SuccessResult) && ((SuccessResult) result).getDataSource() != okio.f.MEMORY_CACHE) {
                return new b(target, result, this.durationMillis, this.preferExactIntrinsicSize);
            }
            return d.a.b.a(target, result);
        }

        public /* synthetic */ a(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 200 : i, (i2 & 2) != 0 ? false : z);
        }
    }
}
