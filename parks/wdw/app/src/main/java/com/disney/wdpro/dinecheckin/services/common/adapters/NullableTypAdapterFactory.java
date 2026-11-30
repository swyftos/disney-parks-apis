package com.disney.wdpro.dinecheckin.services.common.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\b\b\u0000\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/common/adapters/NullableTypAdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "()V", "create", "Lcom/google/gson/TypeAdapter;", "T", "", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNullableTypeAdapterFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NullableTypeAdapterFactory.kt\ncom/disney/wdpro/dinecheckin/services/common/adapters/NullableTypAdapterFactory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,62:1\n19985#2,2:63\n*S KotlinDebug\n*F\n+ 1 NullableTypeAdapterFactory.kt\ncom/disney/wdpro/dinecheckin/services/common/adapters/NullableTypAdapterFactory\n*L\n32#1:63,2\n*E\n"})
public final class NullableTypAdapterFactory implements TypeAdapterFactory {
    public static final int $stable = 0;

    @Override // com.google.gson.TypeAdapterFactory
    @Nullable
    public <T> TypeAdapter<T> create(@NotNull Gson gson, @NotNull final TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        Annotation[] declaredAnnotations = type.getRawType().getDeclaredAnnotations();
        Intrinsics.checkNotNullExpressionValue(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            if (Intrinsics.areEqual(JvmClassMappingKt.getAnnotationClass(annotation).getQualifiedName(), "kotlin.Metadata")) {
                return new TypeAdapter<T>() { // from class: com.disney.wdpro.dinecheckin.services.common.adapters.NullableTypAdapterFactory.create.2
                    @Override // com.google.gson.TypeAdapter
                    /* JADX INFO: renamed from: read */
                    public T read2(JsonReader input) throws IOException {
                        Intrinsics.checkNotNullParameter(input, "input");
                        T t = delegateAdapter.read2(input);
                        if (t != null) {
                            KClass kClassCreateKotlinClass = Reflection.createKotlinClass(type.getRawType());
                            Intrinsics.checkNotNullExpressionValue(kClassCreateKotlinClass, "createKotlinClass(...)");
                            for (KProperty1 kProperty1 : KClasses.getMemberProperties(kClassCreateKotlinClass)) {
                                if (!kProperty1.getReturnType().isMarkedNullable() && kProperty1.get(t) == null) {
                                    throw new JsonParseException("Value of non-nullable member [" + kProperty1.getName() + "] of [" + kClassCreateKotlinClass.getSimpleName() + "] cannot be null");
                                }
                            }
                        }
                        return t;
                    }

                    @Override // com.google.gson.TypeAdapter
                    public void write(JsonWriter out, T value) throws IOException {
                        Intrinsics.checkNotNullParameter(out, "out");
                        delegateAdapter.write(out, value);
                    }
                };
            }
        }
        return null;
    }
}
