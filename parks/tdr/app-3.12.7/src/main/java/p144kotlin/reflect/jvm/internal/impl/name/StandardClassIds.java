package p144kotlin.reflect.jvm.internal.impl.name;

import Pa.f;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class StandardClassIds {
    private static final ClassId Annotation;
    private static final ClassId AnnotationRetention;
    private static final ClassId AnnotationTarget;
    private static final ClassId Any;
    private static final ClassId Array;
    private static final FqName BASE_ANNOTATIONS_JVM_PACKAGE;
    private static final FqName BASE_ANNOTATION_PACKAGE;
    private static final FqName BASE_COLLECTIONS_PACKAGE;
    private static final FqName BASE_CONCURRENT_PACKAGE;
    private static final FqName BASE_CONTRACTS_PACKAGE;
    private static final FqName BASE_COROUTINES_PACKAGE;
    private static final FqName BASE_ENUMS_PACKAGE;
    private static final FqName BASE_INTERNAL_IR_PACKAGE;
    private static final FqName BASE_INTERNAL_PACKAGE;
    private static final FqName BASE_JVM_FUNCTIONS_PACKAGE;
    private static final FqName BASE_JVM_INTERNAL_PACKAGE;
    private static final FqName BASE_JVM_PACKAGE;
    private static final FqName BASE_KOTLIN_PACKAGE;
    private static final FqName BASE_RANGES_PACKAGE;
    private static final FqName BASE_REFLECT_PACKAGE;
    private static final FqName BASE_TEST_PACKAGE;
    private static final ClassId Boolean;
    private static final ClassId Byte;
    private static final ClassId Char;
    private static final ClassId CharIterator;
    private static final ClassId CharRange;
    private static final ClassId CharSequence;
    private static final ClassId Cloneable;
    private static final ClassId Collection;
    private static final ClassId Comparable;
    private static final ClassId Continuation;
    private static final ClassId DeprecationLevel;
    private static final ClassId Double;
    private static final ClassId Enum;
    private static final ClassId EnumEntries;
    private static final ClassId Float;
    private static final ClassId Function;
    public static final StandardClassIds INSTANCE = new StandardClassIds();
    private static final ClassId Int;
    private static final ClassId IntRange;
    private static final ClassId Iterable;
    private static final ClassId Iterator;
    private static final ClassId KCallable;
    private static final ClassId KClass;
    private static final ClassId KFunction;
    private static final ClassId KMutableProperty;
    private static final ClassId KMutableProperty0;
    private static final ClassId KMutableProperty1;
    private static final ClassId KMutableProperty2;
    private static final ClassId KProperty;
    private static final ClassId KProperty0;
    private static final ClassId KProperty1;
    private static final ClassId KProperty2;
    private static final ClassId KType;
    private static final ClassId List;
    private static final ClassId ListIterator;
    private static final ClassId Long;
    private static final ClassId LongRange;
    private static final ClassId Map;
    private static final ClassId MapEntry;
    private static final ClassId MutableCollection;
    private static final ClassId MutableIterable;
    private static final ClassId MutableIterator;
    private static final ClassId MutableList;
    private static final ClassId MutableListIterator;
    private static final ClassId MutableMap;
    private static final ClassId MutableMapEntry;
    private static final ClassId MutableSet;
    private static final ClassId Nothing;
    private static final ClassId Number;
    private static final ClassId Result;
    private static final ClassId Set;
    private static final ClassId Short;
    private static final ClassId String;
    private static final ClassId Throwable;
    private static final ClassId UByte;
    private static final ClassId UInt;
    private static final ClassId ULong;
    private static final ClassId UShort;
    private static final ClassId Unit;
    private static final Set<ClassId> allBuiltinTypes;
    private static final Set<FqName> builtInsPackages;
    private static final Set<FqName> builtInsPackagesWithDefaultNamedImport;
    private static final Set<ClassId> constantAllowedTypes;
    private static final Map<ClassId, ClassId> elementTypeByPrimitiveArrayType;
    private static final Map<ClassId, ClassId> elementTypeByUnsignedArrayType;
    private static final Map<ClassId, ClassId> primitiveArrayTypeByElementType;
    private static final Set<ClassId> primitiveTypes;
    private static final Set<ClassId> signedIntegerTypes;
    private static final Map<ClassId, ClassId> unsignedArrayTypeByElementType;
    private static final Set<ClassId> unsignedTypes;

    static {
        FqName fqName = new FqName("kotlin");
        BASE_KOTLIN_PACKAGE = fqName;
        Name nameIdentifier = Name.identifier("reflect");
        C4448t.e(nameIdentifier, "identifier(...)");
        FqName fqNameChild = fqName.child(nameIdentifier);
        BASE_REFLECT_PACKAGE = fqNameChild;
        Name nameIdentifier2 = Name.identifier("collections");
        C4448t.e(nameIdentifier2, "identifier(...)");
        FqName fqNameChild2 = fqName.child(nameIdentifier2);
        BASE_COLLECTIONS_PACKAGE = fqNameChild2;
        Name nameIdentifier3 = Name.identifier("ranges");
        C4448t.e(nameIdentifier3, "identifier(...)");
        FqName fqNameChild3 = fqName.child(nameIdentifier3);
        BASE_RANGES_PACKAGE = fqNameChild3;
        Name nameIdentifier4 = Name.identifier("jvm");
        C4448t.e(nameIdentifier4, "identifier(...)");
        FqName fqNameChild4 = fqName.child(nameIdentifier4);
        BASE_JVM_PACKAGE = fqNameChild4;
        Name nameIdentifier5 = Name.identifier("annotations");
        C4448t.e(nameIdentifier5, "identifier(...)");
        FqName fqNameChild5 = fqName.child(nameIdentifier5);
        Name nameIdentifier6 = Name.identifier("jvm");
        C4448t.e(nameIdentifier6, "identifier(...)");
        BASE_ANNOTATIONS_JVM_PACKAGE = fqNameChild5.child(nameIdentifier6);
        Name nameIdentifier7 = Name.identifier("internal");
        C4448t.e(nameIdentifier7, "identifier(...)");
        BASE_JVM_INTERNAL_PACKAGE = fqNameChild4.child(nameIdentifier7);
        Name nameIdentifier8 = Name.identifier("functions");
        C4448t.e(nameIdentifier8, "identifier(...)");
        BASE_JVM_FUNCTIONS_PACKAGE = fqNameChild4.child(nameIdentifier8);
        Name nameIdentifier9 = Name.identifier("annotation");
        C4448t.e(nameIdentifier9, "identifier(...)");
        FqName fqNameChild6 = fqName.child(nameIdentifier9);
        BASE_ANNOTATION_PACKAGE = fqNameChild6;
        Name nameIdentifier10 = Name.identifier("internal");
        C4448t.e(nameIdentifier10, "identifier(...)");
        FqName fqNameChild7 = fqName.child(nameIdentifier10);
        BASE_INTERNAL_PACKAGE = fqNameChild7;
        Name nameIdentifier11 = Name.identifier("ir");
        C4448t.e(nameIdentifier11, "identifier(...)");
        BASE_INTERNAL_IR_PACKAGE = fqNameChild7.child(nameIdentifier11);
        Name nameIdentifier12 = Name.identifier("coroutines");
        C4448t.e(nameIdentifier12, "identifier(...)");
        FqName fqNameChild8 = fqName.child(nameIdentifier12);
        BASE_COROUTINES_PACKAGE = fqNameChild8;
        Name nameIdentifier13 = Name.identifier("enums");
        C4448t.e(nameIdentifier13, "identifier(...)");
        BASE_ENUMS_PACKAGE = fqName.child(nameIdentifier13);
        Name nameIdentifier14 = Name.identifier("contracts");
        C4448t.e(nameIdentifier14, "identifier(...)");
        BASE_CONTRACTS_PACKAGE = fqName.child(nameIdentifier14);
        Name nameIdentifier15 = Name.identifier("concurrent");
        C4448t.e(nameIdentifier15, "identifier(...)");
        BASE_CONCURRENT_PACKAGE = fqName.child(nameIdentifier15);
        Name nameIdentifier16 = Name.identifier("test");
        C4448t.e(nameIdentifier16, "identifier(...)");
        BASE_TEST_PACKAGE = fqName.child(nameIdentifier16);
        builtInsPackagesWithDefaultNamedImport = U.g(fqName, fqNameChild2, fqNameChild3, fqNameChild6);
        builtInsPackages = U.g(fqName, fqNameChild2, fqNameChild3, fqNameChild6, fqNameChild, fqNameChild7, fqNameChild8);
        Nothing = StandardClassIdsKt.baseId("Nothing");
        Unit = StandardClassIdsKt.baseId("Unit");
        Any = StandardClassIdsKt.baseId("Any");
        Enum = StandardClassIdsKt.baseId("Enum");
        Annotation = StandardClassIdsKt.baseId("Annotation");
        Array = StandardClassIdsKt.baseId("Array");
        ClassId classIdBaseId = StandardClassIdsKt.baseId("Boolean");
        Boolean = classIdBaseId;
        ClassId classIdBaseId2 = StandardClassIdsKt.baseId("Char");
        Char = classIdBaseId2;
        ClassId classIdBaseId3 = StandardClassIdsKt.baseId("Byte");
        Byte = classIdBaseId3;
        ClassId classIdBaseId4 = StandardClassIdsKt.baseId("Short");
        Short = classIdBaseId4;
        ClassId classIdBaseId5 = StandardClassIdsKt.baseId("Int");
        Int = classIdBaseId5;
        ClassId classIdBaseId6 = StandardClassIdsKt.baseId("Long");
        Long = classIdBaseId6;
        ClassId classIdBaseId7 = StandardClassIdsKt.baseId("Float");
        Float = classIdBaseId7;
        ClassId classIdBaseId8 = StandardClassIdsKt.baseId("Double");
        Double = classIdBaseId8;
        UByte = StandardClassIdsKt.unsignedId(classIdBaseId3);
        UShort = StandardClassIdsKt.unsignedId(classIdBaseId4);
        UInt = StandardClassIdsKt.unsignedId(classIdBaseId5);
        ULong = StandardClassIdsKt.unsignedId(classIdBaseId6);
        CharSequence = StandardClassIdsKt.baseId("CharSequence");
        String = StandardClassIdsKt.baseId("String");
        Throwable = StandardClassIdsKt.baseId("Throwable");
        Cloneable = StandardClassIdsKt.baseId("Cloneable");
        KProperty = StandardClassIdsKt.reflectId("KProperty");
        KMutableProperty = StandardClassIdsKt.reflectId("KMutableProperty");
        KProperty0 = StandardClassIdsKt.reflectId("KProperty0");
        KMutableProperty0 = StandardClassIdsKt.reflectId("KMutableProperty0");
        KProperty1 = StandardClassIdsKt.reflectId("KProperty1");
        KMutableProperty1 = StandardClassIdsKt.reflectId("KMutableProperty1");
        KProperty2 = StandardClassIdsKt.reflectId("KProperty2");
        KMutableProperty2 = StandardClassIdsKt.reflectId("KMutableProperty2");
        KFunction = StandardClassIdsKt.reflectId("KFunction");
        KClass = StandardClassIdsKt.reflectId("KClass");
        KCallable = StandardClassIdsKt.reflectId("KCallable");
        KType = StandardClassIdsKt.reflectId("KType");
        Comparable = StandardClassIdsKt.baseId("Comparable");
        Number = StandardClassIdsKt.baseId("Number");
        Function = StandardClassIdsKt.baseId("Function");
        Set<ClassId> setG = U.g(classIdBaseId, classIdBaseId2, classIdBaseId3, classIdBaseId4, classIdBaseId5, classIdBaseId6, classIdBaseId7, classIdBaseId8);
        primitiveTypes = setG;
        signedIntegerTypes = U.g(classIdBaseId3, classIdBaseId4, classIdBaseId5, classIdBaseId6);
        LinkedHashMap linkedHashMap = new LinkedHashMap(f.c(M.d(C4423q.v(setG, 10)), 16));
        for (Object obj : setG) {
            linkedHashMap.put(obj, StandardClassIdsKt.primitiveArrayId(((ClassId) obj).getShortClassName()));
        }
        primitiveArrayTypeByElementType = linkedHashMap;
        elementTypeByPrimitiveArrayType = StandardClassIdsKt.inverseMap(linkedHashMap);
        Set<ClassId> setG2 = U.g(UByte, UShort, UInt, ULong);
        unsignedTypes = setG2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(f.c(M.d(C4423q.v(setG2, 10)), 16));
        for (Object obj2 : setG2) {
            linkedHashMap2.put(obj2, StandardClassIdsKt.primitiveArrayId(((ClassId) obj2).getShortClassName()));
        }
        unsignedArrayTypeByElementType = linkedHashMap2;
        elementTypeByUnsignedArrayType = StandardClassIdsKt.inverseMap(linkedHashMap2);
        Set<ClassId> set = primitiveTypes;
        Set<ClassId> set2 = unsignedTypes;
        Set setJ = U.j(set, set2);
        ClassId classId = String;
        constantAllowedTypes = U.k(setJ, classId);
        Continuation = StandardClassIdsKt.coroutinesId("Continuation");
        Iterator = StandardClassIdsKt.collectionsId("Iterator");
        Iterable = StandardClassIdsKt.collectionsId("Iterable");
        Collection = StandardClassIdsKt.collectionsId("Collection");
        List = StandardClassIdsKt.collectionsId("List");
        ListIterator = StandardClassIdsKt.collectionsId("ListIterator");
        Set = StandardClassIdsKt.collectionsId("Set");
        ClassId classIdCollectionsId = StandardClassIdsKt.collectionsId("Map");
        Map = classIdCollectionsId;
        MutableIterator = StandardClassIdsKt.collectionsId("MutableIterator");
        CharIterator = StandardClassIdsKt.collectionsId("CharIterator");
        MutableIterable = StandardClassIdsKt.collectionsId("MutableIterable");
        MutableCollection = StandardClassIdsKt.collectionsId("MutableCollection");
        MutableList = StandardClassIdsKt.collectionsId("MutableList");
        MutableListIterator = StandardClassIdsKt.collectionsId("MutableListIterator");
        MutableSet = StandardClassIdsKt.collectionsId("MutableSet");
        ClassId classIdCollectionsId2 = StandardClassIdsKt.collectionsId("MutableMap");
        MutableMap = classIdCollectionsId2;
        Name nameIdentifier17 = Name.identifier("Entry");
        C4448t.e(nameIdentifier17, "identifier(...)");
        MapEntry = classIdCollectionsId.createNestedClassId(nameIdentifier17);
        Name nameIdentifier18 = Name.identifier("MutableEntry");
        C4448t.e(nameIdentifier18, "identifier(...)");
        MutableMapEntry = classIdCollectionsId2.createNestedClassId(nameIdentifier18);
        Result = StandardClassIdsKt.baseId("Result");
        IntRange = StandardClassIdsKt.rangesId("IntRange");
        LongRange = StandardClassIdsKt.rangesId("LongRange");
        CharRange = StandardClassIdsKt.rangesId("CharRange");
        AnnotationRetention = StandardClassIdsKt.annotationId("AnnotationRetention");
        AnnotationTarget = StandardClassIdsKt.annotationId("AnnotationTarget");
        DeprecationLevel = StandardClassIdsKt.baseId("DeprecationLevel");
        EnumEntries = StandardClassIdsKt.enumsId("EnumEntries");
        allBuiltinTypes = U.k(U.k(U.k(U.k(U.j(set, set2), classId), Unit), Any), Enum);
    }

    private StandardClassIds() {
    }

    public final ClassId getArray() {
        return Array;
    }

    public final FqName getBASE_ANNOTATION_PACKAGE() {
        return BASE_ANNOTATION_PACKAGE;
    }

    public final FqName getBASE_COLLECTIONS_PACKAGE() {
        return BASE_COLLECTIONS_PACKAGE;
    }

    public final FqName getBASE_COROUTINES_PACKAGE() {
        return BASE_COROUTINES_PACKAGE;
    }

    public final FqName getBASE_ENUMS_PACKAGE() {
        return BASE_ENUMS_PACKAGE;
    }

    public final FqName getBASE_KOTLIN_PACKAGE() {
        return BASE_KOTLIN_PACKAGE;
    }

    public final FqName getBASE_RANGES_PACKAGE() {
        return BASE_RANGES_PACKAGE;
    }

    public final FqName getBASE_REFLECT_PACKAGE() {
        return BASE_REFLECT_PACKAGE;
    }

    public final ClassId getEnumEntries() {
        return EnumEntries;
    }

    public final ClassId getKClass() {
        return KClass;
    }

    public final ClassId getKFunction() {
        return KFunction;
    }

    public final ClassId getMutableList() {
        return MutableList;
    }

    public final ClassId getMutableMap() {
        return MutableMap;
    }

    public final ClassId getMutableSet() {
        return MutableSet;
    }
}
