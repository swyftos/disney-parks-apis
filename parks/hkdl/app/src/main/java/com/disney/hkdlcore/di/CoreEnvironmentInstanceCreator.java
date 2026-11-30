package com.disney.hkdlcore.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/hkdlcore/di/CoreEnvironmentInstanceCreator;", "Lcom/google/gson/InstanceCreator;", "Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;", "<init>", "()V", "createInstance", "type", "Ljava/lang/reflect/Type;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CoreEnvironmentInstanceCreator implements InstanceCreator<HKDLCoreEnvironmentModel> {
    public static final int $stable = 0;

    @Inject
    public CoreEnvironmentInstanceCreator() {
    }

    /* JADX INFO: renamed from: createInstance, reason: merged with bridge method [inline-methods] */
    public HKDLCoreEnvironmentModel m297createInstance(Type type) {
        return new HKDLCoreEnvironmentModel();
    }
}
