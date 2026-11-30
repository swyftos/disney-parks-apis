package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.h1;
import com.google.protobuf.j;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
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
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class Resources {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000fResources.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\"ä\u0001\n\u0005Label\u0012J\n\u0004text\u0018\u0001 \u0001(\u000b2:.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label.TextH\u0000\u0012L\n\u0005asset\u0018\u0002 \u0001(\u000b2;.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label.AssetH\u0000\u001a$\n\u0004Text\u0012\f\n\u0004text\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006locale\u0018\u0002 \u0001(\t\u001a\u0013\n\u0005Asset\u0012\n\n\u0002id\u0018\u0001 \u0001(\tB\u0006\n\u0004Typeb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_fieldAccessorTable;

    public static final class Label extends k0 implements LabelOrBuilder {
        public static final int ASSET_FIELD_NUMBER = 2;
        private static final Label DEFAULT_INSTANCE = new Label();
        private static final y1<Label> PARSER = new a();
        public static final int TEXT_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int typeCase_;
        private Object type_;

        public static final class Asset extends k0 implements AssetOrBuilder {
            public static final int ID_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private volatile Object id_;
            private byte memoizedIsInitialized;
            private static final Asset DEFAULT_INSTANCE = new Asset();
            private static final y1<Asset> PARSER = new a();

            class a extends com.google.protobuf.c<Asset> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public Asset j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = Asset.newBuilder();
                    try {
                        builderNewBuilder.m8941mergeFrom(kVar, zVar);
                        return builderNewBuilder.m8920buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m8920buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m8920buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m8920buildPartial());
                    }
                }
            }

            public static Asset getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m8914toBuilder();
            }

            public static Asset parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static Asset parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (Asset) PARSER.i(byteBuffer);
            }

            public static y1<Asset> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Asset)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                Asset asset = (Asset) obj;
                return getId().equals(asset.getId()) && getUnknownFields().equals(asset.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.id_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
            public j getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.id_ = jVarQ;
                return jVarQ;
            }

            public y1<Asset> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = (!k0.v(this.id_) ? k0.l(1, this.id_) : 0) + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = iL;
                return iL;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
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
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_fieldAccessorTable.d(Asset.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                if (!k0.v(this.id_)) {
                    k0.J(mVar, 1, this.id_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new Asset();
            }

            public static final class Builder extends k0.b<Builder> implements AssetOrBuilder {
                private Object id_;

                public static final q.b getDescriptor() {
                    return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_descriptor;
                }

                public Builder clearId() {
                    this.id_ = Asset.getDefaultInstance().getId();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
                public q.b getDescriptorForType() {
                    return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
                public String getId() {
                    Object obj = this.id_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((j) obj).M();
                    this.id_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
                public j getIdBytes() {
                    Object obj = this.id_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarQ = j.q((String) obj);
                    this.id_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_fieldAccessorTable.d(Asset.class, Builder.class);
                }

                public Builder setId(String str) {
                    str.getClass();
                    this.id_ = str;
                    z();
                    return this;
                }

                public Builder setIdBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.id_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.id_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8916addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset m8918build() throws v2 {
                    Asset assetM8920buildPartial = m8920buildPartial();
                    if (assetM8920buildPartial.isInitialized()) {
                        return assetM8920buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(assetM8920buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset m8920buildPartial() {
                    Asset asset = new Asset(this);
                    asset.id_ = this.id_;
                    y();
                    return asset;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8926clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset mo8910getDefaultInstanceForType() {
                    return Asset.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8946setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8948setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8950setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8929clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8944mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.id_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8924clear() {
                    super.clear();
                    this.id_ = StringUtils.EMPTY;
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8935clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8939mergeFrom(h1 h1Var) {
                    if (h1Var instanceof Asset) {
                        return mergeFrom((Asset) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(Asset asset) {
                    if (asset == Asset.getDefaultInstance()) {
                        return this;
                    }
                    if (!asset.getId().isEmpty()) {
                        this.id_ = asset.id_;
                        z();
                    }
                    m8944mergeUnknownFields(asset.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8941mergeFrom(k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL != 10) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.id_ = kVar.K();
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

            private Asset(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(Asset asset) {
                return DEFAULT_INSTANCE.m8914toBuilder().mergeFrom(asset);
            }

            public static Asset parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (Asset) PARSER.l(byteBuffer, zVar);
            }

            public static Asset parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static Asset parseFrom(j jVar) throws n0 {
                return (Asset) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.AssetOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Asset mo8910getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8912newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8914toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private Asset() {
                this.memoizedIsInitialized = (byte) -1;
                this.id_ = StringUtils.EMPTY;
            }

            public static Asset parseFrom(j jVar, z zVar) throws n0 {
                return (Asset) PARSER.b(jVar, zVar);
            }

            public static Asset parseFrom(byte[] bArr) throws n0 {
                return (Asset) PARSER.a(bArr);
            }

            public static Asset parseFrom(byte[] bArr, z zVar) throws n0 {
                return (Asset) PARSER.m(bArr, zVar);
            }

            public static Asset parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static Asset parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static Asset parseFrom(k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static Asset parseFrom(k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface AssetOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo8910getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo8910getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            /* synthetic */ Object getField(q.g gVar);

            String getId();

            j getIdBytes();

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        public static final class Text extends k0 implements TextOrBuilder {
            public static final int LOCALE_FIELD_NUMBER = 2;
            public static final int TEXT_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private volatile Object locale_;
            private byte memoizedIsInitialized;
            private volatile Object text_;
            private static final Text DEFAULT_INSTANCE = new Text();
            private static final y1<Text> PARSER = new a();

            class a extends com.google.protobuf.c<Text> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public Text j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = Text.newBuilder();
                    try {
                        builderNewBuilder.m9019mergeFrom(kVar, zVar);
                        return builderNewBuilder.m8998buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m8998buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m8998buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m8998buildPartial());
                    }
                }
            }

            public static Text getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m8992toBuilder();
            }

            public static Text parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static Text parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (Text) PARSER.i(byteBuffer);
            }

            public static y1<Text> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Text)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                Text text = (Text) obj;
                return getText().equals(text.getText()) && getLocale().equals(text.getLocale()) && getUnknownFields().equals(text.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
            public String getLocale() {
                Object obj = this.locale_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.locale_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
            public j getLocaleBytes() {
                Object obj = this.locale_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.locale_ = jVarQ;
                return jVarQ;
            }

            public y1<Text> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = !k0.v(this.text_) ? k0.l(1, this.text_) : 0;
                if (!k0.v(this.locale_)) {
                    iL += k0.l(2, this.locale_);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
            public String getText() {
                Object obj = this.text_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.text_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
            public j getTextBytes() {
                Object obj = this.text_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.text_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getText().hashCode()) * 37) + 2) * 53) + getLocale().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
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
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_fieldAccessorTable.d(Text.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                if (!k0.v(this.text_)) {
                    k0.J(mVar, 1, this.text_);
                }
                if (!k0.v(this.locale_)) {
                    k0.J(mVar, 2, this.locale_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new Text();
            }

            public static final class Builder extends k0.b<Builder> implements TextOrBuilder {
                private Object locale_;
                private Object text_;

                public static final q.b getDescriptor() {
                    return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_descriptor;
                }

                public Builder clearLocale() {
                    this.locale_ = Text.getDefaultInstance().getLocale();
                    z();
                    return this;
                }

                public Builder clearText() {
                    this.text_ = Text.getDefaultInstance().getText();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                public q.b getDescriptorForType() {
                    return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                public String getLocale() {
                    Object obj = this.locale_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((j) obj).M();
                    this.locale_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                public j getLocaleBytes() {
                    Object obj = this.locale_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarQ = j.q((String) obj);
                    this.locale_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                public String getText() {
                    Object obj = this.text_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((j) obj).M();
                    this.text_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                public j getTextBytes() {
                    Object obj = this.text_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarQ = j.q((String) obj);
                    this.text_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_fieldAccessorTable.d(Text.class, Builder.class);
                }

                public Builder setLocale(String str) {
                    str.getClass();
                    this.locale_ = str;
                    z();
                    return this;
                }

                public Builder setLocaleBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.locale_ = jVar;
                    z();
                    return this;
                }

                public Builder setText(String str) {
                    str.getClass();
                    this.text_ = str;
                    z();
                    return this;
                }

                public Builder setTextBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.text_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.text_ = StringUtils.EMPTY;
                    this.locale_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8994addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Text m8996build() throws v2 {
                    Text textM8998buildPartial = m8998buildPartial();
                    if (textM8998buildPartial.isInitialized()) {
                        return textM8998buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(textM8998buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Text m8998buildPartial() {
                    Text text = new Text(this);
                    text.text_ = this.text_;
                    text.locale_ = this.locale_;
                    y();
                    return text;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9004clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Text mo8988getDefaultInstanceForType() {
                    return Text.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9024setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9026setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9028setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9007clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9022mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9002clear() {
                    super.clear();
                    this.text_ = StringUtils.EMPTY;
                    this.locale_ = StringUtils.EMPTY;
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.text_ = StringUtils.EMPTY;
                    this.locale_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9013clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9017mergeFrom(h1 h1Var) {
                    if (h1Var instanceof Text) {
                        return mergeFrom((Text) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(Text text) {
                    if (text == Text.getDefaultInstance()) {
                        return this;
                    }
                    if (!text.getText().isEmpty()) {
                        this.text_ = text.text_;
                        z();
                    }
                    if (!text.getLocale().isEmpty()) {
                        this.locale_ = text.locale_;
                        z();
                    }
                    m9022mergeUnknownFields(text.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9019mergeFrom(k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        this.text_ = kVar.K();
                                    } else if (iL != 18) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.locale_ = kVar.K();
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

            private Text(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(Text text) {
                return DEFAULT_INSTANCE.m8992toBuilder().mergeFrom(text);
            }

            public static Text parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (Text) PARSER.l(byteBuffer, zVar);
            }

            public static Text parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static Text parseFrom(j jVar) throws n0 {
                return (Text) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.Label.TextOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Text mo8988getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8990newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8992toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private Text() {
                this.memoizedIsInitialized = (byte) -1;
                this.text_ = StringUtils.EMPTY;
                this.locale_ = StringUtils.EMPTY;
            }

            public static Text parseFrom(j jVar, z zVar) throws n0 {
                return (Text) PARSER.b(jVar, zVar);
            }

            public static Text parseFrom(byte[] bArr) throws n0 {
                return (Text) PARSER.a(bArr);
            }

            public static Text parseFrom(byte[] bArr, z zVar) throws n0 {
                return (Text) PARSER.m(bArr, zVar);
            }

            public static Text parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static Text parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static Text parseFrom(k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static Text parseFrom(k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface TextOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo8988getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo8988getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            /* synthetic */ Object getField(q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            String getLocale();

            j getLocaleBytes();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            String getText();

            j getTextBytes();

            /* synthetic */ x2 getUnknownFields();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        public enum TypeCase implements m0.c {
            TEXT(1),
            ASSET(2),
            TYPE_NOT_SET(0);

            private final int value;

            TypeCase(int i) {
                this.value = i;
            }

            public static TypeCase forNumber(int i) {
                if (i == 0) {
                    return TYPE_NOT_SET;
                }
                if (i == 1) {
                    return TEXT;
                }
                if (i != 2) {
                    return null;
                }
                return ASSET;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static TypeCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<Label> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Label j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Label.newBuilder();
                try {
                    builderNewBuilder.m8977mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8956buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8956buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8956buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8956buildPartial());
                }
            }
        }

        public static Label getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8908toBuilder();
        }

        public static Label parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Label parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Label) PARSER.i(byteBuffer);
        }

        public static y1<Label> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Label)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Label label = (Label) obj;
            if (!getTypeCase().equals(label.getTypeCase())) {
                return false;
            }
            int i = this.typeCase_;
            if (i != 1) {
                if (i == 2 && !getAsset().equals(label.getAsset())) {
                    return false;
                }
            } else if (!getText().equals(label.getText())) {
                return false;
            }
            return getUnknownFields().equals(label.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public Asset getAsset() {
            return this.typeCase_ == 2 ? (Asset) this.type_ : Asset.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public AssetOrBuilder getAssetOrBuilder() {
            return this.typeCase_ == 2 ? (Asset) this.type_ : Asset.getDefaultInstance();
        }

        public y1<Label> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.typeCase_ == 1 ? m.G(1, (Text) this.type_) : 0;
            if (this.typeCase_ == 2) {
                iG += m.G(2, (Asset) this.type_);
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public Text getText() {
            return this.typeCase_ == 1 ? (Text) this.type_ : Text.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public TextOrBuilder getTextOrBuilder() {
            return this.typeCase_ == 1 ? (Text) this.type_ : Text.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public boolean hasAsset() {
            return this.typeCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        public boolean hasText() {
            return this.typeCase_ == 1;
        }

        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = 779 + getDescriptor().hashCode();
            int i3 = this.typeCase_;
            if (i3 != 1) {
                if (i3 == 2) {
                    i = ((iHashCode2 * 37) + 2) * 53;
                    iHashCode = getAsset().hashCode();
                }
                int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
                return iHashCode3;
            }
            i = ((iHashCode2 * 37) + 1) * 53;
            iHashCode = getText().hashCode();
            iHashCode2 = i + iHashCode;
            int iHashCode4 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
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
            return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_fieldAccessorTable.d(Label.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.typeCase_ == 1) {
                mVar.J0(1, (Text) this.type_);
            }
            if (this.typeCase_ == 2) {
                mVar.J0(2, (Asset) this.type_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Label();
        }

        public static final class Builder extends k0.b<Builder> implements LabelOrBuilder {
            private l2<Asset, Asset.Builder, AssetOrBuilder> assetBuilder_;
            private l2<Text, Text.Builder, TextOrBuilder> textBuilder_;
            private int typeCase_;
            private Object type_;

            private l2<Asset, Asset.Builder, AssetOrBuilder> C() {
                if (this.assetBuilder_ == null) {
                    if (this.typeCase_ != 2) {
                        this.type_ = Asset.getDefaultInstance();
                    }
                    this.assetBuilder_ = new l2<>((Asset) this.type_, p(), w());
                    this.type_ = null;
                }
                this.typeCase_ = 2;
                z();
                return this.assetBuilder_;
            }

            private l2<Text, Text.Builder, TextOrBuilder> E() {
                if (this.textBuilder_ == null) {
                    if (this.typeCase_ != 1) {
                        this.type_ = Text.getDefaultInstance();
                    }
                    this.textBuilder_ = new l2<>((Text) this.type_, p(), w());
                    this.type_ = null;
                }
                this.typeCase_ = 1;
                z();
                return this.textBuilder_;
            }

            public static final q.b getDescriptor() {
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_descriptor;
            }

            public Builder clearAsset() {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ == 2) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        z();
                    }
                    return this;
                }
                if (this.typeCase_ == 2) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearText() {
                l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ == 1) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        z();
                    }
                    return this;
                }
                if (this.typeCase_ == 1) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearType() {
                this.typeCase_ = 0;
                this.type_ = null;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public Asset getAsset() {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    return this.typeCase_ == 2 ? (Asset) this.type_ : Asset.getDefaultInstance();
                }
                return this.typeCase_ == 2 ? l2Var.f() : Asset.getDefaultInstance();
            }

            public Asset.Builder getAssetBuilder() {
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public AssetOrBuilder getAssetOrBuilder() {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var;
                int i = this.typeCase_;
                if (i != 2 || (l2Var = this.assetBuilder_) == null) {
                    return i == 2 ? (Asset) this.type_ : Asset.getDefaultInstance();
                }
                return (AssetOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public q.b getDescriptorForType() {
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public Text getText() {
                l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                if (l2Var == null) {
                    return this.typeCase_ == 1 ? (Text) this.type_ : Text.getDefaultInstance();
                }
                return this.typeCase_ == 1 ? l2Var.f() : Text.getDefaultInstance();
            }

            public Text.Builder getTextBuilder() {
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public TextOrBuilder getTextOrBuilder() {
                l2<Text, Text.Builder, TextOrBuilder> l2Var;
                int i = this.typeCase_;
                if (i != 1 || (l2Var = this.textBuilder_) == null) {
                    return i == 1 ? (Text) this.type_ : Text.getDefaultInstance();
                }
                return (TextOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public boolean hasAsset() {
                return this.typeCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public boolean hasText() {
                return this.typeCase_ == 1;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeAsset(Asset asset) {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ != 2 || this.type_ == Asset.getDefaultInstance()) {
                        this.type_ = asset;
                    } else {
                        this.type_ = Asset.newBuilder((Asset) this.type_).mergeFrom(asset).m8920buildPartial();
                    }
                    z();
                } else if (this.typeCase_ == 2) {
                    l2Var.h(asset);
                } else {
                    l2Var.j(asset);
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder mergeText(Text text) {
                l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ != 1 || this.type_ == Text.getDefaultInstance()) {
                        this.type_ = text;
                    } else {
                        this.type_ = Text.newBuilder((Text) this.type_).mergeFrom(text).m8998buildPartial();
                    }
                    z();
                } else if (this.typeCase_ == 1) {
                    l2Var.h(text);
                } else {
                    l2Var.j(text);
                }
                this.typeCase_ = 1;
                return this;
            }

            protected k0.g r() {
                return Resources.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_fieldAccessorTable.d(Label.class, Builder.class);
            }

            public Builder setAsset(Asset asset) {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    asset.getClass();
                    this.type_ = asset;
                    z();
                } else {
                    l2Var.j(asset);
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder setText(Text text) {
                l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                if (l2Var == null) {
                    text.getClass();
                    this.type_ = text;
                    z();
                } else {
                    l2Var.j(text);
                }
                this.typeCase_ = 1;
                return this;
            }

            private Builder() {
                this.typeCase_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8952addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Label m8954build() throws v2 {
                Label labelM8956buildPartial = m8956buildPartial();
                if (labelM8956buildPartial.isInitialized()) {
                    return labelM8956buildPartial;
                }
                throw com.google.protobuf.a.a.k(labelM8956buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Label m8956buildPartial() {
                Label label = new Label(this);
                if (this.typeCase_ == 1) {
                    l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                    if (l2Var == null) {
                        label.type_ = this.type_;
                    } else {
                        label.type_ = l2Var.b();
                    }
                }
                if (this.typeCase_ == 2) {
                    l2<Asset, Asset.Builder, AssetOrBuilder> l2Var2 = this.assetBuilder_;
                    if (l2Var2 == null) {
                        label.type_ = this.type_;
                    } else {
                        label.type_ = l2Var2.b();
                    }
                }
                label.typeCase_ = this.typeCase_;
                y();
                return label;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8962clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Label mo8904getDefaultInstanceForType() {
                return Label.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8982setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8984setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8986setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8965clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8980mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.typeCase_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8960clear() {
                super.clear();
                l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                if (l2Var != null) {
                    l2Var.c();
                }
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var2 = this.assetBuilder_;
                if (l2Var2 != null) {
                    l2Var2.c();
                }
                this.typeCase_ = 0;
                this.type_ = null;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8971clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8975mergeFrom(h1 h1Var) {
                if (h1Var instanceof Label) {
                    return mergeFrom((Label) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setAsset(Asset.Builder builder) {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    this.type_ = builder.m8918build();
                    z();
                } else {
                    l2Var.j(builder.m8918build());
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder setText(Text.Builder builder) {
                l2<Text, Text.Builder, TextOrBuilder> l2Var = this.textBuilder_;
                if (l2Var == null) {
                    this.type_ = builder.m8996build();
                    z();
                } else {
                    l2Var.j(builder.m8996build());
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder mergeFrom(Label label) {
                if (label == Label.getDefaultInstance()) {
                    return this;
                }
                int i = a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$Resources$Label$TypeCase[label.getTypeCase().ordinal()];
                if (i == 1) {
                    mergeText(label.getText());
                } else if (i == 2) {
                    mergeAsset(label.getAsset());
                }
                m8980mergeUnknownFields(label.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8977mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(E().e(), zVar);
                                    this.typeCase_ = 1;
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(C().e(), zVar);
                                    this.typeCase_ = 2;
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

        private Label(k0.b<?> bVar) {
            super(bVar);
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Label label) {
            return DEFAULT_INSTANCE.m8908toBuilder().mergeFrom(label);
        }

        public static Label parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Label) PARSER.l(byteBuffer, zVar);
        }

        public static Label parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Label parseFrom(j jVar) throws n0 {
            return (Label) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources.LabelOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Label mo8904getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8906newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8908toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static Label parseFrom(j jVar, z zVar) throws n0 {
            return (Label) PARSER.b(jVar, zVar);
        }

        private Label() {
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Label parseFrom(byte[] bArr) throws n0 {
            return (Label) PARSER.a(bArr);
        }

        public static Label parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Label) PARSER.m(bArr, zVar);
        }

        public static Label parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Label parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Label parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Label parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface LabelOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        Label.Asset getAsset();

        Label.AssetOrBuilder getAssetOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8904getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8904getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        Label.Text getText();

        Label.TextOrBuilder getTextOrBuilder();

        Label.TypeCase getTypeCase();

        /* synthetic */ x2 getUnknownFields();

        boolean hasAsset();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasText();

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$Resources$Label$TypeCase;

        static {
            int[] iArr = new int[Label.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$Resources$Label$TypeCase = iArr;
            try {
                iArr[Label.TypeCase.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$Resources$Label$TypeCase[Label.TypeCase.ASSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$Resources$Label$TypeCase[Label.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_fieldAccessorTable = new k0.g(bVar, new String[]{"Text", "Asset", "Type"});
        q.b bVar2 = (q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Text_fieldAccessorTable = new k0.g(bVar2, new String[]{"Text", "Locale"});
        q.b bVar3 = (q.b) bVar.l().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Label_Asset_fieldAccessorTable = new k0.g(bVar3, new String[]{"Id"});
    }

    private Resources() {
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
