package androidx.p013lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: ViewModelProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0012\u0016\u001a\u001cB#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\rJ(\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0097\u0002¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0097\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/K;", "", "Landroidx/lifecycle/M;", "store", "Landroidx/lifecycle/K$b;", "factory", "LG0/a;", "defaultCreationExtras", "<init>", "(Landroidx/lifecycle/M;Landroidx/lifecycle/K$b;LG0/a;)V", "Landroidx/lifecycle/N;", "owner", "(Landroidx/lifecycle/N;)V", "(Landroidx/lifecycle/N;Landroidx/lifecycle/K$b;)V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "", "key", "b", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/I;", "Landroidx/lifecycle/M;", "Landroidx/lifecycle/K$b;", "c", "LG0/a;", "d", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final M store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b factory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final G0.a defaultCreationExtras;

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/lifecycle/K$b;", "", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "LG0/a;", "extras", "a", "(Ljava/lang/Class;LG0/a;)Landroidx/lifecycle/I;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f19040a;

        /* JADX INFO: renamed from: androidx.lifecycle.K$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ViewModelProvider.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/K$b$a;", "", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f19040a = new Companion();

            private Companion() {
            }
        }

        default <T extends I> T a(Class<T> modelClass, G0.a extras) {
            C4448t.f(modelClass, "modelClass");
            C4448t.f(extras, "extras");
            return (T) b(modelClass);
        }

        default <T extends I> T b(Class<T> modelClass) {
            C4448t.f(modelClass, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \b2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/K$c;", "Landroidx/lifecycle/K$b;", "<init>", "()V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "a", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static class c implements b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static c f19042c;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G0.a.b<String> f19043d = Companion.C0222a.f19044a;

        /* JADX INFO: renamed from: androidx.lifecycle.K$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ViewModelProvider.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/K$c$a;", "", "<init>", "()V", "Landroidx/lifecycle/K$c;", "a", "()Landroidx/lifecycle/K$c;", "getInstance$annotations", "instance", "LG0/a$b;", "", "VIEW_MODEL_KEY", "LG0/a$b;", "sInstance", "Landroidx/lifecycle/K$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: androidx.lifecycle.K$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ViewModelProvider.kt */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/K$c$a$a;", "LG0/a$b;", "", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
            private static final class C0222a implements G0.a.b<String> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0222a f19044a = new C0222a();

                private C0222a() {
                }
            }

            public /* synthetic */ Companion(C4440k c4440k) {
                this();
            }

            public final c a() {
                if (c.f19042c == null) {
                    c.f19042c = new c();
                }
                c cVar = c.f19042c;
                C4448t.c(cVar);
                return cVar;
            }

            private Companion() {
            }
        }

        @Override // androidx.lifecycle.K.b
        public <T extends I> T b(Class<T> modelClass) throws InvocationTargetException {
            C4448t.f(modelClass, "modelClass");
            try {
                T tNewInstance = modelClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                C4448t.e(tNewInstance, "{\n                modelC…wInstance()\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            }
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/K$d;", "", "<init>", "()V", "Landroidx/lifecycle/I;", "viewModel", "Lza/G;", "c", "(Landroidx/lifecycle/I;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static class d {
        public void c(I viewModel) {
            C4448t.f(viewModel, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K(M store, b factory) {
        this(store, factory, null, 4, null);
        C4448t.f(store, "store");
        C4448t.f(factory, "factory");
    }

    public <T extends I> T a(Class<T> modelClass) {
        C4448t.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <T extends I> T b(String key, Class<T> modelClass) {
        T t10;
        C4448t.f(key, "key");
        C4448t.f(modelClass, "modelClass");
        T t11 = (T) this.store.b(key);
        if (!modelClass.isInstance(t11)) {
            G0.d dVar = new G0.d(this.defaultCreationExtras);
            dVar.c(c.f19043d, key);
            try {
                t10 = (T) this.factory.a(modelClass, dVar);
            } catch (AbstractMethodError unused) {
                t10 = (T) this.factory.b(modelClass);
            }
            this.store.d(key, t10);
            return t10;
        }
        Object obj = this.factory;
        d dVar2 = obj instanceof d ? (d) obj : null;
        if (dVar2 != null) {
            C4448t.c(t11);
            dVar2.c(t11);
        }
        C4448t.d(t11, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return t11;
    }

    /* JADX INFO: compiled from: ViewModelProvider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u0013B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/K$a;", "Landroidx/lifecycle/K$c;", "Landroid/app/Application;", "application", "", "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "app", "g", "(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/I;", "LG0/a;", "extras", "a", "(Ljava/lang/Class;LG0/a;)Landroidx/lifecycle/I;", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "e", "Landroid/app/Application;", "f", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static class a extends c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static a f19035g;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Application application;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G0.a.b<Application> f19036h = Companion.C0221a.f19038a;

        /* JADX INFO: renamed from: androidx.lifecycle.K$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: ViewModelProvider.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/lifecycle/K$a$a;", "", "<init>", "()V", "Landroidx/lifecycle/N;", "owner", "Landroidx/lifecycle/K$b;", "a", "(Landroidx/lifecycle/N;)Landroidx/lifecycle/K$b;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/K$a;", "b", "(Landroid/app/Application;)Landroidx/lifecycle/K$a;", "LG0/a$b;", "APPLICATION_KEY", "LG0/a$b;", "", "DEFAULT_KEY", "Ljava/lang/String;", "sInstance", "Landroidx/lifecycle/K$a;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: androidx.lifecycle.K$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ViewModelProvider.kt */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/K$a$a$a;", "LG0/a$b;", "Landroid/app/Application;", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
            private static final class C0221a implements G0.a.b<Application> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0221a f19038a = new C0221a();

                private C0221a() {
                }
            }

            public /* synthetic */ Companion(C4440k c4440k) {
                this();
            }

            public final b a(N owner) {
                C4448t.f(owner, "owner");
                return owner instanceof InterfaceC2334g ? ((InterfaceC2334g) owner).getDefaultViewModelProviderFactory() : c.INSTANCE.a();
            }

            public final a b(Application application) {
                C4448t.f(application, "application");
                if (a.f19035g == null) {
                    a.f19035g = new a(application);
                }
                a aVar = a.f19035g;
                C4448t.c(aVar);
                return aVar;
            }

            private Companion() {
            }
        }

        private a(Application application, int i10) {
            this.application = application;
        }

        private final <T extends I> T g(Class<T> modelClass, Application app) {
            if (!C2329b.class.isAssignableFrom(modelClass)) {
                return (T) super.b(modelClass);
            }
            try {
                T tNewInstance = modelClass.getConstructor(Application.class).newInstance(app);
                C4448t.e(tNewInstance, "{\n                try {\n…          }\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e13);
            }
        }

        @Override // androidx.lifecycle.K.b
        public <T extends I> T a(Class<T> modelClass, G0.a extras) {
            C4448t.f(modelClass, "modelClass");
            C4448t.f(extras, "extras");
            if (this.application != null) {
                return (T) b(modelClass);
            }
            Application application = (Application) extras.a(f19036h);
            if (application != null) {
                return (T) g(modelClass, application);
            }
            if (C2329b.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.b(modelClass);
        }

        @Override // androidx.lifecycle.K.c, androidx.lifecycle.K.b
        public <T extends I> T b(Class<T> modelClass) {
            C4448t.f(modelClass, "modelClass");
            Application application = this.application;
            if (application != null) {
                return (T) g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            C4448t.f(application, "application");
        }
    }

    public K(M store, b factory, G0.a defaultCreationExtras) {
        C4448t.f(store, "store");
        C4448t.f(factory, "factory");
        C4448t.f(defaultCreationExtras, "defaultCreationExtras");
        this.store = store;
        this.factory = factory;
        this.defaultCreationExtras = defaultCreationExtras;
    }

    public /* synthetic */ K(M m10, b bVar, G0.a aVar, int i10, C4440k c4440k) {
        this(m10, bVar, (i10 & 4) != 0 ? G0.a.C0036a.f2236b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K(N owner) {
        this(owner.getViewModelStore(), a.INSTANCE.a(owner), L.a(owner));
        C4448t.f(owner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K(N owner, b factory) {
        this(owner.getViewModelStore(), factory, L.a(owner));
        C4448t.f(owner, "owner");
        C4448t.f(factory, "factory");
    }
}
