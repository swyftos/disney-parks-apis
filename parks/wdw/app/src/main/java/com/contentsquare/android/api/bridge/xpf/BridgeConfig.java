package com.contentsquare.android.api.bridge.xpf;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.config.model.JsonConfig$FeatureFlag$$serializer;
import com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRules$$serializer;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0081\b\u0018\u0000 62\u00020\u0001:\u00027\"B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBY\b\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J(\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016HÇ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b\u0003\u0010$R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010#\u0012\u0004\b'\u0010&\u001a\u0004\b\u0004\u0010$R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010&\u001a\u0004\b*\u0010\u001cR&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010&\u001a\u0004\b.\u0010/R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010&\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "isCrashReporterEnabled", "isApiErrorsEnabled", ResidentOffersDataFactory.EMPTY_STRING, "tagId", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", "featureFlags", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "maskingRules", "<init>", "(ZZLjava/lang/String;Ljava/util/List;Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZZLjava/lang/String;Ljava/util/List;Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "isCrashReporterEnabled$annotations", "()V", "isApiErrorsEnabled$annotations", "c", "Ljava/lang/String;", "getTagId", "getTagId$annotations", "d", "Ljava/util/List;", "getFeatureFlags", "()Ljava/util/List;", "getFeatureFlags$annotations", "e", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "getMaskingRules", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "getMaskingRules$annotations", "Companion", "$serializer", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final /* data */ class BridgeConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final KSerializer<Object>[] f = {null, null, null, new ArrayListSerializer<>(JsonConfig$FeatureFlag$$serializer.INSTANCE), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isCrashReporterEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isApiErrorsEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String tagId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<JsonConfig.FeatureFlag> featureFlags;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final JsonConfig.MaskingRules maskingRules;

    /* JADX INFO: renamed from: com.contentsquare.android.api.bridge.xpf.BridgeConfig$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<BridgeConfig> serializer() {
            return BridgeConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
    public /* synthetic */ BridgeConfig(int i, @SerialName("crash_reporter_enabled") boolean z, @SerialName("api_errors_enabled") boolean z2, @SerialName("tag_id") String str, @SerialName("feature_flags") List list, @SerialName("masking_rules") JsonConfig.MaskingRules maskingRules, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, BridgeConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.isCrashReporterEnabled = z;
        this.isApiErrorsEnabled = z2;
        this.tagId = str;
        this.featureFlags = list;
        this.maskingRules = maskingRules;
    }

    @JvmStatic
    public static final /* synthetic */ void b(BridgeConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        SerializationStrategy[] serializationStrategyArr = f;
        output.encodeBooleanElement(serialDesc, 0, self.isCrashReporterEnabled);
        output.encodeBooleanElement(serialDesc, 1, self.isApiErrorsEnabled);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.tagId);
        output.encodeSerializableElement(serialDesc, 3, serializationStrategyArr[3], self.featureFlags);
        output.encodeNullableSerializableElement(serialDesc, 4, JsonConfig$MaskingRules$$serializer.INSTANCE, self.maskingRules);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BridgeConfig)) {
            return false;
        }
        BridgeConfig bridgeConfig = (BridgeConfig) other;
        return this.isCrashReporterEnabled == bridgeConfig.isCrashReporterEnabled && this.isApiErrorsEnabled == bridgeConfig.isApiErrorsEnabled && Intrinsics.areEqual(this.tagId, bridgeConfig.tagId) && Intrinsics.areEqual(this.featureFlags, bridgeConfig.featureFlags) && Intrinsics.areEqual(this.maskingRules, bridgeConfig.maskingRules);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    public int hashCode() {
        boolean z = this.isCrashReporterEnabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isApiErrorsEnabled;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        String str = this.tagId;
        int iHashCode = (this.featureFlags.hashCode() + ((i2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        JsonConfig.MaskingRules maskingRules = this.maskingRules;
        return iHashCode + (maskingRules != null ? maskingRules.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BridgeConfig(isCrashReporterEnabled=" + this.isCrashReporterEnabled + ", isApiErrorsEnabled=" + this.isApiErrorsEnabled + ", tagId=" + this.tagId + ", featureFlags=" + this.featureFlags + ", maskingRules=" + this.maskingRules + ')';
    }

    public BridgeConfig(boolean z, boolean z2, @Nullable String str, @NotNull List<JsonConfig.FeatureFlag> list, @Nullable JsonConfig.MaskingRules maskingRules) {
        Intrinsics.checkNotNullParameter(list, "featureFlags");
        this.isCrashReporterEnabled = z;
        this.isApiErrorsEnabled = z2;
        this.tagId = str;
        this.featureFlags = list;
        this.maskingRules = maskingRules;
    }
}
