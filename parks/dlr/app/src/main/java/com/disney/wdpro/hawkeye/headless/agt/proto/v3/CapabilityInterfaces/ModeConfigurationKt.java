package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
import com.google.protobuf.v2;
import java.util.List;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt;", StringUtils.EMPTY, "<init>", "()V", "supportedMode", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesupportedMode", "Dsl", "SupportedModeKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModeConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModeConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
public final class ModeConfigurationKt {

    @NotNull
    public static final ModeConfigurationKt INSTANCE = new ModeConfigurationKt();

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002-.B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0014\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u0013\u0010\u0011J-\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\u0014\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0018J0\u0010\u001f\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\rH\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R$\u0010)\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration;", StringUtils.EMPTY, "clearOrdered", "()V", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl$SupportedModesProxy;", "value", "addSupportedModes", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;)V", "add", "plusAssignSupportedModes", "plusAssign", StringUtils.EMPTY, "values", "addAllSupportedModes", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllSupportedModes", StringUtils.EMPTY, "index", "setSupportedModes", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;)V", "set", "clearSupportedModes", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;", StringUtils.EMPTY, "getOrdered", "()Z", "setOrdered", "(Z)V", "ordered", "getSupportedModes", "()Lyc0/a;", "supportedModes", "Companion", "SupportedModesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaModeController.ModeConfiguration.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaModeController.ModeConfiguration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$Dsl$SupportedModesProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SupportedModesProxy extends yc0.c {
            private SupportedModesProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaModeController.ModeConfiguration.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaModeController.ModeConfiguration _build() throws v2 {
            AlexaModeController.ModeConfiguration modeConfigurationM7791build = this._builder.m7791build();
            Intrinsics.checkNotNullExpressionValue(modeConfigurationM7791build, "build(...)");
            return modeConfigurationM7791build;
        }

        @JvmName(name = "addAllSupportedModes")
        public final /* synthetic */ void addAllSupportedModes(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllSupportedModes(iterable);
        }

        @JvmName(name = "addSupportedModes")
        public final /* synthetic */ void addSupportedModes(yc0.a aVar, AlexaModeController.ModeConfiguration.SupportedMode supportedMode) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(supportedMode, "value");
            this._builder.addSupportedModes(supportedMode);
        }

        public final void clearOrdered() {
            this._builder.clearOrdered();
        }

        @JvmName(name = "clearSupportedModes")
        public final /* synthetic */ void clearSupportedModes(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearSupportedModes();
        }

        @JvmName(name = "getOrdered")
        public final boolean getOrdered() {
            return this._builder.getOrdered();
        }

        public final /* synthetic */ yc0.a getSupportedModes() {
            List<AlexaModeController.ModeConfiguration.SupportedMode> supportedModesList = this._builder.getSupportedModesList();
            Intrinsics.checkNotNullExpressionValue(supportedModesList, "getSupportedModesList(...)");
            return new yc0.a(supportedModesList);
        }

        @JvmName(name = "plusAssignAllSupportedModes")
        public final /* synthetic */ void plusAssignAllSupportedModes(yc0.a<AlexaModeController.ModeConfiguration.SupportedMode, SupportedModesProxy> aVar, Iterable<AlexaModeController.ModeConfiguration.SupportedMode> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllSupportedModes(aVar, iterable);
        }

        @JvmName(name = "plusAssignSupportedModes")
        public final /* synthetic */ void plusAssignSupportedModes(yc0.a<AlexaModeController.ModeConfiguration.SupportedMode, SupportedModesProxy> aVar, AlexaModeController.ModeConfiguration.SupportedMode supportedMode) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(supportedMode, "value");
            addSupportedModes(aVar, supportedMode);
        }

        @JvmName(name = "setOrdered")
        public final void setOrdered(boolean z) {
            this._builder.setOrdered(z);
        }

        @JvmName(name = "setSupportedModes")
        public final /* synthetic */ void setSupportedModes(yc0.a aVar, int i, AlexaModeController.ModeConfiguration.SupportedMode supportedMode) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(supportedMode, "value");
            this._builder.setSupportedModes(i, supportedMode);
        }

        private Dsl(AlexaModeController.ModeConfiguration.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt;", StringUtils.EMPTY, "<init>", "()V", "modeResources", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializemodeResources", "Dsl", "ModeResourcesKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModeConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModeConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
    public static final class SupportedModeKt {

        @NotNull
        public static final SupportedModeKt INSTANCE = new SupportedModeKt();

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode;", "value", StringUtils.EMPTY, "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "clearValue", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "modeResources", "getModeResources", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "setModeResources", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;)V", "clearModeResources", "hasModeResources", StringUtils.EMPTY, "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaModeController.ModeConfiguration.SupportedMode.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaModeController.ModeConfiguration.SupportedMode.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaModeController.ModeConfiguration.SupportedMode.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode _build() throws v2 {
                AlexaModeController.ModeConfiguration.SupportedMode supportedModeM7833build = this._builder.m7833build();
                Intrinsics.checkNotNullExpressionValue(supportedModeM7833build, "build(...)");
                return supportedModeM7833build;
            }

            public final void clearModeResources() {
                this._builder.clearModeResources();
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            @JvmName(name = "getModeResources")
            @NotNull
            public final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources getModeResources() {
                AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResources = this._builder.getModeResources();
                Intrinsics.checkNotNullExpressionValue(modeResources, "getModeResources(...)");
                return modeResources;
            }

            @JvmName(name = "getValue")
            @NotNull
            public final String getValue() {
                String value = this._builder.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }

            public final boolean hasModeResources() {
                return this._builder.hasModeResources();
            }

            @JvmName(name = "setModeResources")
            public final void setModeResources(@NotNull AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResources) {
                Intrinsics.checkNotNullParameter(modeResources, "value");
                this._builder.setModeResources(modeResources);
            }

            @JvmName(name = "setValue")
            public final void setValue(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setValue(str);
            }

            private Dsl(AlexaModeController.ModeConfiguration.SupportedMode.Builder builder) {
                this._builder = builder;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ModeResourcesKt {

            @NotNull
            public static final ModeResourcesKt INSTANCE = new ModeResourcesKt();

            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl$FriendlyNamesProxy;", "value", StringUtils.EMPTY, "addFriendlyNames", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;)V", "add", "plusAssignFriendlyNames", "plusAssign", StringUtils.EMPTY, "values", "addAllFriendlyNames", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllFriendlyNames", StringUtils.EMPTY, "index", "setFriendlyNames", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;)V", "set", "clearFriendlyNames", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;", "getFriendlyNames", "()Lyc0/a;", "friendlyNames", "Companion", "FriendlyNamesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                @NotNull
                public static final Companion INSTANCE = new Companion(null);

                @NotNull
                private final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder _builder;

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaModeController$ModeConfiguration$SupportedMode$ModeResources$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }

                    private Companion() {
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/ModeConfigurationKt$SupportedModeKt$ModeResourcesKt$Dsl$FriendlyNamesProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class FriendlyNamesProxy extends yc0.c {
                    private FriendlyNamesProxy() {
                    }
                }

                public /* synthetic */ Dsl(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                @PublishedApi
                public final /* synthetic */ AlexaModeController.ModeConfiguration.SupportedMode.ModeResources _build() throws v2 {
                    AlexaModeController.ModeConfiguration.SupportedMode.ModeResources modeResourcesM7875build = this._builder.m7875build();
                    Intrinsics.checkNotNullExpressionValue(modeResourcesM7875build, "build(...)");
                    return modeResourcesM7875build;
                }

                @JvmName(name = "addAllFriendlyNames")
                public final /* synthetic */ void addAllFriendlyNames(yc0.a aVar, Iterable iterable) {
                    Intrinsics.checkNotNullParameter(aVar, "<this>");
                    Intrinsics.checkNotNullParameter(iterable, "values");
                    this._builder.addAllFriendlyNames(iterable);
                }

                @JvmName(name = "addFriendlyNames")
                public final /* synthetic */ void addFriendlyNames(yc0.a aVar, Resources.Label label) {
                    Intrinsics.checkNotNullParameter(aVar, "<this>");
                    Intrinsics.checkNotNullParameter(label, "value");
                    this._builder.addFriendlyNames(label);
                }

                @JvmName(name = "clearFriendlyNames")
                public final /* synthetic */ void clearFriendlyNames(yc0.a aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "<this>");
                    this._builder.clearFriendlyNames();
                }

                public final /* synthetic */ yc0.a getFriendlyNames() {
                    List<Resources.Label> friendlyNamesList = this._builder.getFriendlyNamesList();
                    Intrinsics.checkNotNullExpressionValue(friendlyNamesList, "getFriendlyNamesList(...)");
                    return new yc0.a(friendlyNamesList);
                }

                @JvmName(name = "plusAssignAllFriendlyNames")
                public final /* synthetic */ void plusAssignAllFriendlyNames(yc0.a<Resources.Label, FriendlyNamesProxy> aVar, Iterable<Resources.Label> iterable) {
                    Intrinsics.checkNotNullParameter(aVar, "<this>");
                    Intrinsics.checkNotNullParameter(iterable, "values");
                    addAllFriendlyNames(aVar, iterable);
                }

                @JvmName(name = "plusAssignFriendlyNames")
                public final /* synthetic */ void plusAssignFriendlyNames(yc0.a<Resources.Label, FriendlyNamesProxy> aVar, Resources.Label label) {
                    Intrinsics.checkNotNullParameter(aVar, "<this>");
                    Intrinsics.checkNotNullParameter(label, "value");
                    addFriendlyNames(aVar, label);
                }

                @JvmName(name = "setFriendlyNames")
                public final /* synthetic */ void setFriendlyNames(yc0.a aVar, int i, Resources.Label label) {
                    Intrinsics.checkNotNullParameter(aVar, "<this>");
                    Intrinsics.checkNotNullParameter(label, "value");
                    this._builder.setFriendlyNames(i, label);
                }

                private Dsl(AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builder) {
                    this._builder = builder;
                }
            }

            private ModeResourcesKt() {
            }
        }

        private SupportedModeKt() {
        }

        @JvmName(name = "-initializemodeResources")
        @NotNull
        /* JADX INFO: renamed from: -initializemodeResources, reason: not valid java name */
        public final AlexaModeController.ModeConfiguration.SupportedMode.ModeResources m8604initializemodeResources(@NotNull Function1<? super ModeResourcesKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ModeResourcesKt.Dsl.Companion companion = ModeResourcesKt.Dsl.INSTANCE;
            AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.Builder builderNewBuilder = AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
            ModeResourcesKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    private ModeConfigurationKt() {
    }

    @JvmName(name = "-initializesupportedMode")
    @NotNull
    /* JADX INFO: renamed from: -initializesupportedMode, reason: not valid java name */
    public final AlexaModeController.ModeConfiguration.SupportedMode m8603initializesupportedMode(@NotNull Function1<? super SupportedModeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SupportedModeKt.Dsl.Companion companion = SupportedModeKt.Dsl.INSTANCE;
        AlexaModeController.ModeConfiguration.SupportedMode.Builder builderNewBuilder = AlexaModeController.ModeConfiguration.SupportedMode.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SupportedModeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
