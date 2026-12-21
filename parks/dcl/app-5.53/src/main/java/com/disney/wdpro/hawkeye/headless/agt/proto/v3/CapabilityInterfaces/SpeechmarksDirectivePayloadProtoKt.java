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

/* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt;", "", "()V", "speechmarksData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializespeechmarksData", "Dsl", "SpeechmarksDataKt", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SpeechmarksDirectivePayloadProtoKt {
    public static final SpeechmarksDirectivePayloadProtoKt INSTANCE = new SpeechmarksDirectivePayloadProtoKt();

    /* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\f\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002$%B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J%\u0010\u0016\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0017J+\u0010\u0018\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0007¢\u0006\u0002\b\u001bJ\u001d\u0010\u001c\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0002\b\u001dJ&\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\n¢\u0006\u0002\b\u001fJ,\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0087\n¢\u0006\u0002\b J.\u0010!\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0002\b#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;)V", "value", "", "playerOffsetInMilliseconds", "getPlayerOffsetInMilliseconds", "()I", "setPlayerOffsetInMilliseconds", "(I)V", "speechmarksData", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl$SpeechmarksDataProxy;", "getSpeechmarksData", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto;", "clearPlayerOffsetInMilliseconds", "", "add", "addSpeechmarksData", "addAll", "values", "", "addAllSpeechmarksData", "clear", "clearSpeechmarksData", "plusAssign", "plusAssignSpeechmarksData", "plusAssignAllSpeechmarksData", "set", "index", "setSpeechmarksData", "Companion", "SpeechmarksDataProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder _builder;

        public /* synthetic */ Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto _build() throws UninitializedMessageException {
            AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProtoM7796build = this._builder.m7796build();
            Intrinsics.checkNotNullExpressionValue(speechmarksDirectivePayloadProtoM7796build, "_builder.build()");
            return speechmarksDirectivePayloadProtoM7796build;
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

        /* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl$SpeechmarksDataProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class SpeechmarksDataProxy extends DslProxy {
            private SpeechmarksDataProxy() {
            }
        }

        public final /* synthetic */ DslList getSpeechmarksData() {
            List<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData> speechmarksDataList = this._builder.getSpeechmarksDataList();
            Intrinsics.checkNotNullExpressionValue(speechmarksDataList, "_builder.getSpeechmarksDataList()");
            return new DslList(speechmarksDataList);
        }

        @JvmName(name = "addSpeechmarksData")
        public final /* synthetic */ void addSpeechmarksData(DslList dslList, AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addSpeechmarksData(value);
        }

        @JvmName(name = "plusAssignSpeechmarksData")
        public final /* synthetic */ void plusAssignSpeechmarksData(DslList<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData, SpeechmarksDataProxy> dslList, AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addSpeechmarksData(dslList, value);
        }

        @JvmName(name = "addAllSpeechmarksData")
        public final /* synthetic */ void addAllSpeechmarksData(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllSpeechmarksData(values);
        }

        @JvmName(name = "plusAssignAllSpeechmarksData")
        public final /* synthetic */ void plusAssignAllSpeechmarksData(DslList<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData, SpeechmarksDataProxy> dslList, Iterable<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllSpeechmarksData(dslList, values);
        }

        @JvmName(name = "setSpeechmarksData")
        public final /* synthetic */ void setSpeechmarksData(DslList dslList, int i, AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSpeechmarksData(i, value);
        }

        @JvmName(name = "clearSpeechmarksData")
        public final /* synthetic */ void clearSpeechmarksData(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearSpeechmarksData();
        }
    }

    private SpeechmarksDirectivePayloadProtoKt() {
    }

    /* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SpeechmarksDataKt {
        public static final SpeechmarksDataKt INSTANCE = new SpeechmarksDataKt();

        /* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData$Builder;)V", "value", "", "startOffsetInMilliSeconds", "getStartOffsetInMilliSeconds", "()I", "setStartOffsetInMilliSeconds", "(I)V", "", "type", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getValue", "setValue", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "clearStartOffsetInMilliSeconds", "", "clearType", "clearValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder _builder;

            public /* synthetic */ Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: SpeechmarksDirectivePayloadProtoKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData _build() throws UninitializedMessageException {
                AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksDataM7840build = this._builder.m7840build();
                Intrinsics.checkNotNullExpressionValue(speechmarksDataM7840build, "_builder.build()");
                return speechmarksDataM7840build;
            }

            @JvmName(name = "getStartOffsetInMilliSeconds")
            public final int getStartOffsetInMilliSeconds() {
                return this._builder.getStartOffsetInMilliSeconds();
            }

            @JvmName(name = "setStartOffsetInMilliSeconds")
            public final void setStartOffsetInMilliSeconds(int i) {
                this._builder.setStartOffsetInMilliSeconds(i);
            }

            public final void clearStartOffsetInMilliSeconds() {
                this._builder.clearStartOffsetInMilliSeconds();
            }

            @JvmName(name = "getType")
            public final String getType() {
                String type = this._builder.getType();
                Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
                return type;
            }

            @JvmName(name = "setType")
            public final void setType(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setType(value);
            }

            public final void clearType() {
                this._builder.clearType();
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
        }

        private SpeechmarksDataKt() {
        }
    }

    @JvmName(name = "-initializespeechmarksData")
    /* JADX INFO: renamed from: -initializespeechmarksData, reason: not valid java name */
    public final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData m8935initializespeechmarksData(Function1<? super SpeechmarksDataKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechmarksDataKt.Dsl.Companion companion = SpeechmarksDataKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builderNewBuilder = AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        SpeechmarksDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
