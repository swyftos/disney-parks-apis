package b6;

import androidx.view.r1;
import androidx.view.u1;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import z5.CreationExtras;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/u1$c;", "factory", "Lkotlin/reflect/KClass;", "modelClass", "Lz5/a;", "extras", "a", "(Landroidx/lifecycle/u1$c;Lkotlin/reflect/KClass;Lz5/a;)Landroidx/lifecycle/r1;", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class i {
    @NotNull
    public static final <VM extends r1> VM a(@NotNull u1.c cVar, @NotNull KClass<VM> kClass, @NotNull CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(kClass, "modelClass");
        Intrinsics.checkNotNullParameter(creationExtras, "extras");
        try {
            try {
                return (VM) cVar.create(kClass, creationExtras);
            } catch (AbstractMethodError unused) {
                return (VM) cVar.create(JvmClassMappingKt.getJavaClass(kClass));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) cVar.create(JvmClassMappingKt.getJavaClass(kClass), creationExtras);
        }
    }
}
