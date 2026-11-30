package u5;

import androidx.compose.runtime.Composer;
import androidx.p001lifecycle.r1;
import androidx.p001lifecycle.s;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.x1;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/x1;", "viewModelStoreOwner", "", "key", "Landroidx/lifecycle/u1$c;", "factory", "Lt5/a;", "extras", "a", "(Ljava/lang/Class;Landroidx/lifecycle/x1;Ljava/lang/String;Landroidx/lifecycle/u1$c;Lt5/a;Landroidx/compose/runtime/Composer;II)Landroidx/lifecycle/r1;", "lifecycle-viewmodel-compose"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt")
final /* synthetic */ class f {
    public static final <VM extends r1> VM a(Class<VM> cls, x1 x1Var, String str, u1.c cVar, CreationExtras creationExtras, Composer composer, int i6, int i7) {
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
            androidx.compose.runtime.d.Y(-1566358618, i6, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.android.kt:118)");
        }
        VM vm = (VM) d.a(x1Var, JvmClassMappingKt.getKotlinClass(cls), str, cVar, creationExtras);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return vm;
    }
}
