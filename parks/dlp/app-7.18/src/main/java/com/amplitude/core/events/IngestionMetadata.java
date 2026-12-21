package com.amplitude.core.events;

import com.amplitude.common.jvm.ConsoleLogger;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\t\u001a\u00020\u0000J\r\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amplitude/core/events/IngestionMetadata;", "", "sourceName", "", "sourceVersion", "(Ljava/lang/String;Ljava/lang/String;)V", "getSourceName", "()Ljava/lang/String;", "getSourceVersion", "clone", "toJSONObject", "Lorg/json/JSONObject;", "toJSONObject$core", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class IngestionMetadata {

    @NotNull
    public static final String AMP_INGESTION_METADATA_SOURCE_NAME = "source_name";

    @NotNull
    public static final String AMP_INGESTION_METADATA_SOURCE_VERSION = "source_version";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String sourceName;
    private final String sourceVersion;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public IngestionMetadata() {
        String str = null;
        this(str, str, 3, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public IngestionMetadata(@Nullable String str) {
        String str2 = null;
        this(str, str2, 2, str2);
    }

    @JvmOverloads
    public IngestionMetadata(@Nullable String str, @Nullable String str2) {
        this.sourceName = str;
        this.sourceVersion = str2;
    }

    public /* synthetic */ IngestionMetadata(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    @Nullable
    public final String getSourceName() {
        return this.sourceName;
    }

    @Nullable
    public final String getSourceVersion() {
        return this.sourceVersion;
    }

    @NotNull
    public final JSONObject toJSONObject$core() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.sourceName;
            if (str != null && str.length() != 0) {
                jSONObject.put(AMP_INGESTION_METADATA_SOURCE_NAME, this.sourceName);
            }
            String str2 = this.sourceVersion;
            if (str2 != null && str2.length() != 0) {
                jSONObject.put(AMP_INGESTION_METADATA_SOURCE_VERSION, this.sourceVersion);
            }
        } catch (JSONException unused) {
            ConsoleLogger.INSTANCE.getLogger().error("JSON Serialization of ingestion metadata object failed");
        }
        return jSONObject;
    }

    @NotNull
    public final IngestionMetadata clone() {
        return new IngestionMetadata(this.sourceName, this.sourceVersion);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amplitude/core/events/IngestionMetadata$Companion;", "", "()V", "AMP_INGESTION_METADATA_SOURCE_NAME", "", "AMP_INGESTION_METADATA_SOURCE_VERSION", "fromJSONObject", "Lcom/amplitude/core/events/IngestionMetadata;", "jsonObject", "Lorg/json/JSONObject;", "fromJSONObject$core", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final IngestionMetadata fromJSONObject$core(@NotNull JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            return new IngestionMetadata(jsonObject.optString(IngestionMetadata.AMP_INGESTION_METADATA_SOURCE_NAME, null), jsonObject.optString(IngestionMetadata.AMP_INGESTION_METADATA_SOURCE_VERSION, null));
        }
    }
}
