package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulkDataManifestEntryKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/BulkDataManifestEntryKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BulkDataManifestEntryKt {
    public static final BulkDataManifestEntryKt INSTANCE = new BulkDataManifestEntryKt();

    /* JADX INFO: compiled from: BulkDataManifestEntryKt.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001b\u001a\u00020\u001cH\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000b¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/BulkDataManifestEntryKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry$Builder;)V", "value", "", "category", "getCategory", "()I", "setCategory", "(I)V", "Lcom/google/protobuf/ByteString;", "categorySpecificData", "getCategorySpecificData", "()Lcom/google/protobuf/ByteString;", "setCategorySpecificData", "(Lcom/google/protobuf/ByteString;)V", "identifier", "getIdentifier", "setIdentifier", "manifestCount", "getManifestCount", "setManifestCount", "manifestIndex", "getManifestIndex", "setManifestIndex", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "clearCategory", "", "clearCategorySpecificData", "clearIdentifier", "clearManifestCount", "clearManifestIndex", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Bulkdata.BulkDataManifestEntry.Builder _builder;

        public /* synthetic */ Dsl(Bulkdata.BulkDataManifestEntry.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Bulkdata.BulkDataManifestEntry.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: BulkDataManifestEntryKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/BulkDataManifestEntryKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/BulkDataManifestEntryKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Bulkdata.BulkDataManifestEntry.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Bulkdata.BulkDataManifestEntry _build() throws UninitializedMessageException {
            Bulkdata.BulkDataManifestEntry bulkDataManifestEntryM2817build = this._builder.m2817build();
            Intrinsics.checkNotNullExpressionValue(bulkDataManifestEntryM2817build, "_builder.build()");
            return bulkDataManifestEntryM2817build;
        }

        @JvmName(name = "getIdentifier")
        public final ByteString getIdentifier() {
            ByteString identifier = this._builder.getIdentifier();
            Intrinsics.checkNotNullExpressionValue(identifier, "_builder.getIdentifier()");
            return identifier;
        }

        @JvmName(name = "setIdentifier")
        public final void setIdentifier(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        @JvmName(name = "getCategory")
        public final int getCategory() {
            return this._builder.getCategory();
        }

        @JvmName(name = "setCategory")
        public final void setCategory(int i) {
            this._builder.setCategory(i);
        }

        public final void clearCategory() {
            this._builder.clearCategory();
        }

        @JvmName(name = "getManifestIndex")
        public final int getManifestIndex() {
            return this._builder.getManifestIndex();
        }

        @JvmName(name = "setManifestIndex")
        public final void setManifestIndex(int i) {
            this._builder.setManifestIndex(i);
        }

        public final void clearManifestIndex() {
            this._builder.clearManifestIndex();
        }

        @JvmName(name = "getManifestCount")
        public final int getManifestCount() {
            return this._builder.getManifestCount();
        }

        @JvmName(name = "setManifestCount")
        public final void setManifestCount(int i) {
            this._builder.setManifestCount(i);
        }

        public final void clearManifestCount() {
            this._builder.clearManifestCount();
        }

        @JvmName(name = "getCategorySpecificData")
        public final ByteString getCategorySpecificData() {
            ByteString categorySpecificData = this._builder.getCategorySpecificData();
            Intrinsics.checkNotNullExpressionValue(categorySpecificData, "_builder.getCategorySpecificData()");
            return categorySpecificData;
        }

        @JvmName(name = "setCategorySpecificData")
        public final void setCategorySpecificData(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setCategorySpecificData(value);
        }

        public final void clearCategorySpecificData() {
            this._builder.clearCategorySpecificData();
        }
    }

    private BulkDataManifestEntryKt() {
    }
}
