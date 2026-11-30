package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ScaffoldKt$Scaffold$child$1 implements Function3<Modifier, Composer, Integer, Unit> {
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function2<Composer, Integer, Unit> $bottomBar;
    final /* synthetic */ Function3<PaddingValues, Composer, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ WindowInsets $contentWindowInsets;
    final /* synthetic */ Function2<Composer, Integer, Unit> $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ boolean $isFloatingActionButtonDocked;
    final /* synthetic */ MutableWindowInsets $safeInsets;
    final /* synthetic */ ScaffoldState $scaffoldState;
    final /* synthetic */ Function3<SnackbarHostState, Composer, Integer, Unit> $snackbarHost;
    final /* synthetic */ Function2<Composer, Integer, Unit> $topBar;

    public static /* synthetic */ Unit $r8$lambda$3gJzjqxKKd26mBXuAwSMFTHiiiU(MutableWindowInsets r0, WindowInsets r1, WindowInsets r2) {
        return invoke$lambda$1$lambda$0(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    ScaffoldKt$Scaffold$child$1(MutableWindowInsets r1, WindowInsets r2, long r3, long r5, boolean r7, int r8, Function2<? super Composer, ? super Integer, Unit> r9, Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r10, Function2<? super Composer, ? super Integer, Unit> r11, Function2<? super Composer, ? super Integer, Unit> r12, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r13, ScaffoldState r14) {
        this.$safeInsets = r1;
        this.$contentWindowInsets = r2;
        this.$backgroundColor = r3;
        this.$contentColor = r5;
        this.$isFloatingActionButtonDocked = r7;
        this.$floatingActionButtonPosition = r8;
        this.$topBar = r9;
        this.$content = r10;
        this.$floatingActionButton = r11;
        this.$bottomBar = r12;
        this.$snackbarHost = r13;
        this.$scaffoldState = r14;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
        invoke((Modifier) r1, (Composer) r2, ((Number) r3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Modifier r21, Composer r22, int r23) {
        ComposerKt.sourceInformation(r22, "CN(childModifier)202@9742L275,209@10119L496,200@9642L973:Scaffold.kt#jmzs0o");
        if ((r23 & 6) == 0) goto L5;
        int r2 = r23;
    L11:
        if ((r2 & 19) == 18) goto L13;
        boolean r3 = true;
    L15:
        if (r22.shouldExecute(r3, r2 & 1) == true) goto L17;
        r22.skipToGroupEnd();
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-1236753028, r2, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:200)");
    L19:
        ComposerKt.sourceInformationMarkerStart(r22, 1186285871, "CC(remember):Scaffold.kt#9igjgp");
        boolean r4 = r22.changed(this.$safeInsets) | r22.changed(this.$contentWindowInsets);
        final MutableWindowInsets r5 = this.$safeInsets;
        final WindowInsets r6 = this.$contentWindowInsets;
        Object r7 = r22.rememberedValue();
        if (r4 == false) goto L22;
    L23:
        r7 = new ScaffoldKt$Scaffold$child$1$$ExternalSyntheticLambda0(r5, r6);
        r22.updateRememberedValue(r7);
    L24:
        ComposerKt.sourceInformationMarkerEnd(r22);
        Modifier r1 = WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(r21, (Function1) r7);
        long r8 = this.$backgroundColor;
        long r9 = this.$contentColor;
        final boolean r11 = this.$isFloatingActionButtonDocked;
        final int r12 = this.$floatingActionButtonPosition;
        final Function2<Composer, Integer, Unit> r13 = this.$topBar;
        final Function3<PaddingValues, Composer, Integer, Unit> r14 = this.$content;
        final Function2<Composer, Integer, Unit> r15 = this.$floatingActionButton;
        final MutableWindowInsets r10 = this.$safeInsets;
        final Function2<Composer, Integer, Unit> r16 = this.$bottomBar;
        final Function3<SnackbarHostState, Composer, Integer, Unit> r17 = this.$snackbarHost;
        final ScaffoldState r0 = this.$scaffoldState;
        SurfaceKt.m2514SurfaceFjzlyU(r1, null, r8, r9, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1761194824, true, new AnonymousClass2(r11, r12, r13, r14, r15, r10, r16, r17, r0), r22, 54), r22, 1572864, 50);
        if (ComposerKt.isTraceInProgress() == false) goto L30;
        ComposerKt.traceEventEnd();
        return;
    L30:
        return;
    L22:
        if (r7 != Composer.Companion.getEmpty()) goto L24;
    L13:
        r3 = false;
        goto L15
    L5:
        if (r22.changed(r21) == false) goto L7;
        int r18 = 4;
    L8:
        r2 = r23 | r18;
        goto L11
    L7:
        r18 = 2;
        goto L8
    }

    private static final Unit invoke$lambda$1$lambda$0(MutableWindowInsets r0, WindowInsets r1, WindowInsets r2) {
        r0.setInsets(WindowInsetsKt.exclude(r1, r2));
        return Unit.INSTANCE;
    }
}
