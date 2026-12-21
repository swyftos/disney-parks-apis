package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModeConfigurationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt;", "", "()V", "supportedMode", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializesupportedMode", "Dsl", "SupportedModeKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ModeConfigurationKt {
    public static final ModeConfigurationKt INSTANCE = new ModeConfigurationKt();

    /* JADX INFO: compiled from: ModeConfigurationKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J%\u0010\u0016\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0017J+\u0010\u0018\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0007¢\u0006\u0002\b\u001bJ\u001d\u0010\u001c\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0002\b\u001dJ&\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\n¢\u0006\u0002\b\u001fJ,\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0087\n¢\u0006\u0002\b J.\u0010!\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0002\b$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;)V", "value", "", "ordered", "getOrdered", "()Z", "setOrdered", "(Z)V", "supportedModes", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl$SupportedModesProxy;", "getSupportedModes", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration;", "clearOrdered", "", "add", "addSupportedModes", "addAll", "values", "", "addAllSupportedModes", "clear", "clearSupportedModes", "plusAssign", "plusAssignSupportedModes", "plusAssignAllSupportedModes", "set", "index", "", "setSupportedModes", "Companion", "SupportedModesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaModeController.ModeConfiguration.Builder _builder;

        public /* synthetic */ Dsl(AlexaModeController.ModeConfiguration.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaModeController.ModeConfiguration.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: ModeConfigurationKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaModeController.ModeConfiguration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaModeController.ModeConfiguration _build() throws UninitializedMessageException {
            AlexaModeController.ModeConfiguration modeConfigurationM8060build = this._builder.m8060build();
            Intrinsics.checkNotNullExpressionValue(modeConfigurationM8060build, "_builder.build()");
            return modeConfigurationM8060build;
        }

        @JvmName(name = "getOrdered")
        public final boolean getOrdered() {
            return this._builder.getOrdered();
        }

        @JvmName(name = "setOrdered")
        public final void setOrdered(boolean z) {
            this._builder.setOrdered(z);
        }

        public final void clearOrdered() {
            this._builder.clearOrdered();
        }

        /* JADX INFO: compiled from: ModeConfigurationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl$SupportedModesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class SupportedModesProxy extends DslProxy {
            private SupportedModesProxy() {
            }
        }

        public final /* synthetic */ DslList getSupportedModes() {
            List<AlexaModeController.ModeConfiguration.SupportedMode> supportedModesList = this._builder.getSupportedModesList();
            Intrinsics.checkNotNullExpressionValue(supportedModesList, "_builder.getSupportedModesList()");
            return new DslList(supportedModesList);
        }

        @JvmName(name = "addSupportedModes")
        public final /* synthetic */ void addSupportedModes(DslList dslList, AlexaModeController.ModeConfiguration.SupportedMode value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addSupportedModes(value);
        }

        @JvmName(name = "plusAssignSupportedModes")
        public final /* synthetic */ void plusAssignSupportedModes(DslList<AlexaModeController.ModeConfiguration.SupportedMode, SupportedModesProxy> dslList, AlexaModeController.ModeConfiguration.SupportedMode value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addSupportedModes(dslList, value);
        }

        @JvmName(name = "addAllSupportedModes")
        public final /* synthetic */ void addAllSupportedModes(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllSupportedModes(values);
        }

        @JvmName(name = "plusAssignAllSupportedModes")
        public final /* synthetic */ void plusAssignAllSupportedModes(DslList<AlexaModeController.ModeConfiguration.SupportedMode, SupportedModesProxy> dslList, Iterable<AlexaModeController.ModeConfiguration.SupportedMode> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllSupportedModes(dslList, values);
        }

        @JvmName(name = "setSupportedModes")
        public final /* synthetic */ void setSupportedModes(DslList dslList, int i, AlexaModeController.ModeConfiguration.SupportedMode value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSupportedModes(i, value);
        }

        @JvmName(name = "clearSupportedModes")
        public final /* synthetic */ void clearSupportedModes(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearSupportedModes();
        }
    }

    private ModeConfigurationKt() {
    }

    /* JADX INFO: compiled from: ModeConfigurationKt.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt;", "", "()V", "modeResources", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializemodeResources", "Dsl", "ModeResourcesKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SupportedModeKt {
        public static final SupportedModeKt INSTANCE = new SupportedModeKt();

        /* JADX INFO: compiled from: ModeConfigurationKt.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "modeResources", "getModeResources", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "setModeResources", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;)V", "", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "clearModeResources", "", "clearValue", "hasModeResources", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaModeController.ModeConfiguration.SupportedMode.Builder _builder;

            public /* synthetic */ Dsl(AlexaModeController.ModeConfiguration.SupportedMode.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaModeController.ModeConfiguration.SupportedMode.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: ModeConfigurationKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaModeController.ModeConfiguration.SupportedMode.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode _build() throws UninitializedMessageException {
                AlexaModeController.ModeConfiguration.SupportedMode supportedModeM8104build = this._builder.m8104build();
                Intrinsics.checkNotNullExpressionValue(supportedModeM8104build, "_builder.build()");
                return supportedModeM8104build;
            }

            @JvmName(name = "getValue")
            public final String getValue() {
                String value = this._builder.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "_builder.getValue()");
                return value;
            }

            @JvmName(name = "setValue")
            public final void setValue(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setValue(value);
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            @JvmName(name = "getModeResources")
            public final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources getModeResources() {
                AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResources = this._builder.getModeResources();
                Intrinsics.checkNotNullExpressionValue(modeResources, "_builder.getModeResources()");
                return modeResources;
            }

            @JvmName(name = "setModeResources")
            public final void setModeResources(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setModeResources(value);
            }

            public final void clearModeResources() {
                this._builder.clearModeResources();
            }

            public final boolean hasModeResources() {
                return this._builder.hasModeResources();
            }
        }

        private SupportedModeKt() {
        }

        /* JADX INFO: compiled from: ModeConfigurationKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class ModeResourcesKt {
            public static final ModeResourcesKt INSTANCE = new ModeResourcesKt();

            /* JADX INFO: compiled from: ModeConfigurationKt.kt */
            @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0001J%\u0010\r\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0010J+\u0010\u0011\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0007¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u0016J&\u0010\u0017\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b\u0018J,\u0010\u0017\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0087\n¢\u0006\u0002\b\u0019J.\u0010\u001a\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;)V", "friendlyNames", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl$FriendlyNamesProxy;", "getFriendlyNames", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "add", "", "value", "addFriendlyNames", "addAll", "values", "", "addAllFriendlyNames", "clear", "clearFriendlyNames", "plusAssign", "plusAssignFriendlyNames", "plusAssignAllFriendlyNames", "set", "index", "", "setFriendlyNames", "Companion", "FriendlyNamesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder _builder;

                public /* synthetic */ Dsl(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                private Dsl(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builder) {
                    this._builder = builder;
                }

                /* JADX INFO: compiled from: ModeConfigurationKt.kt */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                @PublishedApi
                public final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode.ModeResources _build() throws UninitializedMessageException {
                    AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResourcesM8148build = this._builder.m8148build();
                    Intrinsics.checkNotNullExpressionValue(modeResourcesM8148build, "_builder.build()");
                    return modeResourcesM8148build;
                }

                /* JADX INFO: compiled from: ModeConfigurationKt.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl$FriendlyNamesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
                public static final class FriendlyNamesProxy extends DslProxy {
                    private FriendlyNamesProxy() {
                    }
                }

                public final /* synthetic */ DslList getFriendlyNames() {
                    List<Resources.Label> friendlyNamesList = this._builder.getFriendlyNamesList();
                    Intrinsics.checkNotNullExpressionValue(friendlyNamesList, "_builder.getFriendlyNamesList()");
                    return new DslList(friendlyNamesList);
                }

                @JvmName(name = "addFriendlyNames")
                public final /* synthetic */ void addFriendlyNames(DslList dslList, Resources.Label value) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.addFriendlyNames(value);
                }

                @JvmName(name = "plusAssignFriendlyNames")
                public final /* synthetic */ void plusAssignFriendlyNames(DslList<Resources.Label, FriendlyNamesProxy> dslList, Resources.Label value) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(value, "value");
                    addFriendlyNames(dslList, value);
                }

                @JvmName(name = "addAllFriendlyNames")
                public final /* synthetic */ void addAllFriendlyNames(DslList dslList, Iterable values) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(values, "values");
                    this._builder.addAllFriendlyNames(values);
                }

                @JvmName(name = "plusAssignAllFriendlyNames")
                public final /* synthetic */ void plusAssignAllFriendlyNames(DslList<Resources.Label, FriendlyNamesProxy> dslList, Iterable<Resources.Label> values) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(values, "values");
                    addAllFriendlyNames(dslList, values);
                }

                @JvmName(name = "setFriendlyNames")
                public final /* synthetic */ void setFriendlyNames(DslList dslList, int i, Resources.Label value) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this._builder.setFriendlyNames(i, value);
                }

                @JvmName(name = "clearFriendlyNames")
                public final /* synthetic */ void clearFriendlyNames(DslList dslList) {
                    Intrinsics.checkNotNullParameter(dslList, "<this>");
                    this._builder.clearFriendlyNames();
                }
            }

            private ModeResourcesKt() {
            }
        }

        @JvmName(name = "-initializemodeResources")
        /* JADX INFO: renamed from: -initializemodeResources, reason: not valid java name */
        public final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources m8913initializemodeResources(Function1<? super ModeResourcesKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ModeResourcesKt.Dsl.Companion companion = ModeResourcesKt.Dsl.INSTANCE;
            AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builderNewBuilder = AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
            ModeResourcesKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @JvmName(name = "-initializesupportedMode")
    /* JADX INFO: renamed from: -initializesupportedMode, reason: not valid java name */
    public final AlexaModeController.ModeConfiguration.SupportedMode m8912initializesupportedMode(Function1<? super SupportedModeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SupportedModeKt.Dsl.Companion companion = SupportedModeKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.SupportedMode.Builder builderNewBuilder = AlexaModeController.ModeConfiguration.SupportedMode.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SupportedModeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
