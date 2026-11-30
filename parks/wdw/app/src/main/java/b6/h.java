package b6;

import androidx.view.r1;
import androidx.view.u1;
import androidx.view.w1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import z5.CreationExtras;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"Lb6/h;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/lifecycle/w1;", "store", "Landroidx/lifecycle/u1$c;", "factory", "Lz5/a;", "defaultExtras", "<init>", "(Landroidx/lifecycle/w1;Landroidx/lifecycle/u1$c;Lz5/a;)V", "Landroidx/lifecycle/r1;", "T", "Lkotlin/reflect/KClass;", "modelClass", ResidentOffersDataFactory.EMPTY_STRING, "key", "d", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Landroidx/lifecycle/r1;", "a", "Landroidx/lifecycle/w1;", "b", "Landroidx/lifecycle/u1$c;", "c", "Lz5/a;", "Lb6/f;", "Lb6/f;", "lock", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviderImpl\n+ 2 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n*L\n1#1,84:1\n38#2:85\n23#3:86\n*S KotlinDebug\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviderImpl\n*L\n47#1:85\n47#1:86\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final w1 store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final u1.c factory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final CreationExtras defaultExtras;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final f lock;

    public h(@NotNull w1 w1Var, @NotNull u1.c cVar, @NotNull CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(w1Var, "store");
        Intrinsics.checkNotNullParameter(cVar, "factory");
        Intrinsics.checkNotNullParameter(creationExtras, "defaultExtras");
        this.store = w1Var;
        this.factory = cVar;
        this.defaultExtras = creationExtras;
        this.lock = new f();
    }

    public static /* synthetic */ r1 e(h hVar, KClass kClass, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = j.a.e(kClass);
        }
        return hVar.d(kClass, str);
    }

    @NotNull
    public final <T extends r1> T d(@NotNull KClass<T> modelClass, @NotNull String key) {
        T t;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            try {
                t = (T) this.store.b(key);
                if (modelClass.isInstance(t)) {
                    if (this.factory instanceof u1.e) {
                        u1.e eVar = (u1.e) this.factory;
                        Intrinsics.checkNotNull(t);
                        eVar.a(t);
                    }
                    Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    z5.d dVar = new z5.d(this.defaultExtras);
                    dVar.c(u1.c, key);
                    t = (T) i.a(this.factory, modelClass, dVar);
                    this.store.d(key, t);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t;
    }
}
