package com.disney.wdpro.ma.support.navigation;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007HÆ\u0003J5\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "A", "B", "", "directionType", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "path", "Lkotlin/Pair;", "<init>", "(Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;Lkotlin/Pair;)V", "getDirectionType", "()Lcom/disney/wdpro/ma/support/navigation/MANavigationDirectionType;", "getPath", "()Lkotlin/Pair;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-navigation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MANavigationDirection<A, B> {

    @NotNull
    private final MANavigationDirectionType directionType;

    @NotNull
    private final Pair<A, B> path;

    /* JADX WARN: Multi-variable type inference failed */
    public MANavigationDirection(@NotNull MANavigationDirectionType mANavigationDirectionType, @NotNull Pair<? extends A, ? extends B> pair) {
        Intrinsics.checkNotNullParameter(mANavigationDirectionType, "directionType");
        Intrinsics.checkNotNullParameter(pair, "path");
        this.directionType = mANavigationDirectionType;
        this.path = pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MANavigationDirection copy$default(MANavigationDirection mANavigationDirection, MANavigationDirectionType mANavigationDirectionType, Pair pair, int i, Object obj) {
        if ((i & 1) != 0) {
            mANavigationDirectionType = mANavigationDirection.directionType;
        }
        if ((i & 2) != 0) {
            pair = mANavigationDirection.path;
        }
        return mANavigationDirection.copy(mANavigationDirectionType, pair);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MANavigationDirectionType getDirectionType() {
        return this.directionType;
    }

    @NotNull
    public final Pair<A, B> component2() {
        return this.path;
    }

    @NotNull
    public final MANavigationDirection<A, B> copy(@NotNull MANavigationDirectionType directionType, @NotNull Pair<? extends A, ? extends B> path) {
        Intrinsics.checkNotNullParameter(directionType, "directionType");
        Intrinsics.checkNotNullParameter(path, "path");
        return new MANavigationDirection<>(directionType, path);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MANavigationDirection)) {
            return false;
        }
        MANavigationDirection mANavigationDirection = (MANavigationDirection) other;
        return this.directionType == mANavigationDirection.directionType && Intrinsics.areEqual(this.path, mANavigationDirection.path);
    }

    @NotNull
    public final MANavigationDirectionType getDirectionType() {
        return this.directionType;
    }

    @NotNull
    public final Pair<A, B> getPath() {
        return this.path;
    }

    public int hashCode() {
        return (this.directionType.hashCode() * 31) + this.path.hashCode();
    }

    @NotNull
    public String toString() {
        return "MANavigationDirection(directionType=" + this.directionType + ", path=" + this.path + ")";
    }
}
