package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt;", StringUtils.EMPTY, "<init>", "()V", "wakeWord", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializewakeWord", "Dsl", "WakeWordKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechInitiatorKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechInitiatorKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class SpeechInitiatorKt {

    @NotNull
    public static final SpeechInitiatorKt INSTANCE = new SpeechInitiatorKt();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Type;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Type;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Type;)V", "clearType", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "wakeWord", "getWakeWord", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "setWakeWord", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;)V", "clearWakeWord", "hasWakeWord", StringUtils.EMPTY, "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Speech.SpeechInitiator.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Speech.SpeechInitiator.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Speech.SpeechInitiator.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Speech.SpeechInitiator _build() throws v2 {
            Speech.SpeechInitiator speechInitiatorM4616build = this._builder.m4616build();
            Intrinsics.checkNotNullExpressionValue(speechInitiatorM4616build, "build(...)");
            return speechInitiatorM4616build;
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final void clearWakeWord() {
            this._builder.clearWakeWord();
        }

        @JvmName(name = "getType")
        @NotNull
        public final Speech.SpeechInitiator.Type getType() {
            Speech.SpeechInitiator.Type type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return type;
        }

        @JvmName(name = "getWakeWord")
        @NotNull
        public final Speech.SpeechInitiator.WakeWord getWakeWord() {
            Speech.SpeechInitiator.WakeWord wakeWord = this._builder.getWakeWord();
            Intrinsics.checkNotNullExpressionValue(wakeWord, "getWakeWord(...)");
            return wakeWord;
        }

        public final boolean hasWakeWord() {
            return this._builder.hasWakeWord();
        }

        @JvmName(name = "setType")
        public final void setType(@NotNull Speech.SpeechInitiator.Type type) {
            Intrinsics.checkNotNullParameter(type, "value");
            this._builder.setType(type);
        }

        @JvmName(name = "setWakeWord")
        public final void setWakeWord(@NotNull Speech.SpeechInitiator.WakeWord wakeWord) {
            Intrinsics.checkNotNullParameter(wakeWord, "value");
            this._builder.setWakeWord(wakeWord);
        }

        private Dsl(Speech.SpeechInitiator.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WakeWordKt {

        @NotNull
        public static final WakeWordKt INSTANCE = new WakeWordKt();

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", StringUtils.EMPTY, "clearStartIndexInSamples", "()V", "clearEndIndexInSamples", "clearNearMiss", "clearMetadata", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;", StringUtils.EMPTY, "value", "getStartIndexInSamples", "()I", "setStartIndexInSamples", "(I)V", "startIndexInSamples", "getEndIndexInSamples", "setEndIndexInSamples", "endIndexInSamples", StringUtils.EMPTY, "getNearMiss", "()Z", "setNearMiss", "(Z)V", "nearMiss", "Lcom/google/protobuf/j;", "getMetadata", "()Lcom/google/protobuf/j;", "setMetadata", "(Lcom/google/protobuf/j;)V", "metadata", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final Speech.SpeechInitiator.WakeWord.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(Speech.SpeechInitiator.WakeWord.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(Speech.SpeechInitiator.WakeWord.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ Speech.SpeechInitiator.WakeWord _build() throws v2 {
                Speech.SpeechInitiator.WakeWord wakeWordM4658build = this._builder.m4658build();
                Intrinsics.checkNotNullExpressionValue(wakeWordM4658build, "build(...)");
                return wakeWordM4658build;
            }

            public final void clearEndIndexInSamples() {
                this._builder.clearEndIndexInSamples();
            }

            public final void clearMetadata() {
                this._builder.clearMetadata();
            }

            public final void clearNearMiss() {
                this._builder.clearNearMiss();
            }

            public final void clearStartIndexInSamples() {
                this._builder.clearStartIndexInSamples();
            }

            @JvmName(name = "getEndIndexInSamples")
            public final int getEndIndexInSamples() {
                return this._builder.getEndIndexInSamples();
            }

            @JvmName(name = "getMetadata")
            @NotNull
            public final com.google.protobuf.j getMetadata() {
                com.google.protobuf.j metadata = this._builder.getMetadata();
                Intrinsics.checkNotNullExpressionValue(metadata, "getMetadata(...)");
                return metadata;
            }

            @JvmName(name = "getNearMiss")
            public final boolean getNearMiss() {
                return this._builder.getNearMiss();
            }

            @JvmName(name = "getStartIndexInSamples")
            public final int getStartIndexInSamples() {
                return this._builder.getStartIndexInSamples();
            }

            @JvmName(name = "setEndIndexInSamples")
            public final void setEndIndexInSamples(int i) {
                this._builder.setEndIndexInSamples(i);
            }

            @JvmName(name = "setMetadata")
            public final void setMetadata(@NotNull com.google.protobuf.j jVar) {
                Intrinsics.checkNotNullParameter(jVar, "value");
                this._builder.setMetadata(jVar);
            }

            @JvmName(name = "setNearMiss")
            public final void setNearMiss(boolean z) {
                this._builder.setNearMiss(z);
            }

            @JvmName(name = "setStartIndexInSamples")
            public final void setStartIndexInSamples(int i) {
                this._builder.setStartIndexInSamples(i);
            }

            private Dsl(Speech.SpeechInitiator.WakeWord.Builder builder) {
                this._builder = builder;
            }
        }

        private WakeWordKt() {
        }
    }

    private SpeechInitiatorKt() {
    }

    @JvmName(name = "-initializewakeWord")
    @NotNull
    /* JADX INFO: renamed from: -initializewakeWord, reason: not valid java name */
    public final Speech.SpeechInitiator.WakeWord m4859initializewakeWord(@NotNull Function1<? super WakeWordKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        WakeWordKt.Dsl.Companion companion = WakeWordKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.WakeWord.Builder builderNewBuilder = Speech.SpeechInitiator.WakeWord.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        WakeWordKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
