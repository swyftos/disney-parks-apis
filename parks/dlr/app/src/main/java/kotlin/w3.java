package kotlin;

import androidx.compose.material.MinimumInteractiveModifier;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.h0;
import p008n1.w2;
import x3.h;
import x3.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\"&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\b\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/e;", "e", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "Ln1/w2;", "", "a", "Ln1/w2;", "d", "()Ln1/w2;", "getLocalMinimumInteractiveComponentEnforcement$annotations", "()V", "LocalMinimumInteractiveComponentEnforcement", "b", "getLocalMinimumTouchTargetEnforcement", "getLocalMinimumTouchTargetEnforcement$annotations", "LocalMinimumTouchTargetEnforcement", "Lx3/k;", "c", "J", "minimumInteractiveComponentSize", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material/InteractiveComponentSizeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,172:1\n113#2:173\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material/InteractiveComponentSizeKt\n*L\n171#1:173\n*E\n"})
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<Boolean> f10048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final w2<Boolean> f10049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10050c;

    static {
        w2<Boolean> w2VarJ = h0.j(new Function0() { // from class: c1.v3
            public final Object invoke() {
                return Boolean.valueOf(w3.b());
            }
        });
        f10048a = w2VarJ;
        f10049b = w2VarJ;
        float f6 = 48;
        f10050c = i.a(h.h(f6), h.h(f6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b() {
        return true;
    }

    @NotNull
    public static final w2<Boolean> d() {
        return f10048a;
    }

    @NotNull
    public static final e e(@NotNull e eVar) {
        return eVar.then(MinimumInteractiveModifier.f4568e);
    }
}
