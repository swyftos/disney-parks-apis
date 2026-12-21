package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\nJ*\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt;", "", "()V", "bearerToken", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializebearerToken", "bearerTokenWithPartition", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "-initializebearerTokenWithPartition", "BearerTokenKt", "BearerTokenWithPartitionKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ScopeKt {
    public static final ScopeKt INSTANCE = new ScopeKt();

    /* JADX INFO: compiled from: ScopeKt.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "bearerToken", "getBearerToken", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "setBearerToken", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "bearerTokenWithPartition", "getBearerTokenWithPartition", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "setBearerTokenWithPartition", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;)V", "typeCase", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$TypeCase;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "clearBearerToken", "", "clearBearerTokenWithPartition", "clearType", "hasBearerToken", "", "hasBearerTokenWithPartition", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ScopeOuterClass.Scope.Builder _builder;

        public /* synthetic */ Dsl(ScopeOuterClass.Scope.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(ScopeOuterClass.Scope.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: ScopeKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(ScopeOuterClass.Scope.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ ScopeOuterClass.Scope _build() throws UninitializedMessageException {
            ScopeOuterClass.Scope scopeM9458build = this._builder.m9458build();
            Intrinsics.checkNotNullExpressionValue(scopeM9458build, "_builder.build()");
            return scopeM9458build;
        }

        @JvmName(name = "getBearerToken")
        public final ScopeOuterClass.Scope.BearerToken getBearerToken() {
            ScopeOuterClass.Scope.BearerToken bearerToken = this._builder.getBearerToken();
            Intrinsics.checkNotNullExpressionValue(bearerToken, "_builder.getBearerToken()");
            return bearerToken;
        }

        @JvmName(name = "setBearerToken")
        public final void setBearerToken(ScopeOuterClass.Scope.BearerToken value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setBearerToken(value);
        }

        public final void clearBearerToken() {
            this._builder.clearBearerToken();
        }

        public final boolean hasBearerToken() {
            return this._builder.hasBearerToken();
        }

        @JvmName(name = "getBearerTokenWithPartition")
        public final ScopeOuterClass.Scope.BearerTokenWithPartition getBearerTokenWithPartition() {
            ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartition = this._builder.getBearerTokenWithPartition();
            Intrinsics.checkNotNullExpressionValue(bearerTokenWithPartition, "_builder.getBearerTokenWithPartition()");
            return bearerTokenWithPartition;
        }

        @JvmName(name = "setBearerTokenWithPartition")
        public final void setBearerTokenWithPartition(ScopeOuterClass.Scope.BearerTokenWithPartition value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setBearerTokenWithPartition(value);
        }

        public final void clearBearerTokenWithPartition() {
            this._builder.clearBearerTokenWithPartition();
        }

        public final boolean hasBearerTokenWithPartition() {
            return this._builder.hasBearerTokenWithPartition();
        }

        @JvmName(name = "getTypeCase")
        public final ScopeOuterClass.Scope.TypeCase getTypeCase() {
            ScopeOuterClass.Scope.TypeCase typeCase = this._builder.getTypeCase();
            Intrinsics.checkNotNullExpressionValue(typeCase, "_builder.getTypeCase()");
            return typeCase;
        }

        public final void clearType() {
            this._builder.clearType();
        }
    }

    private ScopeKt() {
    }

    /* JADX INFO: compiled from: ScopeKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BearerTokenKt {
        public static final BearerTokenKt INSTANCE = new BearerTokenKt();

        /* JADX INFO: compiled from: ScopeKt.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0001J\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken$Builder;)V", "value", "", "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "clearToken", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final ScopeOuterClass.Scope.BearerToken.Builder _builder;

            public /* synthetic */ Dsl(ScopeOuterClass.Scope.BearerToken.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(ScopeOuterClass.Scope.BearerToken.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: ScopeKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(ScopeOuterClass.Scope.BearerToken.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ ScopeOuterClass.Scope.BearerToken _build() throws UninitializedMessageException {
                ScopeOuterClass.Scope.BearerToken bearerTokenM9378build = this._builder.m9378build();
                Intrinsics.checkNotNullExpressionValue(bearerTokenM9378build, "_builder.build()");
                return bearerTokenM9378build;
            }

            @JvmName(name = "getToken")
            public final String getToken() {
                String token = this._builder.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "_builder.getToken()");
                return token;
            }

            @JvmName(name = "setToken")
            public final void setToken(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setToken(value);
            }

            public final void clearToken() {
                this._builder.clearToken();
            }
        }

        private BearerTokenKt() {
        }
    }

    @JvmName(name = "-initializebearerToken")
    /* JADX INFO: renamed from: -initializebearerToken, reason: not valid java name */
    public final ScopeOuterClass.Scope.BearerToken m9356initializebearerToken(Function1<? super BearerTokenKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BearerTokenKt.Dsl.Companion companion = BearerTokenKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerToken.Builder builderNewBuilder = ScopeOuterClass.Scope.BearerToken.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        BearerTokenKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: compiled from: ScopeKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BearerTokenWithPartitionKt {
        public static final BearerTokenWithPartitionKt INSTANCE = new BearerTokenWithPartitionKt();

        /* JADX INFO: compiled from: ScopeKt.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition$Builder;)V", "value", "", "partition", "getPartition", "()Ljava/lang/String;", "setPartition", "(Ljava/lang/String;)V", "token", "getToken", "setToken", "userId", "getUserId", "setUserId", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "clearPartition", "", "clearToken", "clearUserId", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final ScopeOuterClass.Scope.BearerTokenWithPartition.Builder _builder;

            public /* synthetic */ Dsl(ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: ScopeKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ ScopeOuterClass.Scope.BearerTokenWithPartition _build() throws UninitializedMessageException {
                ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartitionM9422build = this._builder.m9422build();
                Intrinsics.checkNotNullExpressionValue(bearerTokenWithPartitionM9422build, "_builder.build()");
                return bearerTokenWithPartitionM9422build;
            }

            @JvmName(name = "getToken")
            public final String getToken() {
                String token = this._builder.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "_builder.getToken()");
                return token;
            }

            @JvmName(name = "setToken")
            public final void setToken(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setToken(value);
            }

            public final void clearToken() {
                this._builder.clearToken();
            }

            @JvmName(name = "getPartition")
            public final String getPartition() {
                String partition = this._builder.getPartition();
                Intrinsics.checkNotNullExpressionValue(partition, "_builder.getPartition()");
                return partition;
            }

            @JvmName(name = "setPartition")
            public final void setPartition(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setPartition(value);
            }

            public final void clearPartition() {
                this._builder.clearPartition();
            }

            @JvmName(name = "getUserId")
            public final String getUserId() {
                String userId = this._builder.getUserId();
                Intrinsics.checkNotNullExpressionValue(userId, "_builder.getUserId()");
                return userId;
            }

            @JvmName(name = "setUserId")
            public final void setUserId(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setUserId(value);
            }

            public final void clearUserId() {
                this._builder.clearUserId();
            }
        }

        private BearerTokenWithPartitionKt() {
        }
    }

    @JvmName(name = "-initializebearerTokenWithPartition")
    /* JADX INFO: renamed from: -initializebearerTokenWithPartition, reason: not valid java name */
    public final ScopeOuterClass.Scope.BearerTokenWithPartition m9357initializebearerTokenWithPartition(Function1<? super BearerTokenWithPartitionKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BearerTokenWithPartitionKt.Dsl.Companion companion = BearerTokenWithPartitionKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builderNewBuilder = ScopeOuterClass.Scope.BearerTokenWithPartition.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        BearerTokenWithPartitionKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
