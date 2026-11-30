package ob;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p001nb.NetworkRequest;
import p001nb.NetworkResponse;
import rb.Options;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lob/a;", "Lnb/b;", "<init>", "()V", "Lnb/q;", "cacheResponse", "Lnb/o;", "networkRequest", "Lrb/q;", "options", "Lnb/b$b;", "b", "(Lnb/q;Lnb/o;Lrb/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkResponse", "Lnb/b$c;", "a", "(Lnb/q;Lnb/o;Lnb/q;Lrb/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-network-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements p001nb.b {
    @Override // p001nb.b
    public Object a(NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, Options options, Continuation<? super p001nb.b.WriteResult> continuation) {
        return (networkResponse2.getCode() != 304 || networkResponse == null) ? new p001nb.b.WriteResult(networkResponse2) : new p001nb.b.WriteResult(NetworkResponse.b(networkResponse2, 0, 0L, 0L, e.d(networkResponse.getHeaders(), networkResponse2.getHeaders()), null, null, 39, null));
    }

    @Override // p001nb.b
    public Object b(NetworkResponse networkResponse, NetworkRequest networkRequest, Options options, Continuation<? super p001nb.b.ReadResult> continuation) {
        return new p001nb.b.ReadResult(networkResponse);
    }
}
