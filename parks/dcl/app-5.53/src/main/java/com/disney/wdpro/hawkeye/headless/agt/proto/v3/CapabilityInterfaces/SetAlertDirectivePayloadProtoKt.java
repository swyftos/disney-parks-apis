package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.ProtocolStringList;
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

/* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt;", "", "()V", "assets", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$AssetsKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeassets", "AssetsKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SetAlertDirectivePayloadProtoKt {
    public static final SetAlertDirectivePayloadProtoKt INSTANCE = new SetAlertDirectivePayloadProtoKt();

    /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u001c\n\u0002\b\u0012\b\u0007\u0018\u0000 F2\u00020\u0001:\u0003DEFB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010'\u001a\u00020(H\u0001J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020*J\u0006\u0010,\u001a\u00020*J\u0006\u0010-\u001a\u00020*J\u0006\u0010.\u001a\u00020*J\u0006\u0010/\u001a\u00020*J%\u00100\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0002\b1J%\u00100\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b2J+\u00103\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020\f05H\u0007¢\u0006\u0002\b6J+\u00103\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000705H\u0007¢\u0006\u0002\b7J\u001d\u00108\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0006H\u0007¢\u0006\u0002\b9J\u001d\u00108\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b:J&\u0010;\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0087\n¢\u0006\u0002\b<J,\u0010;\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020\f05H\u0087\n¢\u0006\u0002\b=J&\u0010;\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b>J,\u0010;\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000705H\u0087\n¢\u0006\u0002\b?J.\u0010@\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010A\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\fH\u0087\u0002¢\u0006\u0002\bBJ.\u0010@\u001a\u00020**\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010A\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\bCR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R$\u0010!\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R$\u0010$\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014¨\u0006G"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Builder;)V", "assetPlayOrder", "Lcom/google/protobuf/kotlin/DslList;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl$AssetPlayOrderProxy;", "getAssetPlayOrder", "()Lcom/google/protobuf/kotlin/DslList;", "assets", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl$AssetsProxy;", "getAssets", "value", "backgroundAlertAsset", "getBackgroundAlertAsset", "()Ljava/lang/String;", "setBackgroundAlertAsset", "(Ljava/lang/String;)V", "", "loopCount", "getLoopCount", "()I", "setLoopCount", "(I)V", "loopPauseInMilliSeconds", "getLoopPauseInMilliSeconds", "setLoopPauseInMilliSeconds", "scheduledTime", "getScheduledTime", "setScheduledTime", "token", "getToken", "setToken", "type", "getType", "setType", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto;", "clearBackgroundAlertAsset", "", "clearLoopCount", "clearLoopPauseInMilliSeconds", "clearScheduledTime", "clearToken", "clearType", "add", "addAssets", "addAssetPlayOrder", "addAll", "values", "", "addAllAssets", "addAllAssetPlayOrder", "clear", "clearAssets", "clearAssetPlayOrder", "plusAssign", "plusAssignAssets", "plusAssignAllAssets", "plusAssignAssetPlayOrder", "plusAssignAllAssetPlayOrder", "set", "index", "setAssets", "setAssetPlayOrder", "AssetPlayOrderProxy", "AssetsProxy", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaGadgetAlert.SetAlertDirectivePayloadProto.Builder _builder;

        public /* synthetic */ Dsl(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaGadgetAlert.SetAlertDirectivePayloadProto _build() throws UninitializedMessageException {
            AlexaGadgetAlert.SetAlertDirectivePayloadProto setAlertDirectivePayloadProtoM7532build = this._builder.m7532build();
            Intrinsics.checkNotNullExpressionValue(setAlertDirectivePayloadProtoM7532build, "_builder.build()");
            return setAlertDirectivePayloadProtoM7532build;
        }

        /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl$AssetPlayOrderProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AssetPlayOrderProxy extends DslProxy {
            private AssetPlayOrderProxy() {
            }
        }

        public final /* synthetic */ DslList getAssetPlayOrder() {
            ProtocolStringList protocolStringListMo7476getAssetPlayOrderList = this._builder.mo7476getAssetPlayOrderList();
            Intrinsics.checkNotNullExpressionValue(protocolStringListMo7476getAssetPlayOrderList, "_builder.getAssetPlayOrderList()");
            return new DslList(protocolStringListMo7476getAssetPlayOrderList);
        }

        @JvmName(name = "addAssetPlayOrder")
        public final /* synthetic */ void addAssetPlayOrder(DslList dslList, String value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addAssetPlayOrder(value);
        }

        @JvmName(name = "plusAssignAssetPlayOrder")
        public final /* synthetic */ void plusAssignAssetPlayOrder(DslList<String, AssetPlayOrderProxy> dslList, String value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addAssetPlayOrder(dslList, value);
        }

        @JvmName(name = "addAllAssetPlayOrder")
        public final /* synthetic */ void addAllAssetPlayOrder(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllAssetPlayOrder(values);
        }

        @JvmName(name = "plusAssignAllAssetPlayOrder")
        public final /* synthetic */ void plusAssignAllAssetPlayOrder(DslList<String, AssetPlayOrderProxy> dslList, Iterable<String> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllAssetPlayOrder(dslList, values);
        }

        @JvmName(name = "setAssetPlayOrder")
        public final /* synthetic */ void setAssetPlayOrder(DslList dslList, int i, String value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setAssetPlayOrder(i, value);
        }

        @JvmName(name = "clearAssetPlayOrder")
        public final /* synthetic */ void clearAssetPlayOrder(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearAssetPlayOrder();
        }

        @JvmName(name = "getLoopPauseInMilliSeconds")
        public final int getLoopPauseInMilliSeconds() {
            return this._builder.getLoopPauseInMilliSeconds();
        }

        @JvmName(name = "setLoopPauseInMilliSeconds")
        public final void setLoopPauseInMilliSeconds(int i) {
            this._builder.setLoopPauseInMilliSeconds(i);
        }

        public final void clearLoopPauseInMilliSeconds() {
            this._builder.clearLoopPauseInMilliSeconds();
        }

        @JvmName(name = "getScheduledTime")
        public final String getScheduledTime() {
            String scheduledTime = this._builder.getScheduledTime();
            Intrinsics.checkNotNullExpressionValue(scheduledTime, "_builder.getScheduledTime()");
            return scheduledTime;
        }

        @JvmName(name = "setScheduledTime")
        public final void setScheduledTime(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setScheduledTime(value);
        }

        public final void clearScheduledTime() {
            this._builder.clearScheduledTime();
        }

        /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$Dsl$AssetsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AssetsProxy extends DslProxy {
            private AssetsProxy() {
            }
        }

        public final /* synthetic */ DslList getAssets() {
            List<AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets> assetsList = this._builder.getAssetsList();
            Intrinsics.checkNotNullExpressionValue(assetsList, "_builder.getAssetsList()");
            return new DslList(assetsList);
        }

        @JvmName(name = "addAssets")
        public final /* synthetic */ void addAssets(DslList dslList, AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addAssets(value);
        }

        @JvmName(name = "plusAssignAssets")
        public final /* synthetic */ void plusAssignAssets(DslList<AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets, AssetsProxy> dslList, AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addAssets(dslList, value);
        }

        @JvmName(name = "addAllAssets")
        public final /* synthetic */ void addAllAssets(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllAssets(values);
        }

        @JvmName(name = "plusAssignAllAssets")
        public final /* synthetic */ void plusAssignAllAssets(DslList<AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets, AssetsProxy> dslList, Iterable<AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllAssets(dslList, values);
        }

        @JvmName(name = "setAssets")
        public final /* synthetic */ void setAssets(DslList dslList, int i, AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setAssets(i, value);
        }

        @JvmName(name = "clearAssets")
        public final /* synthetic */ void clearAssets(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearAssets();
        }

        @JvmName(name = "getLoopCount")
        public final int getLoopCount() {
            return this._builder.getLoopCount();
        }

        @JvmName(name = "setLoopCount")
        public final void setLoopCount(int i) {
            this._builder.setLoopCount(i);
        }

        public final void clearLoopCount() {
            this._builder.clearLoopCount();
        }

        @JvmName(name = "getBackgroundAlertAsset")
        public final String getBackgroundAlertAsset() {
            String backgroundAlertAsset = this._builder.getBackgroundAlertAsset();
            Intrinsics.checkNotNullExpressionValue(backgroundAlertAsset, "_builder.getBackgroundAlertAsset()");
            return backgroundAlertAsset;
        }

        @JvmName(name = "setBackgroundAlertAsset")
        public final void setBackgroundAlertAsset(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setBackgroundAlertAsset(value);
        }

        public final void clearBackgroundAlertAsset() {
            this._builder.clearBackgroundAlertAsset();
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

        @JvmName(name = "getToken")
        public final String getToken() {
            String token = this._builder.getToken();
            Intrinsics.checkNotNullExpressionValue(token, "_builder.getToken()");
            return token;
        }

        @JvmName(name = "setToken")
        public final void setToken(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setToken(value);
        }

        public final void clearToken() {
            this._builder.clearToken();
        }
    }

    private SetAlertDirectivePayloadProtoKt() {
    }

    /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$AssetsKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AssetsKt {
        public static final AssetsKt INSTANCE = new AssetsKt();

        /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$AssetsKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets$Builder;)V", "value", "", "assetId", "getAssetId", "()Ljava/lang/String;", "setAssetId", "(Ljava/lang/String;)V", "url", "getUrl", "setUrl", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets;", "clearAssetId", "", "clearUrl", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.Builder _builder;

            public /* synthetic */ Dsl(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: SetAlertDirectivePayloadProtoKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$AssetsKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/SetAlertDirectivePayloadProtoKt$AssetsKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetAlert$SetAlertDirectivePayloadProto$Assets$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets _build() throws UninitializedMessageException {
                AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets assetsM7496build = this._builder.m7496build();
                Intrinsics.checkNotNullExpressionValue(assetsM7496build, "_builder.build()");
                return assetsM7496build;
            }

            @JvmName(name = "getAssetId")
            public final String getAssetId() {
                String assetId = this._builder.getAssetId();
                Intrinsics.checkNotNullExpressionValue(assetId, "_builder.getAssetId()");
                return assetId;
            }

            @JvmName(name = "setAssetId")
            public final void setAssetId(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setAssetId(value);
            }

            public final void clearAssetId() {
                this._builder.clearAssetId();
            }

            @JvmName(name = "getUrl")
            public final String getUrl() {
                String url = this._builder.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "_builder.getUrl()");
                return url;
            }

            @JvmName(name = "setUrl")
            public final void setUrl(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setUrl(value);
            }

            public final void clearUrl() {
                this._builder.clearUrl();
            }
        }

        private AssetsKt() {
        }
    }

    @JvmName(name = "-initializeassets")
    /* JADX INFO: renamed from: -initializeassets, reason: not valid java name */
    public final AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets m8926initializeassets(Function1<? super AssetsKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AssetsKt.Dsl.Companion companion = AssetsKt.Dsl.INSTANCE;
        AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.Builder builderNewBuilder = AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        AssetsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
