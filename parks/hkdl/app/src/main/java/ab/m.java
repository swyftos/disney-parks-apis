package ab;

import kotlin.Metadata;
import rb.ImageRequest;
import rb.Options;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"T", "Lab/l;", "Lab/l$c;", "key", "c", "(Lab/l;Lab/l$c;)Ljava/lang/Object;", "Lrb/f;", "a", "(Lrb/f;Lab/l$c;)Ljava/lang/Object;", "Lrb/q;", "b", "(Lrb/q;Lab/l$c;)Ljava/lang/Object;", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class m {
    public static final <T> T a(ImageRequest imageRequest, Extras.c<T> cVar) {
        T t = (T) imageRequest.getExtras().c(cVar);
        if (t != null) {
            return t;
        }
        T t2 = (T) imageRequest.getDefaults().getExtras().c(cVar);
        return t2 == null ? cVar.a() : t2;
    }

    public static final <T> T b(Options options, Extras.c<T> cVar) {
        T t = (T) options.getExtras().c(cVar);
        return t == null ? cVar.a() : t;
    }

    public static final <T> T c(Extras extras, Extras.c<T> cVar) {
        T t = (T) extras.c(cVar);
        return t == null ? cVar.a() : t;
    }
}
