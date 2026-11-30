package com.salesforce.android.smi.network.internal.dto.response.businesshours;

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
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfoJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0014\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfoJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "moshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "booleanAdapter", "", "listOfBusinessHoursAdapter", "", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHours;", "longAdapter", "", "constructorRef", "Ljava/lang/reflect/Constructor;", "toString", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<BusinessHoursInfo> {

    @NotNull
    private final JsonAdapter<Boolean> booleanAdapter;

    @Nullable
    private volatile Constructor<BusinessHoursInfo> constructorRef;

    @NotNull
    private final JsonAdapter<List<BusinessHours>> listOfBusinessHoursAdapter;

    @NotNull
    private final JsonAdapter<Long> longAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of(new String[]{"name", "isActive", "businessHours", "requestTimestamp"});
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter;
        JsonAdapter<Boolean> jsonAdapterAdapter2 = moshi.adapter(Boolean.TYPE, SetsKt.emptySet(), "isActive");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.booleanAdapter = jsonAdapterAdapter2;
        JsonAdapter<List<BusinessHours>> jsonAdapterAdapter3 = moshi.adapter(Types.newParameterizedType(List.class, new Type[]{BusinessHours.class}), SetsKt.emptySet(), "businessHours");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.listOfBusinessHoursAdapter = jsonAdapterAdapter3;
        JsonAdapter<Long> jsonAdapterAdapter4 = moshi.adapter(Long.TYPE, SetsKt.emptySet(), "requestTimestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.longAdapter = jsonAdapterAdapter4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(39);
        sb.append("GeneratedJsonAdapter(");
        sb.append("BusinessHoursInfo");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.JsonDataException */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public BusinessHoursInfo m357fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, JsonDataException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        Long l = 0L;
        String str = null;
        Boolean bool = null;
        List list = null;
        int i = -1;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("name", "name", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull;
                }
            } else if (iSelectName == 1) {
                bool = (Boolean) this.booleanAdapter.fromJson(reader);
                if (bool == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("isActive", "isActive", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull2;
                }
            } else if (iSelectName == 2) {
                list = (List) this.listOfBusinessHoursAdapter.fromJson(reader);
                if (list == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("businessHours", "businessHours", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull3;
                }
            } else if (iSelectName == 3) {
                l = (Long) this.longAdapter.fromJson(reader);
                if (l == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("requestTimestamp", "requestTimestamp", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull4;
                }
                i = -9;
            } else {
                continue;
            }
        }
        reader.endObject();
        if (i == -9) {
            if (str == null) {
                JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("name", "name", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty;
            }
            if (bool == null) {
                JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("isActive", "isActive", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
                throw jsonDataExceptionMissingProperty2;
            }
            boolean zBooleanValue = bool.booleanValue();
            if (list != null) {
                return new BusinessHoursInfo(str, zBooleanValue, list, l.longValue());
            }
            JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("businessHours", "businessHours", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty3;
        }
        Constructor<BusinessHoursInfo> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = BusinessHoursInfo.class.getDeclaredConstructor(String.class, Boolean.TYPE, List.class, Long.TYPE, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (str == null) {
            JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("name", "name", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty4;
        }
        if (bool == null) {
            JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("isActive", "isActive", reader);
            Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(...)");
            throw jsonDataExceptionMissingProperty5;
        }
        if (list != null) {
            BusinessHoursInfo businessHoursInfoNewInstance = declaredConstructor.newInstance(str, bool, list, l, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(businessHoursInfoNewInstance, "newInstance(...)");
            return businessHoursInfoNewInstance;
        }
        JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("businessHours", "businessHours", reader);
        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(...)");
        throw jsonDataExceptionMissingProperty6;
    }

    public void toJson(@NotNull JsonWriter writer, @Nullable BusinessHoursInfo value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.name("isActive");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isActive()));
        writer.name("businessHours");
        this.listOfBusinessHoursAdapter.toJson(writer, value_.getBusinessHours());
        writer.name("requestTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getRequestTimestamp()));
        writer.endObject();
    }
}
