package androidx.camera.extensions;

import androidx.camera.extensions.impl.InitializerImpl;
import p098u.InterfaceC1394o;
import p098u.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ExtensionsManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f7641c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ExtensionsManager f7642d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtensionsAvailability f7643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f7644b;

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$1, reason: invalid class name */
    class AnonymousClass1 implements InitializerImpl.OnExtensionsInitializedCallback {
        final /* synthetic */ InterfaceC1394o val$cameraProvider;
        final /* synthetic */ androidx.concurrent.futures.c.a val$completer;

        AnonymousClass1(androidx.concurrent.futures.c.a aVar, InterfaceC1394o interfaceC1394o) {
            this.val$completer = aVar;
            this.val$cameraProvider = interfaceC1394o;
        }

        public void onFailure(int i5) {
            O.c("ExtensionsManager", "Failed to initialize extensions");
            this.val$completer.c(ExtensionsManager.a(ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING, this.val$cameraProvider));
        }

        public void onSuccess() {
            O.a("ExtensionsManager", "Successfully initialized extensions");
            this.val$completer.c(ExtensionsManager.a(ExtensionsAvailability.LIBRARY_AVAILABLE, this.val$cameraProvider));
        }
    }

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$2, reason: invalid class name */
    class AnonymousClass2 implements InitializerImpl.OnExtensionsDeinitializedCallback {
        final /* synthetic */ androidx.concurrent.futures.c.a val$completer;

        AnonymousClass2(androidx.concurrent.futures.c.a aVar) {
            this.val$completer = aVar;
        }

        public void onFailure(int i5) {
            this.val$completer.f(new Exception("Failed to deinitialize extensions."));
        }

        public void onSuccess() {
            this.val$completer.c(null);
        }
    }

    enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    private ExtensionsManager(ExtensionsAvailability extensionsAvailability, InterfaceC1394o interfaceC1394o) {
        this.f7643a = extensionsAvailability;
        this.f7644b = new b(interfaceC1394o);
    }

    static ExtensionsManager a(ExtensionsAvailability extensionsAvailability, InterfaceC1394o interfaceC1394o) {
        synchronized (f7641c) {
            try {
                ExtensionsManager extensionsManager = f7642d;
                if (extensionsManager != null) {
                    return extensionsManager;
                }
                ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, interfaceC1394o);
                f7642d = extensionsManager2;
                return extensionsManager2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
