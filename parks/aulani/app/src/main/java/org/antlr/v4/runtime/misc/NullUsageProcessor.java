package org.antlr.v4.runtime.misc;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.NoType;
import javax.lang.model.type.PrimitiveType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.tools.Diagnostic;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
@SupportedSourceVersion(SourceVersion.RELEASE_6)
@SupportedAnnotationTypes({NullUsageProcessor.NotNullClassName, NullUsageProcessor.NullableClassName})
public class NullUsageProcessor extends AbstractProcessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String NotNullClassName = "org.antlr.v4.runtime.misc.NotNull";
    public static final String NullableClassName = "org.antlr.v4.runtime.misc.Nullable";
    private TypeElement notNullType;
    private TypeElement nullableType;

    public boolean process(Set<? extends TypeElement> set, RoundEnvironment roundEnvironment) {
        if (!checkClassNameConstants()) {
            return true;
        }
        this.notNullType = this.processingEnv.getElementUtils().getTypeElement(NotNullClassName);
        this.nullableType = this.processingEnv.getElementUtils().getTypeElement(NullableClassName);
        Set<? extends Element> elementsAnnotatedWith = roundEnvironment.getElementsAnnotatedWith(this.notNullType);
        Set<? extends Element> elementsAnnotatedWith2 = roundEnvironment.getElementsAnnotatedWith(this.nullableType);
        HashSet<Element> hashSet = new HashSet(elementsAnnotatedWith);
        hashSet.retainAll(elementsAnnotatedWith2);
        for (Element element : hashSet) {
            this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, String.format("%s cannot be annotated with both %s and %s", element.getKind().toString().replace('_', ' ').toLowerCase(), this.notNullType.getSimpleName(), this.nullableType.getSimpleName()), element);
        }
        checkVoidMethodAnnotations(elementsAnnotatedWith, this.notNullType);
        checkVoidMethodAnnotations(elementsAnnotatedWith2, this.nullableType);
        checkPrimitiveTypeAnnotations(elementsAnnotatedWith2, Diagnostic.Kind.ERROR, this.nullableType);
        checkPrimitiveTypeAnnotations(elementsAnnotatedWith, Diagnostic.Kind.WARNING, this.notNullType);
        HashMap map = new HashMap();
        addElementsToNamedMethodMap(elementsAnnotatedWith, map);
        addElementsToNamedMethodMap(elementsAnnotatedWith2, map);
        Iterator<Map.Entry<String, Map<ExecutableElement, List<Element>>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<ExecutableElement, List<Element>>> it2 = it.next().getValue().entrySet().iterator();
            while (it2.hasNext()) {
                checkOverriddenMethods(it2.next().getKey());
            }
        }
        return true;
    }

    private boolean checkClassNameConstants() {
        return checkClassNameConstant(NullableClassName, Nullable.class) & checkClassNameConstant(NotNullClassName, NotNull.class);
    }

    private boolean checkClassNameConstant(String str, Class<?> cls) {
        if (str == null) {
            throw new NullPointerException("className");
        }
        if (cls == null) {
            throw new NullPointerException("clazz");
        }
        if (str.equals(cls.getCanonicalName())) {
            return true;
        }
        this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, String.format("Unable to process null usage annotations due to class name mismatch: %s != %s", str, cls.getCanonicalName()));
        return false;
    }

    private void checkVoidMethodAnnotations(Set<? extends Element> set, TypeElement typeElement) {
        Iterator<? extends Element> it = set.iterator();
        while (it.hasNext()) {
            ExecutableElement executableElement = (Element) it.next();
            if (executableElement.getKind() == ElementKind.METHOD) {
                TypeMirror returnType = executableElement.getReturnType();
                if ((returnType instanceof NoType) && returnType.getKind() == TypeKind.VOID) {
                    this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, String.format("void method cannot be annotated with %s", typeElement.getSimpleName()), executableElement, getAnnotationMirror(executableElement, typeElement));
                }
            }
        }
    }

    private void checkPrimitiveTypeAnnotations(Set<? extends Element> set, Diagnostic.Kind kind, TypeElement typeElement) {
        TypeMirror typeMirrorAsType;
        Iterator<? extends Element> it = set.iterator();
        while (it.hasNext()) {
            ExecutableElement executableElement = (Element) it.next();
            int i = AnonymousClass1.$SwitchMap$javax$lang$model$element$ElementKind[executableElement.getKind().ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                typeMirrorAsType = ((VariableElement) executableElement).asType();
                if (!(typeMirrorAsType instanceof PrimitiveType) && typeMirrorAsType.getKind().isPrimitive()) {
                    this.processingEnv.getMessager().printMessage(kind, String.format("%s with a primitive type %s be annotated with %s", executableElement.getKind().toString().replace('_', ' ').toLowerCase(), kind == Diagnostic.Kind.ERROR ? "cannot" : "should not", typeElement.getSimpleName()), executableElement, getAnnotationMirror(executableElement, typeElement));
                }
            } else if (i == 4) {
                typeMirrorAsType = executableElement.getReturnType();
                if (!(typeMirrorAsType instanceof PrimitiveType)) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.antlr.v4.runtime.misc.NullUsageProcessor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$lang$model$element$ElementKind;

        static {
            int[] iArr = new int[ElementKind.values().length];
            $SwitchMap$javax$lang$model$element$ElementKind = iArr;
            try {
                iArr[ElementKind.FIELD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$lang$model$element$ElementKind[ElementKind.PARAMETER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$lang$model$element$ElementKind[ElementKind.LOCAL_VARIABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$lang$model$element$ElementKind[ElementKind.METHOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void addElementsToNamedMethodMap(Set<? extends Element> set, Map<String, Map<ExecutableElement, List<Element>>> map) {
        ExecutableElement executableElement;
        for (Element element : set) {
            int i = AnonymousClass1.$SwitchMap$javax$lang$model$element$ElementKind[element.getKind().ordinal()];
            if (i == 2) {
                executableElement = (ExecutableElement) element.getEnclosingElement();
            } else if (i == 4) {
                executableElement = (ExecutableElement) element;
            }
            Map<ExecutableElement, List<Element>> map2 = map.get(executableElement.getSimpleName().toString());
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(executableElement.getSimpleName().toString(), map2);
            }
            List<Element> arrayList = map2.get(executableElement);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map2.put(executableElement, arrayList);
            }
            arrayList.add(element);
        }
    }

    private void checkOverriddenMethods(ExecutableElement executableElement) {
        TypeElement enclosingElement = executableElement.getEnclosingElement();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<? extends TypeMirror> it = getAllSupertypes(this.processingEnv.getTypeUtils().getDeclaredType(enclosingElement, new TypeMirror[0])).iterator();
        while (it.hasNext()) {
            for (Element element : this.processingEnv.getTypeUtils().asElement(it.next()).getEnclosedElements()) {
                if (element instanceof ExecutableElement) {
                    ExecutableElement executableElement2 = (ExecutableElement) element;
                    if (this.processingEnv.getElementUtils().overrides(executableElement, executableElement2, enclosingElement)) {
                        checkOverriddenMethod(executableElement, executableElement2, hashSet, hashSet2);
                        break;
                    }
                }
            }
        }
    }

    private List<? extends TypeMirror> getAllSupertypes(TypeMirror typeMirror) {
        HashSet hashSet = new HashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(typeMirror);
        while (!arrayDeque.isEmpty()) {
            List listDirectSupertypes = this.processingEnv.getTypeUtils().directSupertypes((TypeMirror) arrayDeque.poll());
            if (hashSet.addAll(listDirectSupertypes)) {
                arrayDeque.addAll(listDirectSupertypes);
            }
        }
        return new ArrayList(hashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkOverriddenMethod(ExecutableElement executableElement, ExecutableElement executableElement2, Set<Element> set, Set<Element> set2) {
        if (isNullable(executableElement) && isNotNull(executableElement2) && set.add(executableElement)) {
            this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, String.format("method annotated with %s cannot override or implement a method annotated with %s", this.nullableType.getSimpleName(), this.notNullType.getSimpleName()), executableElement, getNullableAnnotationMirror(executableElement));
        } else if (isNullable(executableElement) && !isNullable(executableElement2) && !isNotNull(executableElement2) && !set.contains(executableElement) && set2.add(executableElement)) {
            this.processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, String.format("method annotated with %s overrides a method that is not annotated", this.nullableType.getSimpleName()), executableElement, getNullableAnnotationMirror(executableElement));
        }
        List parameters = executableElement.getParameters();
        List parameters2 = executableElement2.getParameters();
        for (int i = 0; i < parameters.size(); i++) {
            if (isNotNull((Element) parameters.get(i)) && isNullable((Element) parameters2.get(i)) && set.add(parameters.get(i))) {
                this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, String.format("parameter %s annotated with %s cannot override or implement a parameter annotated with %s", ((VariableElement) parameters.get(i)).getSimpleName(), this.notNullType.getSimpleName(), this.nullableType.getSimpleName()), (Element) parameters.get(i), getNotNullAnnotationMirror((Element) parameters.get(i)));
            } else if (isNotNull((Element) parameters.get(i)) && !isNullable((Element) parameters2.get(i)) && !isNotNull((Element) parameters2.get(i)) && !set.contains(parameters.get(i)) && set2.add(parameters.get(i))) {
                this.processingEnv.getMessager().printMessage(Diagnostic.Kind.WARNING, String.format("parameter %s annotated with %s overrides a parameter that is not annotated", ((VariableElement) parameters.get(i)).getSimpleName(), this.notNullType.getSimpleName()), (Element) parameters.get(i), getNotNullAnnotationMirror((Element) parameters.get(i)));
            }
        }
    }

    private boolean isNotNull(Element element) {
        return getNotNullAnnotationMirror(element) != null;
    }

    private boolean isNullable(Element element) {
        return getNullableAnnotationMirror(element) != null;
    }

    private AnnotationMirror getNotNullAnnotationMirror(Element element) {
        return getAnnotationMirror(element, this.notNullType);
    }

    private AnnotationMirror getNullableAnnotationMirror(Element element) {
        return getAnnotationMirror(element, this.nullableType);
    }

    private AnnotationMirror getAnnotationMirror(Element element, TypeElement typeElement) {
        for (AnnotationMirror annotationMirror : element.getAnnotationMirrors()) {
            if (annotationMirror.getAnnotationType().asElement() == typeElement) {
                return annotationMirror;
            }
        }
        return null;
    }
}
