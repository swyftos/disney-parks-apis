package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/BuildHeaderWithCartSizeWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cartSize", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInEditMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;IZ)V", "getHeader", "()Ljava/lang/String;", "getCartSize", "()I", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuildHeaderWithCartSizeWrapper {
    public static final int $stable = 0;
    private final int cartSize;

    @NotNull
    private final String header;
    private final boolean isInEditMode;

    public BuildHeaderWithCartSizeWrapper(@NotNull String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "header");
        this.header = str;
        this.cartSize = i;
        this.isInEditMode = z;
    }

    public static /* synthetic */ BuildHeaderWithCartSizeWrapper copy$default(BuildHeaderWithCartSizeWrapper buildHeaderWithCartSizeWrapper, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = buildHeaderWithCartSizeWrapper.header;
        }
        if ((i2 & 2) != 0) {
            i = buildHeaderWithCartSizeWrapper.cartSize;
        }
        if ((i2 & 4) != 0) {
            z = buildHeaderWithCartSizeWrapper.isInEditMode;
        }
        return buildHeaderWithCartSizeWrapper.copy(str, i, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCartSize() {
        return this.cartSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsInEditMode() {
        return this.isInEditMode;
    }

    @NotNull
    public final BuildHeaderWithCartSizeWrapper copy(@NotNull String header, int cartSize, boolean isInEditMode) {
        Intrinsics.checkNotNullParameter(header, "header");
        return new BuildHeaderWithCartSizeWrapper(header, cartSize, isInEditMode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildHeaderWithCartSizeWrapper)) {
            return false;
        }
        BuildHeaderWithCartSizeWrapper buildHeaderWithCartSizeWrapper = (BuildHeaderWithCartSizeWrapper) other;
        return Intrinsics.areEqual(this.header, buildHeaderWithCartSizeWrapper.header) && this.cartSize == buildHeaderWithCartSizeWrapper.cartSize && this.isInEditMode == buildHeaderWithCartSizeWrapper.isInEditMode;
    }

    public final int getCartSize() {
        return this.cartSize;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    public int hashCode() {
        return (((this.header.hashCode() * 31) + Integer.hashCode(this.cartSize)) * 31) + Boolean.hashCode(this.isInEditMode);
    }

    public final boolean isInEditMode() {
        return this.isInEditMode;
    }

    @NotNull
    public String toString() {
        return "BuildHeaderWithCartSizeWrapper(header=" + this.header + ", cartSize=" + this.cartSize + ", isInEditMode=" + this.isInEditMode + ")";
    }
}
