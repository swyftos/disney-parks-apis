package androidx.p001lifecycle;

import android.os.Bundle;
import g9.g;
import g9.j;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014\"\u001e\u0010\u0017\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001f\u001a\u00020\u001c*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lg9/j;", "Landroidx/lifecycle/x1;", "T", "", "c", "(Lg9/j;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "defaultArgs", "Landroidx/lifecycle/b1;", "a", "(Lg9/j;Landroidx/lifecycle/x1;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/b1;", "Lt5/a;", "b", "(Lt5/a;)Landroidx/lifecycle/b1;", "Lt5/a$c;", "Lt5/a$c;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/h1;", "e", "(Landroidx/lifecycle/x1;)Landroidx/lifecycle/h1;", "savedStateHandlesVM", "Landroidx/lifecycle/g1;", "d", "(Lg9/j;)Landroidx/lifecycle/g1;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "SavedStateHandleSupport")
@SourceDebugExtension({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion\n*L\n1#1,241:1\n1#2:242\n72#3:243\n72#3:244\n72#3:245\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n*L\n231#1:243\n236#1:244\n240#1:245\n*E\n"})
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public static final CreationExtras.c<j> f8415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public static final CreationExtras.c<x1> f8416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public static final CreationExtras.c<Bundle> f8417c;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/lifecycle/e1$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "Lt5/a;", "extras", "create", "(Lkotlin/reflect/KClass;Lt5/a;)Landroidx/lifecycle/r1;", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements u1.c {
        a() {
        }

        @Override // androidx.lifecycle.u1.c
        public <T extends r1> T create(KClass<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new h1();
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/e1$b", "Lt5/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCreationExtras.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion$Key$1\n*L\n1#1,153:1\n*E\n"})
    public static final class b implements CreationExtras.c<j> {
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/e1$c", "Lt5/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCreationExtras.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion$Key$1\n*L\n1#1,153:1\n*E\n"})
    public static final class c implements CreationExtras.c<x1> {
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/e1$d", "Lt5/a$c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCreationExtras.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion$Key$1\n*L\n1#1,153:1\n*E\n"})
    public static final class d implements CreationExtras.c<Bundle> {
    }

    static {
        CreationExtras.Companion companion = CreationExtras.INSTANCE;
        f8415a = new b();
        f8416b = new c();
        f8417c = new d();
    }

    private static final b1 a(j jVar, x1 x1Var, String str, Bundle bundle) {
        g1 g1VarD = d(jVar);
        h1 h1VarE = e(x1Var);
        b1 b1Var = h1VarE.E().get(str);
        if (b1Var != null) {
            return b1Var;
        }
        b1 b1VarA = b1.INSTANCE.a(g1VarD.b(str), bundle);
        h1VarE.E().put(str, b1VarA);
        return b1VarA;
    }

    public static final b1 b(CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(creationExtras, "<this>");
        j jVar = (j) creationExtras.a(f8415a);
        if (jVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        x1 x1Var = (x1) creationExtras.a(f8416b);
        if (x1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) creationExtras.a(f8417c);
        String str = (String) creationExtras.a(u1.f8551c);
        if (str != null) {
            return a(jVar, x1Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final <T extends j & x1> void c(T t6) {
        Intrinsics.checkNotNullParameter(t6, "<this>");
        u.b bVar = t6.getLifecycle().getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String();
        if (bVar != u.b.INITIALIZED && bVar != u.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t6.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            g1 g1Var = new g1(t6.getSavedStateRegistry(), t6);
            t6.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", g1Var);
            t6.getLifecycle().a(new c1(g1Var));
        }
    }

    public static final g1 d(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        g.b bVarB = jVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        g1 g1Var = bVarB instanceof g1 ? (g1) bVarB : null;
        if (g1Var != null) {
            return g1Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final h1 e(x1 x1Var) {
        Intrinsics.checkNotNullParameter(x1Var, "<this>");
        return (h1) u1.Companion.d(u1.INSTANCE, x1Var, new a(), null, 4, null).b("androidx.lifecycle.internal.SavedStateHandlesVM", Reflection.getOrCreateKotlinClass(h1.class));
    }
}
