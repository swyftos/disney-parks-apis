package aw;

import a20.f;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y20.t;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Law/a;", "La20/f;", "Ly20/t;", "environment", "<init>", "(Ly20/t;)V", "Ly20/t;", "", "b", "()Ljava/lang/String;", "mobileKey", "", "c", "()Z", "isDebugBuild", "a", "anonymousContextKey", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements f {
    private final t environment;

    @Inject
    public a(t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "environment");
        this.environment = tVar;
    }

    public String a() {
        return "hkdl-ld-pilot-anonymous";
    }

    public String b() {
        String strO = this.environment.o();
        Intrinsics.checkNotNullExpressionValue(strO, "getLaunchDarklyMobileKey(...)");
        return strO;
    }

    public boolean c() {
        return false;
    }
}
