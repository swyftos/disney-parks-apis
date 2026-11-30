package com.snap.camerakit.extension;

import com.snap.camerakit.internal.vc0;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class c implements Extension.ScopedRegistry {
    public final Extension.Registry a;
    public final Object b;
    public final String c;
    public final Extension.Point d;

    public c(Extension.Registry registry, String str, Object obj) {
        vc0.j(registry, "parentRegistry");
        vc0.j(str, "identifier");
        this.a = registry;
        this.b = obj;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(':');
        sb.append(obj != null ? obj.hashCode() : 0);
        this.c = sb.toString();
        this.d = Extension.Registry.DefaultImpls.extend$default(registry, this, str, null, 4, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    @Override // com.snap.camerakit.extension.Extension.Registry
    public final Extension.Point extend(Object obj, String str, Extension.Transformer transformer) {
        vc0.j(obj, "extendable");
        vc0.j(str, "identifier");
        return this.a.extend(obj, this.c + ':' + str, transformer);
    }

    @Override // com.snap.camerakit.extension.Extension.ScopedRegistry
    public final Object getScope() {
        return this.b;
    }

    @Override // com.snap.camerakit.extension.Extension.Registry
    public final Closeable register(Extension extension, String str) {
        vc0.j(extension, "extension");
        vc0.j(str, "identifier");
        return this.a.register(extension, this.c + ':' + str);
    }
}
