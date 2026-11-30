package com.disney.wdpro.hawkeye.headless.agt.ota.asset;

import com.disney.wdpro.hawkeye.headless.agt.directive.i;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import dt.HawkeyeAGTAssetUpdateConfig;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.g;
import zm0.j;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c;", StringUtils.EMPTY, "Lym0/g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "alexaDirectiveResponsesChannel", "<init>", "(Lym0/g;)V", StringUtils.EMPTY, "operation", StringUtils.EMPTY, "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$a;", "spec", "Lzm0/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", "c", "(Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$a;)Lzm0/i;", "Lym0/g;", "b", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class c {

    @NotNull
    private final g<i> alexaDirectiveResponsesChannel;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$a;", StringUtils.EMPTY, StringUtils.EMPTY, "endpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecution", "Ldt/c;", "assetOTAContent", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;Ldt/c;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "b", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "Ldt/c;", "a", "()Ldt/c;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssetOTASpec {

        @NotNull
        private final HawkeyeAGTAssetUpdateConfig assetOTAContent;

        @NotNull
        private final com.disney.wdpro.hawkeye.headless.agt.directive.g directiveExecution;

        @NotNull
        private final String endpointId;

        public AssetOTASpec(@NotNull String str, @NotNull com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig) {
            Intrinsics.checkNotNullParameter(str, "endpointId");
            Intrinsics.checkNotNullParameter(gVar, "directiveExecution");
            Intrinsics.checkNotNullParameter(hawkeyeAGTAssetUpdateConfig, "assetOTAContent");
            this.endpointId = str;
            this.directiveExecution = gVar;
            this.assetOTAContent = hawkeyeAGTAssetUpdateConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeAGTAssetUpdateConfig getAssetOTAContent() {
            return this.assetOTAContent;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.disney.wdpro.hawkeye.headless.agt.directive.g getDirectiveExecution() {
            return this.directiveExecution;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getEndpointId() {
            return this.endpointId;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "AssetOTASpec(endpointId=" + this.endpointId + ", directiveExecution=" + this.directiveExecution + ", assetOTAContent=" + this.assetOTAContent + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", StringUtils.EMPTY, "<init>", "()V", "c", "d", "a", "b", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$d;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", StringUtils.EMPTY, "newVersion", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Done extends b {

            @NotNull
            private final String newVersion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Done(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "newVersion");
                this.newVersion = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getNewVersion() {
                return this.newVersion;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Done) && Intrinsics.areEqual(this.newVersion, ((Done) other).newVersion);
            }

            public int hashCode() {
                return this.newVersion.hashCode();
            }

            @NotNull
            public String toString() {
                return "Done(newVersion=" + this.newVersion + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$b$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0046c extends b {

            @NotNull
            public static final C0046c INSTANCE = new C0046c();

            private C0046c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$b$d, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", StringUtils.EMPTY, "progress", "<init>", "(I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Transmitting extends b {
            private final int progress;

            public Transmitting(int i) {
                super(null);
                this.progress = i;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getProgress() {
                return this.progress;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Transmitting) && this.progress == ((Transmitting) other).progress;
            }

            public int hashCode() {
                return Integer.hashCode(this.progress);
            }

            @NotNull
            public String toString() {
                return "Transmitting(progress=" + this.progress + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/j;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$start$1", f = "HawkeyeAssetOTAHandler.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10}, l = {40, 41, 51, 55, 57, 67, 70, 73, 74, 83, 84}, m = "invokeSuspend", n = {"$this$flow", "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "$this$forEachIndexed$iv", "item$iv", "asset", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-HawkeyeAssetOTAHandler$start$1$1$1", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "$this$forEachIndexed$iv", "item$iv", "asset", "result", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-HawkeyeAssetOTAHandler$start$1$1$1", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "$this$forEachIndexed$iv", "item$iv", "asset", "result", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-HawkeyeAssetOTAHandler$start$1$1$1", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "applyResult", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount", "$this$flow", "$this$invokeSuspend_u24lambda_u240", "beginAssetUpdateResult", "progress", "applyResult", "$i$a$-with-HawkeyeAssetOTAHandler$start$1$1", "assetsCount"}, s = {"L$0", "L$3", "I$0", "L$0", "L$3", "I$0", "L$0", "L$3", "L$4", "I$0", "L$0", "L$3", "L$4", "L$5", "I$0", "F$0", "L$0", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "F$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "F$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "F$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$3", "L$4", "L$5", "I$0", "F$0", "L$0", "L$3", "L$4", "L$5", "I$0", "F$0", "L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "F$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAssetOTAHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssetOTAHandler.kt\ncom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$start$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1878#2,3:105\n*S KotlinDebug\n*F\n+ 1 HawkeyeAssetOTAHandler.kt\ncom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAHandler$start$1\n*L\n56#1:105,3\n*E\n"})
    static final class C0047c extends SuspendLambda implements Function2<j<? super b>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AssetOTASpec $spec;
        float F$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0047c(AssetOTASpec assetOTASpec, c cVar, Continuation<? super C0047c> continuation) {
            super(2, continuation);
            this.$spec = assetOTASpec;
            this.this$0 = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0047c c0047c = new C0047c(this.$spec, this.this$0, continuation);
            c0047c.L$0 = obj;
            return c0047c;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x021f A[PHI: r3 r4 r5 r6 r7
  0x021f: PHI (r3v5 int) = (r3v3 int), (r3v6 int) binds: [B:24:0x021c, B:17:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r4v5 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a) = (r4v2 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a), (r4v7 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a) binds: [B:24:0x021c, B:17:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r5v6 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a) = (r5v3 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a), (r5v8 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c$a) binds: [B:24:0x021c, B:17:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r6v6 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c) = (r6v3 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c), (r6v9 com.disney.wdpro.hawkeye.headless.agt.ota.asset.c) binds: [B:24:0x021c, B:17:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x021f: PHI (r7v2 java.lang.Object) = (r7v1 java.lang.Object), (r7v6 java.lang.Object) binds: [B:24:0x021c, B:17:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:28:0x0225  */
        /* JADX WARN: Code duplicated, block: B:31:0x0241  */
        /* JADX WARN: Code duplicated, block: B:38:0x029e  */
        /* JADX WARN: Code duplicated, block: B:40:0x02a6  */
        /* JADX WARN: Code duplicated, block: B:44:0x030a  */
        /* JADX WARN: Code duplicated, block: B:47:0x031d  */
        /* JADX WARN: Code duplicated, block: B:50:0x0379  */
        /* JADX WARN: Code duplicated, block: B:54:0x03de  */
        /* JADX WARN: Code duplicated, block: B:78:0x04ec  */
        /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x03de -> B:55:0x03e8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 1296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.C0047c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(j<? super b> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler", f = "HawkeyeAssetOTAHandler.kt", i = {0}, l = {89}, m = "waitForAckOrExit", n = {"operation"}, s = {"L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.d(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler$waitForAckOrExit$ackDirectiveResponse$1", f = "HawkeyeAssetOTAHandler.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super i>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            g gVar = c.this.alexaDirectiveResponsesChannel;
            this.label = 1;
            Object objL = gVar.l(this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }

        public final Object invoke(p0 p0Var, Continuation<? super i> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(@NotNull g<i> gVar) {
        Intrinsics.checkNotNullParameter(gVar, "alexaDirectiveResponsesChannel");
        this.alexaDirectiveResponsesChannel = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, Continuation<? super Unit> continuation) throws a {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objE = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            e eVar = new e(null);
            dVar.L$0 = str;
            dVar.label = 1;
            objE = m3.e(3000L, eVar, dVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) dVar.L$0;
            ResultKt.throwOnFailure(objE);
        }
        i iVar = (i) objE;
        LogInstrumentation.d("**AssetOTA**", "Ack for " + str + " was: " + (iVar != null ? iVar.getClass().getCanonicalName() : null));
        boolean z = iVar instanceof i.Ack;
        StringBuilder sb = new StringBuilder();
        sb.append("isAckResponse: ");
        sb.append(z);
        LogInstrumentation.d("**AssetOTA**", sb.toString());
        if (z) {
            LogInstrumentation.d("**AssetOTA**", "ack success: " + ((i.Ack) iVar).getAck().getSuccess());
        }
        boolean z2 = z && !((i.Ack) iVar).getAck().getSuccess();
        if (z && !z2) {
            return Unit.INSTANCE;
        }
        throw new a("ACK for " + str + " may have not received or failed");
    }

    @NotNull
    public final zm0.i<b> c(@NotNull AssetOTASpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return k.K(new C0047c(spec, this, null));
    }
}
