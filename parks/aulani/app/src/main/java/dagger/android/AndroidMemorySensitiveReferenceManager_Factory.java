package dagger.android;

import dagger.internal.Factory;
import dagger.releasablereferences.TypedReleasableReferenceManager;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class AndroidMemorySensitiveReferenceManager_Factory implements Factory<AndroidMemorySensitiveReferenceManager> {
    private final Provider<Set<TypedReleasableReferenceManager<ReleaseReferencesAt>>> managersProvider;

    public AndroidMemorySensitiveReferenceManager_Factory(Provider<Set<TypedReleasableReferenceManager<ReleaseReferencesAt>>> managersProvider) {
        this.managersProvider = managersProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AndroidMemorySensitiveReferenceManager m379get() {
        return provideInstance(this.managersProvider);
    }

    public static AndroidMemorySensitiveReferenceManager provideInstance(Provider<Set<TypedReleasableReferenceManager<ReleaseReferencesAt>>> managersProvider) {
        return new AndroidMemorySensitiveReferenceManager((Set) managersProvider.get());
    }

    public static AndroidMemorySensitiveReferenceManager_Factory create(Provider<Set<TypedReleasableReferenceManager<ReleaseReferencesAt>>> managersProvider) {
        return new AndroidMemorySensitiveReferenceManager_Factory(managersProvider);
    }

    public static AndroidMemorySensitiveReferenceManager newAndroidMemorySensitiveReferenceManager(Set<TypedReleasableReferenceManager<ReleaseReferencesAt>> managers) {
        return new AndroidMemorySensitiveReferenceManager(managers);
    }
}
