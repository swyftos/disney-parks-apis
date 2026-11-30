package ae;

import android.app.Activity;
import android.app.Application;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.k0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pd.r;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lae/d;", "Lpd/r;", "<init>", "()V", "Landroid/app/Application;", "b", "()Landroid/app/Application;", "Landroid/app/Activity;", "c", "()Landroid/app/Activity;", "", "cacheName", "key", "Ljava/io/InputStream;", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/InputStream;", "uri", "", "a", "(Ljava/lang/String;)Z", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d implements r {
    @Override // pd.r
    public boolean a(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return k0.f().j().a(uri);
    }

    @Override // pd.r
    @Nullable
    public Application b() {
        return k0.f().a().b();
    }

    @Override // pd.r
    @Nullable
    public Activity c() {
        return k0.f().a().c();
    }

    @Override // pd.r
    @Nullable
    public InputStream d(@NotNull String cacheName, @NotNull String key) {
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        Intrinsics.checkNotNullParameter(key, "key");
        md.c cVar = k0.f().b().get(cacheName, key);
        if (cVar != null) {
            return cVar.getData();
        }
        return null;
    }
}
