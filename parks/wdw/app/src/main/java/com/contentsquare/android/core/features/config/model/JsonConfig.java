package com.contentsquare.android.core.features.config.model;

import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import cj.c;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\u0018\u0000 \u00022\u00020\u0001:\u0015\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig;", ResidentOffersDataFactory.EMPTY_STRING, "a", "ApiErrors", "ApiErrorsV2", "ClientMode", "c", "FeatureFlag", "InAppConfig", "MaskingRules", "MaskingRulesFullMasking", "MaskingRulesImageMasking", "MaskingRulesTextMaskedPatterns", "MaskingRulesTextMasking", "MaskingRulesTextMaskingMaskOnly", "ProjectConfiguration", "ProjectConfigurations", "RootConfig", "SessionReplay", "StaticResourceManager", "Survey", "SurveyTargeting", "VoiceOfCustomer", "WebView", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class JsonConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<c> b = LazyKt.lazy(b.l);

    @NotNull
    private static final Json c = JsonKt.Json$default((Json) null, a.l, 1, (Object) null);

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 32\u00020\u0001:\u00024!BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fBg\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0001\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J(\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015HÇ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010\"\u0012\u0004\b(\u0010&\u001a\u0004\b'\u0010$R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010\"\u0012\u0004\b*\u0010&\u001a\u0004\b)\u0010$R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\"\u0012\u0004\b,\u0010&\u001a\u0004\b+\u0010$R&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010-\u0012\u0004\b0\u0010&\u001a\u0004\b.\u0010/R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010-\u0012\u0004\b2\u0010&\u001a\u0004\b1\u0010/¨\u00065"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "collectStandardHeaders", "collectQueryParams", "collectRequestBody", "collectResponseBody", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "validUrls", "validCustomHeaders", "<init>", "(ZZZZLjava/util/List;Ljava/util/List;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZZZZLjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "e", "()Z", "getCollectStandardHeaders$annotations", "()V", "b", "getCollectQueryParams$annotations", "c", "getCollectRequestBody$annotations", "d", "getCollectResponseBody$annotations", "Ljava/util/List;", "g", "()Ljava/util/List;", "getValidUrls$annotations", "f", "getValidCustomHeaders$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ApiErrors {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] g;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean collectStandardHeaders;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean collectQueryParams;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean collectRequestBody;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final boolean collectResponseBody;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final List<String> validUrls;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private final List<String> validCustomHeaders;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ApiErrors$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<ApiErrors> serializer() {
                return JsonConfig$ApiErrors$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        static {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            g = new KSerializer[]{null, null, null, null, new ArrayListSerializer<>(stringSerializer), new ArrayListSerializer<>(stringSerializer)};
        }

        public ApiErrors() {
            this(false, false, false, false, (List) null, (List) null, 63, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void h(ApiErrors self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = g;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.collectStandardHeaders) {
                output.encodeBooleanElement(serialDesc, 0, self.collectStandardHeaders);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.collectQueryParams) {
                output.encodeBooleanElement(serialDesc, 1, self.collectQueryParams);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.collectRequestBody) {
                output.encodeBooleanElement(serialDesc, 2, self.collectRequestBody);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.collectResponseBody) {
                output.encodeBooleanElement(serialDesc, 3, self.collectResponseBody);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.validUrls, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 4, serializationStrategyArr[4], self.validUrls);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.validCustomHeaders, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 5, serializationStrategyArr[5], self.validCustomHeaders);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCollectQueryParams() {
            return this.collectQueryParams;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getCollectRequestBody() {
            return this.collectRequestBody;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getCollectResponseBody() {
            return this.collectResponseBody;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getCollectStandardHeaders() {
            return this.collectStandardHeaders;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApiErrors)) {
                return false;
            }
            ApiErrors apiErrors = (ApiErrors) other;
            return this.collectStandardHeaders == apiErrors.collectStandardHeaders && this.collectQueryParams == apiErrors.collectQueryParams && this.collectRequestBody == apiErrors.collectRequestBody && this.collectResponseBody == apiErrors.collectResponseBody && Intrinsics.areEqual(this.validUrls, apiErrors.validUrls) && Intrinsics.areEqual(this.validCustomHeaders, apiErrors.validCustomHeaders);
        }

        @NotNull
        public final List<String> f() {
            return this.validCustomHeaders;
        }

        @NotNull
        public final List<String> g() {
            return this.validUrls;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8 */
        public int hashCode() {
            boolean z = this.collectStandardHeaders;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.collectQueryParams;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i2 = (i + r2) * 31;
            boolean z3 = this.collectRequestBody;
            ?? r3 = z3;
            if (z3) {
                r3 = 1;
            }
            int i3 = (i2 + r3) * 31;
            boolean z4 = this.collectResponseBody;
            return this.validCustomHeaders.hashCode() + ((this.validUrls.hashCode() + ((i3 + (z4 ? 1 : z4)) * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "ApiErrors(collectStandardHeaders=" + this.collectStandardHeaders + ", collectQueryParams=" + this.collectQueryParams + ", collectRequestBody=" + this.collectRequestBody + ", collectResponseBody=" + this.collectResponseBody + ", validUrls=" + this.validUrls + ", validCustomHeaders=" + this.validCustomHeaders + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ ApiErrors(int i, @SerialName("collect_standard_headers") boolean z, @SerialName("collect_query_params") boolean z2, @SerialName("collect_request_body") boolean z3, @SerialName("collect_response_body") boolean z4, @SerialName("valid_urls") List list, @SerialName("valid_custom_headers") List list2, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.collectStandardHeaders = false;
            } else {
                this.collectStandardHeaders = z;
            }
            if ((i & 2) == 0) {
                this.collectQueryParams = false;
            } else {
                this.collectQueryParams = z2;
            }
            if ((i & 4) == 0) {
                this.collectRequestBody = false;
            } else {
                this.collectRequestBody = z3;
            }
            if ((i & 8) == 0) {
                this.collectResponseBody = false;
            } else {
                this.collectResponseBody = z4;
            }
            if ((i & 16) == 0) {
                this.validUrls = CollectionsKt.emptyList();
            } else {
                this.validUrls = list;
            }
            if ((i & 32) == 0) {
                this.validCustomHeaders = CollectionsKt.emptyList();
            } else {
                this.validCustomHeaders = list2;
            }
        }

        public ApiErrors(boolean z, boolean z2, boolean z3, boolean z4, List<String> list, List<String> list2) {
            Intrinsics.checkNotNullParameter(list, "validUrls");
            Intrinsics.checkNotNullParameter(list2, "validCustomHeaders");
            this.collectStandardHeaders = z;
            this.collectQueryParams = z2;
            this.collectRequestBody = z3;
            this.collectResponseBody = z4;
            this.validUrls = list;
            this.validCustomHeaders = list2;
        }

        public /* synthetic */ ApiErrors(boolean z, boolean z2, boolean z3, boolean z4, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0005)*+\u001e,B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB7\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011HÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010$\u0012\u0004\b'\u0010#\u001a\u0004\b%\u0010&¨\u0006-"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "collectStandardHeaders", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;", "collectionRules", "<init>", "(ZLjava/util/List;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "getCollectStandardHeaders$annotations", "()V", "Ljava/util/List;", "c", "()Ljava/util/List;", "getCollectionRules$annotations", "Companion", "$serializer", "BodyAttributePath", "CollectionRule", "CustomHeader", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ApiErrorsV2 {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] c = {null, new ArrayListSerializer<>(JsonConfig$ApiErrorsV2$CollectionRule$$serializer.INSTANCE)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean collectStandardHeaders;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<CollectionRule> collectionRules;

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%\u001dB?\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011HÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010\u0017¨\u0006&"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "seen1", ResidentOffersDataFactory.EMPTY_STRING, "path", ResidentOffersDataFactory.EMPTY_STRING, "encrypted", "primary", "type", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;ZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "c", "d", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Serializable
        public static final /* data */ class BodyAttributePath {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final String path;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final boolean encrypted;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final boolean primary;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            private final String type;

            /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ApiErrorsV2$BodyAttributePath$a, reason: from kotlin metadata */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final KSerializer<BodyAttributePath> serializer() {
                    return JsonConfig$ApiErrorsV2$BodyAttributePath$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
            public /* synthetic */ BodyAttributePath(int i, String str, boolean z, boolean z2, String str2, SerializationConstructorMarker serializationConstructorMarker) {
                if (15 != (i & 15)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 15, JsonConfig$ApiErrorsV2$BodyAttributePath$$serializer.INSTANCE.getDescriptor());
                }
                this.path = str;
                this.encrypted = z;
                this.primary = z2;
                this.type = str2;
            }

            @JvmStatic
            public static final /* synthetic */ void e(BodyAttributePath self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.path);
                output.encodeBooleanElement(serialDesc, 1, self.encrypted);
                output.encodeBooleanElement(serialDesc, 2, self.primary);
                output.encodeStringElement(serialDesc, 3, self.type);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getEncrypted() {
                return this.encrypted;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getPath() {
                return this.path;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getPrimary() {
                return this.primary;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getType() {
                return this.type;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BodyAttributePath)) {
                    return false;
                }
                BodyAttributePath bodyAttributePath = (BodyAttributePath) other;
                return Intrinsics.areEqual(this.path, bodyAttributePath.path) && this.encrypted == bodyAttributePath.encrypted && this.primary == bodyAttributePath.primary && Intrinsics.areEqual(this.type, bodyAttributePath.type);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [int] */
            /* JADX WARN: Type inference failed for: r0v5, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [int] */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [int] */
            /* JADX WARN: Type inference failed for: r2v2 */
            public int hashCode() {
                int iHashCode = this.path.hashCode() * 31;
                boolean z = this.encrypted;
                ?? r1 = z;
                if (z) {
                    r1 = 1;
                }
                int i = (iHashCode + r1) * 31;
                boolean z2 = this.primary;
                return this.type.hashCode() + ((i + (z2 ? 1 : z2)) * 31);
            }

            @NotNull
            public String toString() {
                return "BodyAttributePath(path=" + this.path + ", encrypted=" + this.encrypted + ", primary=" + this.primary + ", type=" + this.type + ')';
            }
        }

        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002>%Bi\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011B\u007f\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0010\u0010\u0015J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019HÇ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010&\u0012\u0004\b/\u0010-\u001a\u0004\b.\u0010\u001fR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b3\u0010-\u001a\u0004\b0\u00102R \u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00101\u0012\u0004\b5\u0010-\u001a\u0004\b4\u00102R \u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00101\u0012\u0004\b7\u0010-\u001a\u0004\b6\u00102R&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b;\u0010-\u001a\u0004\b(\u0010:R&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u00109\u0012\u0004\b<\u0010-\u001a\u0004\b8\u0010:¨\u0006?"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "url", ResidentOffersDataFactory.EMPTY_STRING, "statusCode", "bodyContent", ResidentOffersDataFactory.EMPTY_STRING, "collectQueryParams", "collectRequestBody", "collectResponseBody", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$BodyAttributePath;", "bodyAttributePaths", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;", "customHeaders", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZZLjava/util/List;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZZLjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "i", "b", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "getStatusCode$annotations", "()V", "c", "getBodyContent$annotations", "d", "Z", "()Z", "getCollectQueryParams$annotations", "e", "getCollectRequestBody$annotations", "f", "getCollectResponseBody$annotations", "g", "Ljava/util/List;", "()Ljava/util/List;", "getBodyAttributePaths$annotations", "getCustomHeaders$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Serializable
        public static final /* data */ class CollectionRule {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @JvmField
            @NotNull
            private static final KSerializer<Object>[] i = {null, null, null, null, null, null, new ArrayListSerializer<>(JsonConfig$ApiErrorsV2$BodyAttributePath$$serializer.INSTANCE), new ArrayListSerializer<>(JsonConfig$ApiErrorsV2$CustomHeader$$serializer.INSTANCE)};

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @Nullable
            private final String url;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @Nullable
            private final Integer statusCode;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            private final String bodyContent;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final boolean collectQueryParams;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            private final boolean collectRequestBody;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            private final boolean collectResponseBody;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @NotNull
            private final List<BodyAttributePath> bodyAttributePaths;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @NotNull
            private final List<CustomHeader> customHeaders;

            /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ApiErrorsV2$CollectionRule$a, reason: from kotlin metadata */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CollectionRule;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final KSerializer<CollectionRule> serializer() {
                    return JsonConfig$ApiErrorsV2$CollectionRule$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public CollectionRule() {
                this((String) null, (Integer) null, (String) null, false, false, false, (List) null, (List) null, ApduCommand.APDU_DATA_MAX_LENGTH, (DefaultConstructorMarker) null);
            }

            @JvmStatic
            public static final /* synthetic */ void j(CollectionRule self, CompositeEncoder output, SerialDescriptor serialDesc) {
                SerializationStrategy[] serializationStrategyArr = i;
                if (output.shouldEncodeElementDefault(serialDesc, 0) || self.url != null) {
                    output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.url);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 1) || self.statusCode != null) {
                    output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.statusCode);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 2) || self.bodyContent != null) {
                    output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.bodyContent);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 3) || self.collectQueryParams) {
                    output.encodeBooleanElement(serialDesc, 3, self.collectQueryParams);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 4) || self.collectRequestBody) {
                    output.encodeBooleanElement(serialDesc, 4, self.collectRequestBody);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 5) || self.collectResponseBody) {
                    output.encodeBooleanElement(serialDesc, 5, self.collectResponseBody);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.bodyAttributePaths, CollectionsKt.emptyList())) {
                    output.encodeSerializableElement(serialDesc, 6, serializationStrategyArr[6], self.bodyAttributePaths);
                }
                if (!output.shouldEncodeElementDefault(serialDesc, 7) && Intrinsics.areEqual(self.customHeaders, CollectionsKt.emptyList())) {
                    return;
                }
                output.encodeSerializableElement(serialDesc, 7, serializationStrategyArr[7], self.customHeaders);
            }

            @NotNull
            public final List<BodyAttributePath> b() {
                return this.bodyAttributePaths;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getBodyContent() {
                return this.bodyContent;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getCollectQueryParams() {
                return this.collectQueryParams;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getCollectRequestBody() {
                return this.collectRequestBody;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CollectionRule)) {
                    return false;
                }
                CollectionRule collectionRule = (CollectionRule) other;
                return Intrinsics.areEqual(this.url, collectionRule.url) && Intrinsics.areEqual(this.statusCode, collectionRule.statusCode) && Intrinsics.areEqual(this.bodyContent, collectionRule.bodyContent) && this.collectQueryParams == collectionRule.collectQueryParams && this.collectRequestBody == collectionRule.collectRequestBody && this.collectResponseBody == collectionRule.collectResponseBody && Intrinsics.areEqual(this.bodyAttributePaths, collectionRule.bodyAttributePaths) && Intrinsics.areEqual(this.customHeaders, collectionRule.customHeaders);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getCollectResponseBody() {
                return this.collectResponseBody;
            }

            @NotNull
            public final List<CustomHeader> g() {
                return this.customHeaders;
            }

            @Nullable
            /* JADX INFO: renamed from: h, reason: from getter */
            public final Integer getStatusCode() {
                return this.statusCode;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [int] */
            /* JADX WARN: Type inference failed for: r0v12, types: [int] */
            /* JADX WARN: Type inference failed for: r0v8, types: [int] */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v3, types: [int] */
            /* JADX WARN: Type inference failed for: r1v5, types: [int] */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v5, types: [int] */
            /* JADX WARN: Type inference failed for: r2v6 */
            public int hashCode() {
                String str = this.url;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Integer num = this.statusCode;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                String str2 = this.bodyContent;
                int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
                boolean z = this.collectQueryParams;
                ?? r1 = z;
                if (z) {
                    r1 = 1;
                }
                int i2 = (iHashCode3 + r1) * 31;
                boolean z2 = this.collectRequestBody;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int i3 = (i2 + r2) * 31;
                boolean z3 = this.collectResponseBody;
                return this.customHeaders.hashCode() + ((this.bodyAttributePaths.hashCode() + ((i3 + (z3 ? 1 : z3)) * 31)) * 31);
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public String toString() {
                return "CollectionRule(url=" + this.url + ", statusCode=" + this.statusCode + ", bodyContent=" + this.bodyContent + ", collectQueryParams=" + this.collectQueryParams + ", collectRequestBody=" + this.collectRequestBody + ", collectResponseBody=" + this.collectResponseBody + ", bodyAttributePaths=" + this.bodyAttributePaths + ", customHeaders=" + this.customHeaders + ')';
            }

            @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
            public /* synthetic */ CollectionRule(int i2, String str, @SerialName("status_code") Integer num, @SerialName("body_content") String str2, @SerialName("collect_query_params") boolean z, @SerialName("collect_request_body") boolean z2, @SerialName("collect_response_body") boolean z3, @SerialName("body_attribute_paths") List list, @SerialName("custom_headers") List list2, SerializationConstructorMarker serializationConstructorMarker) {
                if ((i2 & 1) == 0) {
                    this.url = null;
                } else {
                    this.url = str;
                }
                if ((i2 & 2) == 0) {
                    this.statusCode = null;
                } else {
                    this.statusCode = num;
                }
                if ((i2 & 4) == 0) {
                    this.bodyContent = null;
                } else {
                    this.bodyContent = str2;
                }
                if ((i2 & 8) == 0) {
                    this.collectQueryParams = false;
                } else {
                    this.collectQueryParams = z;
                }
                if ((i2 & 16) == 0) {
                    this.collectRequestBody = false;
                } else {
                    this.collectRequestBody = z2;
                }
                if ((i2 & 32) == 0) {
                    this.collectResponseBody = false;
                } else {
                    this.collectResponseBody = z3;
                }
                if ((i2 & 64) == 0) {
                    this.bodyAttributePaths = CollectionsKt.emptyList();
                } else {
                    this.bodyAttributePaths = list;
                }
                if ((i2 & 128) == 0) {
                    this.customHeaders = CollectionsKt.emptyList();
                } else {
                    this.customHeaders = list2;
                }
            }

            public CollectionRule(String str, Integer num, String str2, boolean z, boolean z2, boolean z3, List<BodyAttributePath> list, List<CustomHeader> list2) {
                Intrinsics.checkNotNullParameter(list, "bodyAttributePaths");
                Intrinsics.checkNotNullParameter(list2, "customHeaders");
                this.url = str;
                this.statusCode = num;
                this.bodyContent = str2;
                this.collectQueryParams = z;
                this.collectRequestBody = z2;
                this.collectResponseBody = z3;
                this.bodyAttributePaths = list;
                this.customHeaders = list2;
            }

            public /* synthetic */ CollectionRule(String str, Integer num, String str2, boolean z, boolean z2, boolean z3, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list2);
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%\u001cB9\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u0016¨\u0006&"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "seen1", ResidentOffersDataFactory.EMPTY_STRING, "headerName", ResidentOffersDataFactory.EMPTY_STRING, "encrypted", "type", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getHeaderName$annotations", "()V", "Z", "()Z", "c", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Serializable
        public static final /* data */ class CustomHeader {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final String headerName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final boolean encrypted;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            private final String type;

            /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ApiErrorsV2$CustomHeader$a, reason: from kotlin metadata */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$CustomHeader;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final KSerializer<CustomHeader> serializer() {
                    return JsonConfig$ApiErrorsV2$CustomHeader$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
            public /* synthetic */ CustomHeader(int i, @SerialName("header_name") String str, boolean z, String str2, SerializationConstructorMarker serializationConstructorMarker) {
                if (7 != (i & 7)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 7, JsonConfig$ApiErrorsV2$CustomHeader$$serializer.INSTANCE.getDescriptor());
                }
                this.headerName = str;
                this.encrypted = z;
                this.type = str2;
            }

            @JvmStatic
            public static final /* synthetic */ void d(CustomHeader self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.headerName);
                output.encodeBooleanElement(serialDesc, 1, self.encrypted);
                output.encodeStringElement(serialDesc, 2, self.type);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getEncrypted() {
                return this.encrypted;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getHeaderName() {
                return this.headerName;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getType() {
                return this.type;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomHeader)) {
                    return false;
                }
                CustomHeader customHeader = (CustomHeader) other;
                return Intrinsics.areEqual(this.headerName, customHeader.headerName) && this.encrypted == customHeader.encrypted && Intrinsics.areEqual(this.type, customHeader.type);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [int] */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3 */
            public int hashCode() {
                int iHashCode = this.headerName.hashCode() * 31;
                boolean z = this.encrypted;
                ?? r1 = z;
                if (z) {
                    r1 = 1;
                }
                return this.type.hashCode() + ((iHashCode + r1) * 31);
            }

            @NotNull
            public String toString() {
                return "CustomHeader(headerName=" + this.headerName + ", encrypted=" + this.encrypted + ", type=" + this.type + ')';
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ApiErrorsV2$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<ApiErrorsV2> serializer() {
                return JsonConfig$ApiErrorsV2$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ApiErrorsV2() {
            List list = null;
            this(false, list, 3, (DefaultConstructorMarker) list);
        }

        @JvmStatic
        public static final /* synthetic */ void d(ApiErrorsV2 self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = c;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.collectStandardHeaders) {
                output.encodeBooleanElement(serialDesc, 0, self.collectStandardHeaders);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.collectionRules, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.collectionRules);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCollectStandardHeaders() {
            return this.collectStandardHeaders;
        }

        @NotNull
        public final List<CollectionRule> c() {
            return this.collectionRules;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApiErrorsV2)) {
                return false;
            }
            ApiErrorsV2 apiErrorsV2 = (ApiErrorsV2) other;
            return this.collectStandardHeaders == apiErrorsV2.collectStandardHeaders && Intrinsics.areEqual(this.collectionRules, apiErrorsV2.collectionRules);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public int hashCode() {
            boolean z = this.collectStandardHeaders;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return this.collectionRules.hashCode() + (r0 * 31);
        }

        @NotNull
        public String toString() {
            return "ApiErrorsV2(collectStandardHeaders=" + this.collectStandardHeaders + ", collectionRules=" + this.collectionRules + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ ApiErrorsV2(int i, @SerialName("collect_standard_headers") boolean z, @SerialName("collection_rules") List list, SerializationConstructorMarker serializationConstructorMarker) {
            this.collectStandardHeaders = (i & 1) == 0 ? false : z;
            if ((i & 2) == 0) {
                this.collectionRules = CollectionsKt.emptyList();
            } else {
                this.collectionRules = list;
            }
        }

        public ApiErrorsV2(boolean z, List<CollectionRule> list) {
            Intrinsics.checkNotNullParameter(list, "collectionRules");
            this.collectStandardHeaders = z;
            this.collectionRules = list;
        }

        public /* synthetic */ ApiErrorsV2(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010 \u0012\u0004\b!\u0010\"\u001a\u0004\b\u001c\u0010\u0016¨\u0006%"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "snapshot", ResidentOffersDataFactory.EMPTY_STRING, "snapshotEndpoint", "<init>", "(ZLjava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getSnapshot", "()Z", "Ljava/lang/String;", "getSnapshotEndpoint$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ClientMode {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean snapshot;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String snapshotEndpoint;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ClientMode$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<ClientMode> serializer() {
                return JsonConfig$ClientMode$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ ClientMode(int i, boolean z, @SerialName("snapshot_endpoint") String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, JsonConfig$ClientMode$$serializer.INSTANCE.getDescriptor());
            }
            this.snapshot = z;
            this.snapshotEndpoint = str;
        }

        @JvmStatic
        public static final /* synthetic */ void b(ClientMode self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeBooleanElement(serialDesc, 0, self.snapshot);
            output.encodeStringElement(serialDesc, 1, self.snapshotEndpoint);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSnapshotEndpoint() {
            return this.snapshotEndpoint;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientMode)) {
                return false;
            }
            ClientMode clientMode = (ClientMode) other;
            return this.snapshot == clientMode.snapshot && Intrinsics.areEqual(this.snapshotEndpoint, clientMode.snapshotEndpoint);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public int hashCode() {
            boolean z = this.snapshot;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return this.snapshotEndpoint.hashCode() + (r0 * 31);
        }

        @NotNull
        public String toString() {
            return "ClientMode(snapshot=" + this.snapshot + ", snapshotEndpoint=" + this.snapshotEndpoint + ')';
        }

        public ClientMode(boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, "snapshotEndpoint");
            this.snapshot = z;
            this.snapshotEndpoint = str;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%\u001cB9\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001c\u0010#¨\u0006&"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "seen1", ResidentOffersDataFactory.EMPTY_STRING, "name", "minVersion", ResidentOffersDataFactory.EMPTY_STRING, "enabled", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "getMinVersion$annotations", "()V", "Z", "()Z", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class FeatureFlag {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String minVersion;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean enabled;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$FeatureFlag$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<FeatureFlag> serializer() {
                return JsonConfig$FeatureFlag$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ FeatureFlag(int i, String str, @SerialName("min_version") String str2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, JsonConfig$FeatureFlag$$serializer.INSTANCE.getDescriptor());
            }
            this.name = str;
            this.minVersion = str2;
            this.enabled = z;
        }

        @JvmStatic
        public static final /* synthetic */ void d(FeatureFlag self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.name);
            output.encodeStringElement(serialDesc, 1, self.minVersion);
            output.encodeBooleanElement(serialDesc, 2, self.enabled);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMinVersion() {
            return this.minVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeatureFlag)) {
                return false;
            }
            FeatureFlag featureFlag = (FeatureFlag) other;
            return Intrinsics.areEqual(this.name, featureFlag.name) && Intrinsics.areEqual(this.minVersion, featureFlag.minVersion) && this.enabled == featureFlag.enabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public int hashCode() {
            int iHashCode = (this.minVersion.hashCode() + (this.name.hashCode() * 31)) * 31;
            boolean z = this.enabled;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        @NotNull
        public String toString() {
            return "FeatureFlag(name=" + this.name + ", minVersion=" + this.minVersion + ", enabled=" + this.enabled + ')';
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$\u001cB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006%"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "activationKey", ResidentOffersDataFactory.EMPTY_STRING, "enabled", "<init>", "(Ljava/lang/String;Z)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getActivationKey$annotations", "()V", "b", "Z", "()Z", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class InAppConfig {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String activationKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean enabled;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$InAppConfig$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<InAppConfig> serializer() {
                return JsonConfig$InAppConfig$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public InAppConfig() {
            String str = null;
            this(str, false, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void c(InAppConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.activationKey, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 0, self.activationKey);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.enabled) {
                output.encodeBooleanElement(serialDesc, 1, self.enabled);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActivationKey() {
            return this.activationKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InAppConfig)) {
                return false;
            }
            InAppConfig inAppConfig = (InAppConfig) other;
            return Intrinsics.areEqual(this.activationKey, inAppConfig.activationKey) && this.enabled == inAppConfig.enabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.activationKey.hashCode() * 31;
            boolean z = this.enabled;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        @NotNull
        public String toString() {
            return "InAppConfig(activationKey=" + this.activationKey + ", enabled=" + this.enabled + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ InAppConfig(int i, @SerialName("activation_key") String str, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
            this.activationKey = (i & 1) == 0 ? ResidentOffersDataFactory.EMPTY_STRING : str;
            if ((i & 2) == 0) {
                this.enabled = false;
            } else {
                this.enabled = z;
            }
        }

        public InAppConfig(String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "activationKey");
            this.activationKey = str;
            this.enabled = z;
        }

        public /* synthetic */ InAppConfig(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i & 2) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.!B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nBK\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0001\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013HÇ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010'\u0012\u0004\b*\u0010&\u001a\u0004\b(\u0010)R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010'\u0012\u0004\b,\u0010&\u001a\u0004\b+\u0010)¨\u0006/"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;", "fullMasking", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMasking;", "textMasking", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesImageMasking;", "imageMasking", "<init>", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;Ljava/util/List;Ljava/util/List;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;", "b", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;", "getFullMasking$annotations", "()V", "Ljava/util/List;", "d", "()Ljava/util/List;", "getTextMasking$annotations", "c", "getImageMasking$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class MaskingRules {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] d = {null, new ArrayListSerializer<>(JsonConfig$MaskingRulesTextMasking$$serializer.INSTANCE), new ArrayListSerializer<>(JsonConfig$MaskingRulesImageMasking$$serializer.INSTANCE)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final MaskingRulesFullMasking fullMasking;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final List<MaskingRulesTextMasking> textMasking;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private final List<MaskingRulesImageMasking> imageMasking;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRules$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<MaskingRules> serializer() {
                return JsonConfig$MaskingRules$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public MaskingRules() {
            this((MaskingRulesFullMasking) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @JvmStatic
        public static final /* synthetic */ void e(MaskingRules self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = d;
            if (output.shouldEncodeElementDefault(serialDesc, 0)) {
                output.encodeSerializableElement(serialDesc, 0, JsonConfig$MaskingRulesFullMasking$$serializer.INSTANCE, self.fullMasking);
            } else {
                if (!Intrinsics.areEqual(self.fullMasking, new MaskingRulesFullMasking((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null))) {
                    output.encodeSerializableElement(serialDesc, 0, JsonConfig$MaskingRulesFullMasking$$serializer.INSTANCE, self.fullMasking);
                }
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.textMasking, CollectionsKt.emptyList())) {
                output.encodeNullableSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.textMasking);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.imageMasking, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, serializationStrategyArr[2], self.imageMasking);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MaskingRulesFullMasking getFullMasking() {
            return this.fullMasking;
        }

        @Nullable
        public final List<MaskingRulesImageMasking> c() {
            return this.imageMasking;
        }

        @Nullable
        public final List<MaskingRulesTextMasking> d() {
            return this.textMasking;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskingRules)) {
                return false;
            }
            MaskingRules maskingRules = (MaskingRules) other;
            return Intrinsics.areEqual(this.fullMasking, maskingRules.fullMasking) && Intrinsics.areEqual(this.textMasking, maskingRules.textMasking) && Intrinsics.areEqual(this.imageMasking, maskingRules.imageMasking);
        }

        public int hashCode() {
            int iHashCode = this.fullMasking.hashCode() * 31;
            List<MaskingRulesTextMasking> list = this.textMasking;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<MaskingRulesImageMasking> list2 = this.imageMasking;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MaskingRules(fullMasking=" + this.fullMasking + ", textMasking=" + this.textMasking + ", imageMasking=" + this.imageMasking + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ MaskingRules(int i, @SerialName("full_masking") MaskingRulesFullMasking maskingRulesFullMasking, @SerialName("text_masking") List list, @SerialName("image_masking") List list2, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.fullMasking = new MaskingRulesFullMasking((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
            } else {
                this.fullMasking = maskingRulesFullMasking;
            }
            if ((i & 2) == 0) {
                this.textMasking = CollectionsKt.emptyList();
            } else {
                this.textMasking = list;
            }
            if ((i & 4) == 0) {
                this.imageMasking = CollectionsKt.emptyList();
            } else {
                this.imageMasking = list2;
            }
        }

        public MaskingRules(MaskingRulesFullMasking maskingRulesFullMasking, List<MaskingRulesTextMasking> list, List<MaskingRulesImageMasking> list2) {
            Intrinsics.checkNotNullParameter(maskingRulesFullMasking, "fullMasking");
            this.fullMasking = maskingRulesFullMasking;
            this.textMasking = list;
            this.imageMasking = list2;
        }

        public /* synthetic */ MaskingRules(MaskingRulesFullMasking maskingRulesFullMasking, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                maskingRulesFullMasking = new MaskingRulesFullMasking((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
            }
            this(maskingRulesFullMasking, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'\u001eB7\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bBM\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011HÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\"\u0010!R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010!¨\u0006("}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "app", "sdk", "flutterPlugin", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "getFlutterPlugin", "getFlutterPlugin$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class MaskingRulesFullMasking {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] d;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final List<String> app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<String> sdk;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final List<String> flutterPlugin;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRulesFullMasking$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesFullMasking;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<MaskingRulesFullMasking> serializer() {
                return JsonConfig$MaskingRulesFullMasking$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        static {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            d = new KSerializer[]{new ArrayListSerializer<>(stringSerializer), new ArrayListSerializer<>(stringSerializer), new ArrayListSerializer<>(stringSerializer)};
        }

        public MaskingRulesFullMasking() {
            this((List) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void d(MaskingRulesFullMasking self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = d;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.app, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 0, serializationStrategyArr[0], self.app);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.sdk, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.sdk);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.flutterPlugin, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 2, serializationStrategyArr[2], self.flutterPlugin);
        }

        @NotNull
        public final List<String> b() {
            return this.app;
        }

        @NotNull
        public final List<String> c() {
            return this.sdk;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskingRulesFullMasking)) {
                return false;
            }
            MaskingRulesFullMasking maskingRulesFullMasking = (MaskingRulesFullMasking) other;
            return Intrinsics.areEqual(this.app, maskingRulesFullMasking.app) && Intrinsics.areEqual(this.sdk, maskingRulesFullMasking.sdk) && Intrinsics.areEqual(this.flutterPlugin, maskingRulesFullMasking.flutterPlugin);
        }

        public int hashCode() {
            return this.flutterPlugin.hashCode() + ((this.sdk.hashCode() + (this.app.hashCode() * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "MaskingRulesFullMasking(app=" + this.app + ", sdk=" + this.sdk + ", flutterPlugin=" + this.flutterPlugin + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ MaskingRulesFullMasking(int i, List list, List list2, @SerialName("flutter_plugin") List list3, SerializationConstructorMarker serializationConstructorMarker) {
            this.app = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
            if ((i & 2) == 0) {
                this.sdk = CollectionsKt.emptyList();
            } else {
                this.sdk = list2;
            }
            if ((i & 4) == 0) {
                this.flutterPlugin = CollectionsKt.emptyList();
            } else {
                this.flutterPlugin = list3;
            }
        }

        public MaskingRulesFullMasking(List<String> list, List<String> list2, List<String> list3) {
            Intrinsics.checkNotNullParameter(list, "app");
            Intrinsics.checkNotNullParameter(list2, "sdk");
            Intrinsics.checkNotNullParameter(list3, "flutterPlugin");
            this.app = list;
            this.sdk = list2;
            this.flutterPlugin = list3;
        }

        public /* synthetic */ MaskingRulesFullMasking(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&\u001cB5\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesImageMasking;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "seen1", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "app", ResidentOffersDataFactory.EMPTY_STRING, "maskAllImages", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesImageMasking;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Z", "c", "()Z", "getMaskAllImages$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class MaskingRulesImageMasking {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] c = {new ArrayListSerializer<>(StringSerializer.INSTANCE), null};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final List<String> app;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean maskAllImages;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRulesImageMasking$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesImageMasking$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesImageMasking;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<MaskingRulesImageMasking> serializer() {
                return JsonConfig$MaskingRulesImageMasking$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ MaskingRulesImageMasking(int i, List list, @SerialName("mask_all_images") boolean z, SerializationConstructorMarker serializationConstructorMarker) {
            if (2 != (i & 2)) {
                PluginExceptionsKt.throwMissingFieldException(i, 2, JsonConfig$MaskingRulesImageMasking$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.app = CollectionsKt.emptyList();
            } else {
                this.app = list;
            }
            this.maskAllImages = z;
        }

        @JvmStatic
        public static final /* synthetic */ void d(MaskingRulesImageMasking self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = c;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.app, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 0, serializationStrategyArr[0], self.app);
            }
            output.encodeBooleanElement(serialDesc, 1, self.maskAllImages);
        }

        @NotNull
        public final List<String> b() {
            return this.app;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getMaskAllImages() {
            return this.maskAllImages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskingRulesImageMasking)) {
                return false;
            }
            MaskingRulesImageMasking maskingRulesImageMasking = (MaskingRulesImageMasking) other;
            return Intrinsics.areEqual(this.app, maskingRulesImageMasking.app) && this.maskAllImages == maskingRulesImageMasking.maskAllImages;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.app.hashCode() * 31;
            boolean z = this.maskAllImages;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        @NotNull
        public String toString() {
            return "MaskingRulesImageMasking(app=" + this.app + ", maskAllImages=" + this.maskAllImages + ')';
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\u001cB;\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fHÇ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0015R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u0015¨\u0006$"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskedPatterns;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "seen1", ResidentOffersDataFactory.EMPTY_STRING, "label", "regex", "fastLookupRegex", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskedPatterns;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getLabel", "b", "getFastLookupRegex$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class MaskingRulesTextMaskedPatterns {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private final String label;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String regex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private final String fastLookupRegex;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRulesTextMaskedPatterns$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskedPatterns$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskedPatterns;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<MaskingRulesTextMaskedPatterns> serializer() {
                return JsonConfig$MaskingRulesTextMaskedPatterns$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ MaskingRulesTextMaskedPatterns(int i, String str, String str2, @SerialName("fast_lookup_regex") String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (2 != (i & 2)) {
                PluginExceptionsKt.throwMissingFieldException(i, 2, JsonConfig$MaskingRulesTextMaskedPatterns$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.label = null;
            } else {
                this.label = str;
            }
            this.regex = str2;
            if ((i & 4) == 0) {
                this.fastLookupRegex = null;
            } else {
                this.fastLookupRegex = str3;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void c(MaskingRulesTextMaskedPatterns self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.label != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.label);
            }
            output.encodeStringElement(serialDesc, 1, self.regex);
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.fastLookupRegex == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.fastLookupRegex);
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFastLookupRegex() {
            return this.fastLookupRegex;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRegex() {
            return this.regex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskingRulesTextMaskedPatterns)) {
                return false;
            }
            MaskingRulesTextMaskedPatterns maskingRulesTextMaskedPatterns = (MaskingRulesTextMaskedPatterns) other;
            return Intrinsics.areEqual(this.label, maskingRulesTextMaskedPatterns.label) && Intrinsics.areEqual(this.regex, maskingRulesTextMaskedPatterns.regex) && Intrinsics.areEqual(this.fastLookupRegex, maskingRulesTextMaskedPatterns.fastLookupRegex);
        }

        public int hashCode() {
            String str = this.label;
            int iHashCode = (this.regex.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
            String str2 = this.fastLookupRegex;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MaskingRulesTextMaskedPatterns(label=" + this.label + ", regex=" + this.regex + ", fastLookupRegex=" + this.fastLookupRegex + ')';
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/\u001fBK\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013HÇ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010 \u0012\u0004\b)\u0010$\u001a\u0004\b(\u0010\"R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010$\u001a\u0004\b*\u0010,¨\u00060"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMasking;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "seen1", ResidentOffersDataFactory.EMPTY_STRING, "isEnabled", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "app", "maskAllText", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;", "maskOnly", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(IZLjava/util/List;ZLcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMasking;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "e", "()Z", "isEnabled$annotations", "()V", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "getMaskAllText$annotations", "d", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;", "getMaskOnly$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class MaskingRulesTextMasking {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] e = {null, new ArrayListSerializer<>(StringSerializer.INSTANCE), null, null};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean isEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<String> app;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean maskAllText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private final MaskingRulesTextMaskingMaskOnly maskOnly;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRulesTextMasking$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMasking$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMasking;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<MaskingRulesTextMasking> serializer() {
                return JsonConfig$MaskingRulesTextMasking$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ MaskingRulesTextMasking(int i, @SerialName("is_enabled") boolean z, List list, @SerialName("mask_all_text") boolean z2, @SerialName("mask_only") MaskingRulesTextMaskingMaskOnly maskingRulesTextMaskingMaskOnly, SerializationConstructorMarker serializationConstructorMarker) {
            if (5 != (i & 5)) {
                PluginExceptionsKt.throwMissingFieldException(i, 5, JsonConfig$MaskingRulesTextMasking$$serializer.INSTANCE.getDescriptor());
            }
            this.isEnabled = z;
            if ((i & 2) == 0) {
                this.app = CollectionsKt.emptyList();
            } else {
                this.app = list;
            }
            this.maskAllText = z2;
            if ((i & 8) == 0) {
                this.maskOnly = null;
            } else {
                this.maskOnly = maskingRulesTextMaskingMaskOnly;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void f(MaskingRulesTextMasking self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = e;
            output.encodeBooleanElement(serialDesc, 0, self.isEnabled);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.app, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.app);
            }
            output.encodeBooleanElement(serialDesc, 2, self.maskAllText);
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.maskOnly == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 3, JsonConfig$MaskingRulesTextMaskingMaskOnly$$serializer.INSTANCE, self.maskOnly);
        }

        @NotNull
        public final List<String> b() {
            return this.app;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getMaskAllText() {
            return this.maskAllText;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MaskingRulesTextMaskingMaskOnly getMaskOnly() {
            return this.maskOnly;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskingRulesTextMasking)) {
                return false;
            }
            MaskingRulesTextMasking maskingRulesTextMasking = (MaskingRulesTextMasking) other;
            return this.isEnabled == maskingRulesTextMasking.isEnabled && Intrinsics.areEqual(this.app, maskingRulesTextMasking.app) && this.maskAllText == maskingRulesTextMasking.maskAllText && Intrinsics.areEqual(this.maskOnly, maskingRulesTextMasking.maskOnly);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v4, types: [int] */
        public int hashCode() {
            boolean z = this.isEnabled;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int iHashCode = (this.app.hashCode() + (r0 * 31)) * 31;
            boolean z2 = this.maskAllText;
            int i = (iHashCode + (z2 ? 1 : z2)) * 31;
            MaskingRulesTextMaskingMaskOnly maskingRulesTextMaskingMaskOnly = this.maskOnly;
            return i + (maskingRulesTextMaskingMaskOnly == null ? 0 : maskingRulesTextMaskingMaskOnly.hashCode());
        }

        @NotNull
        public String toString() {
            return "MaskingRulesTextMasking(isEnabled=" + this.isEnabled + ", app=" + this.app + ", maskAllText=" + this.maskAllText + ", maskOnly=" + this.maskOnly + ')';
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)\u001eB!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB7\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011HÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010$\u0012\u0004\b'\u0010#\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "maskInputFields", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskedPatterns;", "maskedPatterns", "<init>", "(ZLjava/util/List;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "getMaskInputFields$annotations", "()V", "Ljava/util/List;", "c", "()Ljava/util/List;", "getMaskedPatterns$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class MaskingRulesTextMaskingMaskOnly {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] c = {null, new ArrayListSerializer<>(JsonConfig$MaskingRulesTextMaskedPatterns$$serializer.INSTANCE)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean maskInputFields;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final List<MaskingRulesTextMaskedPatterns> maskedPatterns;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$MaskingRulesTextMaskingMaskOnly$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRulesTextMaskingMaskOnly;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<MaskingRulesTextMaskingMaskOnly> serializer() {
                return JsonConfig$MaskingRulesTextMaskingMaskOnly$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MaskingRulesTextMaskingMaskOnly() {
            List list = null;
            this(false, list, 3, (DefaultConstructorMarker) list);
        }

        @JvmStatic
        public static final /* synthetic */ void d(MaskingRulesTextMaskingMaskOnly self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = c;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.maskInputFields) {
                output.encodeBooleanElement(serialDesc, 0, self.maskInputFields);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.maskedPatterns, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.maskedPatterns);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getMaskInputFields() {
            return this.maskInputFields;
        }

        @NotNull
        public final List<MaskingRulesTextMaskedPatterns> c() {
            return this.maskedPatterns;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskingRulesTextMaskingMaskOnly)) {
                return false;
            }
            MaskingRulesTextMaskingMaskOnly maskingRulesTextMaskingMaskOnly = (MaskingRulesTextMaskingMaskOnly) other;
            return this.maskInputFields == maskingRulesTextMaskingMaskOnly.maskInputFields && Intrinsics.areEqual(this.maskedPatterns, maskingRulesTextMaskingMaskOnly.maskedPatterns);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public int hashCode() {
            boolean z = this.maskInputFields;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return this.maskedPatterns.hashCode() + (r0 * 31);
        }

        @NotNull
        public String toString() {
            return "MaskingRulesTextMaskingMaskOnly(maskInputFields=" + this.maskInputFields + ", maskedPatterns=" + this.maskedPatterns + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ MaskingRulesTextMaskingMaskOnly(int i, @SerialName("mask_input_fields") boolean z, @SerialName("masked_patterns") List list, SerializationConstructorMarker serializationConstructorMarker) {
            this.maskInputFields = (i & 1) == 0 ? false : z;
            if ((i & 2) == 0) {
                this.maskedPatterns = CollectionsKt.emptyList();
            } else {
                this.maskedPatterns = list;
            }
        }

        public MaskingRulesTextMaskingMaskOnly(boolean z, List<MaskingRulesTextMaskedPatterns> list) {
            Intrinsics.checkNotNullParameter(list, "maskedPatterns");
            this.maskInputFields = z;
            this.maskedPatterns = list;
        }

        public /* synthetic */ MaskingRulesTextMaskingMaskOnly(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\"\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B'\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eHÇ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001e¨\u0006#"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "projectConfig", "<init>", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "getProjectConfig$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ProjectConfigurations {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final ProjectConfiguration projectConfig;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ProjectConfigurations$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<ProjectConfigurations> serializer() {
                return JsonConfig$ProjectConfigurations$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ ProjectConfigurations(int i, @SerialName("project_config") ProjectConfiguration projectConfiguration, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, JsonConfig$ProjectConfigurations$$serializer.INSTANCE.getDescriptor());
            }
            this.projectConfig = projectConfiguration;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ProjectConfiguration getProjectConfig() {
            return this.projectConfig;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProjectConfigurations) && Intrinsics.areEqual(this.projectConfig, ((ProjectConfigurations) other).projectConfig);
        }

        public int hashCode() {
            return this.projectConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProjectConfigurations(projectConfig=" + this.projectConfig + ')';
        }

        public ProjectConfigurations(ProjectConfiguration projectConfiguration) {
            Intrinsics.checkNotNullParameter(projectConfiguration, "projectConfig");
            this.projectConfig = projectConfiguration;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fHÇ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u0018R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010 \u001a\u0004\b!\u0010#¨\u0006'"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "csProjectId", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;", "projectConfigurations", "<init>", "(ILcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IILcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCsProjectId$annotations", "()V", "b", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfigurations;", "getProjectConfigurations$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class RootConfig {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int csProjectId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final ProjectConfigurations projectConfigurations;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$RootConfig$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<RootConfig> serializer() {
                return JsonConfig$RootConfig$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ RootConfig(int i, @SerialName("cs_project_id") int i2, @SerialName("project_configurations") ProjectConfigurations projectConfigurations, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, JsonConfig$RootConfig$$serializer.INSTANCE.getDescriptor());
            }
            this.csProjectId = i2;
            this.projectConfigurations = projectConfigurations;
        }

        @JvmStatic
        public static final /* synthetic */ void c(RootConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeIntElement(serialDesc, 0, self.csProjectId);
            output.encodeSerializableElement(serialDesc, 1, JsonConfig$ProjectConfigurations$$serializer.INSTANCE, self.projectConfigurations);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCsProjectId() {
            return this.csProjectId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ProjectConfigurations getProjectConfigurations() {
            return this.projectConfigurations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RootConfig)) {
                return false;
            }
            RootConfig rootConfig = (RootConfig) other;
            return this.csProjectId == rootConfig.csProjectId && Intrinsics.areEqual(this.projectConfigurations, rootConfig.projectConfigurations);
        }

        public int hashCode() {
            return this.projectConfigurations.hashCode() + (Integer.hashCode(this.csProjectId) * 31);
        }

        @NotNull
        public String toString() {
            return "RootConfig(csProjectId=" + this.csProjectId + ", projectConfigurations=" + this.projectConfigurations + ')';
        }

        public RootConfig(int i, ProjectConfigurations projectConfigurations) {
            Intrinsics.checkNotNullParameter(projectConfigurations, "projectConfigurations");
            this.csProjectId = i;
            this.projectConfigurations = projectConfigurations;
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b,\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002I(B{\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013B\u0099\u0001\b\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0018J(\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cHÇ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\"R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u00100\u001a\u0004\b-\u0010.R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u00101\u0012\u0004\b4\u00100\u001a\u0004\b2\u00103R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010)\u0012\u0004\b7\u00100\u001a\u0004\b6\u0010\"R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010)\u0012\u0004\b:\u00100\u001a\u0004\b9\u0010\"R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010;\u0012\u0004\b=\u00100\u001a\u0004\b+\u0010<R \u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u00101\u0012\u0004\b?\u00100\u001a\u0004\b>\u00103R \u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010)\u0012\u0004\bA\u00100\u001a\u0004\b@\u0010\"R \u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u00101\u0012\u0004\bC\u00100\u001a\u0004\bB\u00103R \u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u00101\u0012\u0004\bD\u00100\u001a\u0004\b5\u00103R \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010E\u0012\u0004\bG\u00100\u001a\u0004\b8\u0010F¨\u0006J"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "endpoint", ResidentOffersDataFactory.EMPTY_STRING, "recordingRate", ResidentOffersDataFactory.EMPTY_STRING, "recordViaCellularNetwork", "recordingQualityWifi", "recordingQualityCellular", ResidentOffersDataFactory.EMPTY_STRING, "blockedAppVersions", "srmEnabled", "srmEndpoint", "userIdentifier", "etrEnabled", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "maskingRules", "<init>", "(Ljava/lang/String;FZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;ZZLcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;FZLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;ZZLcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "F", "i", "()F", "getRecordingRate$annotations", "()V", "Z", "f", "()Z", "getRecordViaCellularNetwork$annotations", "d", "h", "getRecordingQualityWifi$annotations", "e", "g", "getRecordingQualityCellular$annotations", "Ljava/util/List;", "()Ljava/util/List;", "getBlockedAppVersions$annotations", "j", "getSrmEnabled$annotations", "getSrmEndpoint", "getSrmEndpoint$annotations", "k", "getUserIdentifier$annotations", "getEtrEnabled$annotations", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$MaskingRules;", "getMaskingRules$annotations", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class SessionReplay {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] l = {null, null, null, null, null, new ArrayListSerializer<>(StringSerializer.INSTANCE), null, null, null, null, null};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String endpoint;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float recordingRate;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean recordViaCellularNetwork;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final String recordingQualityWifi;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final String recordingQualityCellular;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private final List<String> blockedAppVersions;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean srmEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private final String srmEndpoint;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final boolean userIdentifier;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final boolean etrEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        private final MaskingRules maskingRules;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$SessionReplay$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<SessionReplay> serializer() {
                return JsonConfig$SessionReplay$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public SessionReplay() {
            this((String) null, 0.0f, false, (String) null, (String) null, (List) null, false, (String) null, false, false, (MaskingRules) null, 2047, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void l(SessionReplay self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = l;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.endpoint, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 0, self.endpoint);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || Float.compare(self.recordingRate, 0.0f) != 0) {
                output.encodeFloatElement(serialDesc, 1, self.recordingRate);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.recordViaCellularNetwork) {
                output.encodeBooleanElement(serialDesc, 2, self.recordViaCellularNetwork);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.recordingQualityWifi, com.contentsquare.android.core.features.config.model.a.INSTANCE.a())) {
                output.encodeStringElement(serialDesc, 3, self.recordingQualityWifi);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.recordingQualityCellular, com.contentsquare.android.core.features.config.model.a.INSTANCE.a())) {
                output.encodeStringElement(serialDesc, 4, self.recordingQualityCellular);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.blockedAppVersions, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 5, serializationStrategyArr[5], self.blockedAppVersions);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.srmEnabled) {
                output.encodeBooleanElement(serialDesc, 6, self.srmEnabled);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.srmEndpoint, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 7, self.srmEndpoint);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.userIdentifier) {
                output.encodeBooleanElement(serialDesc, 8, self.userIdentifier);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.etrEnabled) {
                output.encodeBooleanElement(serialDesc, 9, self.etrEnabled);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 10)) {
                if (Intrinsics.areEqual(self.maskingRules, new MaskingRules((MaskingRulesFullMasking) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null))) {
                    return;
                }
            }
            output.encodeSerializableElement(serialDesc, 10, JsonConfig$MaskingRules$$serializer.INSTANCE, self.maskingRules);
        }

        @NotNull
        public final List<String> b() {
            return this.blockedAppVersions;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getEndpoint() {
            return this.endpoint;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getEtrEnabled() {
            return this.etrEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final MaskingRules getMaskingRules() {
            return this.maskingRules;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionReplay)) {
                return false;
            }
            SessionReplay sessionReplay = (SessionReplay) other;
            return Intrinsics.areEqual(this.endpoint, sessionReplay.endpoint) && Float.compare(this.recordingRate, sessionReplay.recordingRate) == 0 && this.recordViaCellularNetwork == sessionReplay.recordViaCellularNetwork && Intrinsics.areEqual(this.recordingQualityWifi, sessionReplay.recordingQualityWifi) && Intrinsics.areEqual(this.recordingQualityCellular, sessionReplay.recordingQualityCellular) && Intrinsics.areEqual(this.blockedAppVersions, sessionReplay.blockedAppVersions) && this.srmEnabled == sessionReplay.srmEnabled && Intrinsics.areEqual(this.srmEndpoint, sessionReplay.srmEndpoint) && this.userIdentifier == sessionReplay.userIdentifier && this.etrEnabled == sessionReplay.etrEnabled && Intrinsics.areEqual(this.maskingRules, sessionReplay.maskingRules);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getRecordViaCellularNetwork() {
            return this.recordViaCellularNetwork;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getRecordingQualityCellular() {
            return this.recordingQualityCellular;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRecordingQualityWifi() {
            return this.recordingQualityWifi;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [int] */
        /* JADX WARN: Type inference failed for: r0v16, types: [int] */
        /* JADX WARN: Type inference failed for: r0v18 */
        /* JADX WARN: Type inference failed for: r0v19 */
        /* JADX WARN: Type inference failed for: r0v20 */
        /* JADX WARN: Type inference failed for: r0v21 */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11, types: [int] */
        /* JADX WARN: Type inference failed for: r1v16, types: [int] */
        /* JADX WARN: Type inference failed for: r1v18, types: [int] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = (Float.hashCode(this.recordingRate) + (this.endpoint.hashCode() * 31)) * 31;
            boolean z = this.recordViaCellularNetwork;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int iHashCode2 = (this.blockedAppVersions.hashCode() + ((this.recordingQualityCellular.hashCode() + ((this.recordingQualityWifi.hashCode() + ((iHashCode + r0) * 31)) * 31)) * 31)) * 31;
            boolean z2 = this.srmEnabled;
            ?? r1 = z2;
            if (z2) {
                r1 = 1;
            }
            int iHashCode3 = (this.srmEndpoint.hashCode() + ((iHashCode2 + r1) * 31)) * 31;
            boolean z3 = this.userIdentifier;
            ?? r2 = z3;
            if (z3) {
                r2 = 1;
            }
            int i = (iHashCode3 + r2) * 31;
            boolean z4 = this.etrEnabled;
            return this.maskingRules.hashCode() + ((i + (z4 ? 1 : z4)) * 31);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final float getRecordingRate() {
            return this.recordingRate;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getSrmEnabled() {
            return this.srmEnabled;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getUserIdentifier() {
            return this.userIdentifier;
        }

        @NotNull
        public String toString() {
            return "SessionReplay(endpoint=" + this.endpoint + ", recordingRate=" + this.recordingRate + ", recordViaCellularNetwork=" + this.recordViaCellularNetwork + ", recordingQualityWifi=" + this.recordingQualityWifi + ", recordingQualityCellular=" + this.recordingQualityCellular + ", blockedAppVersions=" + this.blockedAppVersions + ", srmEnabled=" + this.srmEnabled + ", srmEndpoint=" + this.srmEndpoint + ", userIdentifier=" + this.userIdentifier + ", etrEnabled=" + this.etrEnabled + ", maskingRules=" + this.maskingRules + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ SessionReplay(int i, String str, @SerialName("recording_rate") float f, @SerialName("record_via_cellular_network") boolean z, @SerialName("recording_quality_wifi") String str2, @SerialName("recording_quality_cellular") String str3, @SerialName("blocked_app_versions") List list, @SerialName("srm_enabled") boolean z2, @SerialName("srm_endpoint") String str4, @SerialName("user_identifier") boolean z3, @SerialName("etr_enabled") boolean z4, @SerialName("masking_rules") MaskingRules maskingRules, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.endpoint = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.endpoint = str;
            }
            if ((i & 2) == 0) {
                this.recordingRate = 0.0f;
            } else {
                this.recordingRate = f;
            }
            if ((i & 4) == 0) {
                this.recordViaCellularNetwork = false;
            } else {
                this.recordViaCellularNetwork = z;
            }
            if ((i & 8) == 0) {
                this.recordingQualityWifi = com.contentsquare.android.core.features.config.model.a.INSTANCE.a();
            } else {
                this.recordingQualityWifi = str2;
            }
            if ((i & 16) == 0) {
                this.recordingQualityCellular = com.contentsquare.android.core.features.config.model.a.INSTANCE.a();
            } else {
                this.recordingQualityCellular = str3;
            }
            if ((i & 32) == 0) {
                this.blockedAppVersions = CollectionsKt.emptyList();
            } else {
                this.blockedAppVersions = list;
            }
            if ((i & 64) == 0) {
                this.srmEnabled = false;
            } else {
                this.srmEnabled = z2;
            }
            if ((i & 128) == 0) {
                this.srmEndpoint = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.srmEndpoint = str4;
            }
            if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                this.userIdentifier = false;
            } else {
                this.userIdentifier = z3;
            }
            if ((i & 512) == 0) {
                this.etrEnabled = false;
            } else {
                this.etrEnabled = z4;
            }
            if ((i & 1024) != 0) {
                this.maskingRules = maskingRules;
                return;
            }
            this.maskingRules = new MaskingRules((MaskingRulesFullMasking) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        public SessionReplay(String str, float f, boolean z, String str2, String str3, List<String> list, boolean z2, String str4, boolean z3, boolean z4, MaskingRules maskingRules) {
            Intrinsics.checkNotNullParameter(str, "endpoint");
            Intrinsics.checkNotNullParameter(str2, "recordingQualityWifi");
            Intrinsics.checkNotNullParameter(str3, "recordingQualityCellular");
            Intrinsics.checkNotNullParameter(list, "blockedAppVersions");
            Intrinsics.checkNotNullParameter(str4, "srmEndpoint");
            Intrinsics.checkNotNullParameter(maskingRules, "maskingRules");
            this.endpoint = str;
            this.recordingRate = f;
            this.recordViaCellularNetwork = z;
            this.recordingQualityWifi = str2;
            this.recordingQualityCellular = str3;
            this.blockedAppVersions = list;
            this.srmEnabled = z2;
            this.srmEndpoint = str4;
            this.userIdentifier = z3;
            this.etrEnabled = z4;
            this.maskingRules = maskingRules;
        }

        public /* synthetic */ SessionReplay(String str, float f, boolean z, String str2, String str3, List list, boolean z2, String str4, boolean z3, boolean z4, MaskingRules maskingRules, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? false : z, (i & 8) != 0 ? com.contentsquare.android.core.features.config.model.a.INSTANCE.a() : str2, (i & 16) != 0 ? com.contentsquare.android.core.features.config.model.a.INSTANCE.a() : str3, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? false : z2, (i & 128) == 0 ? str4 : ResidentOffersDataFactory.EMPTY_STRING, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z3, (i & 512) == 0 ? z4 : false, (i & 1024) != 0 ? new MaskingRules((MaskingRulesFullMasking) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null) : maskingRules);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\"\u001cB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u0016¨\u0006#"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "enabled", ResidentOffersDataFactory.EMPTY_STRING, "endpoint", "<init>", "(ZLjava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Ljava/lang/String;", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class StaticResourceManager {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean enabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String endpoint;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$StaticResourceManager$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<StaticResourceManager> serializer() {
                return JsonConfig$StaticResourceManager$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public StaticResourceManager() {
            String str = null;
            this(false, str, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void c(StaticResourceManager self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.enabled) {
                output.encodeBooleanElement(serialDesc, 0, self.enabled);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.endpoint, ResidentOffersDataFactory.EMPTY_STRING)) {
                return;
            }
            output.encodeStringElement(serialDesc, 1, self.endpoint);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEndpoint() {
            return this.endpoint;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StaticResourceManager)) {
                return false;
            }
            StaticResourceManager staticResourceManager = (StaticResourceManager) other;
            return this.enabled == staticResourceManager.enabled && Intrinsics.areEqual(this.endpoint, staticResourceManager.endpoint);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public int hashCode() {
            boolean z = this.enabled;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return this.endpoint.hashCode() + (r0 * 31);
        }

        @NotNull
        public String toString() {
            return "StaticResourceManager(enabled=" + this.enabled + ", endpoint=" + this.endpoint + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ StaticResourceManager(int i, boolean z, String str, SerializationConstructorMarker serializationConstructorMarker) {
            this.enabled = (i & 1) == 0 ? false : z;
            if ((i & 2) == 0) {
                this.endpoint = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.endpoint = str;
            }
        }

        public StaticResourceManager(boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, "endpoint");
            this.enabled = z;
            this.endpoint = str;
        }

        public /* synthetic */ StaticResourceManager(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str);
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002D&B]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011Bu\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0010\u0010\u0015J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019HÇ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001fR \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010)\u0012\u0004\b/\u0010,\u001a\u0004\b.\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010\u001fR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u0010,\u001a\u0004\b4\u00105R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010)\u0012\u0004\b9\u0010,\u001a\u0004\b8\u0010\u001fR \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010,\u001a\u0004\b<\u0010=R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$Survey;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "id", ResidentOffersDataFactory.EMPTY_STRING, "uuid", "displayType", "url", ResidentOffersDataFactory.EMPTY_STRING, "createdEpochTime", "persistCondition", ResidentOffersDataFactory.EMPTY_STRING, "targetingRate", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$SurveyTargeting;", "targeting", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;FLjava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;FLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$Survey;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "I", "getId", "Ljava/lang/String;", "getUuid", "getUuid$annotations", "()V", "c", "getDisplayType", "getDisplayType$annotations", "d", "getUrl", "e", "J", "getCreatedEpochTime", "()J", "getCreatedEpochTime$annotations", "f", "getPersistCondition", "getPersistCondition$annotations", "g", "F", "getTargetingRate", "()F", "getTargetingRate$annotations", "h", "Ljava/util/List;", "getTargeting", "()Ljava/util/List;", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Survey {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] i = {null, null, null, null, null, null, null, new ArrayListSerializer<>(JsonConfig$SurveyTargeting$$serializer.INSTANCE)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String uuid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final String displayType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final String url;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final long createdEpochTime;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private final String persistCondition;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final float targetingRate;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private final List<SurveyTargeting> targeting;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$Survey$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$Survey$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$Survey;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<Survey> serializer() {
                return JsonConfig$Survey$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public Survey() {
            this(0, (String) null, (String) null, (String) null, 0L, (String) null, 0.0f, (List) null, ApduCommand.APDU_DATA_MAX_LENGTH, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void b(Survey self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = i;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != 0) {
                output.encodeIntElement(serialDesc, 0, self.id);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.uuid, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 1, self.uuid);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.displayType, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 2, self.displayType);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.url, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 3, self.url);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.createdEpochTime != 0) {
                output.encodeLongElement(serialDesc, 4, self.createdEpochTime);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.persistCondition, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 5, self.persistCondition);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || Float.compare(self.targetingRate, 0.0f) != 0) {
                output.encodeFloatElement(serialDesc, 6, self.targetingRate);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 7) && Intrinsics.areEqual(self.targeting, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 7, serializationStrategyArr[7], self.targeting);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Survey)) {
                return false;
            }
            Survey survey = (Survey) other;
            return this.id == survey.id && Intrinsics.areEqual(this.uuid, survey.uuid) && Intrinsics.areEqual(this.displayType, survey.displayType) && Intrinsics.areEqual(this.url, survey.url) && this.createdEpochTime == survey.createdEpochTime && Intrinsics.areEqual(this.persistCondition, survey.persistCondition) && Float.compare(this.targetingRate, survey.targetingRate) == 0 && Intrinsics.areEqual(this.targeting, survey.targeting);
        }

        public int hashCode() {
            return this.targeting.hashCode() + ((Float.hashCode(this.targetingRate) + ((this.persistCondition.hashCode() + ((Long.hashCode(this.createdEpochTime) + ((this.url.hashCode() + ((this.displayType.hashCode() + ((this.uuid.hashCode() + (Integer.hashCode(this.id) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "Survey(id=" + this.id + ", uuid=" + this.uuid + ", displayType=" + this.displayType + ", url=" + this.url + ", createdEpochTime=" + this.createdEpochTime + ", persistCondition=" + this.persistCondition + ", targetingRate=" + this.targetingRate + ", targeting=" + this.targeting + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ Survey(int i2, int i3, @SerialName("uuid") String str, @SerialName("display_type") String str2, String str3, @SerialName("created_epoch_time") long j, @SerialName("persist_condition") String str4, @SerialName("targeting_rate") float f, List list, SerializationConstructorMarker serializationConstructorMarker) {
            this.id = (i2 & 1) == 0 ? 0 : i3;
            if ((i2 & 2) == 0) {
                this.uuid = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.uuid = str;
            }
            if ((i2 & 4) == 0) {
                this.displayType = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.displayType = str2;
            }
            if ((i2 & 8) == 0) {
                this.url = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.url = str3;
            }
            if ((i2 & 16) == 0) {
                this.createdEpochTime = 0L;
            } else {
                this.createdEpochTime = j;
            }
            if ((i2 & 32) == 0) {
                this.persistCondition = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.persistCondition = str4;
            }
            if ((i2 & 64) == 0) {
                this.targetingRate = 0.0f;
            } else {
                this.targetingRate = f;
            }
            if ((i2 & 128) == 0) {
                this.targeting = CollectionsKt.emptyList();
            } else {
                this.targeting = list;
            }
        }

        public Survey(int i2, String str, String str2, String str3, long j, String str4, float f, List<SurveyTargeting> list) {
            Intrinsics.checkNotNullParameter(str, "uuid");
            Intrinsics.checkNotNullParameter(str2, "displayType");
            Intrinsics.checkNotNullParameter(str3, "url");
            Intrinsics.checkNotNullParameter(str4, "persistCondition");
            Intrinsics.checkNotNullParameter(list, "targeting");
            this.id = i2;
            this.uuid = str;
            this.displayType = str2;
            this.url = str3;
            this.createdEpochTime = j;
            this.persistCondition = str4;
            this.targetingRate = f;
            this.targeting = list;
        }

        public /* synthetic */ Survey(int i2, String str, String str2, String str3, long j, String str4, float f, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i3 & 4) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str2, (i3 & 8) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str3, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str4, (i3 & 64) != 0 ? 0.0f : f, (i3 & 128) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&\u0013B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u001d\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0016¨\u0006'"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$SurveyTargeting;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "component", "pattern", "matchOperation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$SurveyTargeting;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getComponent", "b", "getPattern", "c", "getMatchOperation", "getMatchOperation$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class SurveyTargeting {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String component;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String pattern;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final String matchOperation;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$SurveyTargeting$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$SurveyTargeting$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$SurveyTargeting;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<SurveyTargeting> serializer() {
                return JsonConfig$SurveyTargeting$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public SurveyTargeting() {
            this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void a(SurveyTargeting self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.component, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 0, self.component);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.pattern, ResidentOffersDataFactory.EMPTY_STRING)) {
                output.encodeStringElement(serialDesc, 1, self.pattern);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.matchOperation, ResidentOffersDataFactory.EMPTY_STRING)) {
                return;
            }
            output.encodeStringElement(serialDesc, 2, self.matchOperation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SurveyTargeting)) {
                return false;
            }
            SurveyTargeting surveyTargeting = (SurveyTargeting) other;
            return Intrinsics.areEqual(this.component, surveyTargeting.component) && Intrinsics.areEqual(this.pattern, surveyTargeting.pattern) && Intrinsics.areEqual(this.matchOperation, surveyTargeting.matchOperation);
        }

        public int hashCode() {
            return this.matchOperation.hashCode() + ((this.pattern.hashCode() + (this.component.hashCode() * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "SurveyTargeting(component=" + this.component + ", pattern=" + this.pattern + ", matchOperation=" + this.matchOperation + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ SurveyTargeting(int i, String str, String str2, @SerialName("match_operation") String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.component = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.component = str;
            }
            if ((i & 2) == 0) {
                this.pattern = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.pattern = str2;
            }
            if ((i & 4) == 0) {
                this.matchOperation = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                this.matchOperation = str3;
            }
        }

        public SurveyTargeting(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "component");
            Intrinsics.checkNotNullParameter(str2, "pattern");
            Intrinsics.checkNotNullParameter(str3, "matchOperation");
            this.component = str;
            this.pattern = str2;
            this.matchOperation = str3;
        }

        public /* synthetic */ SurveyTargeting(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i & 2) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str2, (i & 4) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str3);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$\u001dB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B-\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fHÇ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$Survey;", "surveys", "<init>", "(Ljava/util/List;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getSurveys", "()Ljava/util/List;", "getSurveys$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class VoiceOfCustomer {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] b = {new ArrayListSerializer<>(JsonConfig$Survey$$serializer.INSTANCE)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final List<Survey> surveys;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$VoiceOfCustomer$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<VoiceOfCustomer> serializer() {
                return JsonConfig$VoiceOfCustomer$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public VoiceOfCustomer() {
            List list = null;
            this(list, 1, (DefaultConstructorMarker) list);
        }

        @JvmStatic
        public static final /* synthetic */ void b(VoiceOfCustomer self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = b;
            if (!output.shouldEncodeElementDefault(serialDesc, 0) && Intrinsics.areEqual(self.surveys, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 0, serializationStrategyArr[0], self.surveys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VoiceOfCustomer) && Intrinsics.areEqual(this.surveys, ((VoiceOfCustomer) other).surveys);
        }

        public int hashCode() {
            return this.surveys.hashCode();
        }

        @NotNull
        public String toString() {
            return "VoiceOfCustomer(surveys=" + this.surveys + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ VoiceOfCustomer(int i, @SerialName("surveys") List list, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.surveys = CollectionsKt.emptyList();
            } else {
                this.surveys = list;
            }
        }

        public VoiceOfCustomer(List<Survey> list) {
            Intrinsics.checkNotNullParameter(list, "surveys");
            this.surveys = list;
        }

        public /* synthetic */ VoiceOfCustomer(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001bB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B'\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eHÇ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u0014¨\u0006!"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tagId", "<init>", "(Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTagId$annotations", "()V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class WebView {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private final String tagId;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$WebView$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<WebView> serializer() {
                return JsonConfig$WebView$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public WebView() {
            String str = null;
            this(str, 1, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void b(WebView self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (!output.shouldEncodeElementDefault(serialDesc, 0) && self.tagId == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.tagId);
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTagId() {
            return this.tagId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebView) && Intrinsics.areEqual(this.tagId, ((WebView) other).tagId);
        }

        public int hashCode() {
            String str = this.tagId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "WebView(tagId=" + this.tagId + ')';
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ WebView(int i, @SerialName("tag_id") String str, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.tagId = null;
            } else {
                this.tagId = str;
            }
        }

        public WebView(String str) {
            this.tagId = str;
        }

        public /* synthetic */ WebView(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlinx/serialization/json/JsonBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<JsonBuilder, Unit> {
        public static final a l = new a();

        public a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JsonBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
            jsonBuilder.setIgnoreUnknownKeys(true);
            jsonBuilder.setEncodeDefaults(true);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcj/c;", "f", "()Lcj/c;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends Lambda implements Function0<c> {
        public static final b l = new b();

        public b() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c("JsonConfig");
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "jsonString", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", "a", "(Ljava/lang/String;)Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;", "config", "b", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$RootConfig;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "e", "()Z", "Lcj/c;", "logger$delegate", "Lkotlin/Lazy;", "d", "()Lcj/c;", "logger", "Lkotlinx/serialization/json/Json;", "format", "Lkotlinx/serialization/json/Json;", "c", "()Lkotlinx/serialization/json/Json;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final RootConfig a(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                RootConfig rootConfig = (RootConfig) c().decodeFromString(RootConfig.INSTANCE.serializer(), jsonString);
                rootConfig.getProjectConfigurations().getProjectConfig().t(rootConfig.getCsProjectId());
                return rootConfig;
            } catch (IllegalArgumentException e) {
                d().i(e, "Failed to parse JSON project configuration as String");
                return null;
            } catch (SerializationException e2) {
                d().i(e2, "Failed to parse project configuration as String");
                return null;
            }
        }

        @JvmStatic
        @Nullable
        public final String b(RootConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            try {
                return c().encodeToString(RootConfig.INSTANCE.serializer(), config);
            } catch (SerializationException e) {
                d().i(e, "Failed to serialise JSON project configuration as Json");
                return null;
            } catch (IllegalArgumentException e2) {
                d().i(e2, "Failed to serialise JSON project configuration as Json");
                return null;
            }
        }

        @NotNull
        public final Json c() {
            return JsonConfig.c;
        }

        @NotNull
        public final c d() {
            return (c) JsonConfig.b.getValue();
        }

        public final boolean e() {
            try {
                Class.forName("com.contentsquare.CSQ");
                return true;
            } catch (ClassNotFoundException unused) {
                return false;
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bM\b\u0087\b\u0018\u0000 z2\u00020\u0001:\u0002{9BÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010$Bù\u0001\b\u0017\u0012\u0006\u0010%\u001a\u00020\b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0001\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\b\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b#\u0010)J(\u00100\u001a\u00020/2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-HÇ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b=\u0010>\u001a\u0004\b;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u00103R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bF\u0010G\u0012\u0004\bH\u0010>\u001a\u0004\bF\u00105R \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u0010:\u0012\u0004\bK\u0010>\u001a\u0004\bJ\u0010<R \u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bJ\u0010G\u0012\u0004\bM\u0010>\u001a\u0004\bL\u00105R\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\bN\u0010:\u0012\u0004\bO\u0010>R \u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010Q\u0012\u0004\bS\u0010>\u001a\u0004\bI\u0010RR \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010U\u0012\u0004\bX\u0010>\u001a\u0004\bV\u0010WR \u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010Y\u0012\u0004\b\\\u0010>\u001a\u0004\bZ\u0010[R&\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b]\u0010^\u0012\u0004\b`\u0010>\u001a\u0004\b]\u0010_R\"\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010a\u0012\u0004\bc\u0010>\u001a\u0004\bT\u0010bR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bd\u0010@\u0012\u0004\be\u0010>\u001a\u0004\bP\u00103R \u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010f\u0012\u0004\bh\u0010>\u001a\u0004\b?\u0010gR\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bZ\u0010i\u0012\u0004\bk\u0010>\u001a\u0004\bB\u0010jR \u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010l\u0012\u0004\bo\u0010>\u001a\u0004\bm\u0010nR \u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bp\u0010q\u0012\u0004\bs\u0010>\u001a\u0004\bp\u0010rR\"\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010t\u0012\u0004\bw\u0010>\u001a\u0004\bu\u0010vR\"\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010G\u001a\u0004\bN\u00105\"\u0004\bx\u0010yR\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bx\u0010:\u001a\u0004\bd\u0010<¨\u0006|"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "trackingEnabled", ResidentOffersDataFactory.EMPTY_STRING, "endpoint", ResidentOffersDataFactory.EMPTY_STRING, "sample", ResidentOffersDataFactory.EMPTY_STRING, "bucketSize", "crashHandler", "sessionTimeout", "optOutByDefaultFromConfig", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;", "clientMode", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;", "inAppConfig", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;", "sessionReplay", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", "featureFlags", "encryptionPublicKeyId", "encryptionPublicKey", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;", "apiErrors", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;", "apiErrorsV2", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;", "webView", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;", "staticResourceManager", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;", "voc", "csProjectId", "<init>", "(ZLjava/lang/String;FIZIZLcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;I)V", "seen1", "optOutByDefault", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;FIZIZLcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;IZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", ResidentOffersDataFactory.EMPTY_STRING, "u", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "r", "()Z", "getTrackingEnabled$annotations", "()V", "b", "Ljava/lang/String;", "j", "c", "F", "n", "()F", "d", "I", "getBucketSize$annotations", "e", "f", "getCrashHandler$annotations", "p", "getSessionTimeout$annotations", "g", "getOptOutByDefaultFromConfig$annotations", "h", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$ClientMode;", "getClientMode$annotations", "i", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;", "l", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$InAppConfig;", "getInAppConfig$annotations", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;", "o", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$SessionReplay;", "getSessionReplay$annotations", "k", "Ljava/util/List;", "()Ljava/util/List;", "getFeatureFlags$annotations", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "getEncryptionPublicKeyId$annotations", "m", "getEncryptionPublicKey$annotations", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrors;", "getApiErrors$annotations", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$ApiErrorsV2;", "getApiErrorsV2$annotations", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;", "s", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$WebView;", "getWebView$annotations", "q", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$StaticResourceManager;", "getStaticResourceManager$annotations", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;", "getVoc", "()Lcom/contentsquare/android/core/features/config/model/JsonConfig$VoiceOfCustomer;", "getVoc$annotations", "t", "(I)V", "Companion", "$serializer", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ProjectConfiguration {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final KSerializer<Object>[] u = {null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer<>(JsonConfig$FeatureFlag$$serializer.INSTANCE), null, null, null, null, null, null, null, null, null};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean trackingEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String endpoint;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float sample;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int bucketSize;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean crashHandler;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int sessionTimeout;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean optOutByDefaultFromConfig;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private final ClientMode clientMode;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        private final InAppConfig inAppConfig;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        private final SessionReplay sessionReplay;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        private final List<FeatureFlag> featureFlags;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        private final Integer encryptionPublicKeyId;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Nullable
        private final String encryptionPublicKey;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @NotNull
        private final ApiErrors apiErrors;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @Nullable
        private final ApiErrorsV2 apiErrorsV2;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @NotNull
        private final WebView webView;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @NotNull
        private final StaticResourceManager staticResourceManager;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @Nullable
        private final VoiceOfCustomer voc;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private int csProjectId;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final boolean optOutByDefault;

        /* JADX INFO: renamed from: com.contentsquare.android.core.features.config.model.JsonConfig$ProjectConfiguration$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "serializer", "()Lkotlinx/serialization/KSerializer;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<ProjectConfiguration> serializer() {
                return JsonConfig$ProjectConfiguration$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
        public /* synthetic */ ProjectConfiguration(int i, @SerialName("enabled") boolean z, String str, float f, @SerialName("bucket") int i2, @SerialName("crash_handler") boolean z2, @SerialName("session_timeout") int i3, @SerialName("opt_out_by_default") boolean z3, @SerialName("client_mode") ClientMode clientMode, @SerialName("in_app_config") InAppConfig inAppConfig, @SerialName("session_replay") SessionReplay sessionReplay, @SerialName("feature_flags") List list, @SerialName("encryption_public_key_id") Integer num, @SerialName("encryption_public_key") String str2, @SerialName("api_errors") ApiErrors apiErrors, @SerialName("api_errors_troubleshooting_v2") ApiErrorsV2 apiErrorsV2, @SerialName("webview") WebView webView, @SerialName("static_resource_manager") StaticResourceManager staticResourceManager, @SerialName("voc") VoiceOfCustomer voiceOfCustomer, int i4, boolean z4, SerializationConstructorMarker serializationConstructorMarker) {
            if (255 != (i & ApduCommand.APDU_DATA_MAX_LENGTH)) {
                PluginExceptionsKt.throwMissingFieldException(i, ApduCommand.APDU_DATA_MAX_LENGTH, JsonConfig$ProjectConfiguration$$serializer.INSTANCE.getDescriptor());
            }
            this.trackingEnabled = z;
            this.endpoint = str;
            this.sample = f;
            this.bucketSize = i2;
            this.crashHandler = z2;
            this.sessionTimeout = i3;
            boolean z10 = z3;
            this.optOutByDefaultFromConfig = z10;
            this.clientMode = clientMode;
            int i5 = 3;
            boolean z11 = false;
            String str3 = null;
            this.inAppConfig = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0 ? new InAppConfig(str3, z11, i5, (DefaultConstructorMarker) str3) : inAppConfig;
            if ((i & 512) == 0) {
                this.sessionReplay = new SessionReplay((String) null, 0.0f, false, (String) null, (String) null, (List) null, false, (String) null, false, false, (MaskingRules) null, 2047, (DefaultConstructorMarker) null);
            } else {
                this.sessionReplay = sessionReplay;
            }
            this.featureFlags = (i & 1024) == 0 ? CollectionsKt.emptyList() : list;
            if ((i & RecyclerView.n.FLAG_MOVED) == 0) {
                this.encryptionPublicKeyId = null;
            } else {
                this.encryptionPublicKeyId = num;
            }
            if ((i & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) == 0) {
                this.encryptionPublicKey = null;
            } else {
                this.encryptionPublicKey = str2;
            }
            if ((i & 8192) == 0) {
                this.apiErrors = new ApiErrors(false, false, false, false, (List) null, (List) null, 63, (DefaultConstructorMarker) null);
            } else {
                this.apiErrors = apiErrors;
            }
            if ((i & 16384) == 0) {
                this.apiErrorsV2 = null;
            } else {
                this.apiErrorsV2 = apiErrorsV2;
            }
            this.webView = (32768 & i) == 0 ? new WebView(str3, 1, (DefaultConstructorMarker) str3) : webView;
            this.staticResourceManager = (65536 & i) == 0 ? new StaticResourceManager(z11, str3, i5, (DefaultConstructorMarker) str3) : staticResourceManager;
            if ((131072 & i) == 0) {
                this.voc = null;
            } else {
                this.voc = voiceOfCustomer;
            }
            if ((262144 & i) == 0) {
                this.csProjectId = 0;
            } else {
                this.csProjectId = i4;
            }
            if ((i & 524288) == 0) {
                this.optOutByDefault = JsonConfig.INSTANCE.e() ? true : z10;
            } else {
                this.optOutByDefault = z4;
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0083  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
        @JvmStatic
        public static final /* synthetic */ void u(ProjectConfiguration self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = u;
            boolean z = false;
            output.encodeBooleanElement(serialDesc, 0, self.trackingEnabled);
            char c = 1;
            output.encodeStringElement(serialDesc, 1, self.endpoint);
            output.encodeFloatElement(serialDesc, 2, self.sample);
            int i = 3;
            output.encodeIntElement(serialDesc, 3, self.bucketSize);
            output.encodeBooleanElement(serialDesc, 4, self.crashHandler);
            output.encodeIntElement(serialDesc, 5, self.sessionTimeout);
            output.encodeBooleanElement(serialDesc, 6, self.optOutByDefaultFromConfig);
            output.encodeSerializableElement(serialDesc, 7, JsonConfig$ClientMode$$serializer.INSTANCE, self.clientMode);
            String str = null;
            if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.inAppConfig, new InAppConfig(str, z, i, (DefaultConstructorMarker) str))) {
                output.encodeSerializableElement(serialDesc, 8, JsonConfig$InAppConfig$$serializer.INSTANCE, self.inAppConfig);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9)) {
                output.encodeSerializableElement(serialDesc, 9, JsonConfig$SessionReplay$$serializer.INSTANCE, self.sessionReplay);
            } else {
                if (!Intrinsics.areEqual(self.sessionReplay, new SessionReplay((String) null, 0.0f, false, (String) null, (String) null, (List) null, false, (String) null, false, false, (MaskingRules) null, 2047, (DefaultConstructorMarker) null))) {
                    output.encodeSerializableElement(serialDesc, 9, JsonConfig$SessionReplay$$serializer.INSTANCE, self.sessionReplay);
                }
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.featureFlags, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 10, serializationStrategyArr[10], self.featureFlags);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.encryptionPublicKeyId != null) {
                output.encodeNullableSerializableElement(serialDesc, 11, IntSerializer.INSTANCE, self.encryptionPublicKeyId);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 12) || self.encryptionPublicKey != null) {
                output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.encryptionPublicKey);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 13)) {
                output.encodeSerializableElement(serialDesc, 13, JsonConfig$ApiErrors$$serializer.INSTANCE, self.apiErrors);
            } else {
                if (!Intrinsics.areEqual(self.apiErrors, new ApiErrors(false, false, false, false, (List) null, (List) null, 63, (DefaultConstructorMarker) null))) {
                    output.encodeSerializableElement(serialDesc, 13, JsonConfig$ApiErrors$$serializer.INSTANCE, self.apiErrors);
                }
            }
            if (output.shouldEncodeElementDefault(serialDesc, 14) || self.apiErrorsV2 != null) {
                output.encodeNullableSerializableElement(serialDesc, 14, JsonConfig$ApiErrorsV2$$serializer.INSTANCE, self.apiErrorsV2);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.webView, new WebView(str, (int) (c == true ? 1 : 0), (DefaultConstructorMarker) str))) {
                output.encodeSerializableElement(serialDesc, 15, JsonConfig$WebView$$serializer.INSTANCE, self.webView);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 16) || !Intrinsics.areEqual(self.staticResourceManager, new StaticResourceManager(z, str, i, (DefaultConstructorMarker) str))) {
                output.encodeSerializableElement(serialDesc, 16, JsonConfig$StaticResourceManager$$serializer.INSTANCE, self.staticResourceManager);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 17) || self.voc != null) {
                output.encodeNullableSerializableElement(serialDesc, 17, JsonConfig$VoiceOfCustomer$$serializer.INSTANCE, self.voc);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 18) || self.csProjectId != 0) {
                output.encodeIntElement(serialDesc, 18, self.csProjectId);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 19)) {
                if (self.optOutByDefault == (JsonConfig.INSTANCE.e() ? true : self.optOutByDefaultFromConfig)) {
                    return;
                }
            }
            output.encodeBooleanElement(serialDesc, 19, self.optOutByDefault);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ApiErrors getApiErrors() {
            return this.apiErrors;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ApiErrorsV2 getApiErrorsV2() {
            return this.apiErrorsV2;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getBucketSize() {
            return this.bucketSize;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final ClientMode getClientMode() {
            return this.clientMode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProjectConfiguration)) {
                return false;
            }
            ProjectConfiguration projectConfiguration = (ProjectConfiguration) other;
            return this.trackingEnabled == projectConfiguration.trackingEnabled && Intrinsics.areEqual(this.endpoint, projectConfiguration.endpoint) && Float.compare(this.sample, projectConfiguration.sample) == 0 && this.bucketSize == projectConfiguration.bucketSize && this.crashHandler == projectConfiguration.crashHandler && this.sessionTimeout == projectConfiguration.sessionTimeout && this.optOutByDefaultFromConfig == projectConfiguration.optOutByDefaultFromConfig && Intrinsics.areEqual(this.clientMode, projectConfiguration.clientMode) && Intrinsics.areEqual(this.inAppConfig, projectConfiguration.inAppConfig) && Intrinsics.areEqual(this.sessionReplay, projectConfiguration.sessionReplay) && Intrinsics.areEqual(this.featureFlags, projectConfiguration.featureFlags) && Intrinsics.areEqual(this.encryptionPublicKeyId, projectConfiguration.encryptionPublicKeyId) && Intrinsics.areEqual(this.encryptionPublicKey, projectConfiguration.encryptionPublicKey) && Intrinsics.areEqual(this.apiErrors, projectConfiguration.apiErrors) && Intrinsics.areEqual(this.apiErrorsV2, projectConfiguration.apiErrorsV2) && Intrinsics.areEqual(this.webView, projectConfiguration.webView) && Intrinsics.areEqual(this.staticResourceManager, projectConfiguration.staticResourceManager) && Intrinsics.areEqual(this.voc, projectConfiguration.voc) && this.csProjectId == projectConfiguration.csProjectId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getCrashHandler() {
            return this.crashHandler;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getCsProjectId() {
            return this.csProjectId;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getEncryptionPublicKey() {
            return this.encryptionPublicKey;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v13, types: [int] */
        /* JADX WARN: Type inference failed for: r0v36 */
        /* JADX WARN: Type inference failed for: r0v37 */
        /* JADX WARN: Type inference failed for: r0v38 */
        /* JADX WARN: Type inference failed for: r0v39 */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v30 */
        /* JADX WARN: Type inference failed for: r2v8, types: [int] */
        public int hashCode() {
            boolean z = this.trackingEnabled;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int iHashCode = (Integer.hashCode(this.bucketSize) + ((Float.hashCode(this.sample) + ((this.endpoint.hashCode() + (r0 * 31)) * 31)) * 31)) * 31;
            boolean z2 = this.crashHandler;
            ?? r1 = z2;
            if (z2) {
                r1 = 1;
            }
            int iHashCode2 = (Integer.hashCode(this.sessionTimeout) + ((iHashCode + r1) * 31)) * 31;
            boolean z3 = this.optOutByDefaultFromConfig;
            int iHashCode3 = (this.featureFlags.hashCode() + ((this.sessionReplay.hashCode() + ((this.inAppConfig.hashCode() + ((this.clientMode.hashCode() + ((iHashCode2 + (z3 ? 1 : z3)) * 31)) * 31)) * 31)) * 31)) * 31;
            Integer num = this.encryptionPublicKeyId;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.encryptionPublicKey;
            int iHashCode5 = (this.apiErrors.hashCode() + ((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
            ApiErrorsV2 apiErrorsV2 = this.apiErrorsV2;
            int iHashCode6 = (this.staticResourceManager.hashCode() + ((this.webView.hashCode() + ((iHashCode5 + (apiErrorsV2 == null ? 0 : apiErrorsV2.hashCode())) * 31)) * 31)) * 31;
            VoiceOfCustomer voiceOfCustomer = this.voc;
            return Integer.hashCode(this.csProjectId) + ((iHashCode6 + (voiceOfCustomer != null ? voiceOfCustomer.hashCode() : 0)) * 31);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final Integer getEncryptionPublicKeyId() {
            return this.encryptionPublicKeyId;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getEndpoint() {
            return this.endpoint;
        }

        @NotNull
        public final List<FeatureFlag> k() {
            return this.featureFlags;
        }

        @NotNull
        /* JADX INFO: renamed from: l, reason: from getter */
        public final InAppConfig getInAppConfig() {
            return this.inAppConfig;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getOptOutByDefault() {
            return this.optOutByDefault;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final float getSample() {
            return this.sample;
        }

        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public final SessionReplay getSessionReplay() {
            return this.sessionReplay;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final int getSessionTimeout() {
            return this.sessionTimeout;
        }

        @NotNull
        /* JADX INFO: renamed from: q, reason: from getter */
        public final StaticResourceManager getStaticResourceManager() {
            return this.staticResourceManager;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getTrackingEnabled() {
            return this.trackingEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: s, reason: from getter */
        public final WebView getWebView() {
            return this.webView;
        }

        public final void t(int i) {
            this.csProjectId = i;
        }

        @NotNull
        public String toString() {
            return "ProjectConfiguration(trackingEnabled=" + this.trackingEnabled + ", endpoint=" + this.endpoint + ", sample=" + this.sample + ", bucketSize=" + this.bucketSize + ", crashHandler=" + this.crashHandler + ", sessionTimeout=" + this.sessionTimeout + ", optOutByDefaultFromConfig=" + this.optOutByDefaultFromConfig + ", clientMode=" + this.clientMode + ", inAppConfig=" + this.inAppConfig + ", sessionReplay=" + this.sessionReplay + ", featureFlags=" + this.featureFlags + ", encryptionPublicKeyId=" + this.encryptionPublicKeyId + ", encryptionPublicKey=" + this.encryptionPublicKey + ", apiErrors=" + this.apiErrors + ", apiErrorsV2=" + this.apiErrorsV2 + ", webView=" + this.webView + ", staticResourceManager=" + this.staticResourceManager + ", voc=" + this.voc + ", csProjectId=" + this.csProjectId + ')';
        }

        public ProjectConfiguration(boolean z, String str, float f, int i, boolean z2, int i2, boolean z3, ClientMode clientMode, InAppConfig inAppConfig, SessionReplay sessionReplay, List<FeatureFlag> list, Integer num, String str2, ApiErrors apiErrors, ApiErrorsV2 apiErrorsV2, WebView webView, StaticResourceManager staticResourceManager, VoiceOfCustomer voiceOfCustomer, int i3) {
            Intrinsics.checkNotNullParameter(str, "endpoint");
            Intrinsics.checkNotNullParameter(clientMode, "clientMode");
            Intrinsics.checkNotNullParameter(inAppConfig, "inAppConfig");
            Intrinsics.checkNotNullParameter(sessionReplay, "sessionReplay");
            Intrinsics.checkNotNullParameter(list, "featureFlags");
            Intrinsics.checkNotNullParameter(apiErrors, "apiErrors");
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(staticResourceManager, "staticResourceManager");
            this.trackingEnabled = z;
            this.endpoint = str;
            this.sample = f;
            this.bucketSize = i;
            this.crashHandler = z2;
            this.sessionTimeout = i2;
            this.optOutByDefaultFromConfig = z3;
            this.clientMode = clientMode;
            this.inAppConfig = inAppConfig;
            this.sessionReplay = sessionReplay;
            this.featureFlags = list;
            this.encryptionPublicKeyId = num;
            this.encryptionPublicKey = str2;
            this.apiErrors = apiErrors;
            this.apiErrorsV2 = apiErrorsV2;
            this.webView = webView;
            this.staticResourceManager = staticResourceManager;
            this.voc = voiceOfCustomer;
            this.csProjectId = i3;
            this.optOutByDefault = JsonConfig.INSTANCE.e() ? true : z3;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ProjectConfiguration(boolean z, String str, float f, int i, boolean z2, int i2, boolean z3, ClientMode clientMode, InAppConfig inAppConfig, SessionReplay sessionReplay, List list, Integer num, String str2, ApiErrors apiErrors, ApiErrorsV2 apiErrorsV2, WebView webView, StaticResourceManager staticResourceManager, VoiceOfCustomer voiceOfCustomer, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            int i5 = 3;
            boolean z4 = false;
            String str3 = null;
            this(z, str, f, i, z2, i2, z3, clientMode, (i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? new InAppConfig(str3, z4, i5, (DefaultConstructorMarker) str3) : inAppConfig, (i4 & 512) != 0 ? new SessionReplay((String) null, 0.0f, false, (String) null, (String) null, (List) null, false, (String) null, false, false, (MaskingRules) null, 2047, (DefaultConstructorMarker) null) : sessionReplay, (i4 & 1024) != 0 ? CollectionsKt.emptyList() : list, (i4 & RecyclerView.n.FLAG_MOVED) != 0 ? null : num, (i4 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? null : str2, (i4 & 8192) != 0 ? new ApiErrors(false, false, false, false, (List) null, (List) null, 63, (DefaultConstructorMarker) null) : apiErrors, (i4 & 16384) != 0 ? null : apiErrorsV2, (32768 & i4) != 0 ? new WebView(str3, 1, (DefaultConstructorMarker) str3) : webView, (65536 & i4) != 0 ? new StaticResourceManager(z4, str3, i5, (DefaultConstructorMarker) str3) : staticResourceManager, (131072 & i4) != 0 ? null : voiceOfCustomer, (i4 & 262144) != 0 ? 0 : i3);
        }
    }
}
