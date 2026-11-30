package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ LazyLayoutItemContentFactory this$0;
    final /* synthetic */ LazyLayoutItemContentFactory.CachedItemContent this$1;

    /* JADX INFO: renamed from: $r8$lambda$k3X51QnOzc7kQIBc8RamIbw-CjE, reason: not valid java name */
    public static /* synthetic */ DisposableEffectResult m1255$r8$lambda$k3X51QnOzc7kQIBc8RamIbwCjE(LazyLayoutItemContentFactory.CachedItemContent r0, DisposableEffectScope r1) {
        return invoke$lambda$2$lambda$1(r0, r1);
    }

    LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1(LazyLayoutItemContentFactory r1, LazyLayoutItemContentFactory.CachedItemContent r2) {
        this.this$0 = r1;
        this.this$1 = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r10, int r11) {
        ComposerKt.sourceInformation(r10, "C101@3940L244,101@3918L266:LazyLayoutItemContentFactory.kt#wow0x6");
        if ((r11 & 3) == 2) goto L5;
        boolean r0 = true;
    L7:
        if (r10.shouldExecute(r0, r11 & 1) == true) goto L9;
        r10.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(818252804, r11, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:85)");
    L11:
        LazyLayoutItemProvider r3 = (LazyLayoutItemProvider) this.this$0.getItemProvider().invoke();
        int r12 = this.this$1.getIndex();
        if (r12 < r3.getItemCount()) goto L14;
    L15:
        r12 = r3.getIndex(this.this$1.getKey());
        if (r12 == (-1)) goto L18;
        LazyLayoutItemContentFactory.CachedItemContent.access$setIndex$p(this.this$1, r12);
    L18:
        int r5 = r12;
        if (r5 == (-1)) goto L21;
        r10.startReplaceGroup(-1664741271);
        ComposerKt.sourceInformation(r10, "94@3678L205");
        Composer r7 = r10;
        LazyLayoutItemContentFactoryKt.m1257access$SkippableItemJVlU9Rs(r3, StableValue.m1310constructorimpl(LazyLayoutItemContentFactory.access$getSaveableStateHolder$p(this.this$0)), r5, StableValue.m1310constructorimpl(this.this$1.getKey()), r7, 0);
        r7.endReplaceGroup();
    L22:
        Object r13 = this.this$1.getKey();
        ComposerKt.sourceInformationMarkerStart(r7, 361949752, "CC(remember):LazyLayoutItemContentFactory.kt#9igjgp");
        boolean r14 = r7.changedInstance(this.this$1);
        final LazyLayoutItemContentFactory.CachedItemContent r9 = this.this$1;
        Object r1 = r7.rememberedValue();
        if (r14 == false) goto L25;
    L26:
        r1 = new LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$$ExternalSyntheticLambda0(r9);
        r7.updateRememberedValue(r1);
    L27:
        ComposerKt.sourceInformationMarkerEnd(r7);
        EffectsKt.DisposableEffect(r13, (Function1) r1, r7, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventEnd();
        return;
    L33:
        return;
    L25:
        if (r1 != Composer.Companion.getEmpty()) goto L27;
    L21:
        r7 = r10;
        r7.startReplaceGroup(-1664505826);
        r7.endReplaceGroup();
        goto L22
    L14:
        if (Intrinsics.areEqual(r3.getKey(r12), this.this$1.getKey()) == true) goto L18;
    L5:
        r0 = false;
        goto L7
    }

    private static final DisposableEffectResult invoke$lambda$2$lambda$1(final LazyLayoutItemContentFactory.CachedItemContent r0, DisposableEffectScope r1) {
        return new LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$invoke$lambda$2$lambda$1$$inlined$onDispose$1(r0);
    }
}
