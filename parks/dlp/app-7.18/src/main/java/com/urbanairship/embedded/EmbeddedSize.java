package com.urbanairship.embedded;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class EmbeddedSize {
    private final EmbeddedDimension height;
    private final EmbeddedDimension width;

    public final EmbeddedDimension component1() {
        return this.width;
    }

    public final EmbeddedDimension component2() {
        return this.height;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddedSize)) {
            return false;
        }
        EmbeddedSize embeddedSize = (EmbeddedSize) obj;
        return Intrinsics.areEqual(this.width, embeddedSize.width) && Intrinsics.areEqual(this.height, embeddedSize.height);
    }

    public int hashCode() {
        return (this.width.hashCode() * 31) + this.height.hashCode();
    }

    public String toString() {
        return "EmbeddedSize(width=" + this.width + ", height=" + this.height + ')';
    }

    public EmbeddedSize(EmbeddedDimension width, EmbeddedDimension height) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.width = width;
        this.height = height;
    }
}
