package apptentive.com.android.core;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DependencyProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0007\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/core/DependencyProvider;", "", "<init>", "()V", "", "Ljava/lang/Class;", "Lapptentive/com/android/core/Provider;", "lookup", "Ljava/util/Map;", "getLookup", "()Ljava/util/Map;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DependencyProvider {
    public static final DependencyProvider INSTANCE = new DependencyProvider();
    private static final Map<Class<?>, Provider<?>> lookup = new LinkedHashMap();

    private DependencyProvider() {
    }

    public final Map<Class<?>, Provider<?>> getLookup() {
        return lookup;
    }
}
