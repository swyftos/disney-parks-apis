package p144kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import Ka.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import p144kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import p144kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: ValueClassUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ValueClassUtilKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends RigidTypeMarker> ValueClassRepresentation<T> loadValueClassRepresentation(ProtoBuf.Class r10, NameResolver nameResolver, TypeTable typeTable, l<? super ProtoBuf.Type, ? extends T> typeDeserializer, l<? super Name, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        List<ProtoBuf.Type> multiFieldValueClassUnderlyingTypeList;
        C4448t.f(r10, "<this>");
        C4448t.f(nameResolver, "nameResolver");
        C4448t.f(typeTable, "typeTable");
        C4448t.f(typeDeserializer, "typeDeserializer");
        C4448t.f(typeOfPublicProperty, "typeOfPublicProperty");
        if (r10.getMultiFieldValueClassUnderlyingNameCount() <= 0) {
            if (!r10.hasInlineClassUnderlyingPropertyName()) {
                return null;
            }
            Name name = NameResolverUtilKt.getName(nameResolver, r10.getInlineClassUnderlyingPropertyName());
            ProtoBuf.Type typeInlineClassUnderlyingType = ProtoTypeTableUtilKt.inlineClassUnderlyingType(r10, typeTable);
            if ((typeInlineClassUnderlyingType != null && (tInvoke = typeDeserializer.invoke(typeInlineClassUnderlyingType)) != null) || (tInvoke = typeOfPublicProperty.invoke(name)) != null) {
                return new InlineClassRepresentation(name, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtilKt.getName(nameResolver, r10.getFqName()) + " with property " + name).toString());
        }
        List<Integer> multiFieldValueClassUnderlyingNameList = r10.getMultiFieldValueClassUnderlyingNameList();
        C4448t.e(multiFieldValueClassUnderlyingNameList, "getMultiFieldValueClassUnderlyingNameList(...)");
        ArrayList arrayList = new ArrayList(C4423q.v(multiFieldValueClassUnderlyingNameList, 10));
        for (Integer num : multiFieldValueClassUnderlyingNameList) {
            C4448t.c(num);
            arrayList.add(NameResolverUtilKt.getName(nameResolver, num.intValue()));
        }
        q qVarA = w.a(Integer.valueOf(r10.getMultiFieldValueClassUnderlyingTypeIdCount()), Integer.valueOf(r10.getMultiFieldValueClassUnderlyingTypeCount()));
        if (C4448t.a(qVarA, w.a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> multiFieldValueClassUnderlyingTypeIdList = r10.getMultiFieldValueClassUnderlyingTypeIdList();
            C4448t.e(multiFieldValueClassUnderlyingTypeIdList, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            multiFieldValueClassUnderlyingTypeList = new ArrayList<>(C4423q.v(multiFieldValueClassUnderlyingTypeIdList, 10));
            for (Integer num2 : multiFieldValueClassUnderlyingTypeIdList) {
                C4448t.c(num2);
                multiFieldValueClassUnderlyingTypeList.add(typeTable.get(num2.intValue()));
            }
        } else {
            if (!C4448t.a(qVarA, w.a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtilKt.getName(nameResolver, r10.getFqName()) + " has illegal multi-field value class representation").toString());
            }
            multiFieldValueClassUnderlyingTypeList = r10.getMultiFieldValueClassUnderlyingTypeList();
        }
        C4448t.c(multiFieldValueClassUnderlyingTypeList);
        ArrayList arrayList2 = new ArrayList(C4423q.v(multiFieldValueClassUnderlyingTypeList, 10));
        Iterator<T> it = multiFieldValueClassUnderlyingTypeList.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it.next()));
        }
        return new MultiFieldValueClassRepresentation(C4423q.k1(arrayList, arrayList2));
    }
}
