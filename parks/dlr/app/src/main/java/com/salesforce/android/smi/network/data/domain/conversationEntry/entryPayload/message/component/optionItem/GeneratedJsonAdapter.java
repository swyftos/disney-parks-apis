package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem;

import com.squareup.moshi.h;
import com.squareup.moshi.j;
import com.squareup.moshi.m;
import com.squareup.moshi.s;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mk0.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R&\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00190\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter;", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "Lcom/squareup/moshi/v;", "moshi", "<init>", "(Lcom/squareup/moshi/v;)V", "", "toString", "()Ljava/lang/String;", "Lcom/squareup/moshi/m;", "reader", "fromJson", "(Lcom/squareup/moshi/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;", "Lcom/squareup/moshi/s;", "writer", "value_", "", "toJson", "(Lcom/squareup/moshi/s;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ExperienceTypeOptionItem;)V", "Lcom/squareup/moshi/m$a;", "options", "Lcom/squareup/moshi/m$a;", "stringAdapter", "Lcom/squareup/moshi/h;", "", "anyAdapter", "", "mapOfStringAnyAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem_TypedOptionItem_ExperienceTypeOptionItemJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
public final class GeneratedJsonAdapter extends h<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> {

    @NotNull
    private final h<Object> anyAdapter;

    @Nullable
    private volatile Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> constructorRef;

    @NotNull
    private final h<Map<String, Object>> mapOfStringAnyAdapter;

    @NotNull
    private final m.a options;

    @NotNull
    private final h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "moshi");
        m.a aVarA = m.a.a(new String[]{"optionIdentifier", "value", "values"});
        Intrinsics.checkNotNullExpressionValue(aVarA, "of(...)");
        this.options = aVarA;
        h<String> hVarF = vVar.f(String.class, SetsKt.emptySet(), "optionId");
        Intrinsics.checkNotNullExpressionValue(hVarF, "adapter(...)");
        this.stringAdapter = hVarF;
        h<Object> hVarF2 = vVar.f(Object.class, SetsKt.emptySet(), "value");
        Intrinsics.checkNotNullExpressionValue(hVarF2, "adapter(...)");
        this.anyAdapter = hVarF2;
        h<Map<String, Object>> hVarF3 = vVar.f(z.j(Map.class, new Type[]{String.class, Object.class}), SetsKt.emptySet(), "values");
        Intrinsics.checkNotNullExpressionValue(hVarF3, "adapter(...)");
        this.mapOfStringAnyAdapter = hVarF3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(73);
        sb.append("GeneratedJsonAdapter(");
        sb.append("OptionItem.TypedOptionItem.ExperienceTypeOptionItem");
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.squareup.moshi.j */
    @NotNull
    /* JADX INFO: renamed from: fromJson, reason: merged with bridge method [inline-methods] */
    public OptionItem.TypedOptionItem.ExperienceTypeOptionItem m325fromJson(@NotNull m reader) throws IllegalAccessException, j, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.n();
        String str = null;
        Object objFromJson = null;
        Map map = null;
        int i = -1;
        while (reader.D()) {
            int iK0 = reader.k0(this.options);
            if (iK0 == -1) {
                reader.r0();
                reader.v0();
            } else if (iK0 == 0) {
                str = (String) this.stringAdapter.fromJson(reader);
                if (str == null) {
                    j jVarX = c.x("optionId", "optionIdentifier", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX, "unexpectedNull(...)");
                    throw jVarX;
                }
            } else if (iK0 == 1) {
                objFromJson = this.anyAdapter.fromJson(reader);
                if (objFromJson == null) {
                    j jVarX2 = c.x("value__", "value", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX2, "unexpectedNull(...)");
                    throw jVarX2;
                }
            } else if (iK0 == 2) {
                map = (Map) this.mapOfStringAnyAdapter.fromJson(reader);
                if (map == null) {
                    j jVarX3 = c.x("values", "values", reader);
                    Intrinsics.checkNotNullExpressionValue(jVarX3, "unexpectedNull(...)");
                    throw jVarX3;
                }
                i = -9;
            } else {
                continue;
            }
        }
        reader.u();
        if (i == -9) {
            String str2 = str;
            if (str2 == null) {
                j jVarO = c.o("optionId", "optionIdentifier", reader);
                Intrinsics.checkNotNullExpressionValue(jVarO, "missingProperty(...)");
                throw jVarO;
            }
            if (objFromJson != null) {
                Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                return new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(str2, null, objFromJson, map, 2, null);
            }
            j jVarO2 = c.o("value__", "value", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO2, "missingProperty(...)");
            throw jVarO2;
        }
        String str3 = str;
        Map map2 = map;
        Object obj = objFromJson;
        Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class.getDeclaredConstructor(String.class, String.class, Object.class, Map.class, Integer.TYPE, c.c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        Constructor<OptionItem.TypedOptionItem.ExperienceTypeOptionItem> constructor = declaredConstructor;
        if (str3 == null) {
            j jVarO3 = c.o("optionId", "optionIdentifier", reader);
            Intrinsics.checkNotNullExpressionValue(jVarO3, "missingProperty(...)");
            throw jVarO3;
        }
        if (obj != null) {
            OptionItem.TypedOptionItem.ExperienceTypeOptionItem experienceTypeOptionItemNewInstance = constructor.newInstance(str3, null, obj, map2, Integer.valueOf(i), null);
            Intrinsics.checkNotNullExpressionValue(experienceTypeOptionItemNewInstance, "newInstance(...)");
            return experienceTypeOptionItemNewInstance;
        }
        j jVarO4 = c.o("value__", "value", reader);
        Intrinsics.checkNotNullExpressionValue(jVarO4, "missingProperty(...)");
        throw jVarO4;
    }

    public void toJson(@NotNull s writer, @Nullable OptionItem.TypedOptionItem.ExperienceTypeOptionItem value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.q();
        writer.Q("optionIdentifier");
        this.stringAdapter.toJson(writer, value_.getOptionId());
        writer.Q("value");
        this.anyAdapter.toJson(writer, value_.getValue());
        writer.Q("values");
        this.mapOfStringAnyAdapter.toJson(writer, value_.getValues());
        writer.H();
    }
}
