package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000bJ*\u0010\f\u001a\u00020\r2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt;", StringUtils.EMPTY, "<init>", "()V", "supportedRange", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesupportedRange", "presets", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "-initializepresets", "Dsl", "SupportedRangeKt", "PresetsKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRangeConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RangeConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
public final class RangeConfigurationKt {

    @NotNull
    public static final RangeConfigurationKt INSTANCE = new RangeConfigurationKt();

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 02\u00020\u0001:\u000201B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n¢\u0006\u0004\b\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R$\u0010,\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020'8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001d\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration;", StringUtils.EMPTY, "clearSupportedRange", "()V", StringUtils.EMPTY, "hasSupportedRange", "()Z", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl$PresetsProxy;", "value", "addPresets", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;)V", "add", "plusAssignPresets", "plusAssign", StringUtils.EMPTY, "values", "addAllPresets", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllPresets", StringUtils.EMPTY, "index", "setPresets", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;)V", "set", "clearPresets", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "getSupportedRange", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "setSupportedRange", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;)V", "supportedRange", "getPresets", "()Lyc0/a;", "presets", "Companion", "PresetsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaRangeController.RangeConfiguration.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$Dsl$PresetsProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PresetsProxy extends yc0.c {
            private PresetsProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaRangeController.RangeConfiguration _build() throws v2 {
            AlexaRangeController.RangeConfiguration rangeConfigurationM8169build = this._builder.m8169build();
            Intrinsics.checkNotNullExpressionValue(rangeConfigurationM8169build, "build(...)");
            return rangeConfigurationM8169build;
        }

        @JvmName(name = "addAllPresets")
        public final /* synthetic */ void addAllPresets(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllPresets(iterable);
        }

