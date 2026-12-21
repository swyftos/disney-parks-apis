package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartSpeechKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StartSpeechKt {
    public static final StartSpeechKt INSTANCE = new StartSpeechKt();

    /* JADX INFO: compiled from: StartSpeechKt.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\"H\u0001J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020\u0018J\u0006\u0010*\u001a\u00020\u0018J\u0006\u0010+\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006-"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeech$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeech$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "dialog", "getDialog", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;", "setDialog", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$Dialog;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "initiator", "getInitiator", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;", "setInitiator", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechInitiator;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "settings", "getSettings", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;", "setSettings", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$SpeechSettings;)V", "", "suppressEndpointEarcon", "getSuppressEndpointEarcon", "()Z", "setSuppressEndpointEarcon", "(Z)V", "suppressStartEarcon", "getSuppressStartEarcon", "setSuppressStartEarcon", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeech;", "clearDialog", "", "clearInitiator", "clearSettings", "clearSuppressEndpointEarcon", "clearSuppressStartEarcon", "hasDialog", "hasInitiator", "hasSettings", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Speech.StartSpeech.Builder _builder;

        public /* synthetic */ Dsl(Speech.StartSpeech.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Speech.StartSpeech.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: StartSpeechKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StartSpeechKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Speech$StartSpeech$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Speech.StartSpeech.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Speech.StartSpeech _build() throws UninitializedMessageException {
            Speech.StartSpeech startSpeechM4904build = this._builder.m4904build();
            Intrinsics.checkNotNullExpressionValue(startSpeechM4904build, "_builder.build()");
            return startSpeechM4904build;
        }

        @JvmName(name = "getSettings")
        public final Speech.SpeechSettings getSettings() {
            Speech.SpeechSettings settings = this._builder.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings, "_builder.getSettings()");
            return settings;
        }

        @JvmName(name = "setSettings")
        public final void setSettings(Speech.SpeechSettings value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSettings(value);
        }

        public final void clearSettings() {
            this._builder.clearSettings();
        }

        public final boolean hasSettings() {
            return this._builder.hasSettings();
        }

        @JvmName(name = "getInitiator")
        public final Speech.SpeechInitiator getInitiator() {
            Speech.SpeechInitiator initiator = this._builder.getInitiator();
            Intrinsics.checkNotNullExpressionValue(initiator, "_builder.getInitiator()");
            return initiator;
        }

        @JvmName(name = "setInitiator")
        public final void setInitiator(Speech.SpeechInitiator value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setInitiator(value);
        }

        public final void clearInitiator() {
            this._builder.clearInitiator();
        }

        public final boolean hasInitiator() {
            return this._builder.hasInitiator();
        }

        @JvmName(name = "getDialog")
        public final Speech.Dialog getDialog() {
            Speech.Dialog dialog = this._builder.getDialog();
            Intrinsics.checkNotNullExpressionValue(dialog, "_builder.getDialog()");
            return dialog;
        }

        @JvmName(name = "setDialog")
        public final void setDialog(Speech.Dialog value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setDialog(value);
        }

        public final void clearDialog() {
            this._builder.clearDialog();
        }

        public final boolean hasDialog() {
            return this._builder.hasDialog();
        }

        @JvmName(name = "getSuppressEndpointEarcon")
        public final boolean getSuppressEndpointEarcon() {
            return this._builder.getSuppressEndpointEarcon();
        }

        @JvmName(name = "setSuppressEndpointEarcon")
        public final void setSuppressEndpointEarcon(boolean z) {
            this._builder.setSuppressEndpointEarcon(z);
        }

        public final void clearSuppressEndpointEarcon() {
            this._builder.clearSuppressEndpointEarcon();
        }

        @JvmName(name = "getSuppressStartEarcon")
        public final boolean getSuppressStartEarcon() {
            return this._builder.getSuppressStartEarcon();
        }

        @JvmName(name = "setSuppressStartEarcon")
        public final void setSuppressStartEarcon(boolean z) {
            this._builder.setSuppressStartEarcon(z);
        }

        public final void clearSuppressStartEarcon() {
            this._builder.clearSuppressStartEarcon();
        }
    }

    private StartSpeechKt() {
    }
}
