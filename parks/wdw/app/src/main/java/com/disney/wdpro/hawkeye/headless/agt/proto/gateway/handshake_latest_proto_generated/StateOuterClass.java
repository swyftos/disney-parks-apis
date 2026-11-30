package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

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
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public final class StateOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000bstate.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"G\n\u0005State\u0012\u000f\n\u0007feature\u0018\u0001 \u0001(\r\u0012\u0011\n\u0007boolean\u0018\u0002 \u0001(\bH\u0000\u0012\u0011\n\u0007integer\u0018\u0003 \u0001(\rH\u0000B\u0007\n\u0005value\"\u001b\n\bGetState\u0012\u000f\n\u0007feature\u0018\u0001 \u0001(\r\"v\n\bSetState\u0012j\n\u0005state\u0018\u0001 \u0001(\u000b2[.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.State\"~\n\u0010SynchronizeState\u0012j\n\u0005state\u0018\u0001 \u0001(\u000b2[.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Stateb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_fieldAccessorTable;

    public static final class GetState extends k0 implements GetStateOrBuilder {
        public static final int FEATURE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int feature_;
        private byte memoizedIsInitialized;
        private static final GetState DEFAULT_INSTANCE = new GetState();
        private static final y1<GetState> PARSER = new a();

        class a extends com.google.protobuf.c<GetState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetState j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetState.newBuilder();
                try {
                    builderNewBuilder.m5415mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5394buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5394buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5394buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5394buildPartial());
                }
            }
        }

        public static GetState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5388toBuilder();
        }

        public static GetState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static GetState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetState) PARSER.i(byteBuffer);
        }

        public static y1<GetState> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GetState)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            GetState getState = (GetState) obj;
            return getFeature() == getState.getFeature() && getUnknownFields().equals(getState.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
        public int getFeature() {
            return this.feature_;
        }

        public y1<GetState> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.feature_;
            int iX = (i2 != 0 ? m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFeature()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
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
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_fieldAccessorTable.d(GetState.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.feature_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new GetState();
        }

        public static final class Builder extends k0.b<Builder> implements GetStateOrBuilder {
            private int feature_;

            public static final q.b getDescriptor() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_descriptor;
            }

            public Builder clearFeature() {
                this.feature_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
            public q.b getDescriptorForType() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
            public int getFeature() {
                return this.feature_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_fieldAccessorTable.d(GetState.class, Builder.class);
            }

            public Builder setFeature(int i) {
                this.feature_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5390addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetState m5392build() throws v2 {
                GetState getStateM5394buildPartial = m5394buildPartial();
                if (getStateM5394buildPartial.isInitialized()) {
                    return getStateM5394buildPartial;
                }
                throw com.google.protobuf.a.a.k(getStateM5394buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetState m5394buildPartial() {
                GetState getState = new GetState(this);
                getState.feature_ = this.feature_;
                y();
                return getState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5400clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetState mo5384getDefaultInstanceForType() {
                return GetState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5420setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5422setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5424setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5403clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5418mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5398clear() {
                super.clear();
                this.feature_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5409clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5413mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetState) {
                    return mergeFrom((GetState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetState getState) {
                if (getState == GetState.getDefaultInstance()) {
                    return this;
                }
                if (getState.getFeature() != 0) {
                    setFeature(getState.getFeature());
                }
                m5418mergeUnknownFields(getState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5415mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.feature_ = kVar.M();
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

        private GetState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetState getState) {
            return DEFAULT_INSTANCE.m5388toBuilder().mergeFrom(getState);
        }

        public static GetState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetState) PARSER.l(byteBuffer, zVar);
        }

        public static GetState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static GetState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.GetStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetState mo5384getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5386newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5388toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetState() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetState) PARSER.b(jVar, zVar);
        }

        public static GetState parseFrom(byte[] bArr) throws n0 {
            return (GetState) PARSER.a(bArr);
        }

        public static GetState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetState) PARSER.m(bArr, zVar);
        }

        public static GetState parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static GetState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static GetState parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static GetState parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface GetStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5384getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5384getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getFeature();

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

    public static final class SetState extends k0 implements SetStateOrBuilder {
        private static final SetState DEFAULT_INSTANCE = new SetState();
        private static final y1<SetState> PARSER = new a();
        public static final int STATE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private State state_;

        class a extends com.google.protobuf.c<SetState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetState j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetState.newBuilder();
                try {
                    builderNewBuilder.m5457mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5436buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5436buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5436buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5436buildPartial());
                }
            }
        }

        public static SetState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5430toBuilder();
        }

        public static SetState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SetState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetState) PARSER.i(byteBuffer);
        }

        public static y1<SetState> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetState)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetState setState = (SetState) obj;
            if (hasState() != setState.hasState()) {
                return false;
            }
            return (!hasState() || getState().equals(setState.getState())) && getUnknownFields().equals(setState.getUnknownFields());
        }

        public y1<SetState> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.state_ != null ? m.G(1, getState()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
        public State getState() {
            State state = this.state_;
            return state == null ? State.getDefaultInstance() : state;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
        public StateOrBuilder getStateOrBuilder() {
            return getState();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
        public boolean hasState() {
            return this.state_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasState()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getState().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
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
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_fieldAccessorTable.d(SetState.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.state_ != null) {
                mVar.J0(1, getState());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SetState();
        }

        public static final class Builder extends k0.b<Builder> implements SetStateOrBuilder {
            private l2<State, State.Builder, StateOrBuilder> stateBuilder_;
            private State state_;

            private l2<State, State.Builder, StateOrBuilder> C() {
                if (this.stateBuilder_ == null) {
                    this.stateBuilder_ = new l2<>(getState(), p(), w());
                    this.state_ = null;
                }
                return this.stateBuilder_;
            }

            public static final q.b getDescriptor() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_descriptor;
            }

            public Builder clearState() {
                if (this.stateBuilder_ == null) {
                    this.state_ = null;
                    z();
                    return this;
                }
                this.state_ = null;
                this.stateBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
            public q.b getDescriptorForType() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
            public State getState() {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                State state = this.state_;
                return state == null ? State.getDefaultInstance() : state;
            }

            public State.Builder getStateBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
            public StateOrBuilder getStateOrBuilder() {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    return (StateOrBuilder) l2Var.g();
                }
                State state = this.state_;
                return state == null ? State.getDefaultInstance() : state;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
            public boolean hasState() {
                return (this.stateBuilder_ == null && this.state_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeState(State state) {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    l2Var.h(state);
                    return this;
                }
                State state2 = this.state_;
                if (state2 != null) {
                    this.state_ = State.newBuilder(state2).mergeFrom(state).m5478buildPartial();
                } else {
                    this.state_ = state;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_fieldAccessorTable.d(SetState.class, Builder.class);
            }

            public Builder setState(State state) {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    l2Var.j(state);
                    return this;
                }
                state.getClass();
                this.state_ = state;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5432addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetState m5434build() throws v2 {
                SetState setStateM5436buildPartial = m5436buildPartial();
                if (setStateM5436buildPartial.isInitialized()) {
                    return setStateM5436buildPartial;
                }
                throw com.google.protobuf.a.a.k(setStateM5436buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetState m5436buildPartial() {
                SetState setState = new SetState(this);
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    setState.state_ = this.state_;
                } else {
                    setState.state_ = l2Var.b();
                }
                y();
                return setState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5442clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetState mo5426getDefaultInstanceForType() {
                return SetState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5462setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5464setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5466setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5445clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5460mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5440clear() {
                super.clear();
                if (this.stateBuilder_ == null) {
                    this.state_ = null;
                    return this;
                }
                this.state_ = null;
                this.stateBuilder_ = null;
                return this;
            }

            public Builder setState(State.Builder builder) {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    this.state_ = builder.m5476build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5476build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5451clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5455mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetState) {
                    return mergeFrom((SetState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetState setState) {
                if (setState == SetState.getDefaultInstance()) {
                    return this;
                }
                if (setState.hasState()) {
                    mergeState(setState.getState());
                }
                m5460mergeUnknownFields(setState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5457mergeFrom(k kVar, z zVar) throws IOException {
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

        private SetState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetState setState) {
            return DEFAULT_INSTANCE.m5430toBuilder().mergeFrom(setState);
        }

        public static SetState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetState) PARSER.l(byteBuffer, zVar);
        }

        public static SetState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SetState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SetStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetState mo5426getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5428newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5430toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetState() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetState) PARSER.b(jVar, zVar);
        }

        public static SetState parseFrom(byte[] bArr) throws n0 {
            return (SetState) PARSER.a(bArr);
        }

        public static SetState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetState) PARSER.m(bArr, zVar);
        }

        public static SetState parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SetState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SetState parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SetState parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SetStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5426getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5426getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        State getState();

        StateOrBuilder getStateOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasState();

        /* synthetic */ boolean isInitialized();
    }

    public static final class State extends k0 implements StateOrBuilder {
        public static final int BOOLEAN_FIELD_NUMBER = 2;
        public static final int FEATURE_FIELD_NUMBER = 1;
        public static final int INTEGER_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int feature_;
        private byte memoizedIsInitialized;
        private int valueCase_;
        private Object value_;
        private static final State DEFAULT_INSTANCE = new State();
        private static final y1<State> PARSER = new a();

        public enum ValueCase implements m0.c {
            BOOLEAN(2),
            INTEGER(3),
            VALUE_NOT_SET(0);

            private final int value;

            ValueCase(int i) {
                this.value = i;
            }

            public static ValueCase forNumber(int i) {
                if (i == 0) {
                    return VALUE_NOT_SET;
                }
                if (i == 2) {
                    return BOOLEAN;
                }
                if (i != 3) {
                    return null;
                }
                return INTEGER;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ValueCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<State> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public State j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = State.newBuilder();
                try {
                    builderNewBuilder.m5499mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5478buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5478buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5478buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5478buildPartial());
                }
            }
        }

        public static State getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5472toBuilder();
        }

        public static State parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static State parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (State) PARSER.i(byteBuffer);
        }

        public static y1<State> parser() {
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
            if (!(obj instanceof State)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            State state = (State) obj;
            if (getFeature() != state.getFeature() || !getValueCase().equals(state.getValueCase())) {
                return false;
            }
            int i = this.valueCase_;
            if (i != 2) {
                if (i == 3 && getInteger() != state.getInteger()) {
                    return false;
                }
            } else if (getBoolean() != state.getBoolean()) {
                return false;
            }
            return getUnknownFields().equals(state.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public boolean getBoolean() {
            if (this.valueCase_ == 2) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public int getFeature() {
            return this.feature_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public int getInteger() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        public y1<State> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.feature_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            if (this.valueCase_ == 2) {
                iX += m.e(2, ((Boolean) this.value_).booleanValue());
            }
            if (this.valueCase_ == 3) {
                iX += m.X(3, ((Integer) this.value_).intValue());
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public ValueCase getValueCase() {
            return ValueCase.forNumber(this.valueCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public boolean hasBoolean() {
            return this.valueCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        public boolean hasInteger() {
            return this.valueCase_ == 3;
        }

        public int hashCode() {
            int i;
            int iC;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFeature();
            int i3 = this.valueCase_;
            if (i3 != 2) {
                if (i3 == 3) {
                    i = ((iHashCode * 37) + 3) * 53;
                    iC = getInteger();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }
            i = ((iHashCode * 37) + 2) * 53;
            iC = m0.c(getBoolean());
            iHashCode = i + iC;
            int iHashCode3 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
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
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_fieldAccessorTable.d(State.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.feature_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            if (this.valueCase_ == 2) {
                mVar.l0(2, ((Boolean) this.value_).booleanValue());
            }
            if (this.valueCase_ == 3) {
                mVar.Z0(3, ((Integer) this.value_).intValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new State();
        }

        public static final class Builder extends k0.b<Builder> implements StateOrBuilder {
            private int feature_;
            private int valueCase_;
            private Object value_;

            public static final q.b getDescriptor() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_descriptor;
            }

            public Builder clearBoolean() {
                if (this.valueCase_ == 2) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearFeature() {
                this.feature_ = 0;
                z();
                return this;
            }

            public Builder clearInteger() {
                if (this.valueCase_ == 3) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearValue() {
                this.valueCase_ = 0;
                this.value_ = null;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public boolean getBoolean() {
                if (this.valueCase_ == 2) {
                    return ((Boolean) this.value_).booleanValue();
                }
                return false;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public q.b getDescriptorForType() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public int getFeature() {
                return this.feature_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public int getInteger() {
                if (this.valueCase_ == 3) {
                    return ((Integer) this.value_).intValue();
                }
                return 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public ValueCase getValueCase() {
                return ValueCase.forNumber(this.valueCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public boolean hasBoolean() {
                return this.valueCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public boolean hasInteger() {
                return this.valueCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_fieldAccessorTable.d(State.class, Builder.class);
            }

            public Builder setBoolean(boolean z) {
                this.valueCase_ = 2;
                this.value_ = Boolean.valueOf(z);
                z();
                return this;
            }

            public Builder setFeature(int i) {
                this.feature_ = i;
                z();
                return this;
            }

            public Builder setInteger(int i) {
                this.valueCase_ = 3;
                this.value_ = Integer.valueOf(i);
                z();
                return this;
            }

            private Builder() {
                this.valueCase_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5474addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public State m5476build() throws v2 {
                State stateM5478buildPartial = m5478buildPartial();
                if (stateM5478buildPartial.isInitialized()) {
                    return stateM5478buildPartial;
                }
                throw com.google.protobuf.a.a.k(stateM5478buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public State m5478buildPartial() {
                State state = new State(this);
                state.feature_ = this.feature_;
                if (this.valueCase_ == 2) {
                    state.value_ = this.value_;
                }
                if (this.valueCase_ == 3) {
                    state.value_ = this.value_;
                }
                state.valueCase_ = this.valueCase_;
                y();
                return state;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5484clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public State mo5468getDefaultInstanceForType() {
                return State.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5504setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5506setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5508setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5487clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5502mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.valueCase_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5482clear() {
                super.clear();
                this.feature_ = 0;
                this.valueCase_ = 0;
                this.value_ = null;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5493clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5497mergeFrom(h1 h1Var) {
                if (h1Var instanceof State) {
                    return mergeFrom((State) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(State state) {
                if (state == State.getDefaultInstance()) {
                    return this;
                }
                if (state.getFeature() != 0) {
                    setFeature(state.getFeature());
                }
                int i = a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$StateOuterClass$State$ValueCase[state.getValueCase().ordinal()];
                if (i == 1) {
                    setBoolean(state.getBoolean());
                } else if (i == 2) {
                    setInteger(state.getInteger());
                }
                m5502mergeUnknownFields(state.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5499mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.feature_ = kVar.M();
                                } else if (iL == 16) {
                                    this.value_ = Boolean.valueOf(kVar.r());
                                    this.valueCase_ = 2;
                                } else if (iL != 24) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.value_ = Integer.valueOf(kVar.M());
                                    this.valueCase_ = 3;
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

        private State(k0.b<?> bVar) {
            super(bVar);
            this.valueCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(State state) {
            return DEFAULT_INSTANCE.m5472toBuilder().mergeFrom(state);
        }

        public static State parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (State) PARSER.l(byteBuffer, zVar);
        }

        public static State parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static State parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (State) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.StateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public State mo5468getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5470newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5472toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static State parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (State) PARSER.b(jVar, zVar);
        }

        private State() {
            this.valueCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static State parseFrom(byte[] bArr) throws n0 {
            return (State) PARSER.a(bArr);
        }

        public static State parseFrom(byte[] bArr, z zVar) throws n0 {
            return (State) PARSER.m(bArr, zVar);
        }

        public static State parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static State parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static State parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static State parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface StateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        boolean getBoolean();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5468getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5468getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getFeature();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        int getInteger();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        State.ValueCase getValueCase();

        boolean hasBoolean();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasInteger();

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SynchronizeState extends k0 implements SynchronizeStateOrBuilder {
        private static final SynchronizeState DEFAULT_INSTANCE = new SynchronizeState();
        private static final y1<SynchronizeState> PARSER = new a();
        public static final int STATE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private State state_;

        class a extends com.google.protobuf.c<SynchronizeState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SynchronizeState j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SynchronizeState.newBuilder();
                try {
                    builderNewBuilder.m5541mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5520buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5520buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5520buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5520buildPartial());
                }
            }
        }

        public static SynchronizeState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5514toBuilder();
        }

        public static SynchronizeState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SynchronizeState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SynchronizeState) PARSER.i(byteBuffer);
        }

        public static y1<SynchronizeState> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SynchronizeState)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SynchronizeState synchronizeState = (SynchronizeState) obj;
            if (hasState() != synchronizeState.hasState()) {
                return false;
            }
            return (!hasState() || getState().equals(synchronizeState.getState())) && getUnknownFields().equals(synchronizeState.getUnknownFields());
        }

        public y1<SynchronizeState> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.state_ != null ? m.G(1, getState()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
        public State getState() {
            State state = this.state_;
            return state == null ? State.getDefaultInstance() : state;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
        public StateOrBuilder getStateOrBuilder() {
            return getState();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
        public boolean hasState() {
            return this.state_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasState()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getState().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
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
            return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_fieldAccessorTable.d(SynchronizeState.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.state_ != null) {
                mVar.J0(1, getState());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SynchronizeState();
        }

        public static final class Builder extends k0.b<Builder> implements SynchronizeStateOrBuilder {
            private l2<State, State.Builder, StateOrBuilder> stateBuilder_;
            private State state_;

            private l2<State, State.Builder, StateOrBuilder> C() {
                if (this.stateBuilder_ == null) {
                    this.stateBuilder_ = new l2<>(getState(), p(), w());
                    this.state_ = null;
                }
                return this.stateBuilder_;
            }

            public static final q.b getDescriptor() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_descriptor;
            }

            public Builder clearState() {
                if (this.stateBuilder_ == null) {
                    this.state_ = null;
                    z();
                    return this;
                }
                this.state_ = null;
                this.stateBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
            public q.b getDescriptorForType() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
            public State getState() {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                State state = this.state_;
                return state == null ? State.getDefaultInstance() : state;
            }

            public State.Builder getStateBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
            public StateOrBuilder getStateOrBuilder() {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    return (StateOrBuilder) l2Var.g();
                }
                State state = this.state_;
                return state == null ? State.getDefaultInstance() : state;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
            public boolean hasState() {
                return (this.stateBuilder_ == null && this.state_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeState(State state) {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    l2Var.h(state);
                    return this;
                }
                State state2 = this.state_;
                if (state2 != null) {
                    this.state_ = State.newBuilder(state2).mergeFrom(state).m5478buildPartial();
                } else {
                    this.state_ = state;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return StateOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_fieldAccessorTable.d(SynchronizeState.class, Builder.class);
            }

            public Builder setState(State state) {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var != null) {
                    l2Var.j(state);
                    return this;
                }
                state.getClass();
                this.state_ = state;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5516addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SynchronizeState m5518build() throws v2 {
                SynchronizeState synchronizeStateM5520buildPartial = m5520buildPartial();
                if (synchronizeStateM5520buildPartial.isInitialized()) {
                    return synchronizeStateM5520buildPartial;
                }
                throw com.google.protobuf.a.a.k(synchronizeStateM5520buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SynchronizeState m5520buildPartial() {
                SynchronizeState synchronizeState = new SynchronizeState(this);
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    synchronizeState.state_ = this.state_;
                } else {
                    synchronizeState.state_ = l2Var.b();
                }
                y();
                return synchronizeState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5526clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SynchronizeState mo5510getDefaultInstanceForType() {
                return SynchronizeState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5546setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5548setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5550setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5529clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5544mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5524clear() {
                super.clear();
                if (this.stateBuilder_ == null) {
                    this.state_ = null;
                    return this;
                }
                this.state_ = null;
                this.stateBuilder_ = null;
                return this;
            }

            public Builder setState(State.Builder builder) {
                l2<State, State.Builder, StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    this.state_ = builder.m5476build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5476build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5535clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5539mergeFrom(h1 h1Var) {
                if (h1Var instanceof SynchronizeState) {
                    return mergeFrom((SynchronizeState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SynchronizeState synchronizeState) {
                if (synchronizeState == SynchronizeState.getDefaultInstance()) {
                    return this;
                }
                if (synchronizeState.hasState()) {
                    mergeState(synchronizeState.getState());
                }
                m5544mergeUnknownFields(synchronizeState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5541mergeFrom(k kVar, z zVar) throws IOException {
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

        private SynchronizeState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SynchronizeState synchronizeState) {
            return DEFAULT_INSTANCE.m5514toBuilder().mergeFrom(synchronizeState);
        }

        public static SynchronizeState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SynchronizeState) PARSER.l(byteBuffer, zVar);
        }

        public static SynchronizeState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SynchronizeState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SynchronizeState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateOuterClass.SynchronizeStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SynchronizeState mo5510getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5512newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5514toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SynchronizeState() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SynchronizeState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SynchronizeState) PARSER.b(jVar, zVar);
        }

        public static SynchronizeState parseFrom(byte[] bArr) throws n0 {
            return (SynchronizeState) PARSER.a(bArr);
        }

        public static SynchronizeState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SynchronizeState) PARSER.m(bArr, zVar);
        }

        public static SynchronizeState parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SynchronizeState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SynchronizeState parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SynchronizeState parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SynchronizeStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5510getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5510getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        State getState();

        StateOrBuilder getStateOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasState();

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$StateOuterClass$State$ValueCase;

        static {
            int[] iArr = new int[State.ValueCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$StateOuterClass$State$ValueCase = iArr;
            try {
                iArr[State.ValueCase.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$StateOuterClass$State$ValueCase[State.ValueCase.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$StateOuterClass$State$ValueCase[State.ValueCase.VALUE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_State_fieldAccessorTable = new k0.g(bVar, new String[]{"Feature", "Boolean", "Integer", "Value"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetState_fieldAccessorTable = new k0.g(bVar2, new String[]{"Feature"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SetState_fieldAccessorTable = new k0.g(bVar3, new String[]{com.disney.wdpro.async_messaging.salesforce.b.KEY_STATE});
        q.b bVar4 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SynchronizeState_fieldAccessorTable = new k0.g(bVar4, new String[]{com.disney.wdpro.async_messaging.salesforce.b.KEY_STATE});
    }

    private StateOuterClass() {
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
