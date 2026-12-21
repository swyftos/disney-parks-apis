package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0010\u001a)\u0010\u0011\u001a\u00020\n*\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\u001a)\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\u001a)\u0010\u0011\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"bearerTokenOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$ScopeOrBuilder;", "getBearerTokenOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$ScopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "bearerTokenWithPartitionOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "getBearerTokenWithPartitionOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$ScopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "scope", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializescope", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ScopeKtKt {
    @JvmName(name = "-initializescope")
    /* JADX INFO: renamed from: -initializescope, reason: not valid java name */
    public static final ScopeOuterClass.Scope m9358initializescope(Function1<? super ScopeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ScopeKt.Dsl.Companion companion = ScopeKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.Builder builderNewBuilder = ScopeOuterClass.Scope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ScopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ScopeOuterClass.Scope copy(ScopeOuterClass.Scope scope, Function1<? super ScopeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(scope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ScopeKt.Dsl.Companion companion = ScopeKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.Builder builderM9365toBuilder = scope.m9365toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9365toBuilder, "this.toBuilder()");
        ScopeKt.Dsl dsl_create = companion._create(builderM9365toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ScopeOuterClass.Scope.BearerToken copy(ScopeOuterClass.Scope.BearerToken bearerToken, Function1<? super ScopeKt.BearerTokenKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(bearerToken, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ScopeKt.BearerTokenKt.Dsl.Companion companion = ScopeKt.BearerTokenKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerToken.Builder builderM9373toBuilder = bearerToken.m9373toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9373toBuilder, "this.toBuilder()");
        ScopeKt.BearerTokenKt.Dsl dsl_create = companion._create(builderM9373toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ScopeOuterClass.Scope.BearerTokenWithPartition copy(ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartition, Function1<? super ScopeKt.BearerTokenWithPartitionKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(bearerTokenWithPartition, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ScopeKt.BearerTokenWithPartitionKt.Dsl.Companion companion = ScopeKt.BearerTokenWithPartitionKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builderM9417toBuilder = bearerTokenWithPartition.m9417toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9417toBuilder, "this.toBuilder()");
        ScopeKt.BearerTokenWithPartitionKt.Dsl dsl_create = companion._create(builderM9417toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ScopeOuterClass.Scope.BearerToken getBearerTokenOrNull(ScopeOuterClass.ScopeOrBuilder scopeOrBuilder) {
        Intrinsics.checkNotNullParameter(scopeOrBuilder, "<this>");
        if (scopeOrBuilder.hasBearerToken()) {
            return scopeOrBuilder.getBearerToken();
        }
        return null;
    }

    public static final ScopeOuterClass.Scope.BearerTokenWithPartition getBearerTokenWithPartitionOrNull(ScopeOuterClass.ScopeOrBuilder scopeOrBuilder) {
        Intrinsics.checkNotNullParameter(scopeOrBuilder, "<this>");
        if (scopeOrBuilder.hasBearerTokenWithPartition()) {
            return scopeOrBuilder.getBearerTokenWithPartition();
        }
        return null;
    }
}
