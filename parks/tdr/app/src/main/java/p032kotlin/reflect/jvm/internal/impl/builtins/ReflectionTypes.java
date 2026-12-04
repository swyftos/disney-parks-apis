package p032kotlin.reflect.jvm.internal.impl.builtins;

import Ka.a;
import Qa.m;
import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.H;
import p032kotlin.jvm.internal.O;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import p032kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import p032kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import p032kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import p032kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import p079za.k;
import p079za.l;
import p079za.o;

/* JADX INFO: compiled from: ReflectionTypes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ReflectionTypes {
    static final /* synthetic */ m<Object>[] $$delegatedProperties = {O.g(new H(ReflectionTypes.class, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), O.g(new H(ReflectionTypes.class, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0))};
    public static final Companion Companion = new Companion(null);
    private final ClassLookup kClass$delegate;
    private final ClassLookup kMutableProperty0$delegate;
    private final ClassLookup kMutableProperty1$delegate;
    private final ClassLookup kMutableProperty2$delegate;
    private final ClassLookup kProperty$delegate;
    private final ClassLookup kProperty0$delegate;
    private final ClassLookup kProperty1$delegate;
    private final ClassLookup kProperty2$delegate;
    private final k kotlinReflectScope$delegate;
    private final NotFoundClasses notFoundClasses;

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    private static final class ClassLookup {
        private final int numberOfTypeParameters;

        public ClassLookup(int i) {
            this.numberOfTypeParameters = i;
        }

        public final ClassDescriptor getValue(ReflectionTypes types, m<?> property) {
            C1346t.f(types, "types");
            C1346t.f(property, "property");
            return types.find(CapitalizeDecapitalizeKt.capitalizeAsciiOnly(property.getName()), this.numberOfTypeParameters);
        }
    }

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final KotlinType createKPropertyStarType(ModuleDescriptor module) {
            C1346t.f(module, "module");
            ClassDescriptor classDescriptorFindClassAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(module, StandardNames.FqNames.kProperty);
            if (classDescriptorFindClassAcrossModuleDependencies == null) {
                return null;
            }
            TypeAttributes empty = TypeAttributes.Companion.getEmpty();
            List<TypeParameterDescriptor> parameters = classDescriptorFindClassAcrossModuleDependencies.getTypeConstructor().getParameters();
            C1346t.e(parameters, "getParameters(...)");
            Object objO0 = C1321q.O0(parameters);
            C1346t.e(objO0, "single(...)");
            return KotlinTypeFactory.simpleNotNullType(empty, classDescriptorFindClassAcrossModuleDependencies, C1321q.e(new StarProjectionImpl((TypeParameterDescriptor) objO0)));
        }

        private Companion() {
        }
    }

    public ReflectionTypes(final ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        C1346t.f(module, "module");
        C1346t.f(notFoundClasses, "notFoundClasses");
        this.notFoundClasses = notFoundClasses;
        this.kotlinReflectScope$delegate = l.b(o.PUBLICATION, new a(module) { // from class: kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes$$Lambda$0
            private final ModuleDescriptor arg$0;

            {
                this.arg$0 = module;
            }

            @Override // Ka.a
            public Object invoke() {
                return ReflectionTypes.kotlinReflectScope_delegate$lambda$0(this.arg$0);
            }
        });
        this.kClass$delegate = new ClassLookup(1);
        this.kProperty$delegate = new ClassLookup(1);
        this.kProperty0$delegate = new ClassLookup(1);
        this.kProperty1$delegate = new ClassLookup(2);
        this.kProperty2$delegate = new ClassLookup(3);
        this.kMutableProperty0$delegate = new ClassLookup(1);
        this.kMutableProperty1$delegate = new ClassLookup(2);
        this.kMutableProperty2$delegate = new ClassLookup(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassDescriptor find(String str, int i) {
        Name nameIdentifier = Name.identifier(str);
        C1346t.e(nameIdentifier, "identifier(...)");
        ClassifierDescriptor classifierDescriptorMo11getContributedClassifier = getKotlinReflectScope().mo11getContributedClassifier(nameIdentifier, NoLookupLocation.FROM_REFLECTION);
        ClassDescriptor classDescriptor = classifierDescriptorMo11getContributedClassifier instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo11getContributedClassifier : null;
        return classDescriptor == null ? this.notFoundClasses.getClass(new ClassId(StandardNames.KOTLIN_REFLECT_FQ_NAME, nameIdentifier), C1321q.e(Integer.valueOf(i))) : classDescriptor;
    }

    private final MemberScope getKotlinReflectScope() {
        return (MemberScope) this.kotlinReflectScope$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope kotlinReflectScope_delegate$lambda$0(ModuleDescriptor moduleDescriptor) {
        return moduleDescriptor.getPackage(StandardNames.KOTLIN_REFLECT_FQ_NAME).getMemberScope();
    }

    public final ClassDescriptor getKClass() {
        return this.kClass$delegate.getValue(this, $$delegatedProperties[0]);
    }
}