        @JvmName(name = "addPresets")
        public final /* synthetic */ void addPresets(yc0.a aVar, AlexaRangeController.RangeConfiguration.Presets presets) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(presets, "value");
            this._builder.addPresets(presets);
        }

        @JvmName(name = "clearPresets")
        public final /* synthetic */ void clearPresets(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearPresets();
        }

        public final void clearSupportedRange() {
            this._builder.clearSupportedRange();
        }

        public final /* synthetic */ yc0.a getPresets() {
            List<AlexaRangeController.RangeConfiguration.Presets> presetsList = this._builder.getPresetsList();
            Intrinsics.checkNotNullExpressionValue(presetsList, "getPresetsList(...)");
            return new yc0.a(presetsList);
        }

        @JvmName(name = "getSupportedRange")
        @NotNull
        public final AlexaRangeController.RangeConfiguration.SupportedRange getSupportedRange() {
            AlexaRangeController.RangeConfiguration.SupportedRange supportedRange = this._builder.getSupportedRange();
            Intrinsics.checkNotNullExpressionValue(supportedRange, "getSupportedRange(...)");
            return supportedRange;
        }

        public final boolean hasSupportedRange() {
            return this._builder.hasSupportedRange();
        }

        @JvmName(name = "plusAssignAllPresets")
        public final /* synthetic */ void plusAssignAllPresets(yc0.a<AlexaRangeController.RangeConfiguration.Presets, PresetsProxy> aVar, Iterable<AlexaRangeController.RangeConfiguration.Presets> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllPresets(aVar, iterable);
        }

        @JvmName(name = "plusAssignPresets")
        public final /* synthetic */ void plusAssignPresets(yc0.a<AlexaRangeController.RangeConfiguration.Presets, PresetsProxy> aVar, AlexaRangeController.RangeConfiguration.Presets presets) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(presets, "value");
            addPresets(aVar, presets);
        }

        @JvmName(name = "setPresets")
        public final /* synthetic */ void setPresets(yc0.a aVar, int i, AlexaRangeController.RangeConfiguration.Presets presets) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(presets, "value");
            this._builder.setPresets(i, presets);
        }

        @JvmName(name = "setSupportedRange")
        public final void setSupportedRange(@NotNull AlexaRangeController.RangeConfiguration.SupportedRange supportedRange) {
            Intrinsics.checkNotNullParameter(supportedRange, "value");
            this._builder.setSupportedRange(supportedRange);
        }

        private Dsl(AlexaRangeController.RangeConfiguration.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt;", StringUtils.EMPTY, "<init>", "()V", "presetResources", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializepresetResources", "Dsl", "PresetResourcesKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRangeConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RangeConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1#2:409\n*E\n"})
    public static final class PresetsKt {

        @NotNull
        public static final PresetsKt INSTANCE = new PresetsKt();

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "rangeValue", "getRangeValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "setRangeValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;)V", "clearRangeValue", StringUtils.EMPTY, "hasRangeValue", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "presetResources", "getPresetResources", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "setPresetResources", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;)V", "clearPresetResources", "hasPresetResources", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaRangeController.RangeConfiguration.Presets.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.Presets.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.Presets.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets _build() throws v2 {
                AlexaRangeController.RangeConfiguration.Presets presetsM8211build = this._builder.m8211build();
                Intrinsics.checkNotNullExpressionValue(presetsM8211build, "build(...)");
                return presetsM8211build;
            }

            public final void clearPresetResources() {
                this._builder.clearPresetResources();
            }

            public final void clearRangeValue() {
                this._builder.clearRangeValue();
            }

            @JvmName(name = "getPresetResources")
            @NotNull
            public final AlexaRangeController.RangeConfiguration.Presets.PresetResources getPresetResources() {
                AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResources = this._builder.getPresetResources();
                Intrinsics.checkNotNullExpressionValue(presetResources, "getPresetResources(...)");
                return presetResources;
            }

            @JvmName(name = "getRangeValue")
            @NotNull
            public final NumberOuterClass.Number getRangeValue() {
                NumberOuterClass.Number rangeValue = this._builder.getRangeValue();
                Intrinsics.checkNotNullExpressionValue(rangeValue, "getRangeValue(...)");
                return rangeValue;
            }

            public final boolean hasPresetResources() {
                return this._builder.hasPresetResources();
            }

            public final boolean hasRangeValue() {
                return this._builder.hasRangeValue();
            }

            @JvmName(name = "setPresetResources")
            public final void setPresetResources(@NotNull AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResources) {
                Intrinsics.checkNotNullParameter(presetResources, "value");
                this._builder.setPresetResources(presetResources);
            }

            @JvmName(name = "setRangeValue")
            public final void setRangeValue(@NotNull NumberOuterClass.Number number) {
                Intrinsics.checkNotNullParameter(number, "value");
                this._builder.setRangeValue(number);
            }

            private Dsl(AlexaRangeController.RangeConfiguration.Presets.Builder builder) {
                this._builder = builder;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PresetResourcesKt {

            @NotNull
            public static final PresetResourcesKt INSTANCE = new PresetResourcesKt();

            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl$FriendlyNamesProxy;", "value", StringUtils.EMPTY, "addFriendlyNames", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;)V", "add", "plusAssignFriendlyNames", "plusAssign", StringUtils.EMPTY, "values", "addAllFriendlyNames", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllFriendlyNames", StringUtils.EMPTY, "index", "setFriendlyNames", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;)V", "set", "clearFriendlyNames", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;", "getFriendlyNames", "()Lyc0/a;", "friendlyNames", "Companion", "FriendlyNamesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Dsl {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                @NotNull
                public static final Companion INSTANCE = new Companion(null);

                @NotNull
                private final AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder _builder;

                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$Presets$PresetResources$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @PublishedApi
                    public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        return new Dsl(builder, null);
                    }

                    private Companion() {
                    }
                }

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$PresetsKt$PresetResourcesKt$Dsl$FriendlyNamesProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final class FriendlyNamesProxy extends yc0.c {
                    private FriendlyNamesProxy() {
                    }
                }

                public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                    this(builder);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                @PublishedApi
                public final /* synthetic */ AlexaRangeController.RangeConfiguration.Presets.PresetResources _build() throws v2 {
                    AlexaRangeController.RangeConfiguration.Presets.PresetResources presetResourcesM8253build = this._builder.m8253build();
                    Intrinsics.checkNotNullExpressionValue(presetResourcesM8253build, "build(...)");
                    return presetResourcesM8253build;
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

                private Dsl(AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builder) {
                    this._builder = builder;
                }
            }

            private PresetResourcesKt() {
            }
        }

        private PresetsKt() {
        }

        @JvmName(name = "-initializepresetResources")
        @NotNull
        /* JADX INFO: renamed from: -initializepresetResources, reason: not valid java name */
        public final AlexaRangeController.RangeConfiguration.Presets.PresetResources m8611initializepresetResources(@NotNull Function1<? super PresetResourcesKt.Dsl, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            PresetResourcesKt.Dsl.Companion companion = PresetResourcesKt.Dsl.INSTANCE;
            AlexaRangeController.RangeConfiguration.Presets.PresetResources.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.Presets.PresetResources.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
            PresetResourcesKt.Dsl dsl_create = companion._create(builderNewBuilder);
            block.invoke(dsl_create);
            return dsl_create._build();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SupportedRangeKt {

        @NotNull
        public static final SupportedRangeKt INSTANCE = new SupportedRangeKt();

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR$\u0010\u0018\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "minimumValue", "getMinimumValue", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "setMinimumValue", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;)V", "clearMinimumValue", StringUtils.EMPTY, "hasMinimumValue", StringUtils.EMPTY, "maximumValue", "getMaximumValue", "setMaximumValue", "clearMaximumValue", "hasMaximumValue", "precision", "getPrecision", "setPrecision", "clearPrecision", "hasPrecision", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaRangeController.RangeConfiguration.SupportedRange.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/RangeConfigurationKt$SupportedRangeKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaRangeController$RangeConfiguration$SupportedRange$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaRangeController.RangeConfiguration.SupportedRange.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaRangeController.RangeConfiguration.SupportedRange.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaRangeController.RangeConfiguration.SupportedRange _build() throws v2 {
                AlexaRangeController.RangeConfiguration.SupportedRange supportedRangeM8295build = this._builder.m8295build();
                Intrinsics.checkNotNullExpressionValue(supportedRangeM8295build, "build(...)");
                return supportedRangeM8295build;
            }

            public final void clearMaximumValue() {
                this._builder.clearMaximumValue();
            }

            public final void clearMinimumValue() {
                this._builder.clearMinimumValue();
            }

            public final void clearPrecision() {
                this._builder.clearPrecision();
            }

            @JvmName(name = "getMaximumValue")
            @NotNull
            public final NumberOuterClass.Number getMaximumValue() {
                NumberOuterClass.Number maximumValue = this._builder.getMaximumValue();
                Intrinsics.checkNotNullExpressionValue(maximumValue, "getMaximumValue(...)");
                return maximumValue;
            }

            @JvmName(name = "getMinimumValue")
            @NotNull
            public final NumberOuterClass.Number getMinimumValue() {
                NumberOuterClass.Number minimumValue = this._builder.getMinimumValue();
                Intrinsics.checkNotNullExpressionValue(minimumValue, "getMinimumValue(...)");
                return minimumValue;
            }

            @JvmName(name = "getPrecision")
            @NotNull
            public final NumberOuterClass.Number getPrecision() {
                NumberOuterClass.Number precision = this._builder.getPrecision();
                Intrinsics.checkNotNullExpressionValue(precision, "getPrecision(...)");
                return precision;
            }

            public final boolean hasMaximumValue() {
                return this._builder.hasMaximumValue();
            }

            public final boolean hasMinimumValue() {
                return this._builder.hasMinimumValue();
            }

            public final boolean hasPrecision() {
                return this._builder.hasPrecision();
            }

            @JvmName(name = "setMaximumValue")
            public final void setMaximumValue(@NotNull NumberOuterClass.Number number) {
                Intrinsics.checkNotNullParameter(number, "value");
                this._builder.setMaximumValue(number);
            }

            @JvmName(name = "setMinimumValue")
            public final void setMinimumValue(@NotNull NumberOuterClass.Number number) {
                Intrinsics.checkNotNullParameter(number, "value");
                this._builder.setMinimumValue(number);
            }

            @JvmName(name = "setPrecision")
            public final void setPrecision(@NotNull NumberOuterClass.Number number) {
                Intrinsics.checkNotNullParameter(number, "value");
                this._builder.setPrecision(number);
            }

            private Dsl(AlexaRangeController.RangeConfiguration.SupportedRange.Builder builder) {
                this._builder = builder;
            }
        }

        private SupportedRangeKt() {
        }
    }

    private RangeConfigurationKt() {
    }

    @JvmName(name = "-initializepresets")
    @NotNull
    /* JADX INFO: renamed from: -initializepresets, reason: not valid java name */
    public final AlexaRangeController.RangeConfiguration.Presets m8609initializepresets(@NotNull Function1<? super PresetsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        PresetsKt.Dsl.Companion companion = PresetsKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.Presets.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.Presets.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        PresetsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    @JvmName(name = "-initializesupportedRange")
    @NotNull
    /* JADX INFO: renamed from: -initializesupportedRange, reason: not valid java name */
    public final AlexaRangeController.RangeConfiguration.SupportedRange m8610initializesupportedRange(@NotNull Function1<? super SupportedRangeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SupportedRangeKt.Dsl.Companion companion = SupportedRangeKt.Dsl.INSTANCE;
        AlexaRangeController.RangeConfiguration.SupportedRange.Builder builderNewBuilder = AlexaRangeController.RangeConfiguration.SupportedRange.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SupportedRangeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
