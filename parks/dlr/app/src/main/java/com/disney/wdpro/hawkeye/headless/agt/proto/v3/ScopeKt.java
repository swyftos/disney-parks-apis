package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000bJ*\u0010\f\u001a\u00020\r2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt;", StringUtils.EMPTY, "<init>", "()V", "bearerToken", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializebearerToken", "bearerTokenWithPartition", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "-initializebearerTokenWithPartition", "Dsl", "BearerTokenKt", "BearerTokenWithPartitionKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScopeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
public final class ScopeKt {

    @NotNull
    public static final ScopeKt INSTANCE = new ScopeKt();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BearerTokenKt {

        @NotNull
        public static final BearerTokenKt INSTANCE = new BearerTokenKt();

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "value", StringUtils.EMPTY, "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "clearToken", StringUtils.EMPTY, "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final ScopeOuterClass.Scope.BearerToken.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(ScopeOuterClass.Scope.BearerToken.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(ScopeOuterClass.Scope.BearerToken.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ ScopeOuterClass.Scope.BearerToken _build() throws v2 {
                ScopeOuterClass.Scope.BearerToken bearerTokenM9047build = this._builder.m9047build();
                Intrinsics.checkNotNullExpressionValue(bearerTokenM9047build, "build(...)");
                return bearerTokenM9047build;
            }

            public final void clearToken() {
                this._builder.clearToken();
            }

            @JvmName(name = "getToken")
            @NotNull
            public final String getToken() {
                String token = this._builder.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                return token;
            }

            @JvmName(name = "setToken")
            public final void setToken(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setToken(str);
            }

            private Dsl(ScopeOuterClass.Scope.BearerToken.Builder builder) {
                this._builder = builder;
            }
        }

        private BearerTokenKt() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BearerTokenWithPartitionKt {

        @NotNull
        public static final BearerTokenWithPartitionKt INSTANCE = new BearerTokenWithPartitionKt();

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "value", StringUtils.EMPTY, "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "clearToken", StringUtils.EMPTY, "partition", "getPartition", "setPartition", "clearPartition", "userId", "getUserId", "setUserId", "clearUserId", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final ScopeOuterClass.Scope.BearerTokenWithPartition.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$BearerTokenWithPartitionKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ ScopeOuterClass.Scope.BearerTokenWithPartition _build() throws v2 {
                ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartitionM9089build = this._builder.m9089build();
                Intrinsics.checkNotNullExpressionValue(bearerTokenWithPartitionM9089build, "build(...)");
                return bearerTokenWithPartitionM9089build;
            }

            public final void clearPartition() {
                this._builder.clearPartition();
            }

            public final void clearToken() {
                this._builder.clearToken();
            }

            public final void clearUserId() {
                this._builder.clearUserId();
            }

            @JvmName(name = "getPartition")
            @NotNull
            public final String getPartition() {
                String partition = this._builder.getPartition();
                Intrinsics.checkNotNullExpressionValue(partition, "getPartition(...)");
                return partition;
            }

            @JvmName(name = "getToken")
            @NotNull
            public final String getToken() {
                String token = this._builder.getToken();
                Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
                return token;
            }

            @JvmName(name = "getUserId")
            @NotNull
            public final String getUserId() {
                String userId = this._builder.getUserId();
                Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                return userId;
            }

            @JvmName(name = "setPartition")
            public final void setPartition(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setPartition(str);
            }

            @JvmName(name = "setToken")
            public final void setToken(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setToken(str);
            }

            @JvmName(name = "setUserId")
            public final void setUserId(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setUserId(str);
            }

            private Dsl(ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builder) {
                this._builder = builder;
            }
        }

        private BearerTokenWithPartitionKt() {
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010\u001f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u001c8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "bearerToken", "getBearerToken", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;", "setBearerToken", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerToken;)V", "clearBearerToken", StringUtils.EMPTY, "hasBearerToken", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "bearerTokenWithPartition", "getBearerTokenWithPartition", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;", "setBearerTokenWithPartition", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$BearerTokenWithPartition;)V", "clearBearerTokenWithPartition", "hasBearerTokenWithPartition", "typeCase", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$TypeCase;", "clearType", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final ScopeOuterClass.Scope.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(ScopeOuterClass.Scope.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(ScopeOuterClass.Scope.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ ScopeOuterClass.Scope _build() throws v2 {
            ScopeOuterClass.Scope scopeM9125build = this._builder.m9125build();
            Intrinsics.checkNotNullExpressionValue(scopeM9125build, "build(...)");
            return scopeM9125build;
        }

        public final void clearBearerToken() {
            this._builder.clearBearerToken();
        }

        public final void clearBearerTokenWithPartition() {
            this._builder.clearBearerTokenWithPartition();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getBearerToken")
        @NotNull
        public final ScopeOuterClass.Scope.BearerToken getBearerToken() {
            ScopeOuterClass.Scope.BearerToken bearerToken = this._builder.getBearerToken();
            Intrinsics.checkNotNullExpressionValue(bearerToken, "getBearerToken(...)");
            return bearerToken;
        }

        @JvmName(name = "getBearerTokenWithPartition")
        @NotNull
        public final ScopeOuterClass.Scope.BearerTokenWithPartition getBearerTokenWithPartition() {
            ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartition = this._builder.getBearerTokenWithPartition();
            Intrinsics.checkNotNullExpressionValue(bearerTokenWithPartition, "getBearerTokenWithPartition(...)");
            return bearerTokenWithPartition;
        }

        @JvmName(name = "getTypeCase")
        @NotNull
        public final ScopeOuterClass.Scope.TypeCase getTypeCase() {
            ScopeOuterClass.Scope.TypeCase typeCase = this._builder.getTypeCase();
            Intrinsics.checkNotNullExpressionValue(typeCase, "getTypeCase(...)");
            return typeCase;
        }

        public final boolean hasBearerToken() {
            return this._builder.hasBearerToken();
        }

        public final boolean hasBearerTokenWithPartition() {
            return this._builder.hasBearerTokenWithPartition();
        }

        @JvmName(name = "setBearerToken")
        public final void setBearerToken(@NotNull ScopeOuterClass.Scope.BearerToken bearerToken) {
            Intrinsics.checkNotNullParameter(bearerToken, "value");
            this._builder.setBearerToken(bearerToken);
        }

        @JvmName(name = "setBearerTokenWithPartition")
        public final void setBearerTokenWithPartition(@NotNull ScopeOuterClass.Scope.BearerTokenWithPartition bearerTokenWithPartition) {
            Intrinsics.checkNotNullParameter(bearerTokenWithPartition, "value");
            this._builder.setBearerTokenWithPartition(bearerTokenWithPartition);
        }

        private Dsl(ScopeOuterClass.Scope.Builder builder) {
            this._builder = builder;
        }
    }

    private ScopeKt() {
    }

    @JvmName(name = "-initializebearerToken")
    @NotNull
    /* JADX INFO: renamed from: -initializebearerToken, reason: not valid java name */
    public final ScopeOuterClass.Scope.BearerToken m9029initializebearerToken(@NotNull Function1<? super BearerTokenKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BearerTokenKt.Dsl.Companion companion = BearerTokenKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerToken.Builder builderNewBuilder = ScopeOuterClass.Scope.BearerToken.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        BearerTokenKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    @JvmName(name = "-initializebearerTokenWithPartition")
    @NotNull
    /* JADX INFO: renamed from: -initializebearerTokenWithPartition, reason: not valid java name */
    public final ScopeOuterClass.Scope.BearerTokenWithPartition m9030initializebearerTokenWithPartition(@NotNull Function1<? super BearerTokenWithPartitionKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BearerTokenWithPartitionKt.Dsl.Companion companion = BearerTokenWithPartitionKt.Dsl.INSTANCE;
        ScopeOuterClass.Scope.BearerTokenWithPartition.Builder builderNewBuilder = ScopeOuterClass.Scope.BearerTokenWithPartition.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        BearerTokenWithPartitionKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
