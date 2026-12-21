package androidx.p013lifecycle;

import R1.c;
import android.os.Bundle;
import androidx.savedstate.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSavedStateViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0013B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006&"}, d2 = {"Landroidx/lifecycle/a;", "Landroidx/lifecycle/K$d;", "Landroidx/lifecycle/K$b;", "LR1/c;", "owner", "Landroid/os/Bundle;", "defaultArgs", "<init>", "(LR1/c;Landroid/os/Bundle;)V", "Landroidx/lifecycle/I;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "d", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/I;", "LG0/a;", "extras", "a", "(Ljava/lang/Class;LG0/a;)Landroidx/lifecycle/I;", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "Landroidx/lifecycle/A;", "handle", "e", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/A;)Landroidx/lifecycle/I;", "viewModel", "Lza/G;", "c", "(Landroidx/lifecycle/I;)V", "Landroidx/savedstate/a;", "Landroidx/savedstate/a;", "savedStateRegistry", "Landroidx/lifecycle/h;", "Landroidx/lifecycle/h;", "lifecycle", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public abstract class AbstractC2328a extends K.d implements K.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a savedStateRegistry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AbstractC2335h lifecycle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Bundle defaultArgs;

    public AbstractC2328a(c owner, Bundle bundle) {
        C4448t.f(owner, "owner");
        this.savedStateRegistry = owner.getSavedStateRegistry();
        this.lifecycle = owner.getLifecycle();
        this.defaultArgs = bundle;
    }

    private final <T extends I> T d(String key, Class<T> modelClass) {
        a aVar = this.savedStateRegistry;
        C4448t.c(aVar);
        AbstractC2335h abstractC2335h = this.lifecycle;
        C4448t.c(abstractC2335h);
        SavedStateHandleController savedStateHandleControllerB = LegacySavedStateHandleController.b(aVar, abstractC2335h, key, this.defaultArgs);
        T t10 = (T) e(key, modelClass, savedStateHandleControllerB.getHandle());
        t10.v("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerB);
        return t10;
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T a(Class<T> modelClass, G0.a extras) {
        C4448t.f(modelClass, "modelClass");
        C4448t.f(extras, "extras");
        String str = (String) extras.a(K.c.f19043d);
        if (str != null) {
            return this.savedStateRegistry != null ? (T) d(str, modelClass) : (T) e(str, modelClass, B.a(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T b(Class<T> modelClass) {
        C4448t.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.lifecycle != null) {
            return (T) d(canonicalName, modelClass);
        }
        throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.K.d
    public void c(I viewModel) {
        C4448t.f(viewModel, "viewModel");
        a aVar = this.savedStateRegistry;
        if (aVar != null) {
            C4448t.c(aVar);
            AbstractC2335h abstractC2335h = this.lifecycle;
            C4448t.c(abstractC2335h);
            LegacySavedStateHandleController.a(viewModel, aVar, abstractC2335h);
        }
    }

    protected abstract <T extends I> T e(String key, Class<T> modelClass, A handle);
}
