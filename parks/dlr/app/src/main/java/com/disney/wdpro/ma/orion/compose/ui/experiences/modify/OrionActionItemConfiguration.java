package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemConfiguration;", "", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Landroidx/compose/ui/graphics/x1;", "shape", "Lx3/h;", "strokeWidth", "<init>", "(Landroidx/compose/foundation/layout/s2;Landroidx/compose/ui/graphics/x1;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Landroidx/compose/foundation/layout/s2;", "component2", "()Landroidx/compose/ui/graphics/x1;", "component3-D9Ej5fM", "()F", "component3", "copy-wH6b6FI", "(Landroidx/compose/foundation/layout/s2;Landroidx/compose/ui/graphics/x1;F)Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemConfiguration;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/s2;", "getContentPadding", "Landroidx/compose/ui/graphics/x1;", "getShape", "F", "getStrokeWidth-D9Ej5fM", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionActionItemConfiguration {
    public static final int $stable = 0;

    @NotNull
    private final s2 contentPadding;

    @NotNull
    private final x1 shape;
    private final float strokeWidth;

    public /* synthetic */ OrionActionItemConfiguration(s2 s2Var, x1 x1Var, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(s2Var, x1Var, f);
    }

    /* JADX INFO: renamed from: copy-wH6b6FI$default, reason: not valid java name */
    public static /* synthetic */ OrionActionItemConfiguration m283copywH6b6FI$default(OrionActionItemConfiguration orionActionItemConfiguration, s2 s2Var, x1 x1Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            s2Var = orionActionItemConfiguration.contentPadding;
        }
        if ((i & 2) != 0) {
            x1Var = orionActionItemConfiguration.shape;
        }
        if ((i & 4) != 0) {
            f = orionActionItemConfiguration.strokeWidth;
        }
        return orionActionItemConfiguration.m285copywH6b6FI(s2Var, x1Var, f);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final s2 getContentPadding() {
        return this.contentPadding;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final x1 getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-wH6b6FI, reason: not valid java name */
    public final OrionActionItemConfiguration m285copywH6b6FI(@NotNull s2 contentPadding, @NotNull x1 shape, float strokeWidth) {
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return new OrionActionItemConfiguration(contentPadding, shape, strokeWidth, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionActionItemConfiguration)) {
            return false;
        }
        OrionActionItemConfiguration orionActionItemConfiguration = (OrionActionItemConfiguration) other;
        return Intrinsics.areEqual(this.contentPadding, orionActionItemConfiguration.contentPadding) && Intrinsics.areEqual(this.shape, orionActionItemConfiguration.shape) && x3.h.j(this.strokeWidth, orionActionItemConfiguration.strokeWidth);
    }

    @NotNull
    public final s2 getContentPadding() {
        return this.contentPadding;
    }

    @NotNull
    public final x1 getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: getStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m286getStrokeWidthD9Ej5fM() {
        return this.strokeWidth;
    }

    public int hashCode() {
        return (((this.contentPadding.hashCode() * 31) + this.shape.hashCode()) * 31) + x3.h.k(this.strokeWidth);
    }

    @NotNull
    public String toString() {
        return "OrionActionItemConfiguration(contentPadding=" + this.contentPadding + ", shape=" + this.shape + ", strokeWidth=" + x3.h.l(this.strokeWidth) + ")";
    }

    private OrionActionItemConfiguration(s2 s2Var, x1 x1Var, float f) {
        Intrinsics.checkNotNullParameter(s2Var, "contentPadding");
        Intrinsics.checkNotNullParameter(x1Var, "shape");
        this.contentPadding = s2Var;
        this.shape = x1Var;
        this.strokeWidth = f;
    }

    public /* synthetic */ OrionActionItemConfiguration(s2 s2Var, x1 x1Var, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? OrionActionItemComposableDefaults.INSTANCE.getContentPadding() : s2Var, (i & 2) != 0 ? o0.h.d(OrionActionItemComposableDefaults.INSTANCE.m281getActionItemCornerRadiusD9Ej5fM()) : x1Var, (i & 4) != 0 ? OrionActionItemComposableDefaults.INSTANCE.m282getActionItemStrokeWidthD9Ej5fM() : f, null);
    }
}
