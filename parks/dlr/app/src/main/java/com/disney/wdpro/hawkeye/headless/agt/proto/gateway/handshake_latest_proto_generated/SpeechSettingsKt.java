package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechSettingsKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpeechSettingsKt {

    @NotNull
    public static final SpeechSettingsKt INSTANCE = new SpeechSettingsKt();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u001e\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechSettingsKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioProfile;", "audioProfile", "getAudioProfile", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioProfile;", "setAudioProfile", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioProfile;)V", "clearAudioProfile", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioFormat;", "audioFormat", "getAudioFormat", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioFormat;", "setAudioFormat", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioFormat;)V", "clearAudioFormat", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioSource;", "audioSource", "getAudioSource", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioSource;", "setAudioSource", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$AudioSource;)V", "clearAudioSource", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Speech.SpeechSettings.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechSettingsKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/SpeechSettingsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Speech.SpeechSettings.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Speech.SpeechSettings.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Speech.SpeechSettings _build() throws v2 {
            Speech.SpeechSettings speechSettingsM4742build = this._builder.m4742build();
            Intrinsics.checkNotNullExpressionValue(speechSettingsM4742build, "build(...)");
            return speechSettingsM4742build;
        }

        public final void clearAudioFormat() {
            this._builder.clearAudioFormat();
        }

        public final void clearAudioProfile() {
            this._builder.clearAudioProfile();
        }

        public final void clearAudioSource() {
            this._builder.clearAudioSource();
        }

        @JvmName(name = "getAudioFormat")
        @NotNull
        public final Speech.AudioFormat getAudioFormat() {
            Speech.AudioFormat audioFormat = this._builder.getAudioFormat();
            Intrinsics.checkNotNullExpressionValue(audioFormat, "getAudioFormat(...)");
            return audioFormat;
        }

        @JvmName(name = "getAudioProfile")
        @NotNull
        public final Speech.AudioProfile getAudioProfile() {
            Speech.AudioProfile audioProfile = this._builder.getAudioProfile();
            Intrinsics.checkNotNullExpressionValue(audioProfile, "getAudioProfile(...)");
            return audioProfile;
        }

        @JvmName(name = "getAudioSource")
        @NotNull
        public final Speech.AudioSource getAudioSource() {
            Speech.AudioSource audioSource = this._builder.getAudioSource();
            Intrinsics.checkNotNullExpressionValue(audioSource, "getAudioSource(...)");
            return audioSource;
        }

        @JvmName(name = "setAudioFormat")
        public final void setAudioFormat(@NotNull Speech.AudioFormat audioFormat) {
            Intrinsics.checkNotNullParameter(audioFormat, "value");
            this._builder.setAudioFormat(audioFormat);
        }

        @JvmName(name = "setAudioProfile")
        public final void setAudioProfile(@NotNull Speech.AudioProfile audioProfile) {
            Intrinsics.checkNotNullParameter(audioProfile, "value");
            this._builder.setAudioProfile(audioProfile);
        }

        @JvmName(name = "setAudioSource")
        public final void setAudioSource(@NotNull Speech.AudioSource audioSource) {
            Intrinsics.checkNotNullParameter(audioSource, "value");
            this._builder.setAudioSource(audioSource);
        }

        private Dsl(Speech.SpeechSettings.Builder builder) {
            this._builder = builder;
        }
    }

    private SpeechSettingsKt() {
    }
}
