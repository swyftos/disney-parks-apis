package o40;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Ljava/lang/Throwable;)Ljava/lang/Exception;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final Exception a(Throwable th) {
        Exception exc = th instanceof Exception ? (Exception) th : null;
        return exc == null ? new Exception(th) : exc;
    }
}
