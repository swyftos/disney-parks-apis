package com.disney.wdpro.ma.orion.compose.ui.review.preview;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R/\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/preview/MinimumHeightState;", "", "Lx3/h;", "minHeight", "<init>", "(Lx3/h;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "minHeight$delegate", "Ln1/b2;", "getMinHeight-lTKBWiU", "()Lx3/h;", "setMinHeight-YLDhkOg", "(Lx3/h;)V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nYourPartySelectionDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YourPartySelectionDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/preview/MinimumHeightState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,112:1\n85#2:113\n117#2,2:114\n*S KotlinDebug\n*F\n+ 1 YourPartySelectionDataProvider.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/preview/MinimumHeightState\n*L\n76#1:113\n76#1:114,2\n*E\n"})
public final class MinimumHeightState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: minHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final b2 minHeight;

    public /* synthetic */ MinimumHeightState(h hVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar);
    }

    @Nullable
    /* JADX INFO: renamed from: getMinHeight-lTKBWiU, reason: not valid java name */
    public final h m341getMinHeightlTKBWiU() {
        return (h) this.minHeight.getValue();
    }

    /* JADX INFO: renamed from: setMinHeight-YLDhkOg, reason: not valid java name */
    public final void m342setMinHeightYLDhkOg(@Nullable h hVar) {
        this.minHeight.setValue(hVar);
    }

    private MinimumHeightState(h hVar) {
        this.minHeight = j4.i(hVar, (i4) null, 2, (Object) null);
    }

    public /* synthetic */ MinimumHeightState(h hVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hVar, null);
    }
}
