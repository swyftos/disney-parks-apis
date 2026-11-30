package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R&\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "anyAdapter", "", "mapOfStringAnyAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> {
    private final JsonAdapter<Object> anyAdapter;
    private volatile Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> constructorRef;
    private final JsonAdapter<Map<String, Object>> mapOfStringAnyAdapter;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"optionIdentifier", "value", "values"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "optionId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<Object> jsonAdapterF2 = qVar.f(Object.class, SetsKt.emptySet(), "value");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.anyAdapter = jsonAdapterF2;
        JsonAdapter<Map<String, Object>> jsonAdapterF3 = qVar.f(s.j(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "values");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.mapOfStringAnyAdapter = jsonAdapterF3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(73);
        sb.append("GeneratedJsonAdapter(");
        sb.append("OptionItem.TypedOptionItem.ExperienceTypeOptionItem");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public OptionItem.TypedOptionItem.ExperienceTypeOptionItem m82fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        String str = null;
        Object objFromJson = null;
        Map map = null;
        int i = -1;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    f fVarX = a.x("optionId", "optionIdentifier", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1) {
                objFromJson = this.anyAdapter.fromJson(reader);
                if (objFromJson == null) {
                    f fVarX2 = a.x("value__", "value", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                    throw fVarX2;
                }
            } else if (iX == 2) {
                map = (Map) this.mapOfStringAnyAdapter.fromJson(reader);
                if (map == null) {
                    f fVarX3 = a.x("values", "values", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                    throw fVarX3;
                }
                i = -9;
            } else {
                continue;
            }
        }
        reader.i();
        if (i == -9) {
            String str2 = str;
            if (str2 == null) {
                f fVarO = a.o("optionId", "optionIdentifier", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
                throw fVarO;
            }
            if (objFromJson != null) {
                Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                return new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(str2, null, objFromJson, map, 2, null);
            }
            f fVarO2 = a.o("value__", "value", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
            throw fVarO2;
        }
        String str3 = str;
        Map map2 = map;
        Object obj = objFromJson;
        Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class.getDeclaredConstructor(String.class, String.class, Object.class, Map.class, Integer.TYPE, a.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> constructor = declaredConstructor;
        if (str3 == null) {
            f fVarO3 = a.o("optionId", "optionIdentifier", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
            throw fVarO3;
        }
        if (obj != null) {
            OptionItem.TypedOptionItem.ExperienceTypeOptionItem experienceTypeOptionItemNewInstance = constructor.newInstance(str3, null, obj, map2, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(experienceTypeOptionItemNewInstance, "newInstance(...)");
            return experienceTypeOptionItemNewInstance;
        }
        f fVarO4 = a.o("value__", "value", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO4, "missingProperty(...)");
        throw fVarO4;
    }

    public void toJson(o writer, OptionItem.TypedOptionItem.ExperienceTypeOptionItem value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("optionIdentifier");
        this.stringAdapter.toJson(writer, value_.getOptionId());
        writer.B("value");
        this.anyAdapter.toJson(writer, value_.getValue());
        writer.B("values");
        this.mapOfStringAnyAdapter.toJson(writer, value_.getValues());
        writer.q();
    }
}
