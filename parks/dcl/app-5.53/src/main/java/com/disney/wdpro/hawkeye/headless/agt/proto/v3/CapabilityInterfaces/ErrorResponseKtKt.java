package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorResponseKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"errorResponse", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/Alexa$ErrorResponse;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ErrorResponseKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeerrorResponse", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ErrorResponseKtKt {
    @JvmName(name = "-initializeerrorResponse")
    /* JADX INFO: renamed from: -initializeerrorResponse, reason: not valid java name */
    public static final Alexa.ErrorResponse m8910initializeerrorResponse(Function1<? super ErrorResponseKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ErrorResponseKt.Dsl.Companion companion = ErrorResponseKt.Dsl.INSTANCE;
        Alexa.ErrorResponse.Builder builderNewBuilder = Alexa.ErrorResponse.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ErrorResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Alexa.ErrorResponse copy(Alexa.ErrorResponse errorResponse, Function1<? super ErrorResponseKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(errorResponse, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ErrorResponseKt.Dsl.Companion companion = ErrorResponseKt.Dsl.INSTANCE;
        Alexa.ErrorResponse.Builder builderM6157toBuilder = errorResponse.m6157toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM6157toBuilder, "this.toBuilder()");
        ErrorResponseKt.Dsl dsl_create = companion._create(builderM6157toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
