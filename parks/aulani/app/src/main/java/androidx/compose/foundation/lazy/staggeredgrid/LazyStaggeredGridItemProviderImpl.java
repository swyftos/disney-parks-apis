package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyStaggeredGridItemProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0011H\u0017¢\u0006\u0002\u0010\u0018J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010 \u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderImpl;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "intervalContent", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridIntervalContent;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridIntervalContent;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;)V", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "itemCount", "", "getItemCount", "()I", "getKey", "", "index", "getIndex", "key", "getContentType", "Item", "", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "spanProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "getSpanProvider", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "equals", "", "other", "hashCode", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class LazyStaggeredGridItemProviderImpl implements LazyStaggeredGridItemProvider {
    private final LazyStaggeredGridIntervalContent intervalContent;
    private final LazyLayoutKeyIndexMap keyIndexMap;
    private final LazyStaggeredGridState state;

    public static /* synthetic */ Unit $r8$lambda$7Q3Lha4XqQYddmCzqdXgNpy_tpo(LazyStaggeredGridItemProviderImpl r0, int r1, Object r2, int r3, Composer r4, int r5) {
        return Item$lambda$0(r0, r1, r2, r3, r4, r5);
    }

    private static final Unit Item$lambda$0(LazyStaggeredGridItemProviderImpl r0, int r1, Object r2, int r3, Composer r4, int r5) {
        r0.Item(r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    public LazyStaggeredGridItemProviderImpl(LazyStaggeredGridState r1, LazyStaggeredGridIntervalContent r2, LazyLayoutKeyIndexMap r3) {
        this.state = r1;
        this.intervalContent = r2;
        this.keyIndexMap = r3;
    }

    public static final /* synthetic */ LazyStaggeredGridIntervalContent access$getIntervalContent$p(LazyStaggeredGridItemProviderImpl r0) {
        return r0.intervalContent;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider
    public LazyLayoutKeyIndexMap getKeyIndexMap() {
        return this.keyIndexMap;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public int getItemCount() {
        return this.intervalContent.getItemCount();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public Object getKey(int r2) {
        Object r0 = getKeyIndexMap().getKey(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.intervalContent.getKey(r2);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public int getIndex(Object r1) {
        return getKeyIndexMap().getIndex(r1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public Object getContentType(int r1) {
        return this.intervalContent.getContentType(r1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public void Item(final int r8, Object r9, Composer r10, final int r11) {
        Composer r5 = r10.startRestartGroup(89098518);
        ComposerKt.sourceInformation(r5, "C(Item)N(index,key)76@3040L171,76@2986L225:LazyStaggeredGridItemProvider.kt#fzvcnm");
        if ((r11 & 6) == 0) goto L5;
        int r12 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r5.changedInstance(r9) == false) goto L15;
        int r1 = 32;
    L16:
        r12 = r12 | r1;
        goto L18
    L15:
        r1 = 16;
    L18:
        if ((r11 & 384) != 0) goto L25;
        if (r5.changed(this) == false) goto L22;
        int r2 = 256;
    L23:
        r12 = r12 | r2;
        goto L25
    L22:
        r2 = 128;
    L25:
        if ((r12 & 147) == 146) goto L27;
        boolean r3 = true;
    L29:
        if (r5.shouldExecute(r3, r12 & 1) == true) goto L31;
        final int r4 = r8;
        final Object r6 = r9;
        r5.skipToGroupEnd();
    L37:
        ScopeUpdateScope r13 = r5.endRestartGroup();
        if (r13 == null) goto L41;
        r13.updateScope(new LazyStaggeredGridItemProviderImpl$$ExternalSyntheticLambda0(this, r4, r6, r11));
        return;
    L41:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(89098518, r12, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item (LazyStaggeredGridItemProvider.kt:75)");
    L33:
        r4 = r8;
        r6 = r9;
        LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(r6, r4, this.state.getPinnedItems$foundation_release(), ComposableLambdaKt.rememberComposableLambda(608834466, true, new AnonymousClass1(this, r8), r5, 54), r5, (((r12 >> 3) & 14) | 3072) | ((r12 << 3) & 112));
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventEnd();
        goto L37
    L27:
        r3 = false;
        goto L29
    L5:
        if (r5.changed(r8) == false) goto L7;
        int r14 = 4;
    L8:
        r12 = r14 | r11;
        goto L11
    L7:
        r14 = 2;
        goto L8
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider
    public LazyStaggeredGridSpanProvider getSpanProvider() {
        return this.intervalContent.getSpanProvider();
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof LazyStaggeredGridItemProviderImpl) == true) goto L10;
        return false;
    L10:
        return Intrinsics.areEqual(this.intervalContent, ((LazyStaggeredGridItemProviderImpl) r2).intervalContent);
    }

    public int hashCode() {
        return this.intervalContent.hashCode();
    }
}
