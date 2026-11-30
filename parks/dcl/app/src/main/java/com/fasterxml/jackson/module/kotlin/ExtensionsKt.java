package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/fasterxml/jackson/databind/ObjectMapper;", "jacksonObjectMapper", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "registerKotlinModule", "(Lcom/fasterxml/jackson/databind/ObjectMapper;)Lcom/fasterxml/jackson/databind/ObjectMapper;", "jackson-module-kotlin"}, k = 2, mv = {1, 4, 0})
public final class ExtensionsKt {
    public static final ObjectMapper jacksonObjectMapper() {
        return registerKotlinModule(new ObjectMapper());
    }

    public static final ObjectMapper registerKotlinModule(ObjectMapper receiver) {
        Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
        ObjectMapper objectMapperRegisterModule = receiver.registerModule(new KotlinModule());
        Intrinsics.checkExpressionValueIsNotNull(objectMapperRegisterModule, "this.registerModule(KotlinModule())");
        return objectMapperRegisterModule;
    }
}
