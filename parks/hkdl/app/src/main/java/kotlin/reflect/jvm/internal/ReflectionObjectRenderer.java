package kotlin.reflect.jvm.internal;

import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.full.KCallables;
import kotlin.reflect.jvm.KClassesJvm;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.RenderingUtilsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006*\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\u00020\n*\u00060\u0005j\u0002`\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J\u001c\u0010\r\u001a\u00020\n*\u00060\u0005j\u0002`\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J\u0018\u0010\u000e\u001a\u00020\n*\u00060\u0005j\u0002`\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0014\u0010\u0011\u001a\u00020\u00102\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J\u0012\u0010\u0012\u001a\u00020\u00102\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014J\u0012\u0010\u0015\u001a\u00020\u00102\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017J\u0012\u0010\u0018\u001a\u00020\u00102\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0017J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\bJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eJ\u001e\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020!2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#H\u0002J\u0018\u0010$\u001a\u00020\n*\u00060\u0005j\u0002`\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J:\u0010%\u001a\u00020\n*\u00060\u0005j\u0002`\u00062\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010&\u001a\u00020 2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020+H\u0002J&\u0010,\u001a\u00020\n*\u00060\u0005j\u0002`\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0010H\u0002¨\u00061"}, d2 = {"Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "<init>", "()V", "appendReceiverType", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "receiver", "Lkotlin/reflect/KParameter;", "appendReceivers", "", "callable", "Lkotlin/reflect/KCallable;", "appendContexts", "appendName", "name", "", "renderCallable", "renderProperty", "property", "Lkotlin/reflect/KProperty;", "renderFunction", "function", "Lkotlin/reflect/KFunction;", "renderLambda", "lambda", "renderParameter", "parameter", "renderType", "type", "Lkotlin/reflect/KType;", "getTypeClassFqName", "Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;", "Lkotlin/reflect/jvm/internal/AbstractKType;", "klass", "Lkotlin/reflect/KClass;", "renderFunctionType", "renderSimpleType", "classFqName", "allArguments", "", "Lkotlin/reflect/KTypeProjection;", "isMarkedNullable", "", "renderTypeArgumentsAndNullability", "typeArguments", "renderFlexibleType", "lowerRendered", "upperRendered", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReflectionObjectRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectionObjectRenderer.kt\nkotlin/reflect/jvm/internal/ReflectionObjectRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n774#2:227\n865#2,2:228\n1#3:230\n*S KotlinDebug\n*F\n+ 1 ReflectionObjectRenderer.kt\nkotlin/reflect/jvm/internal/ReflectionObjectRenderer\n*L\n37#1:227\n37#1:228,2\n*E\n"})
public final class ReflectionObjectRenderer {
    public static final ReflectionObjectRenderer INSTANCE = new ReflectionObjectRenderer();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.CONTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.EXTENSION_RECEIVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KParameter.Kind.VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReflectionObjectRenderer() {
    }

