package com.disney.wdpro.ma.orion.compose.ui.common.model;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionCtaWithListener;", "", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "listener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCtaWithListener {
    public static final int $stable = 8;

    @NotNull
    private final Function0<Unit> listener;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    public OrionCtaWithListener(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(function0, "listener");
        this.textWithAccessibility = textWithAccessibility;
        this.listener = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionCtaWithListener copy$default(OrionCtaWithListener orionCtaWithListener, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionCtaWithListener.textWithAccessibility;
        }
        if ((i & 2) != 0) {
            function0 = orionCtaWithListener.listener;
        }
        return orionCtaWithListener.copy(textWithAccessibility, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.listener;
    }

    @NotNull
    public final OrionCtaWithListener copy(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new OrionCtaWithListener(textWithAccessibility, listener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCtaWithListener)) {
            return false;
        }
        OrionCtaWithListener orionCtaWithListener = (OrionCtaWithListener) other;
        return Intrinsics.areEqual(this.textWithAccessibility, orionCtaWithListener.textWithAccessibility) && Intrinsics.areEqual(this.listener, orionCtaWithListener.listener);
    }

    @NotNull
    public final Function0<Unit> getListener() {
        return this.listener;
    }

    @NotNull
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        return (this.textWithAccessibility.hashCode() * 31) + this.listener.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCtaWithListener(textWithAccessibility=" + this.textWithAccessibility + ", listener=" + this.listener + ")";
    }
}
