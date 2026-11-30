package androidx.activity.compose;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "I", "O", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1 extends Lambda implements Function1<DisposableEffectScope, DisposableEffectResult> {
    final /* synthetic */ ActivityResultRegistry $activityResultRegistry;
    final /* synthetic */ ActivityResultContract<I, O> $contract;
    final /* synthetic */ State<Function1<O, Unit>> $currentOnResult;
    final /* synthetic */ String $key;
    final /* synthetic */ ActivityResultLauncherHolder<I> $realLauncher;

    /* JADX INFO: renamed from: $r8$lambda$VLs2Oqd6MzDD-LGilzyhNhDSH_4, reason: not valid java name */
    public static /* synthetic */ void m36$r8$lambda$VLs2Oqd6MzDDLGilzyhNhDSH_4(State r0, Object r1) {
        invoke$lambda$0(r0, r1);
    }

    ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1(ActivityResultLauncherHolder<I> r1, ActivityResultRegistry r2, String r3, ActivityResultContract<I, O> r4, State<? extends Function1<? super O, Unit>> r5) {
        this.$realLauncher = r1;
        this.$activityResultRegistry = r2;
        this.$key = r3;
        this.$contract = r4;
        this.$currentOnResult = r5;
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1) {
        return invoke((DisposableEffectScope) r1);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final DisposableEffectResult invoke(DisposableEffectScope r6) {
        ActivityResultLauncherHolder<I> r7 = this.$realLauncher;
        ActivityResultRegistry r0 = this.$activityResultRegistry;
        String r1 = this.$key;
        ActivityResultContract<I, O> r2 = this.$contract;
        final State<Function1<O, Unit>> r3 = this.$currentOnResult;
        r7.setLauncher((ActivityResultLauncher<I>) r0.register(r1, r2, new ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$$ExternalSyntheticLambda0(r3)));
        final ActivityResultLauncherHolder<I> r5 = this.$realLauncher;
        return new ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1$invoke$$inlined$onDispose$1(r5);
    }

    private static final void invoke$lambda$0(State r0, Object r1) {
        ((Function1) r0.getValue()).invoke(r1);
    }
}
