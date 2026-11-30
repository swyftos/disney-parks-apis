package com.disney.wdpro.ma.orion.compose.models.party;

import a0.h0;
import androidx.compose.animation.f;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;", "", OfficeOpenXMLExtended.SECURITY_NONE, "Animate", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec$Animate;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec$None;", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAHeaderAnimationSpec {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec$None;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;", "<init>", "()V", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class None implements MAHeaderAnimationSpec {
        public static final int $stable = 0;

        @NotNull
        public static final None INSTANCE = new None();

        private None() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec$Animate;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec;", "", "startVisible", "Landroidx/compose/animation/h;", "enter", "Landroidx/compose/animation/j;", "exit", "<init>", "(ZLandroidx/compose/animation/h;Landroidx/compose/animation/j;)V", "component1", "()Z", "component2", "()Landroidx/compose/animation/h;", "component3", "()Landroidx/compose/animation/j;", "copy", "(ZLandroidx/compose/animation/h;Landroidx/compose/animation/j;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAHeaderAnimationSpec$Animate;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getStartVisible", "Landroidx/compose/animation/h;", "getEnter", "Landroidx/compose/animation/j;", "getExit", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Animate implements MAHeaderAnimationSpec {
        public static final int $stable = 0;

        @NotNull
        private final h enter;

        @NotNull
        private final j exit;
        private final boolean startVisible;

        public Animate(boolean z, @NotNull h hVar, @NotNull j jVar) {
            Intrinsics.checkNotNullParameter(hVar, "enter");
            Intrinsics.checkNotNullParameter(jVar, "exit");
            this.startVisible = z;
            this.enter = hVar;
            this.exit = jVar;
        }

        public static /* synthetic */ Animate copy$default(Animate animate, boolean z, h hVar, j jVar, int i, Object obj) {
            if ((i & 1) != 0) {
                z = animate.startVisible;
            }
            if ((i & 2) != 0) {
                hVar = animate.enter;
            }
            if ((i & 4) != 0) {
                jVar = animate.exit;
            }
            return animate.copy(z, hVar, jVar);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getStartVisible() {
            return this.startVisible;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final h getEnter() {
            return this.enter;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final j getExit() {
            return this.exit;
        }

        @NotNull
        public final Animate copy(boolean startVisible, @NotNull h enter, @NotNull j exit) {
            Intrinsics.checkNotNullParameter(enter, "enter");
            Intrinsics.checkNotNullParameter(exit, "exit");
            return new Animate(startVisible, enter, exit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Animate)) {
                return false;
            }
            Animate animate = (Animate) other;
            return this.startVisible == animate.startVisible && Intrinsics.areEqual(this.enter, animate.enter) && Intrinsics.areEqual(this.exit, animate.exit);
        }

        @NotNull
        public final h getEnter() {
            return this.enter;
        }

        @NotNull
        public final j getExit() {
            return this.exit;
        }

        public final boolean getStartVisible() {
            return this.startVisible;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.startVisible) * 31) + this.enter.hashCode()) * 31) + this.exit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Animate(startVisible=" + this.startVisible + ", enter=" + this.enter + ", exit=" + this.exit + ")";
        }

        public /* synthetic */ Animate(boolean z, h hVar, j jVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? f.o((h0) null, 0.0f, 3, (Object) null) : hVar, (i & 4) != 0 ? f.q((h0) null, 0.0f, 3, (Object) null) : jVar);
        }
    }
}
