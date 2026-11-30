package androidx.p001lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import g9.g;
import g9.j;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B%\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\u000bJ/\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J-\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/lifecycle/i1;", "Landroidx/lifecycle/u1$e;", "Landroidx/lifecycle/u1$c;", "<init>", "()V", "Landroid/app/Application;", "application", "Lg9/j;", "owner", "Landroid/os/Bundle;", "defaultArgs", "(Landroid/app/Application;Lg9/j;Landroid/os/Bundle;)V", "Landroidx/lifecycle/r1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "Lt5/a;", "extras", "create", "(Lkotlin/reflect/KClass;Lt5/a;)Landroidx/lifecycle/r1;", "Ljava/lang/Class;", "(Ljava/lang/Class;Lt5/a;)Landroidx/lifecycle/r1;", "", "key", "b", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/r1;", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "viewModel", "", "a", "(Landroidx/lifecycle/r1;)V", "Landroid/app/Application;", "c", "Landroidx/lifecycle/u1$c;", "factory", "d", "Landroid/os/Bundle;", "Landroidx/lifecycle/u;", "e", "Landroidx/lifecycle/u;", "lifecycle", "Lg9/g;", "f", "Lg9/g;", "savedStateRegistry", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i1 extends u1.e implements u1.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Application application;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u1.c factory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Bundle defaultArgs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private u lifecycle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private g savedStateRegistry;

    public i1() {
        this.factory = new u1.a();
    }

    @Override // androidx.lifecycle.u1.e
    public void a(r1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.lifecycle != null) {
            g gVar = this.savedStateRegistry;
            Intrinsics.checkNotNull(gVar);
            u uVar = this.lifecycle;
            Intrinsics.checkNotNull(uVar);
            t.a(viewModel, gVar, uVar);
        }
    }

    public final <T extends r1> T b(String key, Class<T> modelClass) {
        T t6;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        u uVar = this.lifecycle;
        if (uVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.application == null) ? j1.c(modelClass, j1.f8460b) : j1.c(modelClass, j1.f8459a);
        if (constructorC == null) {
            return this.application != null ? (T) this.factory.create(modelClass) : (T) u1.d.INSTANCE.a().create(modelClass);
        }
        g gVar = this.savedStateRegistry;
        Intrinsics.checkNotNull(gVar);
        d1 d1VarB = t.b(gVar, uVar, key, this.defaultArgs);
        if (!zIsAssignableFrom || (application = this.application) == null) {
            t6 = (T) j1.d(modelClass, constructorC, d1VarB.getHandle());
        } else {
            Intrinsics.checkNotNull(application);
            t6 = (T) j1.d(modelClass, constructorC, application, d1VarB.getHandle());
        }
        t6.addCloseable("androidx.lifecycle.savedstate.vm.tag", d1VarB);
        return t6;
    }

    @Override // androidx.lifecycle.u1.c
    public <T extends r1> T create(KClass<T> modelClass, CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return (T) create(JvmClassMappingKt.getJavaClass(modelClass), extras);
    }

    @Override // androidx.lifecycle.u1.c
    public <T extends r1> T create(Class<T> modelClass, CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.a(u1.f8551c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(e1.f8415a) == null || extras.a(e1.f8416b) == null) {
            if (this.lifecycle != null) {
                return (T) b(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(u1.a.f8555e);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? j1.c(modelClass, j1.f8460b) : j1.c(modelClass, j1.f8459a);
        if (constructorC == null) {
            return (T) this.factory.create(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? (T) j1.d(modelClass, constructorC, e1.b(extras)) : (T) j1.d(modelClass, constructorC, application, e1.b(extras));
    }

    @SuppressLint({"LambdaLast"})
    public i1(Application application, j jVar, Bundle bundle) {
        u1.a aVar;
        Intrinsics.checkNotNullParameter(jVar, "owner");
        this.savedStateRegistry = jVar.getSavedStateRegistry();
        this.lifecycle = jVar.getLifecycle();
        this.defaultArgs = bundle;
        this.application = application;
        if (application != null) {
            aVar = u1.a.INSTANCE.a(application);
        } else {
            aVar = new u1.a();
        }
        this.factory = aVar;
    }

    @Override // androidx.lifecycle.u1.c
    public <T extends r1> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) b(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
