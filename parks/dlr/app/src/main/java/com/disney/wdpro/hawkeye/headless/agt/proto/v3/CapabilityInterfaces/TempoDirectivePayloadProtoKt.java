package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt;", StringUtils.EMPTY, "<init>", "()V", "tempoData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializetempoData", "Dsl", "TempoDataKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTempoDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempoDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class TempoDirectivePayloadProtoKt {

    @NotNull
    public static final TempoDirectivePayloadProtoKt INSTANCE = new TempoDirectivePayloadProtoKt();

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0014\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u0013\u0010\u0011J-\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\u0014\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0018J0\u0010\u001f\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\rH\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R$\u0010(\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001d\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto;", StringUtils.EMPTY, "clearPlayerOffsetInMilliseconds", "()V", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl$TempoDataProxy;", "value", "addTempoData", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;)V", "add", "plusAssignTempoData", "plusAssign", StringUtils.EMPTY, "values", "addAllTempoData", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllTempoData", StringUtils.EMPTY, "index", "setTempoData", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;)V", "set", "clearTempoData", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;", "getPlayerOffsetInMilliseconds", "()I", "setPlayerOffsetInMilliseconds", "(I)V", "playerOffsetInMilliseconds", "getTempoData", "()Lyc0/a;", "tempoData", "Companion", "TempoDataProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl$TempoDataProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TempoDataProxy extends yc0.c {
            private TempoDataProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto _build() throws v2 {
            AlexaGadgetMusicData.TempoDirectivePayloadProto tempoDirectivePayloadProtoM7329build = this._builder.m7329build();
            Intrinsics.checkNotNullExpressionValue(tempoDirectivePayloadProtoM7329build, "build(...)");
            return tempoDirectivePayloadProtoM7329build;
        }

        @JvmName(name = "addAllTempoData")
        public final /* synthetic */ void addAllTempoData(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllTempoData(iterable);
        }

        @JvmName(name = "addTempoData")
        public final /* synthetic */ void addTempoData(yc0.a aVar, AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoData) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(tempoData, "value");
            this._builder.addTempoData(tempoData);
        }

        public final void clearPlayerOffsetInMilliseconds() {
            this._builder.clearPlayerOffsetInMilliseconds();
        }

        @JvmName(name = "clearTempoData")
        public final /* synthetic */ void clearTempoData(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearTempoData();
        }

        @JvmName(name = "getPlayerOffsetInMilliseconds")
        public final int getPlayerOffsetInMilliseconds() {
            return this._builder.getPlayerOffsetInMilliseconds();
        }

        public final /* synthetic */ yc0.a getTempoData() {
            List<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData> tempoDataList = this._builder.getTempoDataList();
            Intrinsics.checkNotNullExpressionValue(tempoDataList, "getTempoDataList(...)");
            return new yc0.a(tempoDataList);
        }

        @JvmName(name = "plusAssignAllTempoData")
        public final /* synthetic */ void plusAssignAllTempoData(yc0.a<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData, TempoDataProxy> aVar, Iterable<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllTempoData(aVar, iterable);
        }

        @JvmName(name = "plusAssignTempoData")
        public final /* synthetic */ void plusAssignTempoData(yc0.a<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData, TempoDataProxy> aVar, AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoData) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(tempoData, "value");
            addTempoData(aVar, tempoData);
        }

        @JvmName(name = "setPlayerOffsetInMilliseconds")
        public final void setPlayerOffsetInMilliseconds(int i) {
            this._builder.setPlayerOffsetInMilliseconds(i);
        }

        @JvmName(name = "setTempoData")
        public final /* synthetic */ void setTempoData(yc0.a aVar, int i, AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoData) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(tempoData, "value");
            this._builder.setTempoData(i, tempoData);
        }

        private Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TempoDataKt {

        @NotNull
        public static final TempoDataKt INSTANCE = new TempoDataKt();

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "value", StringUtils.EMPTY, "startOffsetInMilliseconds", "getStartOffsetInMilliseconds", "()I", "setStartOffsetInMilliseconds", "(I)V", "clearStartOffsetInMilliseconds", StringUtils.EMPTY, "getValue", "setValue", "clearValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData _build() throws v2 {
                AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoDataM7371build = this._builder.m7371build();
                Intrinsics.checkNotNullExpressionValue(tempoDataM7371build, "build(...)");
                return tempoDataM7371build;
            }

            public final void clearStartOffsetInMilliseconds() {
                this._builder.clearStartOffsetInMilliseconds();
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            @JvmName(name = "getStartOffsetInMilliseconds")
            public final int getStartOffsetInMilliseconds() {
                return this._builder.getStartOffsetInMilliseconds();
            }

            @JvmName(name = "getValue")
            public final int getValue() {
                return this._builder.getValue();
            }

            @JvmName(name = "setStartOffsetInMilliseconds")
            public final void setStartOffsetInMilliseconds(int i) {
                this._builder.setStartOffsetInMilliseconds(i);
            }

            @JvmName(name = "setValue")
            public final void setValue(int i) {
                this._builder.setValue(i);
            }

            private Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder) {
                this._builder = builder;
            }
        }

        private TempoDataKt() {
        }
    }

    private TempoDirectivePayloadProtoKt() {
    }

    @JvmName(name = "-initializetempoData")
    @NotNull
    /* JADX INFO: renamed from: -initializetempoData, reason: not valid java name */
    public final AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData m8633initializetempoData(@NotNull Function1<? super TempoDataKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TempoDataKt.Dsl.Companion companion = TempoDataKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builderNewBuilder = AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        TempoDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
