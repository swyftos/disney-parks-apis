package f50;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R3\u0010\u000b\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\b¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lf50/c;", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "providers", "Ljava/util/Map;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements u1.c {

    @NotNull
    private final Map<Class<? extends r1>, Provider<r1>> providers;

    @NotNull
    public /* bridge */ <T extends r1> T create(@NotNull Class<T> cls, @NotNull z5.a aVar) {
        return (T) super.create(cls, aVar);
    }

    @NotNull
    public /* bridge */ <T extends r1> T create(@NotNull KClass<T> kClass, @NotNull z5.a aVar) {
        return (T) super.create(kClass, aVar);
    }

    @NotNull
    public <T extends r1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Provider<r1> value = this.providers.get(modelClass);
        if (value == null) {
            for (Map.Entry<Class<? extends r1>, Provider<r1>> entry : this.providers.entrySet()) {
                if (modelClass.isAssignableFrom(entry.getKey())) {
                    value = entry.getValue();
                    break;
                }
            }
        }
        Intrinsics.checkNotNull(value);
        Object obj = value.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.disney.wdpro.qr_core.di.QRCodeViewModelFactory.create");
        return (T) obj;
    }
}
