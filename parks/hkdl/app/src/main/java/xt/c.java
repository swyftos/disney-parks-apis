package xt;

import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wt.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004B+\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lxt/c;", "Lwt/b;", "S", "T", "Lwt/i;", "Ljavax/inject/Provider;", "mapAvailableProvider", "mapUnavailableProvider", "Lwt/j;", "mapStatus", "<init>", "(Ljavax/inject/Provider;Ljavax/inject/Provider;Lwt/j;)V", "a", "()Lwt/b;", "Ljavax/inject/Provider;", "Lwt/j;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c<S extends wt.b, T extends wt.b> implements wt.i {
    private final Provider<S> mapAvailableProvider;
    private final wt.j mapStatus;
    private final Provider<T> mapUnavailableProvider;

    public c(Provider<S> provider, Provider<T> provider2, wt.j jVar) {
        Intrinsics.checkNotNullParameter(provider, "mapAvailableProvider");
        Intrinsics.checkNotNullParameter(provider2, "mapUnavailableProvider");
        Intrinsics.checkNotNullParameter(jVar, "mapStatus");
        this.mapAvailableProvider = provider;
        this.mapUnavailableProvider = provider2;
        this.mapStatus = jVar;
    }

    @Override // wt.i
    public wt.b a() {
        if (this.mapStatus.a()) {
            Object obj = this.mapAvailableProvider.get();
            Intrinsics.checkNotNull(obj);
            return (wt.b) obj;
        }
        Object obj2 = this.mapUnavailableProvider.get();
        Intrinsics.checkNotNull(obj2);
        return (wt.b) obj2;
    }
}
