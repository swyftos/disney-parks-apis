package com.looksery.sdk.lensapi;

import com.snap.camerakit.internal.ej1;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class LensApiTextureLocator {
    private final String path;

    public LensApiTextureLocator(String str) {
        this.path = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LensApiTextureLocator.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.path, ((LensApiTextureLocator) obj).path);
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Objects.hash(this.path);
    }

    public String toString() {
        return ej1.a(new StringBuilder("LensApiTextureLocator{path='"), this.path, "'}");
    }
}
