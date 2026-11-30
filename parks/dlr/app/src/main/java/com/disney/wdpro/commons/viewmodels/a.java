package com.disney.wdpro.commons.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B0\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/viewmodels/a;", "Landroidx/lifecycle/u1$c;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/r1;", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "providers", "<init>", "(Ljava/util/Map;)V", "T", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "Ljava/util/Map;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements u1.c {

    @NotNull
    private final Map<Class<? extends r1>, Provider<r1>> providers;

    @Inject
    public a(@NotNull Map<Class<? extends r1>, Provider<r1>> map) {
        Intrinsics.checkNotNullParameter(map, "providers");
        this.providers = map;
    }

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
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.disney.wdpro.commons.viewmodels.ViewModelFactory.create");
        return (T) obj;
    }
}
