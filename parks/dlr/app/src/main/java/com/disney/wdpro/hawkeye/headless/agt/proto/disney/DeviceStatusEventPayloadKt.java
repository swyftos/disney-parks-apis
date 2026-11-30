package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/DeviceStatusEventPayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeviceStatusEventPayloadKt {

    @NotNull
    public static final DeviceStatusEventPayloadKt INSTANCE = new DeviceStatusEventPayloadKt();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b8\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001OB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010*\u001a\u00020\u0010J\u0006\u0010.\u001a\u00020\u0010J\u0006\u00102\u001a\u00020\u0010J\u0006\u00106\u001a\u00020\u0010J\u0006\u0010:\u001a\u00020\u0010J\u0006\u0010>\u001a\u00020\u0010J\u0006\u0010B\u001a\u00020\u0010J\u0006\u0010F\u001a\u00020\u0010J\u0006\u0010J\u001a\u00020\u0010J\u0006\u0010N\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR$\u0010#\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR$\u0010'\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR$\u0010+\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001dR$\u0010/\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010\u0016R$\u00103\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010\u0014\"\u0004\b5\u0010\u0016R$\u00107\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0014\"\u0004\b9\u0010\u0016R$\u0010;\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010\u001dR$\u0010?\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR$\u0010C\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010\u001b\"\u0004\bE\u0010\u001dR$\u0010G\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010\u001b\"\u0004\bI\u0010\u001dR$\u0010K\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010\u001b\"\u0004\bM\u0010\u001d¨\u0006P"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/DeviceStatusEventPayloadKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "value", StringUtils.EMPTY, "assetVersion", "getAssetVersion", "()Ljava/lang/String;", "setAssetVersion", "(Ljava/lang/String;)V", "clearAssetVersion", StringUtils.EMPTY, StringUtils.EMPTY, "batPercentage", "getBatPercentage", "()I", "setBatPercentage", "(I)V", "clearBatPercentage", StringUtils.EMPTY, "batCharging", "getBatCharging", "()Z", "setBatCharging", "(Z)V", "clearBatCharging", "hapticsEnabled", "getHapticsEnabled", "setHapticsEnabled", "clearHapticsEnabled", "isInpark", "getIsInpark", "setIsInpark", "clearIsInpark", "needsTokens", "getNeedsTokens", "setNeedsTokens", "clearNeedsTokens", "inparkExpEnabled", "getInparkExpEnabled", "setInparkExpEnabled", "clearInparkExpEnabled", "msUntilTokensStale", "getMsUntilTokensStale", "setMsUntilTokensStale", "clearMsUntilTokensStale", "agtSdkVersion", "getAgtSdkVersion", "setAgtSdkVersion", "clearAgtSdkVersion", "appVersion", "getAppVersion", "setAppVersion", "clearAppVersion", "gestureAccessEnabled", "getGestureAccessEnabled", "setGestureAccessEnabled", "clearGestureAccessEnabled", "ledsDisabled", "getLedsDisabled", "setLedsDisabled", "clearLedsDisabled", "ledBrightnessReduced", "getLedBrightnessReduced", "setLedBrightnessReduced", "clearLedBrightnessReduced", "magicalMomentLedsEnabled", "getMagicalMomentLedsEnabled", "setMagicalMomentLedsEnabled", "clearMagicalMomentLedsEnabled", "magicalMomentHapticsEnabled", "getMagicalMomentHapticsEnabled", "setMagicalMomentHapticsEnabled", "clearMagicalMomentHapticsEnabled", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.DeviceStatusEventPayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/DeviceStatusEventPayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/DeviceStatusEventPayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.DeviceStatusEventPayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.DeviceStatusEventPayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.DeviceStatusEventPayload _build() throws v2 {
            Messages.DeviceStatusEventPayload deviceStatusEventPayloadM508build = this._builder.m508build();
            Intrinsics.checkNotNullExpressionValue(deviceStatusEventPayloadM508build, "build(...)");
            return deviceStatusEventPayloadM508build;
        }

        public final void clearAgtSdkVersion() {
            this._builder.clearAgtSdkVersion();
        }

        public final void clearAppVersion() {
            this._builder.clearAppVersion();
        }

        public final void clearAssetVersion() {
            this._builder.clearAssetVersion();
        }

        public final void clearBatCharging() {
            this._builder.clearBatCharging();
        }

        public final void clearBatPercentage() {
            this._builder.clearBatPercentage();
        }

        public final void clearGestureAccessEnabled() {
            this._builder.clearGestureAccessEnabled();
        }

        public final void clearHapticsEnabled() {
            this._builder.clearHapticsEnabled();
        }

        public final void clearInparkExpEnabled() {
            this._builder.clearInparkExpEnabled();
        }

        public final void clearIsInpark() {
            this._builder.clearIsInpark();
        }

        public final void clearLedBrightnessReduced() {
            this._builder.clearLedBrightnessReduced();
        }

        public final void clearLedsDisabled() {
            this._builder.clearLedsDisabled();
        }

        public final void clearMagicalMomentHapticsEnabled() {
            this._builder.clearMagicalMomentHapticsEnabled();
        }

        public final void clearMagicalMomentLedsEnabled() {
            this._builder.clearMagicalMomentLedsEnabled();
        }

        public final void clearMsUntilTokensStale() {
            this._builder.clearMsUntilTokensStale();
        }

        public final void clearNeedsTokens() {
            this._builder.clearNeedsTokens();
        }

        @JvmName(name = "getAgtSdkVersion")
        public final int getAgtSdkVersion() {
            return this._builder.getAgtSdkVersion();
        }

        @JvmName(name = "getAppVersion")
        public final int getAppVersion() {
            return this._builder.getAppVersion();
        }

        @JvmName(name = "getAssetVersion")
        @NotNull
        public final String getAssetVersion() {
            String assetVersion = this._builder.getAssetVersion();
            Intrinsics.checkNotNullExpressionValue(assetVersion, "getAssetVersion(...)");
            return assetVersion;
        }

        @JvmName(name = "getBatCharging")
        public final boolean getBatCharging() {
            return this._builder.getBatCharging();
        }

        @JvmName(name = "getBatPercentage")
        public final int getBatPercentage() {
            return this._builder.getBatPercentage();
        }

        @JvmName(name = "getGestureAccessEnabled")
        public final boolean getGestureAccessEnabled() {
            return this._builder.getGestureAccessEnabled();
        }

        @JvmName(name = "getHapticsEnabled")
        public final boolean getHapticsEnabled() {
            return this._builder.getHapticsEnabled();
        }

        @JvmName(name = "getInparkExpEnabled")
        public final boolean getInparkExpEnabled() {
            return this._builder.getInparkExpEnabled();
        }

        @JvmName(name = "getIsInpark")
        public final boolean getIsInpark() {
            return this._builder.getIsInpark();
        }

        @JvmName(name = "getLedBrightnessReduced")
        public final boolean getLedBrightnessReduced() {
            return this._builder.getLedBrightnessReduced();
        }

        @JvmName(name = "getLedsDisabled")
        public final boolean getLedsDisabled() {
            return this._builder.getLedsDisabled();
        }

        @JvmName(name = "getMagicalMomentHapticsEnabled")
        public final boolean getMagicalMomentHapticsEnabled() {
            return this._builder.getMagicalMomentHapticsEnabled();
        }

        @JvmName(name = "getMagicalMomentLedsEnabled")
        public final boolean getMagicalMomentLedsEnabled() {
            return this._builder.getMagicalMomentLedsEnabled();
        }

        @JvmName(name = "getMsUntilTokensStale")
        public final int getMsUntilTokensStale() {
            return this._builder.getMsUntilTokensStale();
        }

        @JvmName(name = "getNeedsTokens")
        public final boolean getNeedsTokens() {
            return this._builder.getNeedsTokens();
        }

        @JvmName(name = "setAgtSdkVersion")
        public final void setAgtSdkVersion(int i) {
            this._builder.setAgtSdkVersion(i);
        }

        @JvmName(name = "setAppVersion")
        public final void setAppVersion(int i) {
            this._builder.setAppVersion(i);
        }

        @JvmName(name = "setAssetVersion")
        public final void setAssetVersion(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setAssetVersion(str);
        }

        @JvmName(name = "setBatCharging")
        public final void setBatCharging(boolean z) {
            this._builder.setBatCharging(z);
        }

        @JvmName(name = "setBatPercentage")
        public final void setBatPercentage(int i) {
            this._builder.setBatPercentage(i);
        }

        @JvmName(name = "setGestureAccessEnabled")
        public final void setGestureAccessEnabled(boolean z) {
            this._builder.setGestureAccessEnabled(z);
        }

        @JvmName(name = "setHapticsEnabled")
        public final void setHapticsEnabled(boolean z) {
            this._builder.setHapticsEnabled(z);
        }

        @JvmName(name = "setInparkExpEnabled")
        public final void setInparkExpEnabled(boolean z) {
            this._builder.setInparkExpEnabled(z);
        }

        @JvmName(name = "setIsInpark")
        public final void setIsInpark(boolean z) {
            this._builder.setIsInpark(z);
        }

        @JvmName(name = "setLedBrightnessReduced")
        public final void setLedBrightnessReduced(boolean z) {
            this._builder.setLedBrightnessReduced(z);
        }

        @JvmName(name = "setLedsDisabled")
        public final void setLedsDisabled(boolean z) {
            this._builder.setLedsDisabled(z);
        }

        @JvmName(name = "setMagicalMomentHapticsEnabled")
        public final void setMagicalMomentHapticsEnabled(boolean z) {
            this._builder.setMagicalMomentHapticsEnabled(z);
        }

        @JvmName(name = "setMagicalMomentLedsEnabled")
        public final void setMagicalMomentLedsEnabled(boolean z) {
            this._builder.setMagicalMomentLedsEnabled(z);
        }

        @JvmName(name = "setMsUntilTokensStale")
        public final void setMsUntilTokensStale(int i) {
            this._builder.setMsUntilTokensStale(i);
        }

        @JvmName(name = "setNeedsTokens")
        public final void setNeedsTokens(boolean z) {
            this._builder.setNeedsTokens(z);
        }

        private Dsl(Messages.DeviceStatusEventPayload.Builder builder) {
            this._builder = builder;
        }
    }

    private DeviceStatusEventPayloadKt() {
    }
}
