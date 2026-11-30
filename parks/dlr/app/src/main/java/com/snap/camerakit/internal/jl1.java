package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jl1 implements LensesComponent.Carousel.View.Item.Lens {
    public final String a;
    public final String b;
    public final String c;
    public final kx5 d;

    public jl1(String str, String str2, String str3, kx5 kx5Var) {
        vc0.j(str, "id");
        vc0.j(str3, "contentDescription");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = kx5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!jl1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.carousel.LensesCarouselItemLens");
        jl1 jl1Var = (jl1) obj;
        return vc0.f(this.a, jl1Var.a) && vc0.f(this.b, jl1Var.b) && vc0.f(this.c, jl1Var.c);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel.View.Item.Lens
    public final String getContentDescription() {
        return this.c;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel.View.Item.Lens
    public final String getIconUri() {
        return this.b;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel.View.Item
    public final String getId() {
        return this.a;
    }

    public final int hashCode() {
        int iA = c21.a(this.c, this.a.hashCode() * 31, 31);
        String str = this.b;
        return iA + (str != null ? str.hashCode() : 0);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Carousel.View.Item.Lens
    public final Closeable observeLoadingState(Consumer consumer) {
        vc0.j(consumer, "onLoadingState");
        return (Closeable) this.d.a(consumer);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item.Lens(id=");
        sb.append(this.a);
        sb.append(", iconUri=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return vd5.a(sb, this.c, ')');
    }
}
