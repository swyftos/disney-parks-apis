package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "anyAdapter", "", "mapOfStringAnyAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> {

    @NotNull
    private final JsonAdapter<Object> anyAdapter;

    @Nullable
    private volatile Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> constructorRef;

    @NotNull
    private final JsonAdapter<Map<String, Object>> mapOfStringAnyAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of(new String[]{"optionIdentifier", "value", "values"});
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "optionId");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<Object> jsonAdapterAdapter2 = moshi.adapter(Object.class, SetsKt.emptySet(), "value");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.anyAdapter = jsonAdapterAdapter2;
        JsonAdapter<Map<String, Object>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "values");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.mapOfStringAnyAdapter = jsonAdapterAdapter3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(73);
        sb.append("GeneratedJsonAdapter(");
        sb.append("OptionItem.TypedOptionItem.ExperienceTypeOptionItem");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.JsonDataException */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public OptionItem.TypedOptionItem.ExperienceTypeOptionItem m324fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, JsonDataException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String str = null;
        Object objFromJson = null;
        Map map = null;
        int i = -1;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("optionId", "optionIdentifier", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull;
                }
            } else if (iSelectName == 1) {
                objFromJson = this.anyAdapter.fromJson(reader);
                if (objFromJson == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("value__", "value", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull2;
                }
            } else if (iSelectName == 2) {
                map = (Map) this.mapOfStringAnyAdapter.fromJson(reader);
                if (map == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("values", "values", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull3;
                }
                i = -9;
            } else {
                continue;
            }
        }
        reader.endObject();
        if (i == -9) {
            String str2 = str;
            if (str2 == null) {
                JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("optionId", "optionIdentifier", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty;
            }
            if (objFromJson != null) {
                Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                return new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(str2, null, objFromJson, map, 2, null);
            }
            JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("value__", "value", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty2;
        }
        String str3 = str;
        Map map2 = map;
        Object obj = objFromJson;
        Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class.getDeclaredConstructor(String.class, String.class, Object.class, Map.class, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> constructor = declaredConstructor;
        if (str3 == null) {
            JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("optionId", "optionIdentifier", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty3;
        }
        if (obj != null) {
            OptionItem.TypedOptionItem.ExperienceTypeOptionItem experienceTypeOptionItemNewInstance = constructor.newInstance(str3, null, obj, map2, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(experienceTypeOptionItemNewInstance, "newInstance(...)");
            return experienceTypeOptionItemNewInstance;
        }
        JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("value__", "value", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
        throw jsonDataExceptionMissingProperty4;
    }

    public void toJson(@NotNull JsonWriter writer, @Nullable OptionItem.TypedOptionItem.ExperienceTypeOptionItem value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("optionIdentifier");
        this.stringAdapter.toJson(writer, value_.getOptionId());
        writer.name("value");
        this.anyAdapter.toJson(writer, value_.getValue());
        writer.name("values");
        this.mapOfStringAnyAdapter.toJson(writer, value_.getValues());
        writer.endObject();
    }
}
