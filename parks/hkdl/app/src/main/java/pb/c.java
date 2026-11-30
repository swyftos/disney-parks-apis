package pb;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import p001nb.i;
import p001nb.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnb/m$a;", "f", "()Lnb/m$a;", "Lokhttp3/Call$Factory;", "callFactory", "g", "(Lokhttp3/Call$Factory;)Lnb/m$a;", "Lnb/i;", "e", "(Lokhttp3/Call$Factory;)Lnb/i;", "coil-network-okhttp"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "OkHttpNetworkFetcher")
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final i c() {
        return e(new OkHttpClient());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i d(Call.Factory factory) {
        return e(factory);
    }

    public static final i e(Call.Factory factory) {
        return okhttp3.a.b(okhttp3.a.c(factory));
    }

    @JvmName(name = "factory")
    public static final m.a f() {
        return new m.a(new Function0() { // from class: pb.b
            public final Object invoke() {
                return c.c();
            }
        }, null, null, 6, null);
    }

    @JvmName(name = "factory")
    public static final m.a g(final Call.Factory factory) {
        return new m.a(new Function0() { // from class: pb.a
            public final Object invoke() {
                return c.d(factory);
            }
        }, null, null, 6, null);
    }
}
