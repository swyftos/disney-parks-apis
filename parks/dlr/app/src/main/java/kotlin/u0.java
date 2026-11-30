package kotlin;

import androidx.view.u1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z5.CreationExtras;
import z5.c;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/u1$c;", "a", "Landroidx/lifecycle/u1$c;", "FACTORY", "navigation-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavControllerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModelKt\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,81:1\n32#2:82\n69#2,2:83\n*S KotlinDebug\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModelKt\n*L\n78#1:82\n79#1:83,2\n*E\n"})
public final class u0 {

    @NotNull
    private static final u1.c a;

    static {
        c cVar = new c();
        cVar.a(Reflection.getOrCreateKotlinClass(s0.class), new Function1() { // from class: u8.t0
            public final Object invoke(Object obj) {
                return u0.b((CreationExtras) obj);
            }
        });
        a = cVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0 b(CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(creationExtras, "$this$initializer");
        return new s0();
    }
}
