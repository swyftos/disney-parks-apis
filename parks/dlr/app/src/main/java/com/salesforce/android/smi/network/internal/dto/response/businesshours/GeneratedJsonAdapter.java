package com.salesforce.android.smi.network.internal.dto.response.businesshours;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfoJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfoJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "", "booleanAdapter", "", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHours;", "listOfBusinessHoursAdapter", "", "longAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneratedJsonAdapter extends h<BusinessHoursInfo> {

    @NotNull
    private final h<Boolean> booleanAdapter;

    @Nullable
    private volatile Constructor<BusinessHoursInfo> constructorRef;

    @NotNull
    private final h<List<BusinessHours>> listOfBusinessHoursAdapter;

    @NotNull
    private final h<Long> longAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"name", "isActive", "businessHours", "requestTimestamp"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "name");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<Boolean> hVarF2 = vVar.f(Boolean.TYPE, SetsKt.emptySet(), "isActive");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.booleanAdapter = hVarF2;
        h<List<BusinessHours>> hVarF3 = vVar.f(z.j(List.class, new Type[]{BusinessHours.class}), SetsKt.emptySet(), "businessHours");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.listOfBusinessHoursAdapter = hVarF3;
        h<Long> hVarF4 = vVar.f(Long.TYPE, SetsKt.emptySet(), "requestTimestamp");
        Intrinsics.checkNotNullExpressionValue(hVarF4, "adapter(...)");
        this.longAdapter = hVarF4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(39);
        sb.append("GeneratedJsonAdapter(");
        sb.append("BusinessHoursInfo");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public BusinessHoursInfo m358fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        Long l = 0L;
        String str = null;
        Boolean bool = null;
        List list = null;
        int i = -1;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    j jVarX = c.x("name", "name", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1) {
                bool = (Boolean) this.booleanAdapter.fromJson(reader);
                if (bool == null) {
                    j jVarX2 = c.x("isActive", "isActive", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                    throw jVarX2;
                }
            } else if (iK0 == 2) {
                list = (List) this.listOfBusinessHoursAdapter.fromJson(reader);
                if (list == null) {
                    j jVarX3 = c.x("businessHours", "businessHours", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                    throw jVarX3;
                }
            } else if (iK0 == 3) {
                l = (Long) this.longAdapter.fromJson(reader);
                if (l == null) {
                    j jVarX4 = c.x("requestTimestamp", "requestTimestamp", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX4, "unexpectedNull(...)");
                    throw jVarX4;
                }
                i = -9;
            } else {
                continue;
            }
        }
        reader.u();
        if (i == -9) {
            if (str == null) {
                j jVarO = c.o("name", "name", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
                throw jVarO;
            }
            if (bool == null) {
                j jVarO2 = c.o("isActive", "isActive", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
                throw jVarO2;
            }
            boolean zBooleanValue = bool.booleanValue();
            if (list != null) {
                return new BusinessHoursInfo(str, zBooleanValue, list, l.longValue());
            }
            j jVarO3 = c.o("businessHours", "businessHours", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
            throw jVarO3;
        }
        Constructor<BusinessHoursInfo> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = BusinessHoursInfo.class.getDeclaredConstructor(String.class, Boolean.TYPE, List.class, Long.TYPE, Integer.TYPE, c.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (str == null) {
            j jVarO4 = c.o("name", "name", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO4, "missingProperty(...)");
            throw jVarO4;
        }
        if (bool == null) {
            j jVarO5 = c.o("isActive", "isActive", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO5, "missingProperty(...)");
            throw jVarO5;
        }
        if (list != null) {
            BusinessHoursInfo businessHoursInfoNewInstance = declaredConstructor.newInstance(str, bool, list, l, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(businessHoursInfoNewInstance, "newInstance(...)");
            return businessHoursInfoNewInstance;
        }
        j jVarO6 = c.o("businessHours", "businessHours", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO6, "missingProperty(...)");
        throw jVarO6;
    }

    public void toJson(@NotNull s writer, @Nullable BusinessHoursInfo value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("name");
        this.stringAdapter.toJson(writer, value_.getName());
        writer.Q("isActive");
        this.booleanAdapter.toJson(writer, Boolean.valueOf(value_.isActive()));
        writer.Q("businessHours");
        this.listOfBusinessHoursAdapter.toJson(writer, value_.getBusinessHours());
        writer.Q("requestTimestamp");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getRequestTimestamp()));
        writer.H();
    }
}
