package l9;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ll9/j;", "Lk9/d$c;", "<init>", "()V", "Lk9/d$b;", "configuration", "Lk9/d;", "a", "(Lk9/d$b;)Lk9/d;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements k9.d.c {
    @Override // k9.d.c
    public k9.d a(k9.d.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new h(configuration.context, configuration.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String, configuration.callback, configuration.useNoBackupDirectory, configuration.allowDataLossOnRecovery);
    }
}
