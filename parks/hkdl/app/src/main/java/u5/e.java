package u5;

import androidx.compose.runtime.Composer;
import androidx.p001lifecycle.r1;
import androidx.p001lifecycle.s;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lkotlin/reflect/KClass;", "modelClass", "Landroidx/lifecycle/x1;", "viewModelStoreOwner", "", "key", "Landroidx/lifecycle/u1$c;", "factory", "Lt5/a;", "extras", "b", "(Lkotlin/reflect/KClass;Landroidx/lifecycle/x1;Ljava/lang/String;Landroidx/lifecycle/u1$c;Lt5/a;Landroidx/compose/runtime/Composer;II)Landroidx/lifecycle/r1;", "a", "(Landroidx/lifecycle/x1;Lkotlin/reflect/KClass;Ljava/lang/String;Landroidx/lifecycle/u1$c;Lt5/a;)Landroidx/lifecycle/r1;", "lifecycle-viewmodel-compose"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt")
@SourceDebugExtension({"SMAP\nViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,175:1\n32#2:176\n69#2,2:177\n*S KotlinDebug\n*F\n+ 1 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n*L\n138#1:176\n138#1:177,2\n*E\n"})
final /* synthetic */ class e {
    public static final <VM extends r1> VM a(x1 x1Var, KClass<VM> kClass, String str, u1.c cVar, CreationExtras creationExtras) {
        u1 u1VarA;
        if (cVar != null) {
            u1VarA = u1.INSTANCE.a(x1Var.getViewModelStore(), cVar, creationExtras);
        } else {
            u1VarA = x1Var instanceof s ? u1.INSTANCE.a(x1Var.getViewModelStore(), ((s) x1Var).getDefaultViewModelProviderFactory(), creationExtras) : u1.Companion.d(u1.INSTANCE, x1Var, null, null, 6, null);
        }
        return str != null ? (VM) u1VarA.b(str, kClass) : (VM) u1VarA.c(kClass);
    }

    public static final <VM extends r1> VM b(KClass<VM> kClass, x1 x1Var, String str, u1.c cVar, CreationExtras creationExtras, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0 && (x1Var = b.f22232a.c(composer, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if ((i7 & 4) != 0) {
            str = null;
        }
        if ((i7 & 8) != 0) {
            cVar = null;
        }
        if ((i7 & 16) != 0) {
            creationExtras = x1Var instanceof s ? ((s) x1Var).getDefaultViewModelCreationExtras() : CreationExtras.b.f21989c;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1673618944, i6, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.kt:105)");
        }
        VM vm = (VM) d.a(x1Var, kClass, str, cVar, creationExtras);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return vm;
    }
}
