package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\r\u001a\u0004\u0018\u00010\t*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"scope", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializescope", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "bearerTokenOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$ScopeOrBuilder;", "getBearerTokenOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$ScopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "bearerTokenWithPartitionOrNull", "getBearerTokenWithPartitionOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$ScopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScopeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
public final class ScopeKtKt {
    @JvmName(name = "-initializescope")
    @NotNull
    /* JADX INFO: renamed from: -initializescope, reason: not valid java name */
    public static final ScopeOuterClass.Scope m9031initializescope(@NotNull Function1<? super ScopeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ScopeKt.Dsl.Companion companion = ScopeKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.Builder builderNewBuilder = ScopeOuterClass.Scope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ScopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ScopeOuterClass.Scope copy(ScopeOuterClass.Scope scope, Function1<? super ScopeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(scope, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ScopeKt.Dsl.Companion companion = ScopeKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.Builder builderM9037toBuilder = scope.m9037toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9037toBuilder, "toBuilder(...)");
        ScopeKt.Dsl dsl_create = companion._create(builderM9037toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final ScopeOuterClass.Scope.BearerToken getBearerTokenOrNull(@NotNull ScopeOuterClass.ScopeOrBuilder scopeOrBuilder) {
        Intrinsics.checkNotNullParameter(scopeOrBuilder, "<this>");
        if (scopeOrBuilder.hasBearerToken()) {
            return scopeOrBuilder.getBearerToken();
        }
        return null;
    }

    @Nullable
    public static final ScopeOuterClass.Scope.BearerTokenWithPartition getBearerTokenWithPartitionOrNull(@NotNull ScopeOuterClass.ScopeOrBuilder scopeOrBuilder) {
        Intrinsics.checkNotNullParameter(scopeOrBuilder, "<this>");
        if (scopeOrBuilder.hasBearerTokenWithPartition()) {
            return scopeOrBuilder.getBearerTokenWithPartition();
        }
        return null;
    }

    public static final /* synthetic */ ScopeOuterClass.Scope.BearerToken copy(ScopeOuterClass.Scope.BearerToken bearerToken, Function1<? super ScopeKt.BearerTokenKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(bearerToken, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ScopeKt.BearerTokenKt.Dsl.Companion companion = ScopeKt.BearerTokenKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerToken.Builder builderM9043toBuilder = bearerToken.m9043toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9043toBuilder, "toBuilder(...)");
        ScopeKt.BearerTokenKt.Dsl dsl_create = companion._create(builderM9043toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ScopeOuterClass.Scope.BearerTokenWithPartition copy(ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartition, Function1<? super ScopeKt.BearerTokenWithPartitionKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(bearerTokenWithPartition, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ScopeKt.BearerTokenWithPartitionKt.Dsl.Companion companion = ScopeKt.BearerTokenWithPartitionKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builderM9085toBuilder = bearerTokenWithPartition.m9085toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9085toBuilder, "toBuilder(...)");
        ScopeKt.BearerTokenWithPartitionKt.Dsl dsl_create = companion._create(builderM9085toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
