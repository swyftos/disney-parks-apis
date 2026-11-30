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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt;", StringUtils.EMPTY, "<init>", "()V", "speechmarksData", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializespeechmarksData", "Dsl", "SpeechmarksDataKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechmarksDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechmarksDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
public final class SpeechmarksDirectivePayloadProtoKt {

    @NotNull
    public static final SpeechmarksDirectivePayloadProtoKt INSTANCE = new SpeechmarksDirectivePayloadProtoKt();

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0014\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u0013\u0010\u0011J-\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\u0014\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0018J0\u0010\u001f\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\rH\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R$\u0010(\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001d\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto;", StringUtils.EMPTY, "clearPlayerOffsetInMilliseconds", "()V", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl$SpeechmarksDataProxy;", "value", "addSpeechmarksData", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;)V", "add", "plusAssignSpeechmarksData", "plusAssign", StringUtils.EMPTY, "values", "addAllSpeechmarksData", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllSpeechmarksData", StringUtils.EMPTY, "index", "setSpeechmarksData", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;)V", "set", "clearSpeechmarksData", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;", "getPlayerOffsetInMilliseconds", "()I", "setPlayerOffsetInMilliseconds", "(I)V", "playerOffsetInMilliseconds", "getSpeechmarksData", "()Lyc0/a;", "speechmarksData", "Companion", "SpeechmarksDataProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$Dsl$SpeechmarksDataProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SpeechmarksDataProxy extends yc0.c {
            private SpeechmarksDataProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto _build() throws v2 {
            AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProtoM7539build = this._builder.m7539build();
            Intrinsics.checkNotNullExpressionValue(speechmarksDirectivePayloadProtoM7539build, "build(...)");
            return speechmarksDirectivePayloadProtoM7539build;
        }

        @JvmName(name = "addAllSpeechmarksData")
        public final /* synthetic */ void addAllSpeechmarksData(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllSpeechmarksData(iterable);
        }

        @JvmName(name = "addSpeechmarksData")
        public final /* synthetic */ void addSpeechmarksData(yc0.a aVar, AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksData) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(speechmarksData, "value");
            this._builder.addSpeechmarksData(speechmarksData);
        }

        public final void clearPlayerOffsetInMilliseconds() {
            this._builder.clearPlayerOffsetInMilliseconds();
        }

        @JvmName(name = "clearSpeechmarksData")
        public final /* synthetic */ void clearSpeechmarksData(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearSpeechmarksData();
        }

        @JvmName(name = "getPlayerOffsetInMilliseconds")
        public final int getPlayerOffsetInMilliseconds() {
            return this._builder.getPlayerOffsetInMilliseconds();
        }

        public final /* synthetic */ yc0.a getSpeechmarksData() {
            List<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData> speechmarksDataList = this._builder.getSpeechmarksDataList();
            Intrinsics.checkNotNullExpressionValue(speechmarksDataList, "getSpeechmarksDataList(...)");
            return new yc0.a(speechmarksDataList);
        }

        @JvmName(name = "plusAssignAllSpeechmarksData")
        public final /* synthetic */ void plusAssignAllSpeechmarksData(yc0.a<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData, SpeechmarksDataProxy> aVar, Iterable<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllSpeechmarksData(aVar, iterable);
        }

        @JvmName(name = "plusAssignSpeechmarksData")
        public final /* synthetic */ void plusAssignSpeechmarksData(yc0.a<AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData, SpeechmarksDataProxy> aVar, AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksData) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(speechmarksData, "value");
            addSpeechmarksData(aVar, speechmarksData);
        }

        @JvmName(name = "setPlayerOffsetInMilliseconds")
        public final void setPlayerOffsetInMilliseconds(int i) {
            this._builder.setPlayerOffsetInMilliseconds(i);
        }

        @JvmName(name = "setSpeechmarksData")
        public final /* synthetic */ void setSpeechmarksData(yc0.a aVar, int i, AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksData) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(speechmarksData, "value");
            this._builder.setSpeechmarksData(i, speechmarksData);
        }

        private Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SpeechmarksDataKt {

        @NotNull
        public static final SpeechmarksDataKt INSTANCE = new SpeechmarksDataKt();

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\b\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData;", "value", StringUtils.EMPTY, "startOffsetInMilliSeconds", "getStartOffsetInMilliSeconds", "()I", "setStartOffsetInMilliSeconds", "(I)V", "clearStartOffsetInMilliSeconds", StringUtils.EMPTY, StringUtils.EMPTY, "type", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "clearType", "getValue", "setValue", "clearValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SpeechmarksDirectivePayloadProtoKt$SpeechmarksDataKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetSpeechData$SpeechmarksDirectivePayloadProto$SpeechmarksData$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData _build() throws v2 {
                AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData speechmarksDataM7581build = this._builder.m7581build();
                Intrinsics.checkNotNullExpressionValue(speechmarksDataM7581build, "build(...)");
                return speechmarksDataM7581build;
            }

            public final void clearStartOffsetInMilliSeconds() {
                this._builder.clearStartOffsetInMilliSeconds();
            }

            public final void clearType() {
                this._builder.clearType();
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            @JvmName(name = "getStartOffsetInMilliSeconds")
            public final int getStartOffsetInMilliSeconds() {
                return this._builder.getStartOffsetInMilliSeconds();
            }

            @JvmName(name = "getType")
            @NotNull
            public final String getType() {
                String type = this._builder.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                return type;
            }

            @JvmName(name = "getValue")
            @NotNull
            public final String getValue() {
                String value = this._builder.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }

            @JvmName(name = "setStartOffsetInMilliSeconds")
            public final void setStartOffsetInMilliSeconds(int i) {
                this._builder.setStartOffsetInMilliSeconds(i);
            }

            @JvmName(name = "setType")
            public final void setType(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setType(str);
            }

            @JvmName(name = "setValue")
            public final void setValue(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setValue(str);
            }

            private Dsl(AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builder) {
                this._builder = builder;
            }
        }

        private SpeechmarksDataKt() {
        }
    }

    private SpeechmarksDirectivePayloadProtoKt() {
    }

    @JvmName(name = "-initializespeechmarksData")
    @NotNull
    /* JADX INFO: renamed from: -initializespeechmarksData, reason: not valid java name */
    public final AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData m8626initializespeechmarksData(@NotNull Function1<? super SpeechmarksDataKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        SpeechmarksDataKt.Dsl.Companion companion = SpeechmarksDataKt.Dsl.INSTANCE;
        AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.Builder builderNewBuilder = AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SpeechmarksDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
