package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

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

/* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt;", "", "()V", "tempoData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializetempoData", "Dsl", "TempoDataKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TempoDirectivePayloadProtoKt {
    public static final TempoDirectivePayloadProtoKt INSTANCE = new TempoDirectivePayloadProtoKt();

    /* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\f\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002$%B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J%\u0010\u0016\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0017J+\u0010\u0018\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0007¢\u0006\u0002\b\u001bJ\u001d\u0010\u001c\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0002\b\u001dJ&\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\n¢\u0006\u0002\b\u001fJ,\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0087\n¢\u0006\u0002\b J.\u0010!\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0002\b#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;)V", "value", "", "playerOffsetInMilliseconds", "getPlayerOffsetInMilliseconds", "()I", "setPlayerOffsetInMilliseconds", "(I)V", "tempoData", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl$TempoDataProxy;", "getTempoData", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto;", "clearPlayerOffsetInMilliseconds", "", "add", "addTempoData", "addAll", "values", "", "addAllTempoData", "clear", "clearTempoData", "plusAssign", "plusAssignTempoData", "plusAssignAllTempoData", "set", "index", "setTempoData", "Companion", "TempoDataProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder _builder;

        public /* synthetic */ Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto _build() throws UninitializedMessageException {
            AlexaGadgetMusicData.TempoDirectivePayloadProto tempoDirectivePayloadProtoM7576build = this._builder.m7576build();
            Intrinsics.checkNotNullExpressionValue(tempoDirectivePayloadProtoM7576build, "_builder.build()");
            return tempoDirectivePayloadProtoM7576build;
        }

        @JvmName(name = "getPlayerOffsetInMilliseconds")
        public final int getPlayerOffsetInMilliseconds() {
            return this._builder.getPlayerOffsetInMilliseconds();
        }

        @JvmName(name = "setPlayerOffsetInMilliseconds")
        public final void setPlayerOffsetInMilliseconds(int i) {
            this._builder.setPlayerOffsetInMilliseconds(i);
        }

        public final void clearPlayerOffsetInMilliseconds() {
            this._builder.clearPlayerOffsetInMilliseconds();
        }

        /* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl$TempoDataProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class TempoDataProxy extends DslProxy {
            private TempoDataProxy() {
            }
        }

        public final /* synthetic */ DslList getTempoData() {
            List<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData> tempoDataList = this._builder.getTempoDataList();
            Intrinsics.checkNotNullExpressionValue(tempoDataList, "_builder.getTempoDataList()");
            return new DslList(tempoDataList);
        }

        @JvmName(name = "addTempoData")
        public final /* synthetic */ void addTempoData(DslList dslList, AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addTempoData(value);
        }

        @JvmName(name = "plusAssignTempoData")
        public final /* synthetic */ void plusAssignTempoData(DslList<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData, TempoDataProxy> dslList, AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addTempoData(dslList, value);
        }

        @JvmName(name = "addAllTempoData")
        public final /* synthetic */ void addAllTempoData(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllTempoData(values);
        }

        @JvmName(name = "plusAssignAllTempoData")
        public final /* synthetic */ void plusAssignAllTempoData(DslList<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData, TempoDataProxy> dslList, Iterable<AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllTempoData(dslList, values);
        }

        @JvmName(name = "setTempoData")
        public final /* synthetic */ void setTempoData(DslList dslList, int i, AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setTempoData(i, value);
        }

        @JvmName(name = "clearTempoData")
        public final /* synthetic */ void clearTempoData(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearTempoData();
        }
    }

    private TempoDirectivePayloadProtoKt() {
    }

    /* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TempoDataKt {
        public static final TempoDataKt INSTANCE = new TempoDataKt();

        /* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData$Builder;)V", "value", "", "startOffsetInMilliseconds", "getStartOffsetInMilliseconds", "()I", "setStartOffsetInMilliseconds", "(I)V", "getValue", "setValue", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "clearStartOffsetInMilliseconds", "", "clearValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder _builder;

            public /* synthetic */ Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData _build() throws UninitializedMessageException {
                AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoDataM7620build = this._builder.m7620build();
                Intrinsics.checkNotNullExpressionValue(tempoDataM7620build, "_builder.build()");
                return tempoDataM7620build;
            }

            @JvmName(name = "getStartOffsetInMilliseconds")
            public final int getStartOffsetInMilliseconds() {
                return this._builder.getStartOffsetInMilliseconds();
            }

            @JvmName(name = "setStartOffsetInMilliseconds")
            public final void setStartOffsetInMilliseconds(int i) {
                this._builder.setStartOffsetInMilliseconds(i);
            }

            public final void clearStartOffsetInMilliseconds() {
                this._builder.clearStartOffsetInMilliseconds();
            }

            @JvmName(name = "getValue")
            public final int getValue() {
                return this._builder.getValue();
            }

            @JvmName(name = "setValue")
            public final void setValue(int i) {
                this._builder.setValue(i);
            }

            public final void clearValue() {
                this._builder.clearValue();
            }
        }

        private TempoDataKt() {
        }
    }

    @JvmName(name = "-initializetempoData")
    /* JADX INFO: renamed from: -initializetempoData, reason: not valid java name */
    public final AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData m8942initializetempoData(Function1<? super TempoDataKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TempoDataKt.Dsl.Companion companion = TempoDataKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builderNewBuilder = AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        TempoDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
