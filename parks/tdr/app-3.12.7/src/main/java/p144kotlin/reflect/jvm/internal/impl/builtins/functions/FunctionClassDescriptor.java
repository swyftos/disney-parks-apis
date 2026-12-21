package p144kotlin.reflect.jvm.internal.impl.builtins.functions;

import Pa.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import p144kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import p144kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import p144kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import p144kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import p144kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import p144kotlin.reflect.jvm.internal.impl.name.ClassId;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import p144kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import p144kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import p144kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p144kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import p144kotlin.reflect.jvm.internal.impl.types.SimpleType;
import p144kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import p144kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import p144kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import p144kotlin.reflect.jvm.internal.impl.types.Variance;
import p144kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import p144kotlin.reflect.jvm.internal.impl.utils.addToStdlib.AddToStdlibKt;
import p337za.G;

/* JADX INFO: compiled from: FunctionClassDescriptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class FunctionClassDescriptor extends AbstractClassDescriptor {
    public static final Companion Companion = new Companion(null);
    private static final ClassId functionClassId;
    private static final ClassId kFunctionClassId;
    private final int arity;
    private final PackageFragmentDescriptor containingDeclaration;
    private final FunctionClassKind functionKind;
    private final FunctionTypeKind functionTypeKind;
    private final FunctionClassScope memberScope;
    private final List<TypeParameterDescriptor> parameters;
    private final StorageManager storageManager;
    private final FunctionTypeConstructor typeConstructor;

    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private Companion() {
        }
    }

    static {
        FqName fqName = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        Name nameIdentifier = Name.identifier("Function");
        C4448t.e(nameIdentifier, "identifier(...)");
        functionClassId = new ClassId(fqName, nameIdentifier);
        FqName fqName2 = StandardNames.KOTLIN_REFLECT_FQ_NAME;
        Name nameIdentifier2 = Name.identifier("KFunction");
        C4448t.e(nameIdentifier2, "identifier(...)");
        kFunctionClassId = new ClassId(fqName2, nameIdentifier2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassDescriptor(StorageManager storageManager, PackageFragmentDescriptor containingDeclaration, FunctionTypeKind functionTypeKind, int i10) {
        super(storageManager, functionTypeKind.numberedClassName(i10));
        C4448t.f(storageManager, "storageManager");
        C4448t.f(containingDeclaration, "containingDeclaration");
        C4448t.f(functionTypeKind, "functionTypeKind");
        this.storageManager = storageManager;
        this.containingDeclaration = containingDeclaration;
        this.functionTypeKind = functionTypeKind;
        this.arity = i10;
        this.typeConstructor = new FunctionTypeConstructor();
        this.memberScope = new FunctionClassScope(storageManager, this);
        ArrayList arrayList = new ArrayList();
        e eVar = new e(1, i10);
        ArrayList arrayList2 = new ArrayList(C4423q.v(eVar, 10));
        Iterator<Integer> it = eVar.iterator();
        while (it.hasNext()) {
            int iA = ((K) it).a();
            Variance variance = Variance.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iA);
            _init_$typeParameter(arrayList, this, variance, sb2.toString());
            arrayList2.add(G.f62060a);
        }
        _init_$typeParameter(arrayList, this, Variance.OUT_VARIANCE, "R");
        this.parameters = C4423q.c1(arrayList);
        this.functionKind = FunctionClassKind.Companion.getFunctionClassKind(this.functionTypeKind);
    }

    private static final void _init_$typeParameter(ArrayList<TypeParameterDescriptor> arrayList, FunctionClassDescriptor functionClassDescriptor, Variance variance, String str) {
        arrayList.add(TypeParameterDescriptorImpl.createWithDefaultBound(functionClassDescriptor, Annotations.Companion.getEMPTY(), false, variance, Name.identifier(str), arrayList.size(), functionClassDescriptor.storageManager));
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return Annotations.Companion.getEMPTY();
    }

    public final int getArity() {
        return this.arity;
    }

    public Void getCompanionObjectDescriptor() {
        return null;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.parameters;
    }

    public final FunctionTypeKind getFunctionTypeKind() {
        return this.functionTypeKind;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return ClassKind.INTERFACE;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality getModality() {
        return Modality.ABSTRACT;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.NO_SOURCE;
        C4448t.e(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }

    public Void getUnsubstitutedPrimaryConstructor() {
        return null;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
        return null;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility PUBLIC = DescriptorVisibilities.PUBLIC;
        C4448t.e(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isActual() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isCompanionObject() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isData() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExpect() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isFun() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public boolean isInner() {
        return false;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isValue() {
        return false;
    }

    public String toString() {
        String strAsString = getName().asString();
        C4448t.e(strAsString, "asString(...)");
        return strAsString;
    }

    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    private final class FunctionTypeConstructor extends AbstractClassTypeConstructor {
        public FunctionTypeConstructor() {
            super(FunctionClassDescriptor.this.storageManager);
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected Collection<KotlinType> computeSupertypes() {
            List<ClassId> listN;
            FunctionTypeKind functionTypeKind = FunctionClassDescriptor.this.getFunctionTypeKind();
            FunctionTypeKind.Function function = FunctionTypeKind.Function.INSTANCE;
            if (C4448t.a(functionTypeKind, function)) {
                listN = C4423q.e(FunctionClassDescriptor.functionClassId);
            } else if (C4448t.a(functionTypeKind, FunctionTypeKind.KFunction.INSTANCE)) {
                listN = C4423q.n(FunctionClassDescriptor.kFunctionClassId, new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, function.numberedClassName(FunctionClassDescriptor.this.getArity())));
            } else {
                FunctionTypeKind.SuspendFunction suspendFunction = FunctionTypeKind.SuspendFunction.INSTANCE;
                if (C4448t.a(functionTypeKind, suspendFunction)) {
                    listN = C4423q.e(FunctionClassDescriptor.functionClassId);
                } else {
                    if (!C4448t.a(functionTypeKind, FunctionTypeKind.KSuspendFunction.INSTANCE)) {
                        AddToStdlibKt.shouldNotBeCalled$default(null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    listN = C4423q.n(FunctionClassDescriptor.kFunctionClassId, new ClassId(StandardNames.COROUTINES_PACKAGE_FQ_NAME, suspendFunction.numberedClassName(FunctionClassDescriptor.this.getArity())));
                }
            }
            ModuleDescriptor containingDeclaration = FunctionClassDescriptor.this.containingDeclaration.getContainingDeclaration();
            ArrayList arrayList = new ArrayList(C4423q.v(listN, 10));
            for (ClassId classId : listN) {
                ClassDescriptor classDescriptorFindClassAcrossModuleDependencies = FindClassInModuleKt.findClassAcrossModuleDependencies(containingDeclaration, classId);
                if (classDescriptorFindClassAcrossModuleDependencies == null) {
                    throw new IllegalStateException(("Built-in class " + classId + " not found").toString());
                }
                List listX0 = C4423q.X0(getParameters(), classDescriptorFindClassAcrossModuleDependencies.getTypeConstructor().getParameters().size());
                ArrayList arrayList2 = new ArrayList(C4423q.v(listX0, 10));
                Iterator it = listX0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).getDefaultType()));
                }
                arrayList.add(KotlinTypeFactory.simpleNotNullType(TypeAttributes.Companion.getEmpty(), classDescriptorFindClassAcrossModuleDependencies, arrayList2));
            }
            return C4423q.c1(arrayList);
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return FunctionClassDescriptor.this.parameters;
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return SupertypeLoopChecker.EMPTY.INSTANCE;
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public boolean isDenotable() {
            return true;
        }

        public String toString() {
            return mo10getDeclarationDescriptor().toString();
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, p144kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, p144kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: getDeclarationDescriptor */
        public FunctionClassDescriptor mo10getDeclarationDescriptor() {
            return FunctionClassDescriptor.this;
        }
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: getCompanionObjectDescriptor, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ClassDescriptor mo3getCompanionObjectDescriptor() {
        return (ClassDescriptor) getCompanionObjectDescriptor();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public List<ClassConstructorDescriptor> getConstructors() {
        return C4423q.k();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public PackageFragmentDescriptor getContainingDeclaration() {
        return this.containingDeclaration;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public List<ClassDescriptor> getSealedSubclasses() {
        return C4423q.k();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public MemberScope.Empty getStaticScope() {
        return MemberScope.Empty.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    public FunctionClassScope getUnsubstitutedMemberScope(KotlinTypeRefiner kotlinTypeRefiner) {
        C4448t.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.memberScope;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: getUnsubstitutedPrimaryConstructor, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ClassConstructorDescriptor mo4getUnsubstitutedPrimaryConstructor() {
        return (ClassConstructorDescriptor) getUnsubstitutedPrimaryConstructor();
    }
}
