package androidx.camera.extensions;

import androidx.camera.extensions.impl.InitializerImpl;
import p261u.InterfaceC5143o;
import p261u.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class ExtensionsManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f16993c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ExtensionsManager f16994d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtensionsAvailability f16995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f16996b;

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$1, reason: invalid class name */
    class AnonymousClass1 implements InitializerImpl.OnExtensionsInitializedCallback {
        final /* synthetic */ InterfaceC5143o val$cameraProvider;
        final /* synthetic */ androidx.concurrent.futures.c.a val$completer;

        AnonymousClass1(androidx.concurrent.futures.c.a aVar, InterfaceC5143o interfaceC5143o) {
            this.val$completer = aVar;
            this.val$cameraProvider = interfaceC5143o;
        }

        public void onFailure(int i10) {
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

        public void onFailure(int i10) {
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

    private ExtensionsManager(ExtensionsAvailability extensionsAvailability, InterfaceC5143o interfaceC5143o) {
        this.f16995a = extensionsAvailability;
        this.f16996b = new b(interfaceC5143o);
    }

    static ExtensionsManager a(ExtensionsAvailability extensionsAvailability, InterfaceC5143o interfaceC5143o) {
        synchronized (f16993c) {
            try {
                ExtensionsManager extensionsManager = f16994d;
                if (extensionsManager != null) {
                    return extensionsManager;
                }
                ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, interfaceC5143o);
                f16994d = extensionsManager2;
                return extensionsManager2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
