package b6;

import androidx.view.r1;
import androidx.view.s;
import androidx.view.u1;
import androidx.view.x1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import z5.CreationExtras;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJK\u0010\u001d\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u001b\u001a\u00020\u00182\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u001c\"\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lb6/j;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroidx/lifecycle/r1;", "T", "Lkotlin/reflect/KClass;", "modelClass", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "VM", "f", "()Landroidx/lifecycle/r1;", ResidentOffersDataFactory.EMPTY_STRING, "Lz5/f;", "initializers", "Landroidx/lifecycle/u1$c;", "a", "(Ljava/util/Collection;)Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/x1;", "owner", "d", "(Landroidx/lifecycle/x1;)Landroidx/lifecycle/u1$c;", "Lz5/a;", "c", "(Landroidx/lifecycle/x1;)Lz5/a;", "extras", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lkotlin/reflect/KClass;Lz5/a;[Lz5/f;)Landroidx/lifecycle/r1;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelProviders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviders.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviders\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n37#2,2:92\n1310#3,2:94\n*S KotlinDebug\n*F\n+ 1 ViewModelProviders.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviders\n*L\n58#1:92,2\n85#1:94,2\n*E\n"})
public final class j {

    @NotNull
    public static final j a = new j();

    private j() {
    }

    @NotNull
    public final u1.c a(@NotNull Collection<? extends z5.f<?>> initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        z5.f[] fVarArr = (z5.f[]) initializers.toArray(new z5.f[0]);
        return new z5.b((z5.f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }

    @NotNull
    public final <VM extends r1> VM b(@NotNull KClass<VM> modelClass, @NotNull CreationExtras extras, @NotNull z5.f<?>... initializers) {
        VM vm;
        z5.f<?> fVar;
        Function1<CreationExtras, T> function1B;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        int length = initializers.length;
        int i = 0;
        while (true) {
            vm = null;
            if (i >= length) {
                fVar = null;
                break;
            }
            fVar = initializers[i];
            if (Intrinsics.areEqual(fVar.a(), modelClass)) {
                break;
            }
            i++;
        }
        if (fVar != null && (function1B = fVar.b()) != 0) {
            vm = (VM) function1B.invoke(extras);
        }
        if (vm != null) {
            return vm;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + a.a(modelClass)).toString());
    }

    @NotNull
    public final CreationExtras c(@NotNull x1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof s ? ((s) owner).getDefaultViewModelCreationExtras() : CreationExtras.b.c;
    }

    @NotNull
    public final u1.c d(@NotNull x1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof s ? ((s) owner).getDefaultViewModelProviderFactory() : d.b;
    }

    @NotNull
    public final <T extends r1> String e(@NotNull KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String strA = a.a(modelClass);
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strA;
    }

    @NotNull
    public final <VM extends r1> VM f() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
