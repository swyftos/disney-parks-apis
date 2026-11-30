package gb;

import ab.h0;
import ab.s;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.g0;
import rb.Options;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\f\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lgb/g;", "Lgb/j;", "Lab/h0;", "uri", "Lrb/q;", "options", "<init>", "(Lab/h0;Lrb/q;)V", "Lgb/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lab/h0;", "b", "Lrb/q;", "c", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataUriFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataUriFetcher.kt\ncoil3/fetch/DataUriFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class g implements j {
    private static final a c = new a(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final h0 uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Options options;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lgb/g$a;", "", "<init>", "()V", "", "BASE64_TAG", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lgb/g$b;", "Lgb/j$a;", "Lab/h0;", "<init>", "()V", "data", "Lrb/q;", "options", "Lab/s;", "imageLoader", "Lgb/j;", "b", "(Lab/h0;Lrb/q;Lab/s;)Lgb/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements j.a<h0> {
        @Override // gb.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(h0 data, Options options, s imageLoader) {
            if (Intrinsics.areEqual(data.getScheme(), "data")) {
                return new g(data, options);
            }
            return null;
        }
    }

    public g(h0 h0Var, Options options) {
        this.uri = h0Var;
        this.options = options;
    }

    @Override // gb.j
    public Object a(Continuation<? super i> continuation) {
        int iIndexOf$default = StringsKt.indexOf$default(this.uri.getData(), ";base64,", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalStateException(("invalid data uri: " + this.uri).toString());
        }
        int iIndexOf$default2 = StringsKt.indexOf$default(this.uri.getData(), ':', 0, false, 6, (Object) null);
        if (iIndexOf$default2 == -1) {
            throw new IllegalStateException(("invalid data uri: " + this.uri).toString());
        }
        String strSubstring = this.uri.getData().substring(iIndexOf$default2 + 1, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bArrDecode$default = Base64.decode$default(Base64.Default, this.uri.getData(), iIndexOf$default + 8, 0, 4, (Object) null);
        okio.e eVar = new okio.e();
        eVar.J0(bArrDecode$default);
        return new SourceFetchResult(g0.c(eVar, this.options.getFileSystem(), null, 4, null), strSubstring, okio.f.MEMORY);
    }
}
