package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0005¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "module", "<init>", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule;)V", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "member", "", "findImplicitPropertyName", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/String;", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "", "hasCreatorAnnotation", "(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "param", "findKotlinParameterName", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Ljava/lang/String;", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "getModule", "()Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "jackson-module-kotlin"}, k = 1, mv = {1, 4, 0})
public final class KotlinNamesAnnotationIntrospector extends NopAnnotationIntrospector {

    @NotNull
    private final KotlinModule module;

    public KotlinNamesAnnotationIntrospector(@NotNull KotlinModule kotlinModule) {
        Intrinsics.checkParameterIsNotNull(kotlinModule, "module");
        this.module = kotlinModule;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Nullable
    public String findImplicitPropertyName(@NotNull AnnotatedMember member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        if (member instanceof AnnotatedParameter) {
            return findKotlinParameterName((AnnotatedParameter) member);
        }
        return null;
    }

    @Nullable
    protected final String findKotlinParameterName(@NotNull AnnotatedParameter param) {
        List parameters;
        KParameter kParameter;
        List parameters2;
        List parameters3;
        KParameter kParameter2;
        KFunction kotlinFunction;
        List parameters4;
        KParameter kParameter3;
        List parameters5;
        Intrinsics.checkParameterIsNotNull(param, "param");
        Class<?> declaringClass = param.getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "param.getDeclaringClass()");
        if (!KotlinModuleKt.isKotlinClass(declaringClass)) {
            return null;
        }
        Member member = param.getOwner().getMember();
        int size = 0;
        if (member instanceof Constructor) {
            Constructor constructor = (Constructor) member;
            int length = constructor.getParameterTypes().length;
            KFunction kotlinFunction2 = ReflectJvmMapping.getKotlinFunction(constructor);
            if (kotlinFunction2 != null && (parameters5 = kotlinFunction2.getParameters()) != null) {
                size = parameters5.size();
            }
            if (size <= 0 || size != length || (kotlinFunction = ReflectJvmMapping.getKotlinFunction(constructor)) == null || (parameters4 = kotlinFunction.getParameters()) == null || (kParameter3 = (KParameter) parameters4.get(param.getIndex())) == null) {
                return null;
            }
            return kParameter3.getName();
        }
        if (!(member instanceof Method)) {
            return null;
        }
        try {
            KFunction kotlinFunction3 = ReflectJvmMapping.getKotlinFunction((Method) member);
            int index = !Intrinsics.areEqual((kotlinFunction3 == null || (parameters3 = kotlinFunction3.getParameters()) == null || (kParameter2 = (KParameter) CollectionsKt.firstOrNull(parameters3)) == null) ? null : kParameter2.getKind(), KParameter.Kind.VALUE) ? param.getIndex() + 1 : param.getIndex();
            if (kotlinFunction3 != null && (parameters2 = kotlinFunction3.getParameters()) != null) {
                size = parameters2.size();
            }
            if (size <= index || kotlinFunction3 == null || (parameters = kotlinFunction3.getParameters()) == null || (kParameter = (KParameter) parameters.get(index)) == null) {
                return null;
            }
            return kParameter.getName();
        } catch (KotlinReflectionInternalError unused) {
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Code duplicated, block: B:77:0x016a A[EDGE_INSN: B:77:0x016a->B:78:0x016b BREAK  A[LOOP:0: B:54:0x00f6->B:145:0x00f6]] */
    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public boolean hasCreatorAnnotation(@NotNull Annotated member) throws TypeCastException {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        Collection declaredFunctions;
        Intrinsics.checkParameterIsNotNull(member, "member");
        if (member instanceof AnnotatedConstructor) {
            AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) member;
            Class<?> declaringClass = annotatedConstructor.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "member.declaringClass");
            if (!declaringClass.isEnum() && annotatedConstructor.getParameterCount() > 0) {
                Class<?> declaringClass2 = annotatedConstructor.getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(declaringClass2, "member.getDeclaringClass()");
                if (KotlinModuleKt.isKotlinClass(declaringClass2)) {
                    Class<?> declaringClass3 = annotatedConstructor.getDeclaringClass();
                    if (declaringClass3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
                    }
                    KClass kotlinClass = JvmClassMappingKt.getKotlinClass(declaringClass3);
                    Constructor<?> annotated = annotatedConstructor.getAnnotated();
                    if (annotated == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
                    }
                    KFunction kotlinFunction = ReflectJvmMapping.getKotlinFunction(annotated);
                    if (kotlinFunction != null) {
                        boolean z6 = Intrinsics.areEqual(KClasses.getPrimaryConstructor(kotlinClass), kotlinFunction) || (KClasses.getPrimaryConstructor(kotlinClass) == null && kotlinClass.getConstructors().size() == 1);
                        Collection constructors = kotlinClass.getConstructors();
                        if (!(constructors instanceof Collection) || !constructors.isEmpty()) {
                            Iterator it = constructors.iterator();
                            loop7: while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                List annotations = ((KFunction) it.next()).getAnnotations();
                                if (!(annotations instanceof Collection) || !annotations.isEmpty()) {
                                    Iterator it2 = annotations.iterator();
                                    while (it2.hasNext()) {
                                        if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass((Annotation) it2.next())), JsonCreator.class)) {
                                            z = true;
                                            break loop7;
                                        }
                                    }
                                }
                            }
                        } else {
                            z = false;
                            break;
                        }
                        JavaType type = annotatedConstructor.getType();
                        Intrinsics.checkExpressionValueIsNotNull(type, "member.type");
                        Class<?> rawClass = type.getRawClass();
                        Intrinsics.checkExpressionValueIsNotNull(rawClass, "member.type.rawClass");
                        KClass companionObject = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(rawClass));
                        if (companionObject != null && (declaredFunctions = KClasses.getDeclaredFunctions(companionObject)) != null) {
                            Collection collection = declaredFunctions;
                            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                                Iterator it3 = collection.iterator();
                                loop0: while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = false;
                                        break;
                                    }
                                    KFunction kFunction = (KFunction) it3.next();
                                    List annotations2 = kFunction.getAnnotations();
                                    if (!(annotations2 instanceof Collection) || !annotations2.isEmpty()) {
                                        Iterator it4 = annotations2.iterator();
                                        while (it4.hasNext()) {
                                            if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass((Annotation) it4.next())), JvmStatic.class)) {
                                                List annotations3 = kFunction.getAnnotations();
                                                if (!(annotations3 instanceof Collection) || !annotations3.isEmpty()) {
                                                    Iterator it5 = annotations3.iterator();
                                                    while (it5.hasNext()) {
                                                        if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass((Annotation) it5.next())), JsonCreator.class)) {
                                                            z2 = true;
                                                            break loop0;
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                z2 = false;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                        JavaType type2 = annotatedConstructor.getType();
                        Intrinsics.checkExpressionValueIsNotNull(type2, "member.type");
                        Class<?> rawClass2 = type2.getRawClass();
                        Intrinsics.checkExpressionValueIsNotNull(rawClass2, "member.type.rawClass");
                        Method[] declaredMethods = rawClass2.getDeclaredMethods();
                        Intrinsics.checkExpressionValueIsNotNull(declaredMethods, "member.type.rawClass.declaredMethods");
                        int length = declaredMethods.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                z3 = false;
                                break;
                            }
                            Method method = declaredMethods[i2];
                            Intrinsics.checkExpressionValueIsNotNull(method, "it");
                            boolean zIsStatic = Modifier.isStatic(method.getModifiers());
                            Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                            Intrinsics.checkExpressionValueIsNotNull(declaredAnnotations, "it.declaredAnnotations");
                            int length2 = declaredAnnotations.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z5 = false;
                                    break;
                                }
                                if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(declaredAnnotations[i3])), JsonCreator.class)) {
                                    z5 = true;
                                    break;
                                }
                                i3++;
                            }
                            if (zIsStatic && z5) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                        int size = kotlinFunction.getParameters().size();
                        List parameters = kotlinFunction.getParameters();
                        if ((parameters instanceof Collection) && parameters.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator it6 = parameters.iterator();
                            i = 0;
                            while (it6.hasNext()) {
                                if (((KParameter) it6.next()).getName() != null) {
                                    i++;
                                }
                            }
                        }
                        boolean z7 = size == i;
                        if (kotlinFunction.getParameters().size() == 1 && Intrinsics.areEqual(((KParameter) kotlinFunction.getParameters().get(0)).getType(), KClasses.getDefaultType(Reflection.getOrCreateKotlinClass(String.class)))) {
                            Collection declaredMemberProperties = KClasses.getDeclaredMemberProperties(kotlinClass);
                            if (!(declaredMemberProperties instanceof Collection) || !declaredMemberProperties.isEmpty()) {
                                Iterator it7 = declaredMemberProperties.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        KProperty1 kProperty1 = (KProperty1) it7.next();
                                        if (Intrinsics.areEqual(kProperty1.getName(), ((KParameter) kotlinFunction.getParameters().get(0)).getName()) && Intrinsics.areEqual(kProperty1.getReturnType(), ((KParameter) kotlinFunction.getParameters().get(0)).getType())) {
                                            z4 = false;
                                        }
                                    }
                                }
                            }
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        return (!z6 || z || z2 || z3 || !z7 || z4) ? false : true;
                    }
                }
            }
        }
        return false;
    }
}
