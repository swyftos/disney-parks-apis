package androidx.p013lifecycle;

import R1.c;
import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.a;
import java.lang.reflect.Constructor;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: SavedStateViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B%\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\u000bJ/\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/lifecycle/E;", "Landroidx/lifecycle/K$d;", "Landroidx/lifecycle/K$b;", "<init>", "()V", "Landroid/app/Application;", "application", "LR1/c;", "owner", "Landroid/os/Bundle;", "defaultArgs", "(Landroid/app/Application;LR1/c;Landroid/os/Bundle;)V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "LG0/a;", "extras", "a", "(Ljava/lang/Class;LG0/a;)Landroidx/lifecycle/I;", "", "key", "d", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/I;", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "viewModel", "Lza/G;", "c", "(Landroidx/lifecycle/I;)V", "Landroid/app/Application;", "Landroidx/lifecycle/K$b;", "factory", "Landroid/os/Bundle;", "Landroidx/lifecycle/h;", "e", "Landroidx/lifecycle/h;", "lifecycle", "Landroidx/savedstate/a;", "f", "Landroidx/savedstate/a;", "savedStateRegistry", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class E extends K.d implements K.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Application application;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final K.b factory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Bundle defaultArgs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private AbstractC2335h lifecycle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a savedStateRegistry;

    public E() {
        this.factory = new K.a();
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T a(Class<T> modelClass, G0.a extras) {
        C4448t.f(modelClass, "modelClass");
        C4448t.f(extras, "extras");
        String str = (String) extras.a(K.c.f19043d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(B.f18987a) == null || extras.a(B.f18988b) == null) {
            if (this.lifecycle != null) {
                return (T) d(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(K.a.f19036h);
        boolean zIsAssignableFrom = C2329b.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? F.c(modelClass, F.f19007b) : F.c(modelClass, F.f19006a);
        if (constructorC == null) {
            return (T) this.factory.a(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? (T) F.d(modelClass, constructorC, B.a(extras)) : (T) F.d(modelClass, constructorC, application, B.a(extras));
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T b(Class<T> modelClass) {
        C4448t.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.K.d
    public void c(I viewModel) {
        C4448t.f(viewModel, "viewModel");
        if (this.lifecycle != null) {
            a aVar = this.savedStateRegistry;
            C4448t.c(aVar);
            AbstractC2335h abstractC2335h = this.lifecycle;
            C4448t.c(abstractC2335h);
            LegacySavedStateHandleController.a(viewModel, aVar, abstractC2335h);
        }
    }

    public final <T extends I> T d(String key, Class<T> modelClass) {
        T t10;
        Application application;
        C4448t.f(key, "key");
        C4448t.f(modelClass, "modelClass");
        AbstractC2335h abstractC2335h = this.lifecycle;
        if (abstractC2335h == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C2329b.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.application == null) ? F.c(modelClass, F.f19007b) : F.c(modelClass, F.f19006a);
        if (constructorC == null) {
            return this.application != null ? (T) this.factory.b(modelClass) : (T) K.c.INSTANCE.a().b(modelClass);
        }
        a aVar = this.savedStateRegistry;
        C4448t.c(aVar);
        SavedStateHandleController savedStateHandleControllerB = LegacySavedStateHandleController.b(aVar, abstractC2335h, key, this.defaultArgs);
        if (!zIsAssignableFrom || (application = this.application) == null) {
            t10 = (T) F.d(modelClass, constructorC, savedStateHandleControllerB.getHandle());
        } else {
            C4448t.c(application);
            t10 = (T) F.d(modelClass, constructorC, application, savedStateHandleControllerB.getHandle());
        }
        t10.v("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerB);
        return t10;
    }

    @SuppressLint({"LambdaLast"})
    public E(Application application, c owner, Bundle bundle) {
        K.a aVar;
        C4448t.f(owner, "owner");
        this.savedStateRegistry = owner.getSavedStateRegistry();
        this.lifecycle = owner.getLifecycle();
        this.defaultArgs = bundle;
        this.application = application;
        if (application != null) {
            aVar = K.a.INSTANCE.b(application);
        } else {
            aVar = new K.a();
        }
        this.factory = aVar;
    }
}
