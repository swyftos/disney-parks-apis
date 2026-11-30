package com.salesforce.android.smi.network.internal.dto.response.businesshours;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.f;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import tk0.a;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfoJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfoJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/squareup/moshi/q;", "moshi", "<init>", "(Lcom/squareup/moshi/q;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/i;", "reader", "fromJson", "(Lcom/squareup/moshi/i;)Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/squareup/moshi/o;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/o;Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;)V", "Lcom/squareup/moshi/i$a;", "options", "Lcom/squareup/moshi/i$a;", "stringAdapter", "Lcom/squareup/moshi/JsonAdapter;", "", "booleanAdapter", "", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHours;", "listOfBusinessHoursAdapter", "", "longAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<BusinessHoursInfo> {
    private final JsonAdapter<Boolean> booleanAdapter;
    private volatile Constructor<BusinessHoursInfo> constructorRef;
    private final JsonAdapter<List<BusinessHours>> listOfBusinessHoursAdapter;
    private final JsonAdapter<Long> longAdapter;
    private final i.a options;
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "moshi");
        i.a aVarA = i.a.a(new String[]{"name", "isActive", "businessHours", "requestTimestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        JsonAdapter<String> jsonAdapterF = qVar.f(String.class, SetsKt.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF, "adapter(...)");
        this.stringAdapter = jsonAdapterF;
        JsonAdapter<Boolean> jsonAdapterF2 = qVar.f(Boolean.TYPE, SetsKt.emptySet(), "isActive");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF2, "adapter(...)");
        this.booleanAdapter = jsonAdapterF2;
        JsonAdapter<List<BusinessHours>> jsonAdapterF3 = qVar.f(s.j(List.class, new Type[]{BusinessHours.class}), SetsKt.emptySet(), "businessHours");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF3, "adapter(...)");
        this.listOfBusinessHoursAdapter = jsonAdapterF3;
        JsonAdapter<Long> jsonAdapterF4 = qVar.f(Long.TYPE, SetsKt.emptySet(), "requestTimestamp");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterF4, "adapter(...)");
        this.longAdapter = jsonAdapterF4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(39);
        sb.append("GeneratedJsonAdapter(");
        sb.append("BusinessHoursInfo");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.f */
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public BusinessHoursInfo m115fromJson(i reader) throws f, IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.b();
        Long l = 0L;
        String str = null;
        Boolean bool = null;
        List list = null;
        int i = -1;
        while (reader.l()) {
            int iX = reader.X(this.options);
            if (iX == -1) {
                reader.i0();
                reader.j0();
            } else if (iX == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    f fVarX = a.x("name", "name", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX, "unexpectedNull(...)");
                    throw fVarX;
                }
            } else if (iX == 1) {
                bool = (Boolean) this.booleanAdapter.fromJson(reader);
                if (bool == null) {
                    f fVarX2 = a.x("isActive", "isActive", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX2, "unexpectedNull(...)");
                    throw fVarX2;
                }
            } else if (iX == 2) {
                list = (List) this.listOfBusinessHoursAdapter.fromJson(reader);
                if (list == null) {
                    f fVarX3 = a.x("businessHours", "businessHours", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX3, "unexpectedNull(...)");
                    throw fVarX3;
                }
            } else if (iX == 3) {
                l = (Long) this.longAdapter.fromJson(reader);
                if (l == null) {
                    f fVarX4 = a.x("requestTimestamp", "requestTimestamp", reader);
                    Intrinsics.checkNotNullExpressionValue(fVarX4, "unexpectedNull(...)");
                    throw fVarX4;
                }
                i = -9;
            } else {
                continue;
            }
        }
        reader.i();
        if (i == -9) {
            if (str == null) {
                f fVarO = a.o("name", "name", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO, "missingProperty(...)");
                throw fVarO;
            }
            if (bool == null) {
                f fVarO2 = a.o("isActive", "isActive", reader);
                Intrinsics.checkNotNullExpressionValue(fVarO2, "missingProperty(...)");
                throw fVarO2;
            }
            boolean zBooleanValue = bool.booleanValue();
            if (list != null) {
                return new BusinessHoursInfo(str, zBooleanValue, list, l.longValue());
            }
            f fVarO3 = a.o("businessHours", "businessHours", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO3, "missingProperty(...)");
            throw fVarO3;
        }
        Constructor<BusinessHoursInfo> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = BusinessHoursInfo.class.getDeclaredConstructor(String.class, Boolean.TYPE, List.class, Long.TYPE, Integer.TYPE, a.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (str == null) {
            f fVarO4 = a.o("name", "name", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO4, "missingProperty(...)");
            throw fVarO4;
        }
        if (bool == null) {
            f fVarO5 = a.o("isActive", "isActive", reader);
            Intrinsics.checkNotNullExpressionValue(fVarO5, "missingProperty(...)");
            throw fVarO5;
        }
        if (list != null) {
            BusinessHoursInfo businessHoursInfoNewInstance = declaredConstructor.newInstance(str, bool, list, l, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(businessHoursInfoNewInstance, "newInstance(...)");
            return businessHoursInfoNewInstance;
        }
        f fVarO6 = a.o("businessHours", "businessHours", reader);
        Intrinsics.checkNotNullExpressionValue(fVarO6, "missingProperty(...)");
        throw fVarO6;
    }

    public void toJson(o writer, BusinessHoursInfo value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.f();
        writer.B("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.B("isActive");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isActive()));
        writer.B("businessHours");
        this.listOfBusinessHoursAdapter.toJson(writer, value_.getBusinessHours());
        writer.B("requestTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getRequestTimestamp()));
        writer.q();
    }
}
