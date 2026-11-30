package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt;", "", "<init>", "()V", "states", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializestates", "Dsl", "StatesKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStateUpdateDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateUpdateDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n1#2:161\n*E\n"})
public final class StateUpdateDirectivePayloadProtoKt {

    @NotNull
    public static final StateUpdateDirectivePayloadProtoKt INSTANCE = new StateUpdateDirectivePayloadProtoKt();

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto;", "Lge0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl$StatesProxy;", "value", "", "addStates", "(Lge0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;)V", "add", "plusAssignStates", "plusAssign", "", "values", "addAllStates", "(Lge0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllStates", "", "index", "setStates", "(Lge0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;)V", "set", "clearStates", "(Lge0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$Builder;", "getStates", "()Lge0/a;", "states", "Companion", "StatesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$Dsl$StatesProxy;", "Lge0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StatesProxy extends ge0.c {
            private StatesProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetStateListener.StateUpdateDirectivePayloadProto _build() throws v2 {
            AlexaGadgetStateListener.StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProtoM8140build = this._builder.m8140build();
            Intrinsics.checkNotNullExpressionValue(stateUpdateDirectivePayloadProtoM8140build, "build(...)");
            return stateUpdateDirectivePayloadProtoM8140build;
        }

        @JvmName(name = "addAllStates")
        public final /* synthetic */ void addAllStates(ge0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllStates(iterable);
        }

        @JvmName(name = "addStates")
        public final /* synthetic */ void addStates(ge0.a aVar, AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States states) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(states, "value");
            this._builder.addStates(states);
        }

        @JvmName(name = "clearStates")
        public final /* synthetic */ void clearStates(ge0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearStates();
        }

        public final /* synthetic */ ge0.a getStates() {
            List<AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States> statesList = this._builder.getStatesList();
            Intrinsics.checkNotNullExpressionValue(statesList, "getStatesList(...)");
            return new ge0.a(statesList);
        }

        @JvmName(name = "plusAssignAllStates")
        public final /* synthetic */ void plusAssignAllStates(ge0.a<AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States, StatesProxy> aVar, Iterable<AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllStates(aVar, iterable);
        }

        @JvmName(name = "plusAssignStates")
        public final /* synthetic */ void plusAssignStates(ge0.a<AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States, StatesProxy> aVar, AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States states) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(states, "value");
            addStates(aVar, states);
        }

        @JvmName(name = "setStates")
        public final /* synthetic */ void setStates(ge0.a aVar, int i, AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States states) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(states, "value");
            this._builder.setStates(i, states);
        }

        private Dsl(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt;", "", "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StatesKt {

        @NotNull
        public static final StatesKt INSTANCE = new StatesKt();

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States;", "value", "", PassesResourceConstants.AffiliationConstants.NAME, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "clearName", "", "getValue", "setValue", "clearValue", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/StateUpdateDirectivePayloadProtoKt$StatesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetStateListener$StateUpdateDirectivePayloadProto$States$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States _build() throws v2 {
                AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States statesM8182build = this._builder.m8182build();
                Intrinsics.checkNotNullExpressionValue(statesM8182build, "build(...)");
                return statesM8182build;
            }

            public final void clearName() {
                this._builder.clearName();
            }

            public final void clearValue() {
                this._builder.clearValue();
            }

            @JvmName(name = "getName")
            @NotNull
            public final String getName() {
                String name = this._builder.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return name;
            }

            @JvmName(name = "getValue")
            @NotNull
            public final String getValue() {
                String value = this._builder.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }

            @JvmName(name = "setName")
            public final void setName(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setName(str);
            }

            @JvmName(name = "setValue")
            public final void setValue(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "value");
                this._builder.setValue(str);
            }

            private Dsl(AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder builder) {
                this._builder = builder;
            }
        }

        private StatesKt() {
        }
    }

    private StateUpdateDirectivePayloadProtoKt() {
    }

    @JvmName(name = "-initializestates")
    @NotNull
    /* JADX INFO: renamed from: -initializestates, reason: not valid java name */
    public final AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States m9146initializestates(@NotNull Function1<? super StatesKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StatesKt.Dsl.Companion companion = StatesKt.Dsl.INSTANCE;
        AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.Builder builderNewBuilder = AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        StatesKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