    private final void appendContexts(StringBuilder sb, KCallable<?> kCallable) throws IOException {
        List<KParameter> contextParameters = KCallables.getContextParameters(kCallable);
        if (contextParameters.isEmpty()) {
            return;
        }
        CollectionsKt___CollectionsKt.joinTo(contextParameters, sb, (112 & 2) != 0 ? ", " : null, (112 & 4) != 0 ? "" : "context(", (112 & 8) == 0 ? ") " : "", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$0
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return ReflectionObjectRenderer.appendContexts$lambda$0((KParameter) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence appendContexts$lambda$0(KParameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        StringBuilder sb = new StringBuilder();
        String name = parameter.getName();
        if (name == null) {
            name = "_";
        }
        sb.append(name);
        sb.append(": ");
        sb.append(parameter.getType());
        return sb.toString();
    }

    private final void appendName(StringBuilder sb, String str) {
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "identifier(...)");
        sb.append(RenderingUtilsKt.render(nameIdentifier));
    }

    private final StringBuilder appendReceiverType(StringBuilder sb, KParameter kParameter) {
        sb.append(renderType(kParameter.getType()));
        sb.append(".");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    private final void appendReceivers(StringBuilder sb, KCallable<?> kCallable) {
        Intrinsics.checkNotNull(kCallable, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KCallableImpl<*>");
        List<KParameter> receiverParameters = ((KCallableImpl) kCallable).getReceiverParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : receiverParameters) {
            KParameter kParameter = (KParameter) obj;
            if (kParameter.getKind() == KParameter.Kind.INSTANCE || kParameter.getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                arrayList.add(obj);
            }
        }
        KParameter kParameter2 = (KParameter) CollectionsKt.getOrNull(arrayList, 0);
        if (kParameter2 != null) {
            INSTANCE.appendReceiverType(sb, kParameter2);
        }
        KParameter kParameter3 = (KParameter) CollectionsKt.getOrNull(arrayList, 1);
        if (kParameter3 != null) {
            ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
            sb.append("(");
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            reflectionObjectRenderer.appendReceiverType(sb, kParameter3).append(")");
        }
    }

    private final FqNameUnsafe getTypeClassFqName(AbstractKType type, KClass<?> klass) {
        if (type.isNothingType()) {
            return StandardNames.FqNames.nothing;
        }
        String qualifiedName = klass.getQualifiedName();
        if (qualifiedName == null) {
            return null;
        }
        FqNameUnsafe fqNameUnsafe = new FqNameUnsafe(qualifiedName);
        if (!type.isMutableCollectionType()) {
            return fqNameUnsafe;
        }
        FqName onlyToMutable = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(fqNameUnsafe);
        if (onlyToMutable != null) {
            return onlyToMutable.toUnsafe();
        }
        return null;
    }

    private final String renderCallable(KCallable<?> callable) {
        if (callable instanceof KProperty) {
            return renderProperty((KProperty) callable);
        }
        if (callable instanceof KFunction) {
            return renderFunction((KFunction) callable);
        }
        throw new IllegalStateException(("Illegal callable: " + callable).toString());
    }

    private final String renderFlexibleType(final String lowerRendered, String upperRendered) {
        if (Intrinsics.areEqual(lowerRendered, StringsKt.replace$default(upperRendered, "?", "", false, 4, (Object) null))) {
            return StringsKt.replace$default(upperRendered, "?", "!", false, 4, (Object) null);
        }
        if (StringsKt.endsWith$default(upperRendered, "?", false, 2, (Object) null)) {
            if (Intrinsics.areEqual(lowerRendered + '?', upperRendered)) {
                return lowerRendered + '!';
            }
        }
        if (Intrinsics.areEqual('(' + lowerRendered + ")?", upperRendered)) {
            return '(' + lowerRendered + ")!";
        }
        String strRenderFlexibleMutabilityOrArrayElementVarianceType$default = RenderingUtilsKt.renderFlexibleMutabilityOrArrayElementVarianceType$default(lowerRendered, upperRendered, new Function0(lowerRendered) { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$4
            private final String arg$0;

            {
                this.arg$0 = lowerRendered;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return ReflectionObjectRenderer.renderFlexibleType$lambda$0(this.arg$0);
            }
        }, new Function0(lowerRendered) { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$5
            private final String arg$0;

            {
                this.arg$0 = lowerRendered;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return ReflectionObjectRenderer.renderFlexibleType$lambda$1(this.arg$0);
            }
        }, null, 16, null);
        if (strRenderFlexibleMutabilityOrArrayElementVarianceType$default != null) {
            return strRenderFlexibleMutabilityOrArrayElementVarianceType$default;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String renderFlexibleType$lambda$0(String str) {
        String str2 = StandardNames.COLLECTIONS_PACKAGE_FQ_NAME.asString() + JwtParser.SEPARATOR_CHAR;
        if (!StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String renderFlexibleType$lambda$1(String str) {
        String str2 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.asString() + JwtParser.SEPARATOR_CHAR;
        if (!StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderFunction$lambda$0$0(KParameter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.renderType(it.getType());
    }

    private final void renderFunctionType(StringBuilder sb, KType kType) throws IOException {
        if (kType.isMarkedNullable()) {
            sb.append("(");
        }
        CollectionsKt___CollectionsKt.joinTo(CollectionsKt.dropLast(kType.getArguments(), 1), sb, (112 & 2) != 0 ? ", " : null, (112 & 4) != 0 ? "" : "(", (112 & 8) == 0 ? ") -> " : "", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : null);
        sb.append(CollectionsKt.last((List) kType.getArguments()));
        if (kType.isMarkedNullable()) {
            sb.append(")?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderLambda$lambda$0$1(KParameter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.renderType(it.getType());
    }

    private final void renderSimpleType(StringBuilder sb, KClass<?> kClass, FqNameUnsafe fqNameUnsafe, List<KTypeProjection> list, boolean z) throws IOException {
        ReflectionObjectRenderer reflectionObjectRenderer;
        StringBuilder sb2;
        if (kClass.getTypeParameters().size() >= list.size() || JvmClassMappingKt.getJavaClass((KClass) kClass).getDeclaringClass() == null) {
            reflectionObjectRenderer = this;
            sb2 = sb;
            sb2.append(RenderingUtilsKt.render(fqNameUnsafe));
        } else {
            Class<?> declaringClass = JvmClassMappingKt.getJavaClass((KClass) kClass).getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
            reflectionObjectRenderer = this;
            sb2 = sb;
            reflectionObjectRenderer.renderSimpleType(sb2, JvmClassMappingKt.getKotlinClass(declaringClass), fqNameUnsafe.parent(), CollectionsKt.drop(list, kClass.getTypeParameters().size()), false);
            sb2.append(".");
            sb2.append(RenderingUtilsKt.render(fqNameUnsafe.shortName()));
        }
        reflectionObjectRenderer.renderTypeArgumentsAndNullability(sb2, CollectionsKt.take(list, kClass.getTypeParameters().size()), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderType$lambda$0$1(Name it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return RenderingUtilsKt.render(it);
    }

    private final void renderTypeArgumentsAndNullability(StringBuilder sb, List<KTypeProjection> list, boolean z) throws IOException {
        StringBuilder sb2;
        if (list.isEmpty()) {
            sb2 = sb;
        } else {
            sb2 = sb;
            CollectionsKt___CollectionsKt.joinTo(list, sb2, (112 & 2) != 0 ? ", " : null, (112 & 4) != 0 ? "" : "<", (112 & 8) == 0 ? ">" : "", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : null);
        }
        if (z) {
            sb2.append("?");
        }
    }

    public final String renderFunction(KFunction<?> function) throws IOException {
        Intrinsics.checkNotNullParameter(function, "function");
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        reflectionObjectRenderer.appendContexts(sb, function);
        sb.append("fun ");
        reflectionObjectRenderer.appendReceivers(sb, function);
        reflectionObjectRenderer.appendName(sb, function.getName());
        CollectionsKt___CollectionsKt.joinTo(KCallables.getValueParameters(function), sb, (112 & 2) != 0 ? ", " : ", ", (112 & 4) != 0 ? "" : "(", (112 & 8) == 0 ? ")" : "", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$1
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return ReflectionObjectRenderer.renderFunction$lambda$0$0((KParameter) obj);
            }
        });
        sb.append(": ");
        sb.append(reflectionObjectRenderer.renderType(function.getReturnType()));
        return sb.toString();
    }

    public final String renderLambda(KFunction<?> lambda) throws IOException {
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        StringBuilder sb = new StringBuilder();
        KParameter extensionReceiverParameter = KCallables.getExtensionReceiverParameter(lambda);
        if (extensionReceiverParameter != null) {
            sb.append(INSTANCE.renderType(extensionReceiverParameter.getType()));
            sb.append(".");
        }
        CollectionsKt___CollectionsKt.joinTo(KCallables.getValueParameters(lambda), sb, (112 & 2) != 0 ? ", " : ", ", (112 & 4) != 0 ? "" : "(", (112 & 8) == 0 ? ")" : "", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$2
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return ReflectionObjectRenderer.renderLambda$lambda$0$1((KParameter) obj);
            }
        });
        sb.append(" -> ");
        sb.append(INSTANCE.renderType(lambda.getReturnType()));
        return sb.toString();
    }

    public final String renderParameter(KParameter parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        StringBuilder sb = new StringBuilder();
        int i = WhenMappings.$EnumSwitchMapping$0[parameter.getKind().ordinal()];
        if (i == 1) {
            sb.append("instance parameter");
        } else if (i == 2) {
            sb.append("context parameter " + parameter.getName());
        } else if (i == 3) {
            sb.append("extension receiver parameter");
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb.append(" of ");
        sb.append(INSTANCE.renderCallable(((KParameterImpl) parameter).getCallable()));
        return sb.toString();
    }

    public final String renderProperty(KProperty<?> property) throws IOException {
        Intrinsics.checkNotNullParameter(property, "property");
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        reflectionObjectRenderer.appendContexts(sb, property);
        sb.append(property instanceof KMutableProperty ? "var " : "val ");
        reflectionObjectRenderer.appendReceivers(sb, property);
        reflectionObjectRenderer.appendName(sb, property.getName());
        sb.append(": ");
        sb.append(reflectionObjectRenderer.renderType(property.getReturnType()));
        return sb.toString();
    }

    public final String renderType(KType type) throws IOException {
        Intrinsics.checkNotNullParameter(type, "type");
        AbstractKType abstractKType = (AbstractKType) type;
        AbstractKType abstractKTypeLowerBoundIfFlexible = abstractKType.lowerBoundIfFlexible();
        AbstractKType abstractKTypeUpperBoundIfFlexible = abstractKType.upperBoundIfFlexible();
        if (abstractKTypeLowerBoundIfFlexible != null && abstractKTypeUpperBoundIfFlexible != null) {
            return renderFlexibleType(renderType(abstractKTypeLowerBoundIfFlexible), renderType(abstractKTypeUpperBoundIfFlexible));
        }
        StringBuilder sb = new StringBuilder();
        KType abbreviation = abstractKType.getAbbreviation();
        if (abbreviation != null) {
            sb.append(abbreviation);
            sb.append(" /* = ");
        }
        KClassifier classifier = type.getClassifier();
        if (classifier instanceof KTypeParameter) {
            INSTANCE.appendName(sb, ((KTypeParameter) classifier).getName());
            if (type.isMarkedNullable()) {
                sb.append("?");
            } else if (((AbstractKType) type).isDefinitelyNotNullType()) {
                sb.append(" & Any");
            }
        } else if (classifier instanceof KClass) {
            ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
            KClass<?> kClass = (KClass) classifier;
            FqNameUnsafe typeClassFqName = reflectionObjectRenderer.getTypeClassFqName((AbstractKType) type, kClass);
            if (typeClassFqName == null) {
                typeClassFqName = new FqNameUnsafe(KClassesJvm.getJvmName(kClass));
            }
            FqNameUnsafe fqNameUnsafe = typeClassFqName;
            if (!FunctionTypesKt.isNumberedFunctionClassFqName(fqNameUnsafe) || type.getArguments().contains(KTypeProjection.INSTANCE.getSTAR())) {
                reflectionObjectRenderer.renderSimpleType(sb, kClass, fqNameUnsafe, type.getArguments(), type.isMarkedNullable());
            } else {
                reflectionObjectRenderer.renderFunctionType(sb, type);
            }
        } else if (classifier instanceof KTypeAliasImpl) {
            CollectionsKt___CollectionsKt.joinTo(((KTypeAliasImpl) classifier).getFqName().pathSegments(), sb, (112 & 2) != 0 ? ", " : ".", (112 & 4) != 0 ? "" : null, (112 & 8) == 0 ? null : "", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$3
                @Override // kotlin.jvm.functions.Function1
                public Object invoke(Object obj) {
                    return ReflectionObjectRenderer.renderType$lambda$0$1((Name) obj);
                }
            });
            INSTANCE.renderTypeArgumentsAndNullability(sb, type.getArguments(), type.isMarkedNullable());
        } else {
            sb.append("???");
        }
        if (((AbstractKType) type).getAbbreviation() != null) {
            sb.append(" */");
        }
        return sb.toString();
    }
}
