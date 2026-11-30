package v5;

import androidx.p001lifecycle.r1;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.w1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"Lv5/h;", "", "Landroidx/lifecycle/w1;", "store", "Landroidx/lifecycle/u1$c;", "factory", "Lt5/a;", "defaultExtras", "<init>", "(Landroidx/lifecycle/w1;Landroidx/lifecycle/u1$c;Lt5/a;)V", "Landroidx/lifecycle/r1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "", "key", "d", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Landroidx/lifecycle/r1;", "a", "Landroidx/lifecycle/w1;", "b", "Landroidx/lifecycle/u1$c;", "c", "Lt5/a;", "Lv5/f;", "Lv5/f;", "lock", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviderImpl\n+ 2 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n*L\n1#1,84:1\n38#2:85\n23#3:86\n*S KotlinDebug\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviderImpl\n*L\n47#1:85\n47#1:86\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w1 store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u1.c factory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CreationExtras defaultExtras;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f lock;

    public h(w1 w1Var, u1.c cVar, CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(w1Var, "store");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(creationExtras, "defaultExtras");
        this.store = w1Var;
        this.factory = cVar;
        this.defaultExtras = creationExtras;
        this.lock = new f();
    }

    public static /* synthetic */ r1 e(h hVar, KClass kClass, String str, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str = j.f22341a.e(kClass);
        }
        return hVar.d(kClass, str);
    }

    public final <T extends r1> T d(KClass<T> modelClass, String key) {
        T t6;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            try {
                t6 = (T) this.store.b(key);
                if (modelClass.isInstance(t6)) {
                    if (this.factory instanceof u1.e) {
                        u1.e eVar = (u1.e) this.factory;
                        Intrinsics.checkNotNull(t6);
                        eVar.a(t6);
                    }
                    Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    t5.d dVar = new t5.d(this.defaultExtras);
                    dVar.c(u1.f8551c, key);
                    t6 = (T) i.a(this.factory, modelClass, dVar);
                    this.store.d(key, t6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t6;
    }
}
