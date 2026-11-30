package com.disney.wdpro.hawkeye.headless.agt.ota.asset;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutor;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponse;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler;", "", "alexaDirectiveResponsesChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "(Lkotlinx/coroutines/channels/Channel;)V", "start", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "spec", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTASpec;", "waitForAckOrExit", "", "operation", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AssetOTASpec", "AssetOTAStage", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeAssetOTAHandler {
    private final Channel<HawkeyeAGTDirectiveResponse> alexaDirectiveResponsesChannel;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$waitForAckOrExit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler", f = "HawkeyeAssetOTAHandler.kt", i = {0}, l = {89}, m = "waitForAckOrExit", n = {"operation"}, s = {"L$0"})
    static final class C12321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12321(Continuation<? super C12321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAssetOTAHandler.this.waitForAckOrExit(null, this);
        }
    }

    public HawkeyeAssetOTAHandler(Channel<HawkeyeAGTDirectiveResponse> alexaDirectiveResponsesChannel) {
        Intrinsics.checkNotNullParameter(alexaDirectiveResponsesChannel, "alexaDirectiveResponsesChannel");
        this.alexaDirectiveResponsesChannel = alexaDirectiveResponsesChannel;
    }

    /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "", "()V", "Applying", AnalyticsConstants.CREATE_PIN_DONE_ACTION, "Starting", "Transmitting", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Applying;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Done;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Starting;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Transmitting;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class AssetOTAStage {
        public /* synthetic */ AssetOTAStage(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Starting;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Starting extends AssetOTAStage {
            public static final Starting INSTANCE = new Starting();

            private Starting() {
                super(null);
            }
        }

        private AssetOTAStage() {
        }

        /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Transmitting;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "", "progress", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getProgress", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Transmitting extends AssetOTAStage {
            private final int progress;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Transmitting) && this.progress == ((Transmitting) other).progress;
            }

            public int hashCode() {
                return Integer.hashCode(this.progress);
            }

            public String toString() {
                return "Transmitting(progress=" + this.progress + ')';
            }

            public Transmitting(int i) {
                super(null);
                this.progress = i;
            }

            public final int getProgress() {
                return this.progress;
            }
        }

        /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Applying;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Applying extends AssetOTAStage {
            public static final Applying INSTANCE = new Applying();

            private Applying() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage$Done;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;", "", "newVersion", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNewVersion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Done extends AssetOTAStage {
            private final String newVersion;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Done) && Intrinsics.areEqual(this.newVersion, ((Done) other).newVersion);
            }

            public int hashCode() {
                return this.newVersion.hashCode();
            }

            public String toString() {
                return "Done(newVersion=" + this.newVersion + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Done(String newVersion) {
                super(null);
                Intrinsics.checkNotNullParameter(newVersion, "newVersion");
                this.newVersion = newVersion;
            }

            public final String getNewVersion() {
                return this.newVersion;
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTASpec;", "", "", "endpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "directiveExecution", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "assetOTAContent", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "getDirectiveExecution", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "getAssetOTAContent", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AssetOTASpec {
        private final HawkeyeAGTAssetUpdateConfig assetOTAContent;
        private final HawkeyeAGTDirectiveExecutor directiveExecution;
        private final String endpointId;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssetOTASpec)) {
                return false;
            }
            AssetOTASpec assetOTASpec = (AssetOTASpec) other;
            return Intrinsics.areEqual(this.endpointId, assetOTASpec.endpointId) && Intrinsics.areEqual(this.directiveExecution, assetOTASpec.directiveExecution) && Intrinsics.areEqual(this.assetOTAContent, assetOTASpec.assetOTAContent);
        }

        public int hashCode() {
            return (((this.endpointId.hashCode() * 31) + this.directiveExecution.hashCode()) * 31) + this.assetOTAContent.hashCode();
        }

        public String toString() {
            return "AssetOTASpec(endpointId=" + this.endpointId + ", directiveExecution=" + this.directiveExecution + ", assetOTAContent=" + this.assetOTAContent + ')';
        }

        public AssetOTASpec(String endpointId, HawkeyeAGTDirectiveExecutor directiveExecution, HawkeyeAGTAssetUpdateConfig assetOTAContent) {
            Intrinsics.checkNotNullParameter(endpointId, "endpointId");
            Intrinsics.checkNotNullParameter(directiveExecution, "directiveExecution");
            Intrinsics.checkNotNullParameter(assetOTAContent, "assetOTAContent");
            this.endpointId = endpointId;
            this.directiveExecution = directiveExecution;
            this.assetOTAContent = assetOTAContent;
        }

        public final String getEndpointId() {
            return this.endpointId;
        }

        public final HawkeyeAGTDirectiveExecutor getDirectiveExecution() {
            return this.directiveExecution;
        }

        public final HawkeyeAGTAssetUpdateConfig getAssetOTAContent() {
            return this.assetOTAContent;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAssetOTAHandler.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$AssetOTAStage;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$start$1", f = "HawkeyeAssetOTAHandler.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 8, 9}, l = {40, 41, 51, 55, 57, EACTags.CARDHOLDER_HANDWRITTEN_SIGNATURE, 70, 73, EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY, 83, 84}, m = "invokeSuspend", n = {"$this$flow", "$this$invokeSuspend_u24lambda_u241", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "progress", "assetsCount", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "progress", "asset", "assetsCount", "index$iv", "index", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "progress", "assetsCount", "index$iv", "index", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "progress", "assetsCount", "index$iv", "$this$flow", "$this$invokeSuspend_u24lambda_u241", "$this$flow", "$this$flow"}, s = {"L$0", "L$3", "L$0", "L$3", "L$0", "L$3", "L$0", "L$3", "L$4", "F$0", "L$0", "L$3", "L$4", "L$6", "F$0", "I$0", "I$1", "L$0", "L$3", "L$4", "F$0", "I$0", "I$1", "L$0", "L$3", "L$4", "F$0", "I$0", "L$0", "L$3", "L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super AssetOTAStage>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AssetOTASpec $spec;
        float F$0;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ HawkeyeAssetOTAHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AssetOTASpec assetOTASpec, HawkeyeAssetOTAHandler hawkeyeAssetOTAHandler, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$spec = assetOTASpec;
            this.this$0 = hawkeyeAssetOTAHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$spec, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super AssetOTAStage> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0102 A[PHI: r2 r5 r6 r7
  0x0102: PHI (r2v10 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec) = 
  (r2v7 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
  (r2v16 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
 binds: [B:29:0x019b, B:15:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r5v7 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec) = 
  (r5v4 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
  (r5v10 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
 binds: [B:29:0x019b, B:15:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r6v7 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler) = 
  (r6v4 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler)
  (r6v10 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler)
 binds: [B:29:0x019b, B:15:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r7v9 kotlinx.coroutines.flow.FlowCollector) = (r7v6 kotlinx.coroutines.flow.FlowCollector), (r7v12 kotlinx.coroutines.flow.FlowCollector) binds: [B:29:0x019b, B:15:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x0184 A[PHI: r2 r5 r6 r7 r8
  0x0184: PHI (r2v7 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec) = 
  (r2v4 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
  (r2v9 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
 binds: [B:24:0x0180, B:17:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r5v4 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec) = 
  (r5v1 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
  (r5v6 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$AssetOTASpec)
 binds: [B:24:0x0180, B:17:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r6v4 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler) = 
  (r6v1 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler)
  (r6v6 com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler)
 binds: [B:24:0x0180, B:17:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r7v6 kotlinx.coroutines.flow.FlowCollector) = (r7v3 kotlinx.coroutines.flow.FlowCollector), (r7v8 kotlinx.coroutines.flow.FlowCollector) binds: [B:24:0x0180, B:17:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r8v3 java.lang.Object) = (r8v2 java.lang.Object), (r8v9 java.lang.Object) binds: [B:24:0x0180, B:17:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:28:0x018a  */
        /* JADX WARN: Code duplicated, block: B:37:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:39:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:43:0x022b  */
        /* JADX WARN: Code duplicated, block: B:46:0x023b  */
        /* JADX WARN: Code duplicated, block: B:49:0x0270  */
        /* JADX WARN: Code duplicated, block: B:53:0x02a4  */
        /* JADX WARN: Code duplicated, block: B:77:0x033f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x02a4 -> B:11:0x007c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 866
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Flow<AssetOTAStage> start(AssetOTASpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return FlowKt.flow(new AnonymousClass1(spec, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object waitForAckOrExit(String str, Continuation<? super Unit> continuation) throws HawkeyeAGTAssetOTAException {
        C12321 c12321;
        if (continuation instanceof C12321) {
            c12321 = (C12321) continuation;
            int i = c12321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12321.label = i - Integer.MIN_VALUE;
            } else {
                c12321 = new C12321(continuation);
            }
        } else {
            c12321 = new C12321(continuation);
        }
        Object objWithTimeoutOrNull = c12321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1 hawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1 = new HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1(this, null);
            c12321.L$0 = str;
            c12321.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(3000L, hawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1, c12321);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c12321.L$0;
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        HawkeyeAGTDirectiveResponse hawkeyeAGTDirectiveResponse = (HawkeyeAGTDirectiveResponse) objWithTimeoutOrNull;
        StringBuilder sb = new StringBuilder();
        sb.append("Ack for ");
        sb.append(str);
        sb.append(" was: ");
        sb.append(hawkeyeAGTDirectiveResponse != null ? hawkeyeAGTDirectiveResponse.getClass().getCanonicalName() : null);
        LogInstrumentation.d("**AssetOTA**", sb.toString());
        boolean z = hawkeyeAGTDirectiveResponse instanceof HawkeyeAGTDirectiveResponse.Ack;
        LogInstrumentation.d("**AssetOTA**", "isAckResponse: " + z);
        if (z) {
            LogInstrumentation.d("**AssetOTA**", "ack success: " + ((HawkeyeAGTDirectiveResponse.Ack) hawkeyeAGTDirectiveResponse).getAck().getSuccess());
        }
        boolean z2 = z && !((HawkeyeAGTDirectiveResponse.Ack) hawkeyeAGTDirectiveResponse).getAck().getSuccess();
        if (!z || z2) {
            throw new HawkeyeAGTAssetOTAException("ACK for " + str + " may have not received or failed");
        }
        return Unit.INSTANCE;
    }
}
