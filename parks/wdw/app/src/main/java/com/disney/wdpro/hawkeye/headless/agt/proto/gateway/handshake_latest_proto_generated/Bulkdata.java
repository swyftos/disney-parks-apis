package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.h1;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.m;
import com.google.protobuf.m0;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.q;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public final class Bulkdata {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000ebulkdata.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"A\n\u0013GetBulkDataManifest\u0012\u0010\n\bcategory\u0018\u0001 \u0001(\r\u0012\u0018\n\u0010manifest_options\u0018\u0002 \u0001(\f\"\u008d\u0001\n\u0015BulkDataManifestEntry\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\u0016\n\u000emanifest_index\u0018\u0003 \u0001(\r\u0012\u0016\n\u000emanifest_count\u0018\u0004 \u0001(\r\u0012\u001e\n\u0016category_specific_data\u0018\u0005 \u0001(\f\"v\n\u0017RequestBulkDataTransfer\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\u0019\n\u0011block_start_index\u0018\u0003 \u0001(\r\u0012\u001a\n\u0012validate_integrity\u0018\u0004 \u0001(\b\"\u0087\u0001\n\u0015BulkDataTransferStart\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\f\n\u0004size\u0018\u0003 \u0001(\r\u0012\u0013\n\u000bblock_index\u0018\u0004 \u0001(\r\u0012\u0013\n\u000bblock_count\u0018\u0005 \u0001(\r\u0012\u0010\n\bmetadata\u0018\u0006 \u0001(\f\"R\n\u0018BulkDataTransferComplete\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\u0010\n\bchecksum\u0018\u0003 \u0001(\f\"\u0016\n\u0014StopBulkDataTransfer\"?\n\u0017NotifyBulkDataAvailable\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\rb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable;

    public static final class BulkDataManifestEntry extends k0 implements BulkDataManifestEntryOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int CATEGORY_SPECIFIC_DATA_FIELD_NUMBER = 5;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int MANIFEST_COUNT_FIELD_NUMBER = 4;
        public static final int MANIFEST_INDEX_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private com.google.protobuf.j categorySpecificData_;
        private int category_;
        private com.google.protobuf.j identifier_;
        private int manifestCount_;
        private int manifestIndex_;
        private byte memoizedIsInitialized;
        private static final BulkDataManifestEntry DEFAULT_INSTANCE = new BulkDataManifestEntry();
        private static final y1<BulkDataManifestEntry> PARSER = new a();

        class a extends com.google.protobuf.c<BulkDataManifestEntry> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public BulkDataManifestEntry j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = BulkDataManifestEntry.newBuilder();
                try {
                    builderNewBuilder.m3342mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3321buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3321buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3321buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3321buildPartial());
                }
            }
        }

        public static BulkDataManifestEntry getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3315toBuilder();
        }

        public static BulkDataManifestEntry parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static BulkDataManifestEntry parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (BulkDataManifestEntry) PARSER.i(byteBuffer);
        }

        public static y1<BulkDataManifestEntry> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkDataManifestEntry)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            BulkDataManifestEntry bulkDataManifestEntry = (BulkDataManifestEntry) obj;
            return getIdentifier().equals(bulkDataManifestEntry.getIdentifier()) && getCategory() == bulkDataManifestEntry.getCategory() && getManifestIndex() == bulkDataManifestEntry.getManifestIndex() && getManifestCount() == bulkDataManifestEntry.getManifestCount() && getCategorySpecificData().equals(bulkDataManifestEntry.getCategorySpecificData()) && getUnknownFields().equals(bulkDataManifestEntry.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public com.google.protobuf.j getCategorySpecificData() {
            return this.categorySpecificData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public com.google.protobuf.j getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public int getManifestCount() {
            return this.manifestCount_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public int getManifestIndex() {
            return this.manifestIndex_;
        }

        public y1<BulkDataManifestEntry> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iH = !this.identifier_.isEmpty() ? m.h(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iH += m.X(2, i2);
            }
            int i3 = this.manifestIndex_;
            if (i3 != 0) {
                iH += m.X(3, i3);
            }
            int i4 = this.manifestCount_;
            if (i4 != 0) {
                iH += m.X(4, i4);
            }
            if (!this.categorySpecificData_.isEmpty()) {
                iH += m.h(5, this.categorySpecificData_);
            }
            int serializedSize = iH + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getManifestIndex()) * 37) + 4) * 53) + getManifestCount()) * 37) + 5) * 53) + getCategorySpecificData().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable.d(BulkDataManifestEntry.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!this.identifier_.isEmpty()) {
                mVar.p0(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            int i2 = this.manifestIndex_;
            if (i2 != 0) {
                mVar.Z0(3, i2);
            }
            int i3 = this.manifestCount_;
            if (i3 != 0) {
                mVar.Z0(4, i3);
            }
            if (!this.categorySpecificData_.isEmpty()) {
                mVar.p0(5, this.categorySpecificData_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new BulkDataManifestEntry();
        }

        public static final class Builder extends k0.b<Builder> implements BulkDataManifestEntryOrBuilder {
            private com.google.protobuf.j categorySpecificData_;
            private int category_;
            private com.google.protobuf.j identifier_;
            private int manifestCount_;
            private int manifestIndex_;

            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                z();
                return this;
            }

            public Builder clearCategorySpecificData() {
                this.categorySpecificData_ = BulkDataManifestEntry.getDefaultInstance().getCategorySpecificData();
                z();
                return this;
            }

            public Builder clearIdentifier() {
                this.identifier_ = BulkDataManifestEntry.getDefaultInstance().getIdentifier();
                z();
                return this;
            }

            public Builder clearManifestCount() {
                this.manifestCount_ = 0;
                z();
                return this;
            }

            public Builder clearManifestIndex() {
                this.manifestIndex_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public int getCategory() {
                return this.category_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public com.google.protobuf.j getCategorySpecificData() {
                return this.categorySpecificData_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public com.google.protobuf.j getIdentifier() {
                return this.identifier_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public int getManifestCount() {
                return this.manifestCount_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public int getManifestIndex() {
                return this.manifestIndex_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable.d(BulkDataManifestEntry.class, Builder.class);
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                z();
                return this;
            }

            public Builder setCategorySpecificData(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.categorySpecificData_ = jVar;
                z();
                return this;
            }

            public Builder setIdentifier(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.identifier_ = jVar;
                z();
                return this;
            }

            public Builder setManifestCount(int i) {
                this.manifestCount_ = i;
                z();
                return this;
            }

            public Builder setManifestIndex(int i) {
                this.manifestIndex_ = i;
                z();
                return this;
            }

            private Builder() {
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.categorySpecificData_ = jVar;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3317addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataManifestEntry m3319build() throws v2 {
                BulkDataManifestEntry bulkDataManifestEntryM3321buildPartial = m3321buildPartial();
                if (bulkDataManifestEntryM3321buildPartial.isInitialized()) {
                    return bulkDataManifestEntryM3321buildPartial;
                }
                throw com.google.protobuf.a.a.k(bulkDataManifestEntryM3321buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataManifestEntry m3321buildPartial() {
                BulkDataManifestEntry bulkDataManifestEntry = new BulkDataManifestEntry(this);
                bulkDataManifestEntry.identifier_ = this.identifier_;
                bulkDataManifestEntry.category_ = this.category_;
                bulkDataManifestEntry.manifestIndex_ = this.manifestIndex_;
                bulkDataManifestEntry.manifestCount_ = this.manifestCount_;
                bulkDataManifestEntry.categorySpecificData_ = this.categorySpecificData_;
                y();
                return bulkDataManifestEntry;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3327clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataManifestEntry mo3311getDefaultInstanceForType() {
                return BulkDataManifestEntry.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3347setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3349setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3351setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3330clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3345mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3325clear() {
                super.clear();
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.category_ = 0;
                this.manifestIndex_ = 0;
                this.manifestCount_ = 0;
                this.categorySpecificData_ = jVar;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.categorySpecificData_ = jVar;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3336clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3340mergeFrom(h1 h1Var) {
                if (h1Var instanceof BulkDataManifestEntry) {
                    return mergeFrom((BulkDataManifestEntry) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(BulkDataManifestEntry bulkDataManifestEntry) {
                if (bulkDataManifestEntry == BulkDataManifestEntry.getDefaultInstance()) {
                    return this;
                }
                com.google.protobuf.j identifier = bulkDataManifestEntry.getIdentifier();
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                if (identifier != jVar) {
                    setIdentifier(bulkDataManifestEntry.getIdentifier());
                }
                if (bulkDataManifestEntry.getCategory() != 0) {
                    setCategory(bulkDataManifestEntry.getCategory());
                }
                if (bulkDataManifestEntry.getManifestIndex() != 0) {
                    setManifestIndex(bulkDataManifestEntry.getManifestIndex());
                }
                if (bulkDataManifestEntry.getManifestCount() != 0) {
                    setManifestCount(bulkDataManifestEntry.getManifestCount());
                }
                if (bulkDataManifestEntry.getCategorySpecificData() != jVar) {
                    setCategorySpecificData(bulkDataManifestEntry.getCategorySpecificData());
                }
                m3345mergeUnknownFields(bulkDataManifestEntry.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3342mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.identifier_ = kVar.s();
                                } else if (iL == 16) {
                                    this.category_ = kVar.M();
                                } else if (iL == 24) {
                                    this.manifestIndex_ = kVar.M();
                                } else if (iL == 32) {
                                    this.manifestCount_ = kVar.M();
                                } else if (iL != 42) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.categorySpecificData_ = kVar.s();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private BulkDataManifestEntry(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(BulkDataManifestEntry bulkDataManifestEntry) {
            return DEFAULT_INSTANCE.m3315toBuilder().mergeFrom(bulkDataManifestEntry);
        }

        public static BulkDataManifestEntry parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (BulkDataManifestEntry) PARSER.l(byteBuffer, zVar);
        }

        public static BulkDataManifestEntry parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static BulkDataManifestEntry parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (BulkDataManifestEntry) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public BulkDataManifestEntry mo3311getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3313newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3315toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private BulkDataManifestEntry() {
            this.memoizedIsInitialized = (byte) -1;
            com.google.protobuf.j jVar = com.google.protobuf.j.b;
            this.identifier_ = jVar;
            this.categorySpecificData_ = jVar;
        }

        public static BulkDataManifestEntry parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (BulkDataManifestEntry) PARSER.b(jVar, zVar);
        }

        public static BulkDataManifestEntry parseFrom(byte[] bArr) throws n0 {
            return (BulkDataManifestEntry) PARSER.a(bArr);
        }

        public static BulkDataManifestEntry parseFrom(byte[] bArr, z zVar) throws n0 {
            return (BulkDataManifestEntry) PARSER.m(bArr, zVar);
        }

        public static BulkDataManifestEntry parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static BulkDataManifestEntry parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static BulkDataManifestEntry parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static BulkDataManifestEntry parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface BulkDataManifestEntryOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        com.google.protobuf.j getCategorySpecificData();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3311getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3311getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        com.google.protobuf.j getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        int getManifestCount();

        int getManifestIndex();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class BulkDataTransferComplete extends k0 implements BulkDataTransferCompleteOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int CHECKSUM_FIELD_NUMBER = 3;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int category_;
        private com.google.protobuf.j checksum_;
        private com.google.protobuf.j identifier_;
        private byte memoizedIsInitialized;
        private static final BulkDataTransferComplete DEFAULT_INSTANCE = new BulkDataTransferComplete();
        private static final y1<BulkDataTransferComplete> PARSER = new a();

        class a extends com.google.protobuf.c<BulkDataTransferComplete> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public BulkDataTransferComplete j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = BulkDataTransferComplete.newBuilder();
                try {
                    builderNewBuilder.m3384mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3363buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3363buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3363buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3363buildPartial());
                }
            }
        }

        public static BulkDataTransferComplete getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3357toBuilder();
        }

        public static BulkDataTransferComplete parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static BulkDataTransferComplete parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (BulkDataTransferComplete) PARSER.i(byteBuffer);
        }

        public static y1<BulkDataTransferComplete> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkDataTransferComplete)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            BulkDataTransferComplete bulkDataTransferComplete = (BulkDataTransferComplete) obj;
            return getIdentifier().equals(bulkDataTransferComplete.getIdentifier()) && getCategory() == bulkDataTransferComplete.getCategory() && getChecksum().equals(bulkDataTransferComplete.getChecksum()) && getUnknownFields().equals(bulkDataTransferComplete.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public com.google.protobuf.j getChecksum() {
            return this.checksum_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public com.google.protobuf.j getIdentifier() {
            return this.identifier_;
        }

        public y1<BulkDataTransferComplete> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iH = !this.identifier_.isEmpty() ? m.h(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iH += m.X(2, i2);
            }
            if (!this.checksum_.isEmpty()) {
                iH += m.h(3, this.checksum_);
            }
            int serializedSize = iH + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getChecksum().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable.d(BulkDataTransferComplete.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!this.identifier_.isEmpty()) {
                mVar.p0(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            if (!this.checksum_.isEmpty()) {
                mVar.p0(3, this.checksum_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new BulkDataTransferComplete();
        }

        public static final class Builder extends k0.b<Builder> implements BulkDataTransferCompleteOrBuilder {
            private int category_;
            private com.google.protobuf.j checksum_;
            private com.google.protobuf.j identifier_;

            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                z();
                return this;
            }

            public Builder clearChecksum() {
                this.checksum_ = BulkDataTransferComplete.getDefaultInstance().getChecksum();
                z();
                return this;
            }

            public Builder clearIdentifier() {
                this.identifier_ = BulkDataTransferComplete.getDefaultInstance().getIdentifier();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public int getCategory() {
                return this.category_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public com.google.protobuf.j getChecksum() {
                return this.checksum_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public com.google.protobuf.j getIdentifier() {
                return this.identifier_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable.d(BulkDataTransferComplete.class, Builder.class);
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                z();
                return this;
            }

            public Builder setChecksum(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.checksum_ = jVar;
                z();
                return this;
            }

            public Builder setIdentifier(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.identifier_ = jVar;
                z();
                return this;
            }

            private Builder() {
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.checksum_ = jVar;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3359addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferComplete m3361build() throws v2 {
                BulkDataTransferComplete bulkDataTransferCompleteM3363buildPartial = m3363buildPartial();
                if (bulkDataTransferCompleteM3363buildPartial.isInitialized()) {
                    return bulkDataTransferCompleteM3363buildPartial;
                }
                throw com.google.protobuf.a.a.k(bulkDataTransferCompleteM3363buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferComplete m3363buildPartial() {
                BulkDataTransferComplete bulkDataTransferComplete = new BulkDataTransferComplete(this);
                bulkDataTransferComplete.identifier_ = this.identifier_;
                bulkDataTransferComplete.category_ = this.category_;
                bulkDataTransferComplete.checksum_ = this.checksum_;
                y();
                return bulkDataTransferComplete;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3369clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferComplete mo3353getDefaultInstanceForType() {
                return BulkDataTransferComplete.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3389setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3391setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3393setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3372clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3387mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3367clear() {
                super.clear();
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.category_ = 0;
                this.checksum_ = jVar;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.checksum_ = jVar;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3378clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3382mergeFrom(h1 h1Var) {
                if (h1Var instanceof BulkDataTransferComplete) {
                    return mergeFrom((BulkDataTransferComplete) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(BulkDataTransferComplete bulkDataTransferComplete) {
                if (bulkDataTransferComplete == BulkDataTransferComplete.getDefaultInstance()) {
                    return this;
                }
                com.google.protobuf.j identifier = bulkDataTransferComplete.getIdentifier();
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                if (identifier != jVar) {
                    setIdentifier(bulkDataTransferComplete.getIdentifier());
                }
                if (bulkDataTransferComplete.getCategory() != 0) {
                    setCategory(bulkDataTransferComplete.getCategory());
                }
                if (bulkDataTransferComplete.getChecksum() != jVar) {
                    setChecksum(bulkDataTransferComplete.getChecksum());
                }
                m3387mergeUnknownFields(bulkDataTransferComplete.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3384mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.identifier_ = kVar.s();
                                } else if (iL == 16) {
                                    this.category_ = kVar.M();
                                } else if (iL != 26) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.checksum_ = kVar.s();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private BulkDataTransferComplete(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(BulkDataTransferComplete bulkDataTransferComplete) {
            return DEFAULT_INSTANCE.m3357toBuilder().mergeFrom(bulkDataTransferComplete);
        }

        public static BulkDataTransferComplete parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (BulkDataTransferComplete) PARSER.l(byteBuffer, zVar);
        }

        public static BulkDataTransferComplete parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static BulkDataTransferComplete parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (BulkDataTransferComplete) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public BulkDataTransferComplete mo3353getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3355newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3357toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private BulkDataTransferComplete() {
            this.memoizedIsInitialized = (byte) -1;
            com.google.protobuf.j jVar = com.google.protobuf.j.b;
            this.identifier_ = jVar;
            this.checksum_ = jVar;
        }

        public static BulkDataTransferComplete parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (BulkDataTransferComplete) PARSER.b(jVar, zVar);
        }

        public static BulkDataTransferComplete parseFrom(byte[] bArr) throws n0 {
            return (BulkDataTransferComplete) PARSER.a(bArr);
        }

        public static BulkDataTransferComplete parseFrom(byte[] bArr, z zVar) throws n0 {
            return (BulkDataTransferComplete) PARSER.m(bArr, zVar);
        }

        public static BulkDataTransferComplete parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static BulkDataTransferComplete parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static BulkDataTransferComplete parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static BulkDataTransferComplete parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface BulkDataTransferCompleteOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        com.google.protobuf.j getChecksum();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3353getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3353getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        com.google.protobuf.j getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class BulkDataTransferStart extends k0 implements BulkDataTransferStartOrBuilder {
        public static final int BLOCK_COUNT_FIELD_NUMBER = 5;
        public static final int BLOCK_INDEX_FIELD_NUMBER = 4;
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int METADATA_FIELD_NUMBER = 6;
        public static final int SIZE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int blockCount_;
        private int blockIndex_;
        private int category_;
        private com.google.protobuf.j identifier_;
        private byte memoizedIsInitialized;
        private com.google.protobuf.j metadata_;
        private int size_;
        private static final BulkDataTransferStart DEFAULT_INSTANCE = new BulkDataTransferStart();
        private static final y1<BulkDataTransferStart> PARSER = new a();

        class a extends com.google.protobuf.c<BulkDataTransferStart> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public BulkDataTransferStart j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = BulkDataTransferStart.newBuilder();
                try {
                    builderNewBuilder.m3426mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3405buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3405buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3405buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3405buildPartial());
                }
            }
        }

        public static BulkDataTransferStart getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3399toBuilder();
        }

        public static BulkDataTransferStart parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static BulkDataTransferStart parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (BulkDataTransferStart) PARSER.i(byteBuffer);
        }

        public static y1<BulkDataTransferStart> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkDataTransferStart)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            BulkDataTransferStart bulkDataTransferStart = (BulkDataTransferStart) obj;
            return getIdentifier().equals(bulkDataTransferStart.getIdentifier()) && getCategory() == bulkDataTransferStart.getCategory() && getSize() == bulkDataTransferStart.getSize() && getBlockIndex() == bulkDataTransferStart.getBlockIndex() && getBlockCount() == bulkDataTransferStart.getBlockCount() && getMetadata().equals(bulkDataTransferStart.getMetadata()) && getUnknownFields().equals(bulkDataTransferStart.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getBlockCount() {
            return this.blockCount_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getBlockIndex() {
            return this.blockIndex_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public com.google.protobuf.j getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public com.google.protobuf.j getMetadata() {
            return this.metadata_;
        }

        public y1<BulkDataTransferStart> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iH = !this.identifier_.isEmpty() ? m.h(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iH += m.X(2, i2);
            }
            int i3 = this.size_;
            if (i3 != 0) {
                iH += m.X(3, i3);
            }
            int i4 = this.blockIndex_;
            if (i4 != 0) {
                iH += m.X(4, i4);
            }
            int i5 = this.blockCount_;
            if (i5 != 0) {
                iH += m.X(5, i5);
            }
            if (!this.metadata_.isEmpty()) {
                iH += m.h(6, this.metadata_);
            }
            int serializedSize = iH + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getSize() {
            return this.size_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getSize()) * 37) + 4) * 53) + getBlockIndex()) * 37) + 5) * 53) + getBlockCount()) * 37) + 6) * 53) + getMetadata().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable.d(BulkDataTransferStart.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!this.identifier_.isEmpty()) {
                mVar.p0(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            int i2 = this.size_;
            if (i2 != 0) {
                mVar.Z0(3, i2);
            }
            int i3 = this.blockIndex_;
            if (i3 != 0) {
                mVar.Z0(4, i3);
            }
            int i4 = this.blockCount_;
            if (i4 != 0) {
                mVar.Z0(5, i4);
            }
            if (!this.metadata_.isEmpty()) {
                mVar.p0(6, this.metadata_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new BulkDataTransferStart();
        }

        public static final class Builder extends k0.b<Builder> implements BulkDataTransferStartOrBuilder {
            private int blockCount_;
            private int blockIndex_;
            private int category_;
            private com.google.protobuf.j identifier_;
            private com.google.protobuf.j metadata_;
            private int size_;

            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
            }

            public Builder clearBlockCount() {
                this.blockCount_ = 0;
                z();
                return this;
            }

            public Builder clearBlockIndex() {
                this.blockIndex_ = 0;
                z();
                return this;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                z();
                return this;
            }

            public Builder clearIdentifier() {
                this.identifier_ = BulkDataTransferStart.getDefaultInstance().getIdentifier();
                z();
                return this;
            }

            public Builder clearMetadata() {
                this.metadata_ = BulkDataTransferStart.getDefaultInstance().getMetadata();
                z();
                return this;
            }

            public Builder clearSize() {
                this.size_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getBlockCount() {
                return this.blockCount_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getBlockIndex() {
                return this.blockIndex_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getCategory() {
                return this.category_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public com.google.protobuf.j getIdentifier() {
                return this.identifier_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public com.google.protobuf.j getMetadata() {
                return this.metadata_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getSize() {
                return this.size_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable.d(BulkDataTransferStart.class, Builder.class);
            }

            public Builder setBlockCount(int i) {
                this.blockCount_ = i;
                z();
                return this;
            }

            public Builder setBlockIndex(int i) {
                this.blockIndex_ = i;
                z();
                return this;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                z();
                return this;
            }

            public Builder setIdentifier(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.identifier_ = jVar;
                z();
                return this;
            }

            public Builder setMetadata(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.metadata_ = jVar;
                z();
                return this;
            }

            public Builder setSize(int i) {
                this.size_ = i;
                z();
                return this;
            }

            private Builder() {
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.metadata_ = jVar;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3401addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferStart m3403build() throws v2 {
                BulkDataTransferStart bulkDataTransferStartM3405buildPartial = m3405buildPartial();
                if (bulkDataTransferStartM3405buildPartial.isInitialized()) {
                    return bulkDataTransferStartM3405buildPartial;
                }
                throw com.google.protobuf.a.a.k(bulkDataTransferStartM3405buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferStart m3405buildPartial() {
                BulkDataTransferStart bulkDataTransferStart = new BulkDataTransferStart(this);
                bulkDataTransferStart.identifier_ = this.identifier_;
                bulkDataTransferStart.category_ = this.category_;
                bulkDataTransferStart.size_ = this.size_;
                bulkDataTransferStart.blockIndex_ = this.blockIndex_;
                bulkDataTransferStart.blockCount_ = this.blockCount_;
                bulkDataTransferStart.metadata_ = this.metadata_;
                y();
                return bulkDataTransferStart;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3411clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferStart mo3395getDefaultInstanceForType() {
                return BulkDataTransferStart.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3431setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3433setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3435setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3414clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3429mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3409clear() {
                super.clear();
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.category_ = 0;
                this.size_ = 0;
                this.blockIndex_ = 0;
                this.blockCount_ = 0;
                this.metadata_ = jVar;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                this.identifier_ = jVar;
                this.metadata_ = jVar;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3420clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3424mergeFrom(h1 h1Var) {
                if (h1Var instanceof BulkDataTransferStart) {
                    return mergeFrom((BulkDataTransferStart) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(BulkDataTransferStart bulkDataTransferStart) {
                if (bulkDataTransferStart == BulkDataTransferStart.getDefaultInstance()) {
                    return this;
                }
                com.google.protobuf.j identifier = bulkDataTransferStart.getIdentifier();
                com.google.protobuf.j jVar = com.google.protobuf.j.b;
                if (identifier != jVar) {
                    setIdentifier(bulkDataTransferStart.getIdentifier());
                }
                if (bulkDataTransferStart.getCategory() != 0) {
                    setCategory(bulkDataTransferStart.getCategory());
                }
                if (bulkDataTransferStart.getSize() != 0) {
                    setSize(bulkDataTransferStart.getSize());
                }
                if (bulkDataTransferStart.getBlockIndex() != 0) {
                    setBlockIndex(bulkDataTransferStart.getBlockIndex());
                }
                if (bulkDataTransferStart.getBlockCount() != 0) {
                    setBlockCount(bulkDataTransferStart.getBlockCount());
                }
                if (bulkDataTransferStart.getMetadata() != jVar) {
                    setMetadata(bulkDataTransferStart.getMetadata());
                }
                m3429mergeUnknownFields(bulkDataTransferStart.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3426mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.identifier_ = kVar.s();
                                } else if (iL == 16) {
                                    this.category_ = kVar.M();
                                } else if (iL == 24) {
                                    this.size_ = kVar.M();
                                } else if (iL == 32) {
                                    this.blockIndex_ = kVar.M();
                                } else if (iL == 40) {
                                    this.blockCount_ = kVar.M();
                                } else if (iL != 50) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.metadata_ = kVar.s();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private BulkDataTransferStart(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(BulkDataTransferStart bulkDataTransferStart) {
            return DEFAULT_INSTANCE.m3399toBuilder().mergeFrom(bulkDataTransferStart);
        }

        public static BulkDataTransferStart parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (BulkDataTransferStart) PARSER.l(byteBuffer, zVar);
        }

        public static BulkDataTransferStart parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static BulkDataTransferStart parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (BulkDataTransferStart) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public BulkDataTransferStart mo3395getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3397newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3399toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private BulkDataTransferStart() {
            this.memoizedIsInitialized = (byte) -1;
            com.google.protobuf.j jVar = com.google.protobuf.j.b;
            this.identifier_ = jVar;
            this.metadata_ = jVar;
        }

        public static BulkDataTransferStart parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (BulkDataTransferStart) PARSER.b(jVar, zVar);
        }

        public static BulkDataTransferStart parseFrom(byte[] bArr) throws n0 {
            return (BulkDataTransferStart) PARSER.a(bArr);
        }

        public static BulkDataTransferStart parseFrom(byte[] bArr, z zVar) throws n0 {
            return (BulkDataTransferStart) PARSER.m(bArr, zVar);
        }

        public static BulkDataTransferStart parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static BulkDataTransferStart parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static BulkDataTransferStart parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static BulkDataTransferStart parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface BulkDataTransferStartOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBlockCount();

        int getBlockIndex();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3395getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3395getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        com.google.protobuf.j getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        com.google.protobuf.j getMetadata();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        int getSize();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class GetBulkDataManifest extends k0 implements GetBulkDataManifestOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 1;
        public static final int MANIFEST_OPTIONS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int category_;
        private com.google.protobuf.j manifestOptions_;
        private byte memoizedIsInitialized;
        private static final GetBulkDataManifest DEFAULT_INSTANCE = new GetBulkDataManifest();
        private static final y1<GetBulkDataManifest> PARSER = new a();

        class a extends com.google.protobuf.c<GetBulkDataManifest> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetBulkDataManifest j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetBulkDataManifest.newBuilder();
                try {
                    builderNewBuilder.m3468mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3447buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3447buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3447buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3447buildPartial());
                }
            }
        }

        public static GetBulkDataManifest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3441toBuilder();
        }

        public static GetBulkDataManifest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static GetBulkDataManifest parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetBulkDataManifest) PARSER.i(byteBuffer);
        }

        public static y1<GetBulkDataManifest> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GetBulkDataManifest)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            GetBulkDataManifest getBulkDataManifest = (GetBulkDataManifest) obj;
            return getCategory() == getBulkDataManifest.getCategory() && getManifestOptions().equals(getBulkDataManifest.getManifestOptions()) && getUnknownFields().equals(getBulkDataManifest.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public com.google.protobuf.j getManifestOptions() {
            return this.manifestOptions_;
        }

        public y1<GetBulkDataManifest> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.category_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            if (!this.manifestOptions_.isEmpty()) {
                iX += m.h(2, this.manifestOptions_);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getCategory()) * 37) + 2) * 53) + getManifestOptions().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable.d(GetBulkDataManifest.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.category_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            if (!this.manifestOptions_.isEmpty()) {
                mVar.p0(2, this.manifestOptions_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new GetBulkDataManifest();
        }

        public static final class Builder extends k0.b<Builder> implements GetBulkDataManifestOrBuilder {
            private int category_;
            private com.google.protobuf.j manifestOptions_;

            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                z();
                return this;
            }

            public Builder clearManifestOptions() {
                this.manifestOptions_ = GetBulkDataManifest.getDefaultInstance().getManifestOptions();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public int getCategory() {
                return this.category_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public com.google.protobuf.j getManifestOptions() {
                return this.manifestOptions_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable.d(GetBulkDataManifest.class, Builder.class);
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                z();
                return this;
            }

            public Builder setManifestOptions(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.manifestOptions_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.manifestOptions_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3443addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetBulkDataManifest m3445build() throws v2 {
                GetBulkDataManifest getBulkDataManifestM3447buildPartial = m3447buildPartial();
                if (getBulkDataManifestM3447buildPartial.isInitialized()) {
                    return getBulkDataManifestM3447buildPartial;
                }
                throw com.google.protobuf.a.a.k(getBulkDataManifestM3447buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetBulkDataManifest m3447buildPartial() {
                GetBulkDataManifest getBulkDataManifest = new GetBulkDataManifest(this);
                getBulkDataManifest.category_ = this.category_;
                getBulkDataManifest.manifestOptions_ = this.manifestOptions_;
                y();
                return getBulkDataManifest;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3453clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetBulkDataManifest mo3437getDefaultInstanceForType() {
                return GetBulkDataManifest.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3473setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3475setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3477setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3456clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3471mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.manifestOptions_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3451clear() {
                super.clear();
                this.category_ = 0;
                this.manifestOptions_ = com.google.protobuf.j.b;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3462clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3466mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetBulkDataManifest) {
                    return mergeFrom((GetBulkDataManifest) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetBulkDataManifest getBulkDataManifest) {
                if (getBulkDataManifest == GetBulkDataManifest.getDefaultInstance()) {
                    return this;
                }
                if (getBulkDataManifest.getCategory() != 0) {
                    setCategory(getBulkDataManifest.getCategory());
                }
                if (getBulkDataManifest.getManifestOptions() != com.google.protobuf.j.b) {
                    setManifestOptions(getBulkDataManifest.getManifestOptions());
                }
                m3471mergeUnknownFields(getBulkDataManifest.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3468mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.category_ = kVar.M();
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.manifestOptions_ = kVar.s();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private GetBulkDataManifest(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetBulkDataManifest getBulkDataManifest) {
            return DEFAULT_INSTANCE.m3441toBuilder().mergeFrom(getBulkDataManifest);
        }

        public static GetBulkDataManifest parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetBulkDataManifest) PARSER.l(byteBuffer, zVar);
        }

        public static GetBulkDataManifest parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static GetBulkDataManifest parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetBulkDataManifest) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetBulkDataManifest mo3437getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3439newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3441toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetBulkDataManifest() {
            this.memoizedIsInitialized = (byte) -1;
            this.manifestOptions_ = com.google.protobuf.j.b;
        }

        public static GetBulkDataManifest parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetBulkDataManifest) PARSER.b(jVar, zVar);
        }

        public static GetBulkDataManifest parseFrom(byte[] bArr) throws n0 {
            return (GetBulkDataManifest) PARSER.a(bArr);
        }

        public static GetBulkDataManifest parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetBulkDataManifest) PARSER.m(bArr, zVar);
        }

        public static GetBulkDataManifest parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static GetBulkDataManifest parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static GetBulkDataManifest parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static GetBulkDataManifest parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface GetBulkDataManifestOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3437getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3437getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        com.google.protobuf.j getManifestOptions();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class NotifyBulkDataAvailable extends k0 implements NotifyBulkDataAvailableOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int category_;
        private com.google.protobuf.j identifier_;
        private byte memoizedIsInitialized;
        private static final NotifyBulkDataAvailable DEFAULT_INSTANCE = new NotifyBulkDataAvailable();
        private static final y1<NotifyBulkDataAvailable> PARSER = new a();

        class a extends com.google.protobuf.c<NotifyBulkDataAvailable> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = NotifyBulkDataAvailable.newBuilder();
                try {
                    builderNewBuilder.m3510mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3489buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3489buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3489buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3489buildPartial());
                }
            }
        }

        public static NotifyBulkDataAvailable getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3483toBuilder();
        }

        public static NotifyBulkDataAvailable parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static NotifyBulkDataAvailable parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (NotifyBulkDataAvailable) PARSER.i(byteBuffer);
        }

        public static y1<NotifyBulkDataAvailable> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifyBulkDataAvailable)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            NotifyBulkDataAvailable notifyBulkDataAvailable = (NotifyBulkDataAvailable) obj;
            return getIdentifier().equals(notifyBulkDataAvailable.getIdentifier()) && getCategory() == notifyBulkDataAvailable.getCategory() && getUnknownFields().equals(notifyBulkDataAvailable.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public com.google.protobuf.j getIdentifier() {
            return this.identifier_;
        }

        public y1<NotifyBulkDataAvailable> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iH = !this.identifier_.isEmpty() ? m.h(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iH += m.X(2, i2);
            }
            int serializedSize = iH + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable.d(NotifyBulkDataAvailable.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!this.identifier_.isEmpty()) {
                mVar.p0(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new NotifyBulkDataAvailable();
        }

        public static final class Builder extends k0.b<Builder> implements NotifyBulkDataAvailableOrBuilder {
            private int category_;
            private com.google.protobuf.j identifier_;

            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                z();
                return this;
            }

            public Builder clearIdentifier() {
                this.identifier_ = NotifyBulkDataAvailable.getDefaultInstance().getIdentifier();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public int getCategory() {
                return this.category_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public com.google.protobuf.j getIdentifier() {
                return this.identifier_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable.d(NotifyBulkDataAvailable.class, Builder.class);
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                z();
                return this;
            }

            public Builder setIdentifier(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.identifier_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3485addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable m3487build() throws v2 {
                NotifyBulkDataAvailable notifyBulkDataAvailableM3489buildPartial = m3489buildPartial();
                if (notifyBulkDataAvailableM3489buildPartial.isInitialized()) {
                    return notifyBulkDataAvailableM3489buildPartial;
                }
                throw com.google.protobuf.a.a.k(notifyBulkDataAvailableM3489buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable m3489buildPartial() {
                NotifyBulkDataAvailable notifyBulkDataAvailable = new NotifyBulkDataAvailable(this);
                notifyBulkDataAvailable.identifier_ = this.identifier_;
                notifyBulkDataAvailable.category_ = this.category_;
                y();
                return notifyBulkDataAvailable;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3495clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable mo3479getDefaultInstanceForType() {
                return NotifyBulkDataAvailable.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3515setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3517setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3519setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3498clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3513mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3493clear() {
                super.clear();
                this.identifier_ = com.google.protobuf.j.b;
                this.category_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3504clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3508mergeFrom(h1 h1Var) {
                if (h1Var instanceof NotifyBulkDataAvailable) {
                    return mergeFrom((NotifyBulkDataAvailable) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(NotifyBulkDataAvailable notifyBulkDataAvailable) {
                if (notifyBulkDataAvailable == NotifyBulkDataAvailable.getDefaultInstance()) {
                    return this;
                }
                if (notifyBulkDataAvailable.getIdentifier() != com.google.protobuf.j.b) {
                    setIdentifier(notifyBulkDataAvailable.getIdentifier());
                }
                if (notifyBulkDataAvailable.getCategory() != 0) {
                    setCategory(notifyBulkDataAvailable.getCategory());
                }
                m3513mergeUnknownFields(notifyBulkDataAvailable.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3510mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.identifier_ = kVar.s();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.category_ = kVar.M();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private NotifyBulkDataAvailable(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(NotifyBulkDataAvailable notifyBulkDataAvailable) {
            return DEFAULT_INSTANCE.m3483toBuilder().mergeFrom(notifyBulkDataAvailable);
        }

        public static NotifyBulkDataAvailable parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (NotifyBulkDataAvailable) PARSER.l(byteBuffer, zVar);
        }

        public static NotifyBulkDataAvailable parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static NotifyBulkDataAvailable parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (NotifyBulkDataAvailable) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifyBulkDataAvailable mo3479getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3481newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3483toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private NotifyBulkDataAvailable() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = com.google.protobuf.j.b;
        }

        public static NotifyBulkDataAvailable parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (NotifyBulkDataAvailable) PARSER.b(jVar, zVar);
        }

        public static NotifyBulkDataAvailable parseFrom(byte[] bArr) throws n0 {
            return (NotifyBulkDataAvailable) PARSER.a(bArr);
        }

        public static NotifyBulkDataAvailable parseFrom(byte[] bArr, z zVar) throws n0 {
            return (NotifyBulkDataAvailable) PARSER.m(bArr, zVar);
        }

        public static NotifyBulkDataAvailable parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static NotifyBulkDataAvailable parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static NotifyBulkDataAvailable parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static NotifyBulkDataAvailable parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface NotifyBulkDataAvailableOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3479getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3479getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        com.google.protobuf.j getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class RequestBulkDataTransfer extends k0 implements RequestBulkDataTransferOrBuilder {
        public static final int BLOCK_START_INDEX_FIELD_NUMBER = 3;
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int VALIDATE_INTEGRITY_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private int blockStartIndex_;
        private int category_;
        private com.google.protobuf.j identifier_;
        private byte memoizedIsInitialized;
        private boolean validateIntegrity_;
        private static final RequestBulkDataTransfer DEFAULT_INSTANCE = new RequestBulkDataTransfer();
        private static final y1<RequestBulkDataTransfer> PARSER = new a();

        class a extends com.google.protobuf.c<RequestBulkDataTransfer> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = RequestBulkDataTransfer.newBuilder();
                try {
                    builderNewBuilder.m3552mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3531buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3531buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3531buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3531buildPartial());
                }
            }
        }

        public static RequestBulkDataTransfer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3525toBuilder();
        }

        public static RequestBulkDataTransfer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static RequestBulkDataTransfer parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (RequestBulkDataTransfer) PARSER.i(byteBuffer);
        }

        public static y1<RequestBulkDataTransfer> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RequestBulkDataTransfer)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            RequestBulkDataTransfer requestBulkDataTransfer = (RequestBulkDataTransfer) obj;
            return getIdentifier().equals(requestBulkDataTransfer.getIdentifier()) && getCategory() == requestBulkDataTransfer.getCategory() && getBlockStartIndex() == requestBulkDataTransfer.getBlockStartIndex() && getValidateIntegrity() == requestBulkDataTransfer.getValidateIntegrity() && getUnknownFields().equals(requestBulkDataTransfer.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public int getBlockStartIndex() {
            return this.blockStartIndex_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public com.google.protobuf.j getIdentifier() {
            return this.identifier_;
        }

        public y1<RequestBulkDataTransfer> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iH = !this.identifier_.isEmpty() ? m.h(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iH += m.X(2, i2);
            }
            int i3 = this.blockStartIndex_;
            if (i3 != 0) {
                iH += m.X(3, i3);
            }
            boolean z = this.validateIntegrity_;
            if (z) {
                iH += m.e(4, z);
            }
            int serializedSize = iH + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public boolean getValidateIntegrity() {
            return this.validateIntegrity_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getBlockStartIndex()) * 37) + 4) * 53) + m0.c(getValidateIntegrity())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable.d(RequestBulkDataTransfer.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!this.identifier_.isEmpty()) {
                mVar.p0(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            int i2 = this.blockStartIndex_;
            if (i2 != 0) {
                mVar.Z0(3, i2);
            }
            boolean z = this.validateIntegrity_;
            if (z) {
                mVar.l0(4, z);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new RequestBulkDataTransfer();
        }

        public static final class Builder extends k0.b<Builder> implements RequestBulkDataTransferOrBuilder {
            private int blockStartIndex_;
            private int category_;
            private com.google.protobuf.j identifier_;
            private boolean validateIntegrity_;

            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
            }

            public Builder clearBlockStartIndex() {
                this.blockStartIndex_ = 0;
                z();
                return this;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                z();
                return this;
            }

            public Builder clearIdentifier() {
                this.identifier_ = RequestBulkDataTransfer.getDefaultInstance().getIdentifier();
                z();
                return this;
            }

            public Builder clearValidateIntegrity() {
                this.validateIntegrity_ = false;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public int getBlockStartIndex() {
                return this.blockStartIndex_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public int getCategory() {
                return this.category_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public com.google.protobuf.j getIdentifier() {
                return this.identifier_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public boolean getValidateIntegrity() {
                return this.validateIntegrity_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable.d(RequestBulkDataTransfer.class, Builder.class);
            }

            public Builder setBlockStartIndex(int i) {
                this.blockStartIndex_ = i;
                z();
                return this;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                z();
                return this;
            }

            public Builder setIdentifier(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.identifier_ = jVar;
                z();
                return this;
            }

            public Builder setValidateIntegrity(boolean z) {
                this.validateIntegrity_ = z;
                z();
                return this;
            }

            private Builder() {
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3527addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer m3529build() throws v2 {
                RequestBulkDataTransfer requestBulkDataTransferM3531buildPartial = m3531buildPartial();
                if (requestBulkDataTransferM3531buildPartial.isInitialized()) {
                    return requestBulkDataTransferM3531buildPartial;
                }
                throw com.google.protobuf.a.a.k(requestBulkDataTransferM3531buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer m3531buildPartial() {
                RequestBulkDataTransfer requestBulkDataTransfer = new RequestBulkDataTransfer(this);
                requestBulkDataTransfer.identifier_ = this.identifier_;
                requestBulkDataTransfer.category_ = this.category_;
                requestBulkDataTransfer.blockStartIndex_ = this.blockStartIndex_;
                requestBulkDataTransfer.validateIntegrity_ = this.validateIntegrity_;
                y();
                return requestBulkDataTransfer;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3537clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer mo3521getDefaultInstanceForType() {
                return RequestBulkDataTransfer.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3557setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3559setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3561setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3540clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3555mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3535clear() {
                super.clear();
                this.identifier_ = com.google.protobuf.j.b;
                this.category_ = 0;
                this.blockStartIndex_ = 0;
                this.validateIntegrity_ = false;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3546clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3550mergeFrom(h1 h1Var) {
                if (h1Var instanceof RequestBulkDataTransfer) {
                    return mergeFrom((RequestBulkDataTransfer) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(RequestBulkDataTransfer requestBulkDataTransfer) {
                if (requestBulkDataTransfer == RequestBulkDataTransfer.getDefaultInstance()) {
                    return this;
                }
                if (requestBulkDataTransfer.getIdentifier() != com.google.protobuf.j.b) {
                    setIdentifier(requestBulkDataTransfer.getIdentifier());
                }
                if (requestBulkDataTransfer.getCategory() != 0) {
                    setCategory(requestBulkDataTransfer.getCategory());
                }
                if (requestBulkDataTransfer.getBlockStartIndex() != 0) {
                    setBlockStartIndex(requestBulkDataTransfer.getBlockStartIndex());
                }
                if (requestBulkDataTransfer.getValidateIntegrity()) {
                    setValidateIntegrity(requestBulkDataTransfer.getValidateIntegrity());
                }
                m3555mergeUnknownFields(requestBulkDataTransfer.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3552mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.identifier_ = kVar.s();
                                } else if (iL == 16) {
                                    this.category_ = kVar.M();
                                } else if (iL == 24) {
                                    this.blockStartIndex_ = kVar.M();
                                } else if (iL != 32) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.validateIntegrity_ = kVar.r();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private RequestBulkDataTransfer(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(RequestBulkDataTransfer requestBulkDataTransfer) {
            return DEFAULT_INSTANCE.m3525toBuilder().mergeFrom(requestBulkDataTransfer);
        }

        public static RequestBulkDataTransfer parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (RequestBulkDataTransfer) PARSER.l(byteBuffer, zVar);
        }

        public static RequestBulkDataTransfer parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static RequestBulkDataTransfer parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (RequestBulkDataTransfer) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public RequestBulkDataTransfer mo3521getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3523newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3525toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private RequestBulkDataTransfer() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = com.google.protobuf.j.b;
        }

        public static RequestBulkDataTransfer parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (RequestBulkDataTransfer) PARSER.b(jVar, zVar);
        }

        public static RequestBulkDataTransfer parseFrom(byte[] bArr) throws n0 {
            return (RequestBulkDataTransfer) PARSER.a(bArr);
        }

        public static RequestBulkDataTransfer parseFrom(byte[] bArr, z zVar) throws n0 {
            return (RequestBulkDataTransfer) PARSER.m(bArr, zVar);
        }

        public static RequestBulkDataTransfer parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static RequestBulkDataTransfer parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static RequestBulkDataTransfer parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static RequestBulkDataTransfer parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface RequestBulkDataTransferOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBlockStartIndex();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3521getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3521getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        com.google.protobuf.j getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean getValidateIntegrity();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class StopBulkDataTransfer extends k0 implements StopBulkDataTransferOrBuilder {
        private static final StopBulkDataTransfer DEFAULT_INSTANCE = new StopBulkDataTransfer();
        private static final y1<StopBulkDataTransfer> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<StopBulkDataTransfer> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public StopBulkDataTransfer j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = StopBulkDataTransfer.newBuilder();
                try {
                    builderNewBuilder.m3594mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3573buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3573buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3573buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3573buildPartial());
                }
            }
        }

        public static StopBulkDataTransfer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3567toBuilder();
        }

        public static StopBulkDataTransfer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static StopBulkDataTransfer parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (StopBulkDataTransfer) PARSER.i(byteBuffer);
        }

        public static y1<StopBulkDataTransfer> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof StopBulkDataTransfer) {
                return getUnknownFields().equals(((StopBulkDataTransfer) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<StopBulkDataTransfer> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable.d(StopBulkDataTransfer.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new StopBulkDataTransfer();
        }

        public static final class Builder extends k0.b<Builder> implements StopBulkDataTransferOrBuilder {
            public static final q.b getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
            public q.b getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable.d(StopBulkDataTransfer.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3569addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopBulkDataTransfer m3571build() throws v2 {
                StopBulkDataTransfer stopBulkDataTransferM3573buildPartial = m3573buildPartial();
                if (stopBulkDataTransferM3573buildPartial.isInitialized()) {
                    return stopBulkDataTransferM3573buildPartial;
                }
                throw com.google.protobuf.a.a.k(stopBulkDataTransferM3573buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopBulkDataTransfer m3573buildPartial() {
                StopBulkDataTransfer stopBulkDataTransfer = new StopBulkDataTransfer(this);
                y();
                return stopBulkDataTransfer;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3579clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopBulkDataTransfer mo3563getDefaultInstanceForType() {
                return StopBulkDataTransfer.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3599setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3601setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3603setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3582clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3597mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3577clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3588clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3592mergeFrom(h1 h1Var) {
                if (h1Var instanceof StopBulkDataTransfer) {
                    return mergeFrom((StopBulkDataTransfer) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(StopBulkDataTransfer stopBulkDataTransfer) {
                if (stopBulkDataTransfer == StopBulkDataTransfer.getDefaultInstance()) {
                    return this;
                }
                m3597mergeUnknownFields(stopBulkDataTransfer.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3594mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL == 0 || !super.A(kVar, zVar, iL)) {
                                z = true;
                            }
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private StopBulkDataTransfer(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StopBulkDataTransfer stopBulkDataTransfer) {
            return DEFAULT_INSTANCE.m3567toBuilder().mergeFrom(stopBulkDataTransfer);
        }

        public static StopBulkDataTransfer parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (StopBulkDataTransfer) PARSER.l(byteBuffer, zVar);
        }

        public static StopBulkDataTransfer parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static StopBulkDataTransfer parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (StopBulkDataTransfer) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StopBulkDataTransfer mo3563getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3565newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3567toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private StopBulkDataTransfer() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static StopBulkDataTransfer parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (StopBulkDataTransfer) PARSER.b(jVar, zVar);
        }

        public static StopBulkDataTransfer parseFrom(byte[] bArr) throws n0 {
            return (StopBulkDataTransfer) PARSER.a(bArr);
        }

        public static StopBulkDataTransfer parseFrom(byte[] bArr, z zVar) throws n0 {
            return (StopBulkDataTransfer) PARSER.m(bArr, zVar);
        }

        public static StopBulkDataTransfer parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static StopBulkDataTransfer parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static StopBulkDataTransfer parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static StopBulkDataTransfer parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface StopBulkDataTransferOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3563getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3563getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable = new k0.g(bVar, new String[]{"Category", "ManifestOptions"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable = new k0.g(bVar2, new String[]{"Identifier", "Category", "ManifestIndex", "ManifestCount", "CategorySpecificData"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable = new k0.g(bVar3, new String[]{"Identifier", "Category", "BlockStartIndex", "ValidateIntegrity"});
        q.b bVar4 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable = new k0.g(bVar4, new String[]{"Identifier", "Category", "Size", "BlockIndex", "BlockCount", "Metadata"});
        q.b bVar5 = (q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable = new k0.g(bVar5, new String[]{"Identifier", "Category", "Checksum"});
        q.b bVar6 = (q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable = new k0.g(bVar6, new String[0]);
        q.b bVar7 = (q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable = new k0.g(bVar7, new String[]{"Identifier", "Category"});
    }

    private Bulkdata() {
    }

    public static q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(z zVar) {
    }

    public static void registerAllExtensions(x xVar) {
        registerAllExtensions((z) xVar);
    }
}
