package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0003\u0010\fJ\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0004\u0010\fJ\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemColors;", "Lc1/e0;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Ln1/v4;", "(ZLn1/m;I)Ln1/v4;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class OrionActionItemColors implements c1.e0 {
    private final long backgroundColor;
    private final long contentColor;
    private final long disabledBackgroundColor;
    private final long disabledContentColor;

    public /* synthetic */ OrionActionItemColors(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }

    @NotNull
    public v4<androidx.compose.ui.graphics.i0> backgroundColor(boolean z, @Nullable n1.m mVar, int i) {
        mVar.s(124171052);
        if (n1.w.P()) {
            n1.w.Y(124171052, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemColors.backgroundColor (OrionActionItemComposable.kt:165)");
        }
        v4<androidx.compose.ui.graphics.i0> v4VarO = j4.o(androidx.compose.ui.graphics.i0.m(z ? this.backgroundColor : this.disabledBackgroundColor), mVar, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @NotNull
    public v4<androidx.compose.ui.graphics.i0> contentColor(boolean z, @Nullable n1.m mVar, int i) {
        mVar.s(-274159715);
        if (n1.w.P()) {
            n1.w.Y(-274159715, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemColors.contentColor (OrionActionItemComposable.kt:170)");
        }
        v4<androidx.compose.ui.graphics.i0> v4VarO = j4.o(androidx.compose.ui.graphics.i0.m(z ? this.contentColor : this.disabledContentColor), mVar, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        mVar.q();
        return v4VarO;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || OrionActionItemColors.class != other.getClass()) {
            return false;
        }
        OrionActionItemColors orionActionItemColors = (OrionActionItemColors) other;
        return androidx.compose.ui.graphics.i0.s(this.backgroundColor, orionActionItemColors.backgroundColor) && androidx.compose.ui.graphics.i0.s(this.contentColor, orionActionItemColors.contentColor) && androidx.compose.ui.graphics.i0.s(this.disabledBackgroundColor, orionActionItemColors.disabledBackgroundColor) && androidx.compose.ui.graphics.i0.s(this.disabledContentColor, orionActionItemColors.disabledContentColor);
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.i0.y(this.backgroundColor) * 31) + androidx.compose.ui.graphics.i0.y(this.contentColor)) * 31) + androidx.compose.ui.graphics.i0.y(this.disabledBackgroundColor)) * 31) + androidx.compose.ui.graphics.i0.y(this.disabledContentColor);
    }

    private OrionActionItemColors(long j, long j2, long j3, long j4) {
        this.backgroundColor = j;
        this.contentColor = j2;
        this.disabledBackgroundColor = j3;
        this.disabledContentColor = j4;
    }
}
