package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/UpsellGif;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "static", "Landroid/graphics/drawable/Drawable;", "animated", "<init>", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "getStatic", "()Landroid/graphics/drawable/Drawable;", "getAnimated", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpsellGif {
    public static final int $stable = 8;

    @NotNull
    private final Drawable animated;

    @NotNull
    private final Drawable static;

    public UpsellGif(@NotNull Drawable drawable, @NotNull Drawable drawable2) {
        Intrinsics.checkNotNullParameter(drawable, "static");
        Intrinsics.checkNotNullParameter(drawable2, "animated");
        this.static = drawable;
        this.animated = drawable2;
    }

    public static /* synthetic */ UpsellGif copy$default(UpsellGif upsellGif, Drawable drawable, Drawable drawable2, int i, Object obj) {
        if ((i & 1) != 0) {
            drawable = upsellGif.static;
        }
        if ((i & 2) != 0) {
            drawable2 = upsellGif.animated;
        }
        return upsellGif.copy(drawable, drawable2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Drawable getStatic() {
        return this.static;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Drawable getAnimated() {
        return this.animated;
    }

    @NotNull
    public final UpsellGif copy(@NotNull Drawable drawable, @NotNull Drawable animated) {
        Intrinsics.checkNotNullParameter(drawable, "static");
        Intrinsics.checkNotNullParameter(animated, "animated");
        return new UpsellGif(drawable, animated);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsellGif)) {
            return false;
        }
        UpsellGif upsellGif = (UpsellGif) other;
        return Intrinsics.areEqual(this.static, upsellGif.static) && Intrinsics.areEqual(this.animated, upsellGif.animated);
    }

    @NotNull
    public final Drawable getAnimated() {
        return this.animated;
    }

    @NotNull
    public final Drawable getStatic() {
        return this.static;
    }

    public int hashCode() {
        return (this.static.hashCode() * 31) + this.animated.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpsellGif(static=" + this.static + ", animated=" + this.animated + ")";
    }
}
