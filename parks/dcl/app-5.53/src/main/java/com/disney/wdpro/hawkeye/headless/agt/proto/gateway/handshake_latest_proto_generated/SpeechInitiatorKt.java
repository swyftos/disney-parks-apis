package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechInitiatorKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt;", "", "()V", "wakeWord", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializewakeWord", "Dsl", "WakeWordKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SpeechInitiatorKt {
    public static final SpeechInitiatorKt INSTANCE = new SpeechInitiatorKt();

    /* JADX INFO: compiled from: SpeechInitiatorKt.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Type;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Type;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Type;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "wakeWord", "getWakeWord", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "setWakeWord", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "clearType", "", "clearWakeWord", "hasWakeWord", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Speech.SpeechInitiator.Builder _builder;

        public /* synthetic */ Dsl(Speech.SpeechInitiator.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Speech.SpeechInitiator.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: SpeechInitiatorKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Speech.SpeechInitiator.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Speech.SpeechInitiator _build() throws UninitializedMessageException {
            Speech.SpeechInitiator speechInitiatorM4726build = this._builder.m4726build();
            Intrinsics.checkNotNullExpressionValue(speechInitiatorM4726build, "_builder.build()");
            return speechInitiatorM4726build;
        }

        @JvmName(name = "getType")
        public final Speech.SpeechInitiator.Type getType() {
            Speech.SpeechInitiator.Type type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
            return type;
        }

        @JvmName(name = "setType")
        public final void setType(Speech.SpeechInitiator.Type value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setType(value);
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getWakeWord")
        public final Speech.SpeechInitiator.WakeWord getWakeWord() {
            Speech.SpeechInitiator.WakeWord wakeWord = this._builder.getWakeWord();
            Intrinsics.checkNotNullExpressionValue(wakeWord, "_builder.getWakeWord()");
            return wakeWord;
        }

        @JvmName(name = "setWakeWord")
        public final void setWakeWord(Speech.SpeechInitiator.WakeWord value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setWakeWord(value);
        }

        public final void clearWakeWord() {
            this._builder.clearWakeWord();
        }

        public final boolean hasWakeWord() {
            return this._builder.hasWakeWord();
        }
    }

    private SpeechInitiatorKt() {
    }

    /* JADX INFO: compiled from: SpeechInitiatorKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class WakeWordKt {
        public static final WakeWordKt INSTANCE = new WakeWordKt();

        /* JADX INFO: compiled from: SpeechInitiatorKt.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;)V", "value", "", "endIndexInSamples", "getEndIndexInSamples", "()I", "setEndIndexInSamples", "(I)V", "Lcom/google/protobuf/ByteString;", "metadata", "getMetadata", "()Lcom/google/protobuf/ByteString;", "setMetadata", "(Lcom/google/protobuf/ByteString;)V", "", "nearMiss", "getNearMiss", "()Z", "setNearMiss", "(Z)V", "startIndexInSamples", "getStartIndexInSamples", "setStartIndexInSamples", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord;", "clearEndIndexInSamples", "", "clearMetadata", "clearNearMiss", "clearStartIndexInSamples", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Speech.SpeechInitiator.WakeWord.Builder _builder;

            public /* synthetic */ Dsl(Speech.SpeechInitiator.WakeWord.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(Speech.SpeechInitiator.WakeWord.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: SpeechInitiatorKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechInitiatorKt$WakeWordKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator$WakeWord$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(Speech.SpeechInitiator.WakeWord.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ Speech.SpeechInitiator.WakeWord _build() throws UninitializedMessageException {
                Speech.SpeechInitiator.WakeWord wakeWordM4771build = this._builder.m4771build();
                Intrinsics.checkNotNullExpressionValue(wakeWordM4771build, "_builder.build()");
                return wakeWordM4771build;
            }

            @JvmName(name = "getStartIndexInSamples")
            public final int getStartIndexInSamples() {
                return this._builder.getStartIndexInSamples();
            }

            @JvmName(name = "setStartIndexInSamples")
            public final void setStartIndexInSamples(int i) {
                this._builder.setStartIndexInSamples(i);
            }

            public final void clearStartIndexInSamples() {
                this._builder.clearStartIndexInSamples();
            }

            @JvmName(name = "getEndIndexInSamples")
            public final int getEndIndexInSamples() {
                return this._builder.getEndIndexInSamples();
            }

            @JvmName(name = "setEndIndexInSamples")
            public final void setEndIndexInSamples(int i) {
                this._builder.setEndIndexInSamples(i);
            }

            public final void clearEndIndexInSamples() {
                this._builder.clearEndIndexInSamples();
            }

            @JvmName(name = "getNearMiss")
            public final boolean getNearMiss() {
                return this._builder.getNearMiss();
            }

            @JvmName(name = "setNearMiss")
            public final void setNearMiss(boolean z) {
                this._builder.setNearMiss(z);
            }

            public final void clearNearMiss() {
                this._builder.clearNearMiss();
            }

            @JvmName(name = "getMetadata")
            public final ByteString getMetadata() {
                ByteString metadata = this._builder.getMetadata();
                Intrinsics.checkNotNullExpressionValue(metadata, "_builder.getMetadata()");
                return metadata;
            }

            @JvmName(name = "setMetadata")
            public final void setMetadata(ByteString value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setMetadata(value);
            }

            public final void clearMetadata() {
                this._builder.clearMetadata();
            }
        }

        private WakeWordKt() {
        }
    }

    @JvmName(name = "-initializewakeWord")
    /* JADX INFO: renamed from: -initializewakeWord, reason: not valid java name */
    public final Speech.SpeechInitiator.WakeWord m4981initializewakeWord(Function1<? super WakeWordKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        WakeWordKt.Dsl.Companion companion = WakeWordKt.Dsl.INSTANCE;
        Speech.SpeechInitiator.WakeWord.Builder builderNewBuilder = Speech.SpeechInitiator.WakeWord.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        WakeWordKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
