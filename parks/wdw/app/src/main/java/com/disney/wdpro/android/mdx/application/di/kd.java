package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/kd;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "config", "Lrk/b;", "a", "(Lcom/disney/wdpro/android/mdx/application/di/c5;)Lrk/b;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class kd {

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/android/mdx/application/di/kd$a", "Lrk/b;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "a", "()Ljava/util/Map;", "key", "value", C4Constants.LogDomain.DEFAULT, "b", "(Ljava/lang/String;Ljava/lang/Object;)V", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements rk.b {
        final /* synthetic */ c5 $config;

        a(c5 c5Var) {
            this.$config = c5Var;
        }

        @Override // rk.b
        public Map<String, Object> a() {
            return d5.b(this.$config);
        }

        @Override // rk.b
        public void b(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            d5.a(this.$config, key, value);
        }
    }

    @Singleton
    @NotNull
    public final rk.b a(@NotNull c5 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new a(config);
    }
}
