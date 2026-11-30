package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.g2;
import com.google.protobuf.h1;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class System {
    private static q.h descriptor = q.h.q(new String[]{"\n\fsystem.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\" \n\u0004User\u0012\n\n\u0002id\u0018\u0001 \u0001(\r\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\"r\n\u0005Users\u0012i\n\u0005users\u0018\u0001 \u0003(\u000b2Z.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.User\"<\n\u000fResetConnection\u0012\u000f\n\u0007timeout\u0018\u0001 \u0001(\r\u0012\u0018\n\u0010force_disconnect\u0018\u0002 \u0001(\b\"A\n\u0013SynchronizeSettings\u0012\u0014\n\ftimestamp_hi\u0018\u0001 \u0001(\r\u0012\u0014\n\ftimestamp_lo\u0018\u0002 \u0001(\r\"\u000b\n\tKeepAlive\"\u000e\n\fRemoveDevice\"\n\n\bGetUsers\"\u0010\n\u000eGetCurrentUser\"$\n\u0011SwitchCurrentUser\u0012\u000f\n\u0007user_id\u0018\u0001 \u0001(\r\"\u0016\n\u0006Locale\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"ø\u0001\n\u0007Locales\u0012w\n\u0011supported_locales\u0018\u0001 \u0003(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Locale\u0012t\n\u000ecurrent_locale\u0018\u0002 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Locale\"\f\n\nGetLocales\"y\n\tSetLocale\u0012l\n\u0006locale\u0018\u0001 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Locale\"\u001b\n\tLaunchApp\u0012\u000e\n\u0006app_id\u0018\u0001 \u0001(\tb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_fieldAccessorTable;

    public static final class GetCurrentUser extends k0 implements GetCurrentUserOrBuilder {
        private static final GetCurrentUser DEFAULT_INSTANCE = new GetCurrentUser();
        private static final y1<GetCurrentUser> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<GetCurrentUser> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetCurrentUser j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetCurrentUser.newBuilder();
                try {
                    builderNewBuilder.m5072mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5051buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5051buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5051buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5051buildPartial());
                }
            }
        }

        public static GetCurrentUser getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5045toBuilder();
        }

        public static GetCurrentUser parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetCurrentUser parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetCurrentUser) PARSER.i(byteBuffer);
        }

        public static y1<GetCurrentUser> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetCurrentUser) {
                return getUnknownFields().equals(((GetCurrentUser) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<GetCurrentUser> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetCurrentUserOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetCurrentUserOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_fieldAccessorTable.d(GetCurrentUser.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetCurrentUser();
        }

        public static final class Builder extends k0.b<Builder> implements GetCurrentUserOrBuilder {
            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetCurrentUserOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetCurrentUserOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_fieldAccessorTable.d(GetCurrentUser.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5047addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCurrentUser m5049build() throws v2 {
                GetCurrentUser getCurrentUserM5051buildPartial = m5051buildPartial();
                if (getCurrentUserM5051buildPartial.isInitialized()) {
                    return getCurrentUserM5051buildPartial;
                }
                throw com.google.protobuf.a.a.k(getCurrentUserM5051buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCurrentUser m5051buildPartial() {
                GetCurrentUser getCurrentUser = new GetCurrentUser(this);
                y();
                return getCurrentUser;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5057clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetCurrentUserOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCurrentUser mo5041getDefaultInstanceForType() {
                return GetCurrentUser.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5077setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5079setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5081setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5060clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5075mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5055clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5066clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5070mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetCurrentUser) {
                    return mergeFrom((GetCurrentUser) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetCurrentUser getCurrentUser) {
                if (getCurrentUser == GetCurrentUser.getDefaultInstance()) {
                    return this;
                }
                m5075mergeUnknownFields(getCurrentUser.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5072mergeFrom(k kVar, z zVar) throws IOException {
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

        private GetCurrentUser(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetCurrentUser getCurrentUser) {
            return DEFAULT_INSTANCE.m5045toBuilder().mergeFrom(getCurrentUser);
        }

        public static GetCurrentUser parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetCurrentUser) PARSER.l(byteBuffer, zVar);
        }

        public static GetCurrentUser parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetCurrentUser parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetCurrentUser) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetCurrentUserOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetCurrentUser mo5041getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5043newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5045toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetCurrentUser() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetCurrentUser parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetCurrentUser) PARSER.b(jVar, zVar);
        }

        public static GetCurrentUser parseFrom(byte[] bArr) throws n0 {
            return (GetCurrentUser) PARSER.a(bArr);
        }

        public static GetCurrentUser parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetCurrentUser) PARSER.m(bArr, zVar);
        }

        public static GetCurrentUser parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetCurrentUser parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetCurrentUser parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetCurrentUser parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetCurrentUserOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5041getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5041getDefaultInstanceForType() {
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

    public static final class GetLocales extends k0 implements GetLocalesOrBuilder {
        private static final GetLocales DEFAULT_INSTANCE = new GetLocales();
        private static final y1<GetLocales> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<GetLocales> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetLocales j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetLocales.newBuilder();
                try {
                    builderNewBuilder.m5114mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5093buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5093buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5093buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5093buildPartial());
                }
            }
        }

        public static GetLocales getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5087toBuilder();
        }

        public static GetLocales parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetLocales parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetLocales) PARSER.i(byteBuffer);
        }

        public static y1<GetLocales> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetLocales) {
                return getUnknownFields().equals(((GetLocales) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<GetLocales> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetLocalesOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetLocalesOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_fieldAccessorTable.d(GetLocales.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetLocales();
        }

        public static final class Builder extends k0.b<Builder> implements GetLocalesOrBuilder {
            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetLocalesOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetLocalesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_fieldAccessorTable.d(GetLocales.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5089addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetLocales m5091build() throws v2 {
                GetLocales getLocalesM5093buildPartial = m5093buildPartial();
                if (getLocalesM5093buildPartial.isInitialized()) {
                    return getLocalesM5093buildPartial;
                }
                throw com.google.protobuf.a.a.k(getLocalesM5093buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetLocales m5093buildPartial() {
                GetLocales getLocales = new GetLocales(this);
                y();
                return getLocales;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5099clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetLocalesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetLocales mo5083getDefaultInstanceForType() {
                return GetLocales.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5119setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5121setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5123setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5102clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5117mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5097clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5108clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5112mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetLocales) {
                    return mergeFrom((GetLocales) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetLocales getLocales) {
                if (getLocales == GetLocales.getDefaultInstance()) {
                    return this;
                }
                m5117mergeUnknownFields(getLocales.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5114mergeFrom(k kVar, z zVar) throws IOException {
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

        private GetLocales(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetLocales getLocales) {
            return DEFAULT_INSTANCE.m5087toBuilder().mergeFrom(getLocales);
        }

        public static GetLocales parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetLocales) PARSER.l(byteBuffer, zVar);
        }

        public static GetLocales parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetLocales parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetLocales) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetLocalesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetLocales mo5083getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5085newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5087toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetLocales() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetLocales parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetLocales) PARSER.b(jVar, zVar);
        }

        public static GetLocales parseFrom(byte[] bArr) throws n0 {
            return (GetLocales) PARSER.a(bArr);
        }

        public static GetLocales parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetLocales) PARSER.m(bArr, zVar);
        }

        public static GetLocales parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetLocales parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetLocales parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetLocales parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetLocalesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5083getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5083getDefaultInstanceForType() {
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

    public static final class GetUsers extends k0 implements GetUsersOrBuilder {
        private static final GetUsers DEFAULT_INSTANCE = new GetUsers();
        private static final y1<GetUsers> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<GetUsers> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetUsers j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetUsers.newBuilder();
                try {
                    builderNewBuilder.m5156mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5135buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5135buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5135buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5135buildPartial());
                }
            }
        }

        public static GetUsers getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5129toBuilder();
        }

        public static GetUsers parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetUsers parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetUsers) PARSER.i(byteBuffer);
        }

        public static y1<GetUsers> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetUsers) {
                return getUnknownFields().equals(((GetUsers) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<GetUsers> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetUsersOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetUsersOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_fieldAccessorTable.d(GetUsers.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetUsers();
        }

        public static final class Builder extends k0.b<Builder> implements GetUsersOrBuilder {
            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetUsersOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetUsersOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_fieldAccessorTable.d(GetUsers.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5131addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetUsers m5133build() throws v2 {
                GetUsers getUsersM5135buildPartial = m5135buildPartial();
                if (getUsersM5135buildPartial.isInitialized()) {
                    return getUsersM5135buildPartial;
                }
                throw com.google.protobuf.a.a.k(getUsersM5135buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetUsers m5135buildPartial() {
                GetUsers getUsers = new GetUsers(this);
                y();
                return getUsers;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5141clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetUsersOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetUsers mo5125getDefaultInstanceForType() {
                return GetUsers.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5161setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5163setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5165setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5144clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5159mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5139clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5150clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5154mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetUsers) {
                    return mergeFrom((GetUsers) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetUsers getUsers) {
                if (getUsers == GetUsers.getDefaultInstance()) {
                    return this;
                }
                m5159mergeUnknownFields(getUsers.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5156mergeFrom(k kVar, z zVar) throws IOException {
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

        private GetUsers(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetUsers getUsers) {
            return DEFAULT_INSTANCE.m5129toBuilder().mergeFrom(getUsers);
        }

        public static GetUsers parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetUsers) PARSER.l(byteBuffer, zVar);
        }

        public static GetUsers parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetUsers parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetUsers) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.GetUsersOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetUsers mo5125getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5127newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5129toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetUsers() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetUsers parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetUsers) PARSER.b(jVar, zVar);
        }

        public static GetUsers parseFrom(byte[] bArr) throws n0 {
            return (GetUsers) PARSER.a(bArr);
        }

        public static GetUsers parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetUsers) PARSER.m(bArr, zVar);
        }

        public static GetUsers parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetUsers parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetUsers parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetUsers parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetUsersOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5125getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5125getDefaultInstanceForType() {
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

    public static final class KeepAlive extends k0 implements KeepAliveOrBuilder {
        private static final KeepAlive DEFAULT_INSTANCE = new KeepAlive();
        private static final y1<KeepAlive> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<KeepAlive> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public KeepAlive j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = KeepAlive.newBuilder();
                try {
                    builderNewBuilder.m5198mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5177buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5177buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5177buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5177buildPartial());
                }
            }
        }

        public static KeepAlive getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5171toBuilder();
        }

        public static KeepAlive parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static KeepAlive parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (KeepAlive) PARSER.i(byteBuffer);
        }

        public static y1<KeepAlive> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof KeepAlive) {
                return getUnknownFields().equals(((KeepAlive) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<KeepAlive> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.KeepAliveOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.KeepAliveOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_fieldAccessorTable.d(KeepAlive.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new KeepAlive();
        }

        public static final class Builder extends k0.b<Builder> implements KeepAliveOrBuilder {
            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.KeepAliveOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.KeepAliveOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_fieldAccessorTable.d(KeepAlive.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5173addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public KeepAlive m5175build() throws v2 {
                KeepAlive keepAliveM5177buildPartial = m5177buildPartial();
                if (keepAliveM5177buildPartial.isInitialized()) {
                    return keepAliveM5177buildPartial;
                }
                throw com.google.protobuf.a.a.k(keepAliveM5177buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public KeepAlive m5177buildPartial() {
                KeepAlive keepAlive = new KeepAlive(this);
                y();
                return keepAlive;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5183clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.KeepAliveOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public KeepAlive mo5167getDefaultInstanceForType() {
                return KeepAlive.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5203setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5205setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5207setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5186clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5201mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5181clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5192clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5196mergeFrom(h1 h1Var) {
                if (h1Var instanceof KeepAlive) {
                    return mergeFrom((KeepAlive) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(KeepAlive keepAlive) {
                if (keepAlive == KeepAlive.getDefaultInstance()) {
                    return this;
                }
                m5201mergeUnknownFields(keepAlive.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5198mergeFrom(k kVar, z zVar) throws IOException {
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

        private KeepAlive(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(KeepAlive keepAlive) {
            return DEFAULT_INSTANCE.m5171toBuilder().mergeFrom(keepAlive);
        }

        public static KeepAlive parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (KeepAlive) PARSER.l(byteBuffer, zVar);
        }

        public static KeepAlive parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static KeepAlive parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (KeepAlive) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.KeepAliveOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public KeepAlive mo5167getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5169newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5171toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private KeepAlive() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static KeepAlive parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (KeepAlive) PARSER.b(jVar, zVar);
        }

        public static KeepAlive parseFrom(byte[] bArr) throws n0 {
            return (KeepAlive) PARSER.a(bArr);
        }

        public static KeepAlive parseFrom(byte[] bArr, z zVar) throws n0 {
            return (KeepAlive) PARSER.m(bArr, zVar);
        }

        public static KeepAlive parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static KeepAlive parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static KeepAlive parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static KeepAlive parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface KeepAliveOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5167getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5167getDefaultInstanceForType() {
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

    public static final class LaunchApp extends k0 implements LaunchAppOrBuilder {
        public static final int APP_ID_FIELD_NUMBER = 1;
        private static final LaunchApp DEFAULT_INSTANCE = new LaunchApp();
        private static final y1<LaunchApp> PARSER = new a();
        private static final long serialVersionUID = 0;
        private volatile Object appId_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<LaunchApp> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public LaunchApp j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = LaunchApp.newBuilder();
                try {
                    builderNewBuilder.m5240mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5219buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5219buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5219buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5219buildPartial());
                }
            }
        }

        public static LaunchApp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5213toBuilder();
        }

        public static LaunchApp parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static LaunchApp parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (LaunchApp) PARSER.i(byteBuffer);
        }

        public static y1<LaunchApp> parser() {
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
            if (!(obj instanceof LaunchApp)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            LaunchApp launchApp = (LaunchApp) obj;
            return getAppId().equals(launchApp.getAppId()) && getUnknownFields().equals(launchApp.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
        public String getAppId() {
            Object obj = this.appId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.appId_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
        public com.google.protobuf.j getAppIdBytes() {
            Object obj = this.appId_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.appId_ = jVarQ;
            return jVarQ;
        }

        public y1<LaunchApp> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (!k0.v(this.appId_) ? k0.l(1, this.appId_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getAppId().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_fieldAccessorTable.d(LaunchApp.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.appId_)) {
                k0.J(mVar, 1, this.appId_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new LaunchApp();
        }

        public static final class Builder extends k0.b<Builder> implements LaunchAppOrBuilder {
            private Object appId_;

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_descriptor;
            }

            public Builder clearAppId() {
                this.appId_ = LaunchApp.getDefaultInstance().getAppId();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
            public String getAppId() {
                Object obj = this.appId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.appId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
            public com.google.protobuf.j getAppIdBytes() {
                Object obj = this.appId_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.appId_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_fieldAccessorTable.d(LaunchApp.class, Builder.class);
            }

            public Builder setAppId(String str) {
                str.getClass();
                this.appId_ = str;
                z();
                return this;
            }

            public Builder setAppIdBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.appId_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.appId_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5215addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public LaunchApp m5217build() throws v2 {
                LaunchApp launchAppM5219buildPartial = m5219buildPartial();
                if (launchAppM5219buildPartial.isInitialized()) {
                    return launchAppM5219buildPartial;
                }
                throw com.google.protobuf.a.a.k(launchAppM5219buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public LaunchApp m5219buildPartial() {
                LaunchApp launchApp = new LaunchApp(this);
                launchApp.appId_ = this.appId_;
                y();
                return launchApp;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5225clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public LaunchApp mo5209getDefaultInstanceForType() {
                return LaunchApp.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5245setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5247setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5249setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5228clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5243mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.appId_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5223clear() {
                super.clear();
                this.appId_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5234clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5238mergeFrom(h1 h1Var) {
                if (h1Var instanceof LaunchApp) {
                    return mergeFrom((LaunchApp) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(LaunchApp launchApp) {
                if (launchApp == LaunchApp.getDefaultInstance()) {
                    return this;
                }
                if (!launchApp.getAppId().isEmpty()) {
                    this.appId_ = launchApp.appId_;
                    z();
                }
                m5243mergeUnknownFields(launchApp.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5240mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.appId_ = kVar.K();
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

        private LaunchApp(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(LaunchApp launchApp) {
            return DEFAULT_INSTANCE.m5213toBuilder().mergeFrom(launchApp);
        }

        public static LaunchApp parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (LaunchApp) PARSER.l(byteBuffer, zVar);
        }

        public static LaunchApp parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static LaunchApp parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (LaunchApp) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LaunchAppOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public LaunchApp mo5209getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5211newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5213toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private LaunchApp() {
            this.memoizedIsInitialized = (byte) -1;
            this.appId_ = StringUtils.EMPTY;
        }

        public static LaunchApp parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (LaunchApp) PARSER.b(jVar, zVar);
        }

        public static LaunchApp parseFrom(byte[] bArr) throws n0 {
            return (LaunchApp) PARSER.a(bArr);
        }

        public static LaunchApp parseFrom(byte[] bArr, z zVar) throws n0 {
            return (LaunchApp) PARSER.m(bArr, zVar);
        }

        public static LaunchApp parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static LaunchApp parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static LaunchApp parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static LaunchApp parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface LaunchAppOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getAppId();

        com.google.protobuf.j getAppIdBytes();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5209getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5209getDefaultInstanceForType() {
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

    public static final class Locale extends k0 implements LocaleOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final Locale DEFAULT_INSTANCE = new Locale();
        private static final y1<Locale> PARSER = new a();

        class a extends com.google.protobuf.c<Locale> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Locale j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Locale.newBuilder();
                try {
                    builderNewBuilder.m5282mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5261buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5261buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5261buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5261buildPartial());
                }
            }
        }

        public static Locale getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5255toBuilder();
        }

        public static Locale parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Locale parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Locale) PARSER.i(byteBuffer);
        }

        public static y1<Locale> parser() {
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
            if (!(obj instanceof Locale)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Locale locale = (Locale) obj;
            return getName().equals(locale.getName()) && getUnknownFields().equals(locale.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<Locale> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (!k0.v(this.name_) ? k0.l(1, this.name_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_fieldAccessorTable.d(Locale.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Locale();
        }

        public static final class Builder extends k0.b<Builder> implements LocaleOrBuilder {
            private Object name_;

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_descriptor;
            }

            public Builder clearName() {
                this.name_ = Locale.getDefaultInstance().getName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_fieldAccessorTable.d(Locale.class, Builder.class);
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                z();
                return this;
            }

            public Builder setNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.name_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5257addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Locale m5259build() throws v2 {
                Locale localeM5261buildPartial = m5261buildPartial();
                if (localeM5261buildPartial.isInitialized()) {
                    return localeM5261buildPartial;
                }
                throw com.google.protobuf.a.a.k(localeM5261buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Locale m5261buildPartial() {
                Locale locale = new Locale(this);
                locale.name_ = this.name_;
                y();
                return locale;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5267clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Locale mo5251getDefaultInstanceForType() {
                return Locale.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5287setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5289setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5291setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5270clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5285mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5265clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5276clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5280mergeFrom(h1 h1Var) {
                if (h1Var instanceof Locale) {
                    return mergeFrom((Locale) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Locale locale) {
                if (locale == Locale.getDefaultInstance()) {
                    return this;
                }
                if (!locale.getName().isEmpty()) {
                    this.name_ = locale.name_;
                    z();
                }
                m5285mergeUnknownFields(locale.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5282mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.name_ = kVar.K();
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

        private Locale(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Locale locale) {
            return DEFAULT_INSTANCE.m5255toBuilder().mergeFrom(locale);
        }

        public static Locale parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Locale) PARSER.l(byteBuffer, zVar);
        }

        public static Locale parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Locale parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Locale) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocaleOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Locale mo5251getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5253newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5255toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Locale() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
        }

        public static Locale parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Locale) PARSER.b(jVar, zVar);
        }

        public static Locale parseFrom(byte[] bArr) throws n0 {
            return (Locale) PARSER.a(bArr);
        }

        public static Locale parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Locale) PARSER.m(bArr, zVar);
        }

        public static Locale parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Locale parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Locale parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Locale parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface LocaleOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5251getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5251getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Locales extends k0 implements LocalesOrBuilder {
        public static final int CURRENT_LOCALE_FIELD_NUMBER = 2;
        private static final Locales DEFAULT_INSTANCE = new Locales();
        private static final y1<Locales> PARSER = new a();
        public static final int SUPPORTED_LOCALES_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Locale currentLocale_;
        private byte memoizedIsInitialized;
        private List<Locale> supportedLocales_;

        class a extends com.google.protobuf.c<Locales> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Locales j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Locales.newBuilder();
                try {
                    builderNewBuilder.m5324mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5303buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5303buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5303buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5303buildPartial());
                }
            }
        }

        public static Locales getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5297toBuilder();
        }

        public static Locales parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Locales parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Locales) PARSER.i(byteBuffer);
        }

        public static y1<Locales> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Locales)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Locales locales = (Locales) obj;
            if (getSupportedLocalesList().equals(locales.getSupportedLocalesList()) && hasCurrentLocale() == locales.hasCurrentLocale()) {
                return (!hasCurrentLocale() || getCurrentLocale().equals(locales.getCurrentLocale())) && getUnknownFields().equals(locales.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public Locale getCurrentLocale() {
            Locale locale = this.currentLocale_;
            return locale == null ? Locale.getDefaultInstance() : locale;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public LocaleOrBuilder getCurrentLocaleOrBuilder() {
            return getCurrentLocale();
        }

        public y1<Locales> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.supportedLocales_.size(); i2++) {
                iG += m.G(1, this.supportedLocales_.get(i2));
            }
            if (this.currentLocale_ != null) {
                iG += m.G(2, getCurrentLocale());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public Locale getSupportedLocales(int i) {
            return this.supportedLocales_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public int getSupportedLocalesCount() {
            return this.supportedLocales_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public List<Locale> getSupportedLocalesList() {
            return this.supportedLocales_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public LocaleOrBuilder getSupportedLocalesOrBuilder(int i) {
            return this.supportedLocales_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public List<? extends LocaleOrBuilder> getSupportedLocalesOrBuilderList() {
            return this.supportedLocales_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        public boolean hasCurrentLocale() {
            return this.currentLocale_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getSupportedLocalesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSupportedLocalesList().hashCode();
            }
            if (hasCurrentLocale()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getCurrentLocale().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_fieldAccessorTable.d(Locales.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            for (int i = 0; i < this.supportedLocales_.size(); i++) {
                mVar.J0(1, this.supportedLocales_.get(i));
            }
            if (this.currentLocale_ != null) {
                mVar.J0(2, getCurrentLocale());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Locales();
        }

        public static final class Builder extends k0.b<Builder> implements LocalesOrBuilder {
            private int bitField0_;
            private l2<Locale, Locale.Builder, LocaleOrBuilder> currentLocaleBuilder_;
            private Locale currentLocale_;
            private g2<Locale, Locale.Builder, LocaleOrBuilder> supportedLocalesBuilder_;
            private List<Locale> supportedLocales_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.supportedLocales_ = new ArrayList(this.supportedLocales_);
                    this.bitField0_ |= 1;
                }
            }

            private l2<Locale, Locale.Builder, LocaleOrBuilder> E() {
                if (this.currentLocaleBuilder_ == null) {
                    this.currentLocaleBuilder_ = new l2<>(getCurrentLocale(), p(), w());
                    this.currentLocale_ = null;
                }
                return this.currentLocaleBuilder_;
            }

            private g2<Locale, Locale.Builder, LocaleOrBuilder> F() {
                if (this.supportedLocalesBuilder_ == null) {
                    this.supportedLocalesBuilder_ = new g2<>(this.supportedLocales_, (this.bitField0_ & 1) != 0, p(), w());
                    this.supportedLocales_ = null;
                }
                return this.supportedLocalesBuilder_;
            }

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_descriptor;
            }

            public Builder addAllSupportedLocales(Iterable<? extends Locale> iterable) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.supportedLocales_);
                z();
                return this;
            }

            public Builder addSupportedLocales(Locale locale) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var != null) {
                    g2Var.f(locale);
                    return this;
                }
                locale.getClass();
                C();
                this.supportedLocales_.add(locale);
                z();
                return this;
            }

            public Locale.Builder addSupportedLocalesBuilder() {
                return F().d(Locale.getDefaultInstance());
            }

            public Builder clearCurrentLocale() {
                if (this.currentLocaleBuilder_ == null) {
                    this.currentLocale_ = null;
                    z();
                    return this;
                }
                this.currentLocale_ = null;
                this.currentLocaleBuilder_ = null;
                return this;
            }

            public Builder clearSupportedLocales() {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.supportedLocales_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public Locale getCurrentLocale() {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.currentLocaleBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Locale locale = this.currentLocale_;
                return locale == null ? Locale.getDefaultInstance() : locale;
            }

            public Locale.Builder getCurrentLocaleBuilder() {
                z();
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public LocaleOrBuilder getCurrentLocaleOrBuilder() {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.currentLocaleBuilder_;
                if (l2Var != null) {
                    return (LocaleOrBuilder) l2Var.g();
                }
                Locale locale = this.currentLocale_;
                return locale == null ? Locale.getDefaultInstance() : locale;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public Locale getSupportedLocales(int i) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                return g2Var == null ? this.supportedLocales_.get(i) : g2Var.o(i);
            }

            public Locale.Builder getSupportedLocalesBuilder(int i) {
                return F().l(i);
            }

            public List<Locale.Builder> getSupportedLocalesBuilderList() {
                return F().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public int getSupportedLocalesCount() {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                return g2Var == null ? this.supportedLocales_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public List<Locale> getSupportedLocalesList() {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.supportedLocales_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public LocaleOrBuilder getSupportedLocalesOrBuilder(int i) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                return g2Var == null ? this.supportedLocales_.get(i) : (LocaleOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public List<? extends LocaleOrBuilder> getSupportedLocalesOrBuilderList() {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.supportedLocales_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public boolean hasCurrentLocale() {
                return (this.currentLocaleBuilder_ == null && this.currentLocale_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeCurrentLocale(Locale locale) {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.currentLocaleBuilder_;
                if (l2Var != null) {
                    l2Var.h(locale);
                    return this;
                }
                Locale locale2 = this.currentLocale_;
                if (locale2 != null) {
                    this.currentLocale_ = Locale.newBuilder(locale2).mergeFrom(locale).m5261buildPartial();
                } else {
                    this.currentLocale_ = locale;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_fieldAccessorTable.d(Locales.class, Builder.class);
            }

            public Builder removeSupportedLocales(int i) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.supportedLocales_.remove(i);
                z();
                return this;
            }

            public Builder setCurrentLocale(Locale locale) {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.currentLocaleBuilder_;
                if (l2Var != null) {
                    l2Var.j(locale);
                    return this;
                }
                locale.getClass();
                this.currentLocale_ = locale;
                z();
                return this;
            }

            public Builder setSupportedLocales(int i, Locale locale) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, locale);
                    return this;
                }
                locale.getClass();
                C();
                this.supportedLocales_.set(i, locale);
                z();
                return this;
            }

            private Builder() {
                this.supportedLocales_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5299addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Locales m5301build() throws v2 {
                Locales localesM5303buildPartial = m5303buildPartial();
                if (localesM5303buildPartial.isInitialized()) {
                    return localesM5303buildPartial;
                }
                throw com.google.protobuf.a.a.k(localesM5303buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Locales m5303buildPartial() {
                Locales locales = new Locales(this);
                int i = this.bitField0_;
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.supportedLocales_ = Collections.unmodifiableList(this.supportedLocales_);
                        this.bitField0_ &= -2;
                    }
                    locales.supportedLocales_ = this.supportedLocales_;
                } else {
                    locales.supportedLocales_ = g2Var.g();
                }
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.currentLocaleBuilder_;
                if (l2Var == null) {
                    locales.currentLocale_ = this.currentLocale_;
                } else {
                    locales.currentLocale_ = l2Var.b();
                }
                y();
                return locales;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5309clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Locales mo5293getDefaultInstanceForType() {
                return Locales.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5329setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5331setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5333setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Locale.Builder addSupportedLocalesBuilder(int i) {
                return F().c(i, Locale.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5312clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5327mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.supportedLocales_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5307clear() {
                super.clear();
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var == null) {
                    this.supportedLocales_ = Collections.EMPTY_LIST;
                } else {
                    this.supportedLocales_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                if (this.currentLocaleBuilder_ == null) {
                    this.currentLocale_ = null;
                    return this;
                }
                this.currentLocale_ = null;
                this.currentLocaleBuilder_ = null;
                return this;
            }

            public Builder setCurrentLocale(Locale.Builder builder) {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.currentLocaleBuilder_;
                if (l2Var == null) {
                    this.currentLocale_ = builder.m5259build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5259build());
                return this;
            }

            public Builder addSupportedLocales(int i, Locale locale) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var == null) {
                    locale.getClass();
                    C();
                    this.supportedLocales_.add(i, locale);
                    z();
                    return this;
                }
                g2Var.e(i, locale);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5318clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5322mergeFrom(h1 h1Var) {
                if (h1Var instanceof Locales) {
                    return mergeFrom((Locales) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setSupportedLocales(int i, Locale.Builder builder) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var == null) {
                    C();
                    this.supportedLocales_.set(i, builder.m5259build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m5259build());
                return this;
            }

            public Builder mergeFrom(Locales locales) {
                if (locales == Locales.getDefaultInstance()) {
                    return this;
                }
                if (this.supportedLocalesBuilder_ == null) {
                    if (!locales.supportedLocales_.isEmpty()) {
                        if (this.supportedLocales_.isEmpty()) {
                            this.supportedLocales_ = locales.supportedLocales_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.supportedLocales_.addAll(locales.supportedLocales_);
                        }
                        z();
                    }
                } else if (!locales.supportedLocales_.isEmpty()) {
                    if (this.supportedLocalesBuilder_.u()) {
                        this.supportedLocalesBuilder_.i();
                        this.supportedLocalesBuilder_ = null;
                        this.supportedLocales_ = locales.supportedLocales_;
                        this.bitField0_ &= -2;
                        this.supportedLocalesBuilder_ = k0.alwaysUseFieldBuilders ? F() : null;
                    } else {
                        this.supportedLocalesBuilder_.b(locales.supportedLocales_);
                    }
                }
                if (locales.hasCurrentLocale()) {
                    mergeCurrentLocale(locales.getCurrentLocale());
                }
                m5327mergeUnknownFields(locales.getUnknownFields());
                z();
                return this;
            }

            public Builder addSupportedLocales(Locale.Builder builder) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var == null) {
                    C();
                    this.supportedLocales_.add(builder.m5259build());
                    z();
                    return this;
                }
                g2Var.f(builder.m5259build());
                return this;
            }

            public Builder addSupportedLocales(int i, Locale.Builder builder) {
                g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                if (g2Var == null) {
                    C();
                    this.supportedLocales_.add(i, builder.m5259build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m5259build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5324mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    Locale localeB = kVar.B(Locale.parser(), zVar);
                                    g2<Locale, Locale.Builder, LocaleOrBuilder> g2Var = this.supportedLocalesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.supportedLocales_.add(localeB);
                                    } else {
                                        g2Var.f(localeB);
                                    }
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(E().e(), zVar);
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

        private Locales(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Locales locales) {
            return DEFAULT_INSTANCE.m5297toBuilder().mergeFrom(locales);
        }

        public static Locales parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Locales) PARSER.l(byteBuffer, zVar);
        }

        public static Locales parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Locales parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Locales) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.LocalesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Locales mo5293getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5295newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5297toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Locales() {
            this.memoizedIsInitialized = (byte) -1;
            this.supportedLocales_ = Collections.EMPTY_LIST;
        }

        public static Locales parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Locales) PARSER.b(jVar, zVar);
        }

        public static Locales parseFrom(byte[] bArr) throws n0 {
            return (Locales) PARSER.a(bArr);
        }

        public static Locales parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Locales) PARSER.m(bArr, zVar);
        }

        public static Locales parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Locales parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Locales parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Locales parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface LocalesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        Locale getCurrentLocale();

        LocaleOrBuilder getCurrentLocaleOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5293getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5293getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        Locale getSupportedLocales(int i);

        int getSupportedLocalesCount();

        List<Locale> getSupportedLocalesList();

        LocaleOrBuilder getSupportedLocalesOrBuilder(int i);

        List<? extends LocaleOrBuilder> getSupportedLocalesOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        boolean hasCurrentLocale();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class RemoveDevice extends k0 implements RemoveDeviceOrBuilder {
        private static final RemoveDevice DEFAULT_INSTANCE = new RemoveDevice();
        private static final y1<RemoveDevice> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<RemoveDevice> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public RemoveDevice j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = RemoveDevice.newBuilder();
                try {
                    builderNewBuilder.m5366mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5345buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5345buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5345buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5345buildPartial());
                }
            }
        }

        public static RemoveDevice getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5339toBuilder();
        }

        public static RemoveDevice parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static RemoveDevice parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (RemoveDevice) PARSER.i(byteBuffer);
        }

        public static y1<RemoveDevice> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof RemoveDevice) {
                return getUnknownFields().equals(((RemoveDevice) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<RemoveDevice> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.RemoveDeviceOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.RemoveDeviceOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_fieldAccessorTable.d(RemoveDevice.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new RemoveDevice();
        }

        public static final class Builder extends k0.b<Builder> implements RemoveDeviceOrBuilder {
            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.RemoveDeviceOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.RemoveDeviceOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_fieldAccessorTable.d(RemoveDevice.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5341addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoveDevice m5343build() throws v2 {
                RemoveDevice removeDeviceM5345buildPartial = m5345buildPartial();
                if (removeDeviceM5345buildPartial.isInitialized()) {
                    return removeDeviceM5345buildPartial;
                }
                throw com.google.protobuf.a.a.k(removeDeviceM5345buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoveDevice m5345buildPartial() {
                RemoveDevice removeDevice = new RemoveDevice(this);
                y();
                return removeDevice;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5351clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.RemoveDeviceOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RemoveDevice mo5335getDefaultInstanceForType() {
                return RemoveDevice.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5371setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5373setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5375setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5354clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5369mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5349clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5360clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5364mergeFrom(h1 h1Var) {
                if (h1Var instanceof RemoveDevice) {
                    return mergeFrom((RemoveDevice) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(RemoveDevice removeDevice) {
                if (removeDevice == RemoveDevice.getDefaultInstance()) {
                    return this;
                }
                m5369mergeUnknownFields(removeDevice.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5366mergeFrom(k kVar, z zVar) throws IOException {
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

        private RemoveDevice(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(RemoveDevice removeDevice) {
            return DEFAULT_INSTANCE.m5339toBuilder().mergeFrom(removeDevice);
        }

        public static RemoveDevice parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (RemoveDevice) PARSER.l(byteBuffer, zVar);
        }

        public static RemoveDevice parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static RemoveDevice parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (RemoveDevice) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.RemoveDeviceOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public RemoveDevice mo5335getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5337newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5339toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private RemoveDevice() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static RemoveDevice parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (RemoveDevice) PARSER.b(jVar, zVar);
        }

        public static RemoveDevice parseFrom(byte[] bArr) throws n0 {
            return (RemoveDevice) PARSER.a(bArr);
        }

        public static RemoveDevice parseFrom(byte[] bArr, z zVar) throws n0 {
            return (RemoveDevice) PARSER.m(bArr, zVar);
        }

        public static RemoveDevice parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static RemoveDevice parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static RemoveDevice parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static RemoveDevice parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface RemoveDeviceOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5335getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5335getDefaultInstanceForType() {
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

    public static final class ResetConnection extends k0 implements ResetConnectionOrBuilder {
        public static final int FORCE_DISCONNECT_FIELD_NUMBER = 2;
        public static final int TIMEOUT_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private boolean forceDisconnect_;
        private byte memoizedIsInitialized;
        private int timeout_;
        private static final ResetConnection DEFAULT_INSTANCE = new ResetConnection();
        private static final y1<ResetConnection> PARSER = new a();

        class a extends com.google.protobuf.c<ResetConnection> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ResetConnection j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ResetConnection.newBuilder();
                try {
                    builderNewBuilder.m5408mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5387buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5387buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5387buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5387buildPartial());
                }
            }
        }

        public static ResetConnection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5381toBuilder();
        }

        public static ResetConnection parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ResetConnection parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ResetConnection) PARSER.i(byteBuffer);
        }

        public static y1<ResetConnection> parser() {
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
            if (!(obj instanceof ResetConnection)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ResetConnection resetConnection = (ResetConnection) obj;
            return getTimeout() == resetConnection.getTimeout() && getForceDisconnect() == resetConnection.getForceDisconnect() && getUnknownFields().equals(resetConnection.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
        public boolean getForceDisconnect() {
            return this.forceDisconnect_;
        }

        public y1<ResetConnection> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.timeout_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            boolean z = this.forceDisconnect_;
            if (z) {
                iX += m.e(2, z);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
        public int getTimeout() {
            return this.timeout_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getTimeout()) * 37) + 2) * 53) + m0.c(getForceDisconnect())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_fieldAccessorTable.d(ResetConnection.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.timeout_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            boolean z = this.forceDisconnect_;
            if (z) {
                mVar.l0(2, z);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ResetConnection();
        }

        public static final class Builder extends k0.b<Builder> implements ResetConnectionOrBuilder {
            private boolean forceDisconnect_;
            private int timeout_;

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_descriptor;
            }

            public Builder clearForceDisconnect() {
                this.forceDisconnect_ = false;
                z();
                return this;
            }

            public Builder clearTimeout() {
                this.timeout_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
            public boolean getForceDisconnect() {
                return this.forceDisconnect_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
            public int getTimeout() {
                return this.timeout_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_fieldAccessorTable.d(ResetConnection.class, Builder.class);
            }

            public Builder setForceDisconnect(boolean z) {
                this.forceDisconnect_ = z;
                z();
                return this;
            }

            public Builder setTimeout(int i) {
                this.timeout_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5383addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetConnection m5385build() throws v2 {
                ResetConnection resetConnectionM5387buildPartial = m5387buildPartial();
                if (resetConnectionM5387buildPartial.isInitialized()) {
                    return resetConnectionM5387buildPartial;
                }
                throw com.google.protobuf.a.a.k(resetConnectionM5387buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetConnection m5387buildPartial() {
                ResetConnection resetConnection = new ResetConnection(this);
                resetConnection.timeout_ = this.timeout_;
                resetConnection.forceDisconnect_ = this.forceDisconnect_;
                y();
                return resetConnection;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5393clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetConnection mo5377getDefaultInstanceForType() {
                return ResetConnection.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5413setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5415setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5417setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5396clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5411mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5391clear() {
                super.clear();
                this.timeout_ = 0;
                this.forceDisconnect_ = false;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5402clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5406mergeFrom(h1 h1Var) {
                if (h1Var instanceof ResetConnection) {
                    return mergeFrom((ResetConnection) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ResetConnection resetConnection) {
                if (resetConnection == ResetConnection.getDefaultInstance()) {
                    return this;
                }
                if (resetConnection.getTimeout() != 0) {
                    setTimeout(resetConnection.getTimeout());
                }
                if (resetConnection.getForceDisconnect()) {
                    setForceDisconnect(resetConnection.getForceDisconnect());
                }
                m5411mergeUnknownFields(resetConnection.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5408mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.timeout_ = kVar.M();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.forceDisconnect_ = kVar.r();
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

        private ResetConnection(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ResetConnection resetConnection) {
            return DEFAULT_INSTANCE.m5381toBuilder().mergeFrom(resetConnection);
        }

        public static ResetConnection parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ResetConnection) PARSER.l(byteBuffer, zVar);
        }

        public static ResetConnection parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ResetConnection parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ResetConnection) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.ResetConnectionOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ResetConnection mo5377getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5379newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5381toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ResetConnection() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ResetConnection parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ResetConnection) PARSER.b(jVar, zVar);
        }

        public static ResetConnection parseFrom(byte[] bArr) throws n0 {
            return (ResetConnection) PARSER.a(bArr);
        }

        public static ResetConnection parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ResetConnection) PARSER.m(bArr, zVar);
        }

        public static ResetConnection parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ResetConnection parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ResetConnection parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ResetConnection parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ResetConnectionOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5377getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5377getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        boolean getForceDisconnect();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        int getTimeout();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SetLocale extends k0 implements SetLocaleOrBuilder {
        public static final int LOCALE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Locale locale_;
        private byte memoizedIsInitialized;
        private static final SetLocale DEFAULT_INSTANCE = new SetLocale();
        private static final y1<SetLocale> PARSER = new a();

        class a extends com.google.protobuf.c<SetLocale> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetLocale j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetLocale.newBuilder();
                try {
                    builderNewBuilder.m5450mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5429buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5429buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5429buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5429buildPartial());
                }
            }
        }

        public static SetLocale getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5423toBuilder();
        }

        public static SetLocale parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetLocale parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetLocale) PARSER.i(byteBuffer);
        }

        public static y1<SetLocale> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetLocale)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetLocale setLocale = (SetLocale) obj;
            if (hasLocale() != setLocale.hasLocale()) {
                return false;
            }
            return (!hasLocale() || getLocale().equals(setLocale.getLocale())) && getUnknownFields().equals(setLocale.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
        public Locale getLocale() {
            Locale locale = this.locale_;
            return locale == null ? Locale.getDefaultInstance() : locale;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
        public LocaleOrBuilder getLocaleOrBuilder() {
            return getLocale();
        }

        public y1<SetLocale> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.locale_ != null ? m.G(1, getLocale()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
        public boolean hasLocale() {
            return this.locale_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasLocale()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getLocale().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_fieldAccessorTable.d(SetLocale.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.locale_ != null) {
                mVar.J0(1, getLocale());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetLocale();
        }

        public static final class Builder extends k0.b<Builder> implements SetLocaleOrBuilder {
            private l2<Locale, Locale.Builder, LocaleOrBuilder> localeBuilder_;
            private Locale locale_;

            private l2<Locale, Locale.Builder, LocaleOrBuilder> C() {
                if (this.localeBuilder_ == null) {
                    this.localeBuilder_ = new l2<>(getLocale(), p(), w());
                    this.locale_ = null;
                }
                return this.localeBuilder_;
            }

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_descriptor;
            }

            public Builder clearLocale() {
                if (this.localeBuilder_ == null) {
                    this.locale_ = null;
                    z();
                    return this;
                }
                this.locale_ = null;
                this.localeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
            public Locale getLocale() {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.localeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Locale locale = this.locale_;
                return locale == null ? Locale.getDefaultInstance() : locale;
            }

            public Locale.Builder getLocaleBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
            public LocaleOrBuilder getLocaleOrBuilder() {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.localeBuilder_;
                if (l2Var != null) {
                    return (LocaleOrBuilder) l2Var.g();
                }
                Locale locale = this.locale_;
                return locale == null ? Locale.getDefaultInstance() : locale;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
            public boolean hasLocale() {
                return (this.localeBuilder_ == null && this.locale_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeLocale(Locale locale) {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.localeBuilder_;
                if (l2Var != null) {
                    l2Var.h(locale);
                    return this;
                }
                Locale locale2 = this.locale_;
                if (locale2 != null) {
                    this.locale_ = Locale.newBuilder(locale2).mergeFrom(locale).m5261buildPartial();
                } else {
                    this.locale_ = locale;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_fieldAccessorTable.d(SetLocale.class, Builder.class);
            }

            public Builder setLocale(Locale locale) {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.localeBuilder_;
                if (l2Var != null) {
                    l2Var.j(locale);
                    return this;
                }
                locale.getClass();
                this.locale_ = locale;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5425addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetLocale m5427build() throws v2 {
                SetLocale setLocaleM5429buildPartial = m5429buildPartial();
                if (setLocaleM5429buildPartial.isInitialized()) {
                    return setLocaleM5429buildPartial;
                }
                throw com.google.protobuf.a.a.k(setLocaleM5429buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetLocale m5429buildPartial() {
                SetLocale setLocale = new SetLocale(this);
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.localeBuilder_;
                if (l2Var == null) {
                    setLocale.locale_ = this.locale_;
                } else {
                    setLocale.locale_ = l2Var.b();
                }
                y();
                return setLocale;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5435clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetLocale mo5419getDefaultInstanceForType() {
                return SetLocale.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5455setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5457setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5459setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5438clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5453mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5433clear() {
                super.clear();
                if (this.localeBuilder_ == null) {
                    this.locale_ = null;
                    return this;
                }
                this.locale_ = null;
                this.localeBuilder_ = null;
                return this;
            }

            public Builder setLocale(Locale.Builder builder) {
                l2<Locale, Locale.Builder, LocaleOrBuilder> l2Var = this.localeBuilder_;
                if (l2Var == null) {
                    this.locale_ = builder.m5259build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5259build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5444clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5448mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetLocale) {
                    return mergeFrom((SetLocale) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetLocale setLocale) {
                if (setLocale == SetLocale.getDefaultInstance()) {
                    return this;
                }
                if (setLocale.hasLocale()) {
                    mergeLocale(setLocale.getLocale());
                }
                m5453mergeUnknownFields(setLocale.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5450mergeFrom(k kVar, z zVar) throws IOException {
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
                                    kVar.C(C().e(), zVar);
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

        private SetLocale(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetLocale setLocale) {
            return DEFAULT_INSTANCE.m5423toBuilder().mergeFrom(setLocale);
        }

        public static SetLocale parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetLocale) PARSER.l(byteBuffer, zVar);
        }

        public static SetLocale parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetLocale parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetLocale) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SetLocaleOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetLocale mo5419getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5421newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5423toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetLocale() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetLocale parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetLocale) PARSER.b(jVar, zVar);
        }

        public static SetLocale parseFrom(byte[] bArr) throws n0 {
            return (SetLocale) PARSER.a(bArr);
        }

        public static SetLocale parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetLocale) PARSER.m(bArr, zVar);
        }

        public static SetLocale parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetLocale parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetLocale parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetLocale parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetLocaleOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5419getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5419getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        Locale getLocale();

        LocaleOrBuilder getLocaleOrBuilder();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasLocale();

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SwitchCurrentUser extends k0 implements SwitchCurrentUserOrBuilder {
        private static final SwitchCurrentUser DEFAULT_INSTANCE = new SwitchCurrentUser();
        private static final y1<SwitchCurrentUser> PARSER = new a();
        public static final int USER_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int userId_;

        class a extends com.google.protobuf.c<SwitchCurrentUser> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SwitchCurrentUser j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SwitchCurrentUser.newBuilder();
                try {
                    builderNewBuilder.m5492mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5471buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5471buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5471buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5471buildPartial());
                }
            }
        }

        public static SwitchCurrentUser getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5465toBuilder();
        }

        public static SwitchCurrentUser parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SwitchCurrentUser parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SwitchCurrentUser) PARSER.i(byteBuffer);
        }

        public static y1<SwitchCurrentUser> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SwitchCurrentUser)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SwitchCurrentUser switchCurrentUser = (SwitchCurrentUser) obj;
            return getUserId() == switchCurrentUser.getUserId() && getUnknownFields().equals(switchCurrentUser.getUnknownFields());
        }

        public y1<SwitchCurrentUser> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.userId_;
            int iX = (i2 != 0 ? m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
        public int getUserId() {
            return this.userId_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getUserId()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_fieldAccessorTable.d(SwitchCurrentUser.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.userId_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SwitchCurrentUser();
        }

        public static final class Builder extends k0.b<Builder> implements SwitchCurrentUserOrBuilder {
            private int userId_;

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_descriptor;
            }

            public Builder clearUserId() {
                this.userId_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
            public int getUserId() {
                return this.userId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_fieldAccessorTable.d(SwitchCurrentUser.class, Builder.class);
            }

            public Builder setUserId(int i) {
                this.userId_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5467addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchCurrentUser m5469build() throws v2 {
                SwitchCurrentUser switchCurrentUserM5471buildPartial = m5471buildPartial();
                if (switchCurrentUserM5471buildPartial.isInitialized()) {
                    return switchCurrentUserM5471buildPartial;
                }
                throw com.google.protobuf.a.a.k(switchCurrentUserM5471buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchCurrentUser m5471buildPartial() {
                SwitchCurrentUser switchCurrentUser = new SwitchCurrentUser(this);
                switchCurrentUser.userId_ = this.userId_;
                y();
                return switchCurrentUser;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5477clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchCurrentUser mo5461getDefaultInstanceForType() {
                return SwitchCurrentUser.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5497setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5499setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5501setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5480clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5495mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5475clear() {
                super.clear();
                this.userId_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5486clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5490mergeFrom(h1 h1Var) {
                if (h1Var instanceof SwitchCurrentUser) {
                    return mergeFrom((SwitchCurrentUser) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SwitchCurrentUser switchCurrentUser) {
                if (switchCurrentUser == SwitchCurrentUser.getDefaultInstance()) {
                    return this;
                }
                if (switchCurrentUser.getUserId() != 0) {
                    setUserId(switchCurrentUser.getUserId());
                }
                m5495mergeUnknownFields(switchCurrentUser.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5492mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 8) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.userId_ = kVar.M();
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

        private SwitchCurrentUser(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SwitchCurrentUser switchCurrentUser) {
            return DEFAULT_INSTANCE.m5465toBuilder().mergeFrom(switchCurrentUser);
        }

        public static SwitchCurrentUser parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SwitchCurrentUser) PARSER.l(byteBuffer, zVar);
        }

        public static SwitchCurrentUser parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SwitchCurrentUser parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SwitchCurrentUser) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SwitchCurrentUserOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SwitchCurrentUser mo5461getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5463newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5465toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SwitchCurrentUser() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SwitchCurrentUser parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SwitchCurrentUser) PARSER.b(jVar, zVar);
        }

        public static SwitchCurrentUser parseFrom(byte[] bArr) throws n0 {
            return (SwitchCurrentUser) PARSER.a(bArr);
        }

        public static SwitchCurrentUser parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SwitchCurrentUser) PARSER.m(bArr, zVar);
        }

        public static SwitchCurrentUser parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SwitchCurrentUser parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SwitchCurrentUser parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SwitchCurrentUser parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SwitchCurrentUserOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5461getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5461getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        int getUserId();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SynchronizeSettings extends k0 implements SynchronizeSettingsOrBuilder {
        private static final SynchronizeSettings DEFAULT_INSTANCE = new SynchronizeSettings();
        private static final y1<SynchronizeSettings> PARSER = new a();
        public static final int TIMESTAMP_HI_FIELD_NUMBER = 1;
        public static final int TIMESTAMP_LO_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int timestampHi_;
        private int timestampLo_;

        class a extends com.google.protobuf.c<SynchronizeSettings> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SynchronizeSettings j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SynchronizeSettings.newBuilder();
                try {
                    builderNewBuilder.m5534mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5513buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5513buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5513buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5513buildPartial());
                }
            }
        }

        public static SynchronizeSettings getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5507toBuilder();
        }

        public static SynchronizeSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SynchronizeSettings parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SynchronizeSettings) PARSER.i(byteBuffer);
        }

        public static y1<SynchronizeSettings> parser() {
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
            if (!(obj instanceof SynchronizeSettings)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SynchronizeSettings synchronizeSettings = (SynchronizeSettings) obj;
            return getTimestampHi() == synchronizeSettings.getTimestampHi() && getTimestampLo() == synchronizeSettings.getTimestampLo() && getUnknownFields().equals(synchronizeSettings.getUnknownFields());
        }

        public y1<SynchronizeSettings> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.timestampHi_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            int i3 = this.timestampLo_;
            if (i3 != 0) {
                iX += m.X(2, i3);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
        public int getTimestampHi() {
            return this.timestampHi_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
        public int getTimestampLo() {
            return this.timestampLo_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getTimestampHi()) * 37) + 2) * 53) + getTimestampLo()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_fieldAccessorTable.d(SynchronizeSettings.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.timestampHi_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            int i2 = this.timestampLo_;
            if (i2 != 0) {
                mVar.Z0(2, i2);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SynchronizeSettings();
        }

        public static final class Builder extends k0.b<Builder> implements SynchronizeSettingsOrBuilder {
            private int timestampHi_;
            private int timestampLo_;

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_descriptor;
            }

            public Builder clearTimestampHi() {
                this.timestampHi_ = 0;
                z();
                return this;
            }

            public Builder clearTimestampLo() {
                this.timestampLo_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
            public int getTimestampHi() {
                return this.timestampHi_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
            public int getTimestampLo() {
                return this.timestampLo_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_fieldAccessorTable.d(SynchronizeSettings.class, Builder.class);
            }

            public Builder setTimestampHi(int i) {
                this.timestampHi_ = i;
                z();
                return this;
            }

            public Builder setTimestampLo(int i) {
                this.timestampLo_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5509addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SynchronizeSettings m5511build() throws v2 {
                SynchronizeSettings synchronizeSettingsM5513buildPartial = m5513buildPartial();
                if (synchronizeSettingsM5513buildPartial.isInitialized()) {
                    return synchronizeSettingsM5513buildPartial;
                }
                throw com.google.protobuf.a.a.k(synchronizeSettingsM5513buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SynchronizeSettings m5513buildPartial() {
                SynchronizeSettings synchronizeSettings = new SynchronizeSettings(this);
                synchronizeSettings.timestampHi_ = this.timestampHi_;
                synchronizeSettings.timestampLo_ = this.timestampLo_;
                y();
                return synchronizeSettings;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5519clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SynchronizeSettings mo5503getDefaultInstanceForType() {
                return SynchronizeSettings.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5539setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5541setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5543setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5522clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5537mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5517clear() {
                super.clear();
                this.timestampHi_ = 0;
                this.timestampLo_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5528clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5532mergeFrom(h1 h1Var) {
                if (h1Var instanceof SynchronizeSettings) {
                    return mergeFrom((SynchronizeSettings) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SynchronizeSettings synchronizeSettings) {
                if (synchronizeSettings == SynchronizeSettings.getDefaultInstance()) {
                    return this;
                }
                if (synchronizeSettings.getTimestampHi() != 0) {
                    setTimestampHi(synchronizeSettings.getTimestampHi());
                }
                if (synchronizeSettings.getTimestampLo() != 0) {
                    setTimestampLo(synchronizeSettings.getTimestampLo());
                }
                m5537mergeUnknownFields(synchronizeSettings.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5534mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.timestampHi_ = kVar.M();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.timestampLo_ = kVar.M();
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

        private SynchronizeSettings(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SynchronizeSettings synchronizeSettings) {
            return DEFAULT_INSTANCE.m5507toBuilder().mergeFrom(synchronizeSettings);
        }

        public static SynchronizeSettings parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SynchronizeSettings) PARSER.l(byteBuffer, zVar);
        }

        public static SynchronizeSettings parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SynchronizeSettings parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SynchronizeSettings) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.SynchronizeSettingsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SynchronizeSettings mo5503getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5505newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5507toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SynchronizeSettings() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SynchronizeSettings parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SynchronizeSettings) PARSER.b(jVar, zVar);
        }

        public static SynchronizeSettings parseFrom(byte[] bArr) throws n0 {
            return (SynchronizeSettings) PARSER.a(bArr);
        }

        public static SynchronizeSettings parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SynchronizeSettings) PARSER.m(bArr, zVar);
        }

        public static SynchronizeSettings parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SynchronizeSettings parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SynchronizeSettings parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SynchronizeSettings parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SynchronizeSettingsOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5503getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5503getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        int getTimestampHi();

        int getTimestampLo();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class User extends k0 implements UserOrBuilder {
        public static final int ID_FIELD_NUMBER = 1;
        public static final int NAME_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int id_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final User DEFAULT_INSTANCE = new User();
        private static final y1<User> PARSER = new a();

        class a extends com.google.protobuf.c<User> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public User j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = User.newBuilder();
                try {
                    builderNewBuilder.m5576mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5555buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5555buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5555buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5555buildPartial());
                }
            }
        }

        public static User getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5549toBuilder();
        }

        public static User parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static User parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (User) PARSER.i(byteBuffer);
        }

        public static y1<User> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof User)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            User user = (User) obj;
            return getId() == user.getId() && getName().equals(user.getName()) && getUnknownFields().equals(user.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
        public int getId() {
            return this.id_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<User> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.id_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            if (!k0.v(this.name_)) {
                iX += k0.l(2, this.name_);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId()) * 37) + 2) * 53) + getName().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_fieldAccessorTable.d(User.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.id_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            if (!k0.v(this.name_)) {
                k0.J(mVar, 2, this.name_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new User();
        }

        public static final class Builder extends k0.b<Builder> implements UserOrBuilder {
            private int id_;
            private Object name_;

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_descriptor;
            }

            public Builder clearId() {
                this.id_ = 0;
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = User.getDefaultInstance().getName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
            public int getId() {
                return this.id_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_fieldAccessorTable.d(User.class, Builder.class);
            }

            public Builder setId(int i) {
                this.id_ = i;
                z();
                return this;
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                z();
                return this;
            }

            public Builder setNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.name_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5551addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public User m5553build() throws v2 {
                User userM5555buildPartial = m5555buildPartial();
                if (userM5555buildPartial.isInitialized()) {
                    return userM5555buildPartial;
                }
                throw com.google.protobuf.a.a.k(userM5555buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public User m5555buildPartial() {
                User user = new User(this);
                user.id_ = this.id_;
                user.name_ = this.name_;
                y();
                return user;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5561clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public User mo5545getDefaultInstanceForType() {
                return User.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5581setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5583setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5585setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5564clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5579mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5559clear() {
                super.clear();
                this.id_ = 0;
                this.name_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5570clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5574mergeFrom(h1 h1Var) {
                if (h1Var instanceof User) {
                    return mergeFrom((User) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(User user) {
                if (user == User.getDefaultInstance()) {
                    return this;
                }
                if (user.getId() != 0) {
                    setId(user.getId());
                }
                if (!user.getName().isEmpty()) {
                    this.name_ = user.name_;
                    z();
                }
                m5579mergeUnknownFields(user.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5576mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.id_ = kVar.M();
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.name_ = kVar.K();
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

        private User(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(User user) {
            return DEFAULT_INSTANCE.m5549toBuilder().mergeFrom(user);
        }

        public static User parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (User) PARSER.l(byteBuffer, zVar);
        }

        public static User parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static User parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (User) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UserOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public User mo5545getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5547newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5549toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private User() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
        }

        public static User parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (User) PARSER.b(jVar, zVar);
        }

        public static User parseFrom(byte[] bArr) throws n0 {
            return (User) PARSER.a(bArr);
        }

        public static User parseFrom(byte[] bArr, z zVar) throws n0 {
            return (User) PARSER.m(bArr, zVar);
        }

        public static User parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static User parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static User parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static User parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface UserOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5545getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5545getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        int getId();

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Users extends k0 implements UsersOrBuilder {
        private static final Users DEFAULT_INSTANCE = new Users();
        private static final y1<Users> PARSER = new a();
        public static final int USERS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<User> users_;

        class a extends com.google.protobuf.c<Users> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Users j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Users.newBuilder();
                try {
                    builderNewBuilder.m5618mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5597buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5597buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5597buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5597buildPartial());
                }
            }
        }

        public static Users getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5591toBuilder();
        }

        public static Users parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Users parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Users) PARSER.i(byteBuffer);
        }

        public static y1<Users> parser() {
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
            if (!(obj instanceof Users)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Users users = (Users) obj;
            return getUsersList().equals(users.getUsersList()) && getUnknownFields().equals(users.getUnknownFields());
        }

        public y1<Users> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.users_.size(); i2++) {
                iG += m.G(1, this.users_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        public User getUsers(int i) {
            return this.users_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        public int getUsersCount() {
            return this.users_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        public List<User> getUsersList() {
            return this.users_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        public UserOrBuilder getUsersOrBuilder(int i) {
            return this.users_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        public List<? extends UserOrBuilder> getUsersOrBuilderList() {
            return this.users_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getUsersCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getUsersList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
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
            return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_fieldAccessorTable.d(Users.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            for (int i = 0; i < this.users_.size(); i++) {
                mVar.J0(1, this.users_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Users();
        }

        public static final class Builder extends k0.b<Builder> implements UsersOrBuilder {
            private int bitField0_;
            private g2<User, User.Builder, UserOrBuilder> usersBuilder_;
            private List<User> users_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.users_ = new ArrayList(this.users_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<User, User.Builder, UserOrBuilder> E() {
                if (this.usersBuilder_ == null) {
                    this.usersBuilder_ = new g2<>(this.users_, (this.bitField0_ & 1) != 0, p(), w());
                    this.users_ = null;
                }
                return this.usersBuilder_;
            }

            public static final q.b getDescriptor() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_descriptor;
            }

            public Builder addAllUsers(Iterable<? extends User> iterable) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.users_);
                z();
                return this;
            }

            public Builder addUsers(User user) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var != null) {
                    g2Var.f(user);
                    return this;
                }
                user.getClass();
                C();
                this.users_.add(user);
                z();
                return this;
            }

            public User.Builder addUsersBuilder() {
                return E().d(User.getDefaultInstance());
            }

            public Builder clearUsers() {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.users_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public q.b getDescriptorForType() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public User getUsers(int i) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                return g2Var == null ? this.users_.get(i) : g2Var.o(i);
            }

            public User.Builder getUsersBuilder(int i) {
                return E().l(i);
            }

            public List<User.Builder> getUsersBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public int getUsersCount() {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                return g2Var == null ? this.users_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public List<User> getUsersList() {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.users_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public UserOrBuilder getUsersOrBuilder(int i) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                return g2Var == null ? this.users_.get(i) : (UserOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public List<? extends UserOrBuilder> getUsersOrBuilderList() {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.users_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return System.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_fieldAccessorTable.d(Users.class, Builder.class);
            }

            public Builder removeUsers(int i) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.users_.remove(i);
                z();
                return this;
            }

            public Builder setUsers(int i, User user) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, user);
                    return this;
                }
                user.getClass();
                C();
                this.users_.set(i, user);
                z();
                return this;
            }

            private Builder() {
                this.users_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5593addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Users m5595build() throws v2 {
                Users usersM5597buildPartial = m5597buildPartial();
                if (usersM5597buildPartial.isInitialized()) {
                    return usersM5597buildPartial;
                }
                throw com.google.protobuf.a.a.k(usersM5597buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Users m5597buildPartial() {
                Users users = new Users(this);
                int i = this.bitField0_;
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.users_ = Collections.unmodifiableList(this.users_);
                        this.bitField0_ &= -2;
                    }
                    users.users_ = this.users_;
                } else {
                    users.users_ = g2Var.g();
                }
                y();
                return users;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5603clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Users mo5587getDefaultInstanceForType() {
                return Users.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5623setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5625setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5627setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public User.Builder addUsersBuilder(int i) {
                return E().c(i, User.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5606clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5621mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.users_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5601clear() {
                super.clear();
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var == null) {
                    this.users_ = Collections.EMPTY_LIST;
                } else {
                    this.users_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addUsers(int i, User user) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var == null) {
                    user.getClass();
                    C();
                    this.users_.add(i, user);
                    z();
                    return this;
                }
                g2Var.e(i, user);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5612clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5616mergeFrom(h1 h1Var) {
                if (h1Var instanceof Users) {
                    return mergeFrom((Users) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setUsers(int i, User.Builder builder) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var == null) {
                    C();
                    this.users_.set(i, builder.m5553build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m5553build());
                return this;
            }

            public Builder mergeFrom(Users users) {
                if (users == Users.getDefaultInstance()) {
                    return this;
                }
                if (this.usersBuilder_ == null) {
                    if (!users.users_.isEmpty()) {
                        if (this.users_.isEmpty()) {
                            this.users_ = users.users_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.users_.addAll(users.users_);
                        }
                        z();
                    }
                } else if (!users.users_.isEmpty()) {
                    if (this.usersBuilder_.u()) {
                        this.usersBuilder_.i();
                        this.usersBuilder_ = null;
                        this.users_ = users.users_;
                        this.bitField0_ &= -2;
                        this.usersBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.usersBuilder_.b(users.users_);
                    }
                }
                m5621mergeUnknownFields(users.getUnknownFields());
                z();
                return this;
            }

            public Builder addUsers(User.Builder builder) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var == null) {
                    C();
                    this.users_.add(builder.m5553build());
                    z();
                    return this;
                }
                g2Var.f(builder.m5553build());
                return this;
            }

            public Builder addUsers(int i, User.Builder builder) {
                g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                if (g2Var == null) {
                    C();
                    this.users_.add(i, builder.m5553build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m5553build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5618mergeFrom(k kVar, z zVar) throws IOException {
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
                                    User userB = kVar.B(User.parser(), zVar);
                                    g2<User, User.Builder, UserOrBuilder> g2Var = this.usersBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.users_.add(userB);
                                    } else {
                                        g2Var.f(userB);
                                    }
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

        private Users(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Users users) {
            return DEFAULT_INSTANCE.m5591toBuilder().mergeFrom(users);
        }

        public static Users parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Users) PARSER.l(byteBuffer, zVar);
        }

        public static Users parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Users parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Users) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.System.UsersOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Users mo5587getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5589newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5591toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Users() {
            this.memoizedIsInitialized = (byte) -1;
            this.users_ = Collections.EMPTY_LIST;
        }

        public static Users parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Users) PARSER.b(jVar, zVar);
        }

        public static Users parseFrom(byte[] bArr) throws n0 {
            return (Users) PARSER.a(bArr);
        }

        public static Users parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Users) PARSER.m(bArr, zVar);
        }

        public static Users parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Users parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Users parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Users parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface UsersOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5587getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5587getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        User getUsers(int i);

        int getUsersCount();

        List<User> getUsersList();

        UserOrBuilder getUsersOrBuilder(int i);

        List<? extends UserOrBuilder> getUsersOrBuilderList();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_User_fieldAccessorTable = new k0.g(bVar, new String[]{"Id", "Name"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Users_fieldAccessorTable = new k0.g(bVar2, new String[]{"Users"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetConnection_fieldAccessorTable = new k0.g(bVar3, new String[]{"Timeout", "ForceDisconnect"});
        q.b bVar4 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeSettings_fieldAccessorTable = new k0.g(bVar4, new String[]{"TimestampHi", "TimestampLo"});
        q.b bVar5 = (q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_KeepAlive_fieldAccessorTable = new k0.g(bVar5, new String[0]);
        q.b bVar6 = (q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RemoveDevice_fieldAccessorTable = new k0.g(bVar6, new String[0]);
        q.b bVar7 = (q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetUsers_fieldAccessorTable = new k0.g(bVar7, new String[0]);
        q.b bVar8 = (q.b) getDescriptor().j().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_descriptor = bVar8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCurrentUser_fieldAccessorTable = new k0.g(bVar8, new String[0]);
        q.b bVar9 = (q.b) getDescriptor().j().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_descriptor = bVar9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchCurrentUser_fieldAccessorTable = new k0.g(bVar9, new String[]{"UserId"});
        q.b bVar10 = (q.b) getDescriptor().j().get(9);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_descriptor = bVar10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locale_fieldAccessorTable = new k0.g(bVar10, new String[]{"Name"});
        q.b bVar11 = (q.b) getDescriptor().j().get(10);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_descriptor = bVar11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Locales_fieldAccessorTable = new k0.g(bVar11, new String[]{"SupportedLocales", "CurrentLocale"});
        q.b bVar12 = (q.b) getDescriptor().j().get(11);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_descriptor = bVar12;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetLocales_fieldAccessorTable = new k0.g(bVar12, new String[0]);
        q.b bVar13 = (q.b) getDescriptor().j().get(12);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_descriptor = bVar13;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetLocale_fieldAccessorTable = new k0.g(bVar13, new String[]{"Locale"});
        q.b bVar14 = (q.b) getDescriptor().j().get(13);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_descriptor = bVar14;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_LaunchApp_fieldAccessorTable = new k0.g(bVar14, new String[]{"AppId"});
    }

    private System() {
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
