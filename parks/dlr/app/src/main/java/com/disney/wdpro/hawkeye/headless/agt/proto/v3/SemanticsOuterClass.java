package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.g2;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class SemanticsOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000fSemantics.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\fNumber.proto\"\u0087\b\n\tSemantics\u0012`\n\u000eactionMappings\u0018\u0001 \u0003(\u000b2H.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.ActionMappings\u0012^\n\rstateMappings\u0018\u0002 \u0003(\u000b2G.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.StateMappings\u001aæ\u0002\n\u000eActionMappings\u0012e\n\u0007actions\u0018\u0001 \u0003(\u000e2T.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.ActionMappings.ActionsEnum\u0012g\n\tdirective\u0018\u0002 \u0001(\u000b2R.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.ActionMappings.DirectiveH\u0000\u001a*\n\tDirective\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007payload\u0018\u0002 \u0001(\f\"P\n\u000bActionsEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\b\n\u0004OPEN\u0010\u0001\u0012\t\n\u0005CLOSE\u0010\u0002\u0012\t\n\u0005RAISE\u0010\u0003\u0012\t\n\u0005LOWER\u0010\u0004B\u0006\n\u0004Type\u001aÎ\u0003\n\rStateMappings\u0012b\n\u0006states\u0018\u0001 \u0003(\u000e2R.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.StateMappings.StatesEnum\u0012\u000f\n\u0005value\u0018\u0002 \u0001(\fH\u0000\u0012^\n\u0005range\u0018\u0003 \u0001(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.StateMappings.RangeH\u0000\u001a£\u0001\n\u0005Range\u0012L\n\fminimumValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012L\n\fmaximumValue\u0018\u0002 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\":\n\nStatesEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\b\n\u0004OPEN\u0010\u0001\u0012\n\n\u0006CLOSED\u0010\u0002B\u0006\n\u0004Typeb\u0006proto3"}, new q.h[]{NumberOuterClass.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable;

    public static final class Semantics extends k0 implements SemanticsOrBuilder {
        public static final int ACTIONMAPPINGS_FIELD_NUMBER = 1;
        private static final Semantics DEFAULT_INSTANCE = new Semantics();
        private static final y1<Semantics> PARSER = new a();
        public static final int STATEMAPPINGS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private List<ActionMappings> actionMappings_;
        private byte memoizedIsInitialized;
        private List<StateMappings> stateMappings_;

        public static final class ActionMappings extends k0 implements ActionMappingsOrBuilder {
            public static final int ACTIONS_FIELD_NUMBER = 1;
            public static final int DIRECTIVE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private int actionsMemoizedSerializedSize;
            private List<Integer> actions_;
            private byte memoizedIsInitialized;
            private int typeCase_;
            private Object type_;
            private static final m0.h.a<Integer, ActionsEnum> actions_converter_ = new a();
            private static final ActionMappings DEFAULT_INSTANCE = new ActionMappings();
            private static final y1<ActionMappings> PARSER = new b();

            public enum ActionsEnum implements m0.c {
                INVALID_ENUM_VALUE(0),
                OPEN(1),
                CLOSE(2),
                RAISE(3),
                LOWER(4),
                UNRECOGNIZED(-1);

                public static final int CLOSE_VALUE = 2;
                public static final int INVALID_ENUM_VALUE_VALUE = 0;
                public static final int LOWER_VALUE = 4;
                public static final int OPEN_VALUE = 1;
                public static final int RAISE_VALUE = 3;
                private final int value;
                private static final m0.d<ActionsEnum> internalValueMap = new a();
                private static final ActionsEnum[] VALUES = values();

                class a implements m0.d<ActionsEnum> {
                    a() {
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public ActionsEnum findValueByNumber(int i) {
                        return ActionsEnum.forNumber(i);
                    }
                }

                ActionsEnum(int i) {
                    this.value = i;
                }

                public static ActionsEnum forNumber(int i) {
                    if (i == 0) {
                        return INVALID_ENUM_VALUE;
                    }
                    if (i == 1) {
                        return OPEN;
                    }
                    if (i == 2) {
                        return CLOSE;
                    }
                    if (i == 3) {
                        return RAISE;
                    }
                    if (i != 4) {
                        return null;
                    }
                    return LOWER;
                }

                public static final q.e getDescriptor() {
                    return (q.e) ActionMappings.getDescriptor().j().get(0);
                }

                public static m0.d<ActionsEnum> internalGetValueMap() {
                    return internalValueMap;
                }

                public final q.e getDescriptorForType() {
                    return getDescriptor();
                }

                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.value;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                public final q.f getValueDescriptor() {
                    if (this != UNRECOGNIZED) {
                        return (q.f) getDescriptor().j().get(ordinal());
                    }
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                }

                @Deprecated
                public static ActionsEnum valueOf(int i) {
                    return forNumber(i);
                }

                public static ActionsEnum valueOf(q.f fVar) {
                    if (fVar.g() == getDescriptor()) {
                        if (fVar.f() == -1) {
                            return UNRECOGNIZED;
                        }
                        return VALUES[fVar.f()];
                    }
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
            }

            public static final class Directive extends k0 implements DirectiveOrBuilder {
                public static final int NAME_FIELD_NUMBER = 1;
                public static final int PAYLOAD_FIELD_NUMBER = 2;
                private static final long serialVersionUID = 0;
                private byte memoizedIsInitialized;
                private volatile Object name_;
                private j payload_;
                private static final Directive DEFAULT_INSTANCE = new Directive();
                private static final y1<Directive> PARSER = new a();

                class a extends com.google.protobuf.c<Directive> {
                    a() {
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public Directive j(k kVar, z zVar) throws n0 {
                        Builder builderNewBuilder = Directive.newBuilder();
                        try {
                            builderNewBuilder.m9243mergeFrom(kVar, zVar);
                            return builderNewBuilder.m9222buildPartial();
                        } catch (IOException e) {
                            throw new n0(e).k(builderNewBuilder.m9222buildPartial());
                        } catch (n0 e2) {
                            throw e2.k(builderNewBuilder.m9222buildPartial());
                        } catch (v2 e3) {
                            throw e3.a().k(builderNewBuilder.m9222buildPartial());
                        }
                    }
                }

                public static Directive getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static final q.b getDescriptor() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m9216toBuilder();
                }

                public static Directive parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return k0.A(PARSER, inputStream);
                }

                public static Directive parseFrom(ByteBuffer byteBuffer) throws n0 {
                    return (Directive) PARSER.i(byteBuffer);
                }

                public static y1<Directive> parser() {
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
                    if (!(obj instanceof Directive)) {
                        return super/*com.google.protobuf.a*/.equals(obj);
                    }
                    Directive directive = (Directive) obj;
                    return getName().equals(directive.getName()) && getPayload().equals(directive.getPayload()) && getUnknownFields().equals(directive.getUnknownFields());
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public String getName() {
                    Object obj = this.name_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((j) obj).M();
                    this.name_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public j getNameBytes() {
                    Object obj = this.name_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarQ = j.q((String) obj);
                    this.name_ = jVarQ;
                    return jVarQ;
                }

                public y1<Directive> getParserForType() {
                    return PARSER;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public j getPayload() {
                    return this.payload_;
                }

                public int getSerializedSize() {
                    int i = ((com.google.protobuf.a) this).memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iL = !k0.v(this.name_) ? k0.l(1, this.name_) : 0;
                    if (!this.payload_.isEmpty()) {
                        iL += m.h(2, this.payload_);
                    }
                    int serializedSize = iL + getUnknownFields().getSerializedSize();
                    ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                    return serializedSize;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public final x2 getUnknownFields() {
                    return ((k0) this).unknownFields;
                }

                public int hashCode() {
                    int i = ((com.google.protobuf.b) this).memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getPayload().hashCode()) * 29) + getUnknownFields().hashCode();
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                    return iHashCode;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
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
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable.d(Directive.class, Builder.class);
                }

                public void writeTo(m mVar) throws IOException {
                    if (!k0.v(this.name_)) {
                        k0.J(mVar, 1, this.name_);
                    }
                    if (!this.payload_.isEmpty()) {
                        mVar.p0(2, this.payload_);
                    }
                    getUnknownFields().writeTo(mVar);
                }

                protected Object z(k0.h hVar) {
                    return new Directive();
                }

                public static final class Builder extends k0.b<Builder> implements DirectiveOrBuilder {
                    private Object name_;
                    private j payload_;

                    public static final q.b getDescriptor() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
                    }

                    public Builder clearName() {
                        this.name_ = Directive.getDefaultInstance().getName();
                        z();
                        return this;
                    }

                    public Builder clearPayload() {
                        this.payload_ = Directive.getDefaultInstance().getPayload();
                        z();
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public q.b getDescriptorForType() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public String getName() {
                        Object obj = this.name_;
                        if (obj instanceof String) {
                            return (String) obj;
                        }
                        String strM = ((j) obj).M();
                        this.name_ = strM;
                        return strM;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public j getNameBytes() {
                        Object obj = this.name_;
                        if (!(obj instanceof String)) {
                            return (j) obj;
                        }
                        j jVarQ = j.q((String) obj);
                        this.name_ = jVarQ;
                        return jVarQ;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public j getPayload() {
                        return this.payload_;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    protected k0.g r() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable.d(Directive.class, Builder.class);
                    }

                    public Builder setName(String str) {
                        str.getClass();
                        this.name_ = str;
                        z();
                        return this;
                    }

                    public Builder setNameBytes(j jVar) {
                        jVar.getClass();
                        com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                        this.name_ = jVar;
                        z();
                        return this;
                    }

                    public Builder setPayload(j jVar) {
                        jVar.getClass();
                        this.payload_ = jVar;
                        z();
                        return this;
                    }

                    private Builder() {
                        this.name_ = StringUtils.EMPTY;
                        this.payload_ = j.b;
                    }

                    /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9218addRepeatedField(q.g gVar, Object obj) {
                        return (Builder) super.addRepeatedField(gVar, obj);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Directive m9220build() throws v2 {
                        Directive directiveM9222buildPartial = m9222buildPartial();
                        if (directiveM9222buildPartial.isInitialized()) {
                            return directiveM9222buildPartial;
                        }
                        throw com.google.protobuf.a.a.k(directiveM9222buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Directive m9222buildPartial() {
                        Directive directive = new Directive(this);
                        directive.name_ = this.name_;
                        directive.payload_ = this.payload_;
                        y();
                        return directive;
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9228clearField(q.g gVar) {
                        return (Builder) super.clearField(gVar);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Directive mo9212getDefaultInstanceForType() {
                        return Directive.getDefaultInstance();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9248setField(q.g gVar, Object obj) {
                        return (Builder) super.setField(gVar, obj);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9250setRepeatedField(q.g gVar, int i, Object obj) {
                        return (Builder) super.setRepeatedField(gVar, i, obj);
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m9252setUnknownFields(x2 x2Var) {
                        return (Builder) super.setUnknownFields(x2Var);
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9231clearOneof(q.l lVar) {
                        return (Builder) super.clearOneof(lVar);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m9246mergeUnknownFields(x2 x2Var) {
                        return (Builder) super.mergeUnknownFields(x2Var);
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9226clear() {
                        super.clear();
                        this.name_ = StringUtils.EMPTY;
                        this.payload_ = j.b;
                        return this;
                    }

                    private Builder(k0.c cVar) {
                        super(cVar);
                        this.name_ = StringUtils.EMPTY;
                        this.payload_ = j.b;
                    }

                    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9237clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9241mergeFrom(h1 h1Var) {
                        if (h1Var instanceof Directive) {
                            return mergeFrom((Directive) h1Var);
                        }
                        super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                        return this;
                    }

                    public Builder mergeFrom(Directive directive) {
                        if (directive == Directive.getDefaultInstance()) {
                            return this;
                        }
                        if (!directive.getName().isEmpty()) {
                            this.name_ = directive.name_;
                            z();
                        }
                        if (directive.getPayload() != j.b) {
                            setPayload(directive.getPayload());
                        }
                        m9246mergeUnknownFields(directive.getUnknownFields());
                        z();
                        return this;
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9243mergeFrom(k kVar, z zVar) throws IOException {
                        zVar.getClass();
                        boolean z = false;
                        while (!z) {
                            try {
                                try {
                                    int iL = kVar.L();
                                    if (iL != 0) {
                                        if (iL == 10) {
                                            this.name_ = kVar.K();
                                        } else if (iL != 18) {
                                            if (!super.A(kVar, zVar, iL)) {
                                            }
                                        } else {
                                            this.payload_ = kVar.s();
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

                private Directive(k0.b<?> bVar) {
                    super(bVar);
                    this.memoizedIsInitialized = (byte) -1;
                }

                public static Builder newBuilder(Directive directive) {
                    return DEFAULT_INSTANCE.m9216toBuilder().mergeFrom(directive);
                }

                public static Directive parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return (Directive) PARSER.l(byteBuffer, zVar);
                }

                public static Directive parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.B(PARSER, inputStream, zVar);
                }

                public static Directive parseFrom(j jVar) throws n0 {
                    return (Directive) PARSER.c(jVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public Directive mo9212getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9214newBuilderForType() {
                    return newBuilder();
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9216toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                private Directive() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.name_ = StringUtils.EMPTY;
                    this.payload_ = j.b;
                }

                public static Directive parseFrom(j jVar, z zVar) throws n0 {
                    return (Directive) PARSER.b(jVar, zVar);
                }

                public static Directive parseFrom(byte[] bArr) throws n0 {
                    return (Directive) PARSER.a(bArr);
                }

                public static Directive parseFrom(byte[] bArr, z zVar) throws n0 {
                    return (Directive) PARSER.m(bArr, zVar);
                }

                public static Directive parseFrom(InputStream inputStream) throws IOException {
                    return k0.E(PARSER, inputStream);
                }

                public static Directive parseFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.F(PARSER, inputStream, zVar);
                }

                public static Directive parseFrom(k kVar) throws IOException {
                    return k0.C(PARSER, kVar);
                }

                public static Directive parseFrom(k kVar, z zVar) throws IOException {
                    return k0.D(PARSER, kVar, zVar);
                }
            }

            public interface DirectiveOrBuilder extends n1 {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ h1 mo9212getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* bridge */ /* synthetic */ default k1 mo9212getDefaultInstanceForType() {
                    return super.getDefaultInstanceForType();
                }

                /* synthetic */ q.b getDescriptorForType();

                /* synthetic */ Object getField(q.g gVar);

                /* synthetic */ String getInitializationErrorString();

                String getName();

                j getNameBytes();

                /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

                j getPayload();

                /* synthetic */ Object getRepeatedField(q.g gVar, int i);

                /* synthetic */ int getRepeatedFieldCount(q.g gVar);

                /* synthetic */ x2 getUnknownFields();

                /* synthetic */ boolean hasField(q.g gVar);

                /* synthetic */ boolean hasOneof(q.l lVar);

                /* synthetic */ boolean isInitialized();
            }

            public enum TypeCase implements m0.c {
                DIRECTIVE(2),
                TYPE_NOT_SET(0);

                private final int value;

                TypeCase(int i) {
                    this.value = i;
                }

                public static TypeCase forNumber(int i) {
                    if (i == 0) {
                        return TYPE_NOT_SET;
                    }
                    if (i != 2) {
                        return null;
                    }
                    return DIRECTIVE;
                }

                public int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static TypeCase valueOf(int i) {
                    return forNumber(i);
                }
            }

            class a implements m0.h.a<Integer, ActionsEnum> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ActionsEnum convert(Integer num) {
                    ActionsEnum actionsEnumValueOf = ActionsEnum.valueOf(num.intValue());
                    return actionsEnumValueOf == null ? ActionsEnum.UNRECOGNIZED : actionsEnumValueOf;
                }
            }

            class b extends com.google.protobuf.c<ActionMappings> {
                b() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public ActionMappings j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = ActionMappings.newBuilder();
                    try {
                        builderNewBuilder.m9201mergeFrom(kVar, zVar);
                        return builderNewBuilder.m9180buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m9180buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m9180buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m9180buildPartial());
                    }
                }
            }

            public static ActionMappings getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m9174toBuilder();
            }

            public static ActionMappings parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static ActionMappings parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (ActionMappings) PARSER.i(byteBuffer);
            }

            public static y1<ActionMappings> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ActionMappings)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                ActionMappings actionMappings = (ActionMappings) obj;
                if (this.actions_.equals(actionMappings.actions_) && getTypeCase().equals(actionMappings.getTypeCase())) {
                    return (this.typeCase_ != 2 || getDirective().equals(actionMappings.getDirective())) && getUnknownFields().equals(actionMappings.getUnknownFields());
                }
                return false;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public ActionsEnum getActions(int i) {
                return (ActionsEnum) actions_converter_.convert(this.actions_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public int getActionsCount() {
                return this.actions_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public List<ActionsEnum> getActionsList() {
                return new m0.h(this.actions_, actions_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public int getActionsValue(int i) {
                return this.actions_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public List<Integer> getActionsValueList() {
                return this.actions_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public Directive getDirective() {
                return this.typeCase_ == 2 ? (Directive) this.type_ : Directive.getDefaultInstance();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public DirectiveOrBuilder getDirectiveOrBuilder() {
                return this.typeCase_ == 2 ? (Directive) this.type_ : Directive.getDefaultInstance();
            }

            public y1<ActionMappings> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iM = 0;
                for (int i2 = 0; i2 < this.actions_.size(); i2++) {
                    iM += m.m(this.actions_.get(i2).intValue());
                }
                int iY = !getActionsList().isEmpty() ? iM + 1 + m.Y(iM) : iM;
                this.actionsMemoizedSerializedSize = iM;
                if (this.typeCase_ == 2) {
                    iY += m.G(2, (Directive) this.type_);
                }
                int serializedSize = iY + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public boolean hasDirective() {
                return this.typeCase_ == 2;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (getActionsCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + this.actions_.hashCode();
                }
                if (this.typeCase_ == 2) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getDirective().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            protected k0.g r() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable.d(ActionMappings.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                getSerializedSize();
                if (getActionsList().size() > 0) {
                    mVar.a1(10);
                    mVar.a1(this.actionsMemoizedSerializedSize);
                }
                for (int i = 0; i < this.actions_.size(); i++) {
                    mVar.u0(this.actions_.get(i).intValue());
                }
                if (this.typeCase_ == 2) {
                    mVar.J0(2, (Directive) this.type_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new ActionMappings();
            }

            public static final class Builder extends k0.b<Builder> implements ActionMappingsOrBuilder {
                private List<Integer> actions_;
                private int bitField0_;
                private l2<Directive, Directive.Builder, DirectiveOrBuilder> directiveBuilder_;
                private int typeCase_;
                private Object type_;

                private void C() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.actions_ = new ArrayList(this.actions_);
                        this.bitField0_ |= 1;
                    }
                }

                private l2<Directive, Directive.Builder, DirectiveOrBuilder> E() {
                    if (this.directiveBuilder_ == null) {
                        if (this.typeCase_ != 2) {
                            this.type_ = Directive.getDefaultInstance();
                        }
                        this.directiveBuilder_ = new l2<>((Directive) this.type_, p(), w());
                        this.type_ = null;
                    }
                    this.typeCase_ = 2;
                    z();
                    return this.directiveBuilder_;
                }

                public static final q.b getDescriptor() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
                }

                public Builder addActions(ActionsEnum actionsEnum) {
                    actionsEnum.getClass();
                    C();
                    this.actions_.add(Integer.valueOf(actionsEnum.getNumber()));
                    z();
                    return this;
                }

                public Builder addActionsValue(int i) {
                    C();
                    this.actions_.add(Integer.valueOf(i));
                    z();
                    return this;
                }

                public Builder addAllActions(Iterable<? extends ActionsEnum> iterable) {
                    C();
                    Iterator<? extends ActionsEnum> it = iterable.iterator();
                    while (it.hasNext()) {
                        this.actions_.add(Integer.valueOf(it.next().getNumber()));
                    }
                    z();
                    return this;
                }

                public Builder addAllActionsValue(Iterable<Integer> iterable) {
                    C();
                    for (Integer num : iterable) {
                        num.intValue();
                        this.actions_.add(num);
                    }
                    z();
                    return this;
                }

                public Builder clearActions() {
                    this.actions_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    z();
                    return this;
                }

                public Builder clearDirective() {
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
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

                public Builder clearType() {
                    this.typeCase_ = 0;
                    this.type_ = null;
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public ActionsEnum getActions(int i) {
                    return (ActionsEnum) ActionMappings.actions_converter_.convert(this.actions_.get(i));
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public int getActionsCount() {
                    return this.actions_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public List<ActionsEnum> getActionsList() {
                    return new m0.h(this.actions_, ActionMappings.actions_converter_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public int getActionsValue(int i) {
                    return this.actions_.get(i).intValue();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public List<Integer> getActionsValueList() {
                    return Collections.unmodifiableList(this.actions_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public q.b getDescriptorForType() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public Directive getDirective() {
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
                    if (l2Var == null) {
                        return this.typeCase_ == 2 ? (Directive) this.type_ : Directive.getDefaultInstance();
                    }
                    return this.typeCase_ == 2 ? l2Var.f() : Directive.getDefaultInstance();
                }

                public Directive.Builder getDirectiveBuilder() {
                    return E().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public DirectiveOrBuilder getDirectiveOrBuilder() {
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var;
                    int i = this.typeCase_;
                    if (i != 2 || (l2Var = this.directiveBuilder_) == null) {
                        return i == 2 ? (Directive) this.type_ : Directive.getDefaultInstance();
                    }
                    return (DirectiveOrBuilder) l2Var.g();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public TypeCase getTypeCase() {
                    return TypeCase.forNumber(this.typeCase_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public boolean hasDirective() {
                    return this.typeCase_ == 2;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeDirective(Directive directive) {
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
                    if (l2Var == null) {
                        if (this.typeCase_ != 2 || this.type_ == Directive.getDefaultInstance()) {
                            this.type_ = directive;
                        } else {
                            this.type_ = Directive.newBuilder((Directive) this.type_).mergeFrom(directive).m9222buildPartial();
                        }
                        z();
                    } else if (this.typeCase_ == 2) {
                        l2Var.h(directive);
                    } else {
                        l2Var.j(directive);
                    }
                    this.typeCase_ = 2;
                    return this;
                }

                protected k0.g r() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable.d(ActionMappings.class, Builder.class);
                }

                public Builder setActions(int i, ActionsEnum actionsEnum) {
                    actionsEnum.getClass();
                    C();
                    this.actions_.set(i, Integer.valueOf(actionsEnum.getNumber()));
                    z();
                    return this;
                }

                public Builder setActionsValue(int i, int i2) {
                    C();
                    this.actions_.set(i, Integer.valueOf(i2));
                    z();
                    return this;
                }

                public Builder setDirective(Directive directive) {
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
                    if (l2Var == null) {
                        directive.getClass();
                        this.type_ = directive;
                        z();
                    } else {
                        l2Var.j(directive);
                    }
                    this.typeCase_ = 2;
                    return this;
                }

                private Builder() {
                    this.typeCase_ = 0;
                    this.actions_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9176addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ActionMappings m9178build() throws v2 {
                    ActionMappings actionMappingsM9180buildPartial = m9180buildPartial();
                    if (actionMappingsM9180buildPartial.isInitialized()) {
                        return actionMappingsM9180buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(actionMappingsM9180buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ActionMappings m9180buildPartial() {
                    ActionMappings actionMappings = new ActionMappings(this);
                    if ((this.bitField0_ & 1) != 0) {
                        this.actions_ = Collections.unmodifiableList(this.actions_);
                        this.bitField0_ &= -2;
                    }
                    actionMappings.actions_ = this.actions_;
                    if (this.typeCase_ == 2) {
                        l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
                        if (l2Var == null) {
                            actionMappings.type_ = this.type_;
                        } else {
                            actionMappings.type_ = l2Var.b();
                        }
                    }
                    actionMappings.typeCase_ = this.typeCase_;
                    y();
                    return actionMappings;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9186clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ActionMappings mo9170getDefaultInstanceForType() {
                    return ActionMappings.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9206setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9208setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9210setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9189clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9204mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9184clear() {
                    super.clear();
                    this.actions_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
                    if (l2Var != null) {
                        l2Var.c();
                    }
                    this.typeCase_ = 0;
                    this.type_ = null;
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.typeCase_ = 0;
                    this.actions_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9195clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9199mergeFrom(h1 h1Var) {
                    if (h1Var instanceof ActionMappings) {
                        return mergeFrom((ActionMappings) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder setDirective(Directive.Builder builder) {
                    l2<Directive, Directive.Builder, DirectiveOrBuilder> l2Var = this.directiveBuilder_;
                    if (l2Var == null) {
                        this.type_ = builder.m9220build();
                        z();
                    } else {
                        l2Var.j(builder.m9220build());
                    }
                    this.typeCase_ = 2;
                    return this;
                }

                public Builder mergeFrom(ActionMappings actionMappings) {
                    if (actionMappings == ActionMappings.getDefaultInstance()) {
                        return this;
                    }
                    if (!actionMappings.actions_.isEmpty()) {
                        if (this.actions_.isEmpty()) {
                            this.actions_ = actionMappings.actions_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.actions_.addAll(actionMappings.actions_);
                        }
                        z();
                    }
                    if (a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase[actionMappings.getTypeCase().ordinal()] == 1) {
                        mergeDirective(actionMappings.getDirective());
                    }
                    m9204mergeUnknownFields(actionMappings.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9201mergeFrom(k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        int iU = kVar.u();
                                        C();
                                        this.actions_.add(Integer.valueOf(iU));
                                    } else if (iL == 10) {
                                        int iQ = kVar.q(kVar.D());
                                        while (kVar.e() > 0) {
                                            int iU2 = kVar.u();
                                            C();
                                            this.actions_.add(Integer.valueOf(iU2));
                                        }
                                        kVar.p(iQ);
                                    } else if (iL != 18) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        kVar.C(E().e(), zVar);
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

            private ActionMappings(k0.b<?> bVar) {
                super(bVar);
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(ActionMappings actionMappings) {
                return DEFAULT_INSTANCE.m9174toBuilder().mergeFrom(actionMappings);
            }

            public static ActionMappings parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (ActionMappings) PARSER.l(byteBuffer, zVar);
            }

            public static ActionMappings parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static ActionMappings parseFrom(j jVar) throws n0 {
                return (ActionMappings) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public ActionMappings mo9170getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9172newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9174toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            public static ActionMappings parseFrom(j jVar, z zVar) throws n0 {
                return (ActionMappings) PARSER.b(jVar, zVar);
            }

            private ActionMappings() {
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
                this.actions_ = Collections.EMPTY_LIST;
            }

            public static ActionMappings parseFrom(byte[] bArr) throws n0 {
                return (ActionMappings) PARSER.a(bArr);
            }

            public static ActionMappings parseFrom(byte[] bArr, z zVar) throws n0 {
                return (ActionMappings) PARSER.m(bArr, zVar);
            }

            public static ActionMappings parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static ActionMappings parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static ActionMappings parseFrom(k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static ActionMappings parseFrom(k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface ActionMappingsOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            ActionMappings.ActionsEnum getActions(int i);

            int getActionsCount();

            List<ActionMappings.ActionsEnum> getActionsList();

            int getActionsValue(int i);

            List<Integer> getActionsValueList();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo9170getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo9170getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            ActionMappings.Directive getDirective();

            ActionMappings.DirectiveOrBuilder getDirectiveOrBuilder();

            /* synthetic */ Object getField(q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            ActionMappings.TypeCase getTypeCase();

            /* synthetic */ x2 getUnknownFields();

            boolean hasDirective();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        public static final class StateMappings extends k0 implements StateMappingsOrBuilder {
            public static final int RANGE_FIELD_NUMBER = 3;
            public static final int STATES_FIELD_NUMBER = 1;
            public static final int VALUE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int statesMemoizedSerializedSize;
            private List<Integer> states_;
            private int typeCase_;
            private Object type_;
            private static final m0.h.a<Integer, StatesEnum> states_converter_ = new a();
            private static final StateMappings DEFAULT_INSTANCE = new StateMappings();
            private static final y1<StateMappings> PARSER = new b();

            public static final class Range extends k0 implements RangeOrBuilder {
                public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
                public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private NumberOuterClass.Number maximumValue_;
                private byte memoizedIsInitialized;
                private NumberOuterClass.Number minimumValue_;
                private static final Range DEFAULT_INSTANCE = new Range();
                private static final y1<Range> PARSER = new a();

                class a extends com.google.protobuf.c<Range> {
                    a() {
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public Range j(k kVar, z zVar) throws n0 {
                        Builder builderNewBuilder = Range.newBuilder();
                        try {
                            builderNewBuilder.m9363mergeFrom(kVar, zVar);
                            return builderNewBuilder.m9342buildPartial();
                        } catch (IOException e) {
                            throw new n0(e).k(builderNewBuilder.m9342buildPartial());
                        } catch (n0 e2) {
                            throw e2.k(builderNewBuilder.m9342buildPartial());
                        } catch (v2 e3) {
                            throw e3.a().k(builderNewBuilder.m9342buildPartial());
                        }
                    }
                }

                public static Range getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static final q.b getDescriptor() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m9336toBuilder();
                }

                public static Range parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return k0.A(PARSER, inputStream);
                }

                public static Range parseFrom(ByteBuffer byteBuffer) throws n0 {
                    return (Range) PARSER.i(byteBuffer);
                }

                public static y1<Range> parser() {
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
                    if (!(obj instanceof Range)) {
                        return super/*com.google.protobuf.a*/.equals(obj);
                    }
                    Range range = (Range) obj;
                    if (hasMinimumValue() != range.hasMinimumValue()) {
                        return false;
                    }
                    if ((!hasMinimumValue() || getMinimumValue().equals(range.getMinimumValue())) && hasMaximumValue() == range.hasMaximumValue()) {
                        return (!hasMaximumValue() || getMaximumValue().equals(range.getMaximumValue())) && getUnknownFields().equals(range.getUnknownFields());
                    }
                    return false;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.Number getMaximumValue() {
                    NumberOuterClass.Number number = this.maximumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                    return getMaximumValue();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.Number getMinimumValue() {
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                    return getMinimumValue();
                }

                public y1<Range> getParserForType() {
                    return PARSER;
                }

                public int getSerializedSize() {
                    int i = ((com.google.protobuf.a) this).memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iG = this.minimumValue_ != null ? m.G(1, getMinimumValue()) : 0;
                    if (this.maximumValue_ != null) {
                        iG += m.G(2, getMaximumValue());
                    }
                    int serializedSize = iG + getUnknownFields().getSerializedSize();
                    ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                    return serializedSize;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public final x2 getUnknownFields() {
                    return ((k0) this).unknownFields;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public boolean hasMaximumValue() {
                    return this.maximumValue_ != null;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public boolean hasMinimumValue() {
                    return this.minimumValue_ != null;
                }

                public int hashCode() {
                    int i = ((com.google.protobuf.b) this).memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = 779 + getDescriptor().hashCode();
                    if (hasMinimumValue()) {
                        iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
                    }
                    if (hasMaximumValue()) {
                        iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
                    }
                    int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                    return iHashCode2;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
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
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable.d(Range.class, Builder.class);
                }

                public void writeTo(m mVar) throws IOException {
                    if (this.minimumValue_ != null) {
                        mVar.J0(1, getMinimumValue());
                    }
                    if (this.maximumValue_ != null) {
                        mVar.J0(2, getMaximumValue());
                    }
                    getUnknownFields().writeTo(mVar);
                }

                protected Object z(k0.h hVar) {
                    return new Range();
                }

                public static final class Builder extends k0.b<Builder> implements RangeOrBuilder {
                    private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> maximumValueBuilder_;
                    private NumberOuterClass.Number maximumValue_;
                    private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> minimumValueBuilder_;
                    private NumberOuterClass.Number minimumValue_;

                    private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> C() {
                        if (this.maximumValueBuilder_ == null) {
                            this.maximumValueBuilder_ = new l2<>(getMaximumValue(), p(), w());
                            this.maximumValue_ = null;
                        }
                        return this.maximumValueBuilder_;
                    }

                    private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> E() {
                        if (this.minimumValueBuilder_ == null) {
                            this.minimumValueBuilder_ = new l2<>(getMinimumValue(), p(), w());
                            this.minimumValue_ = null;
                        }
                        return this.minimumValueBuilder_;
                    }

                    public static final q.b getDescriptor() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
                    }

                    public Builder clearMaximumValue() {
                        if (this.maximumValueBuilder_ == null) {
                            this.maximumValue_ = null;
                            z();
                            return this;
                        }
                        this.maximumValue_ = null;
                        this.maximumValueBuilder_ = null;
                        return this;
                    }

                    public Builder clearMinimumValue() {
                        if (this.minimumValueBuilder_ == null) {
                            this.minimumValue_ = null;
                            z();
                            return this;
                        }
                        this.minimumValue_ = null;
                        this.minimumValueBuilder_ = null;
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public q.b getDescriptorForType() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public NumberOuterClass.Number getMaximumValue() {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                        if (l2Var != null) {
                            return l2Var.f();
                        }
                        NumberOuterClass.Number number = this.maximumValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }

                    public NumberOuterClass.Number.Builder getMaximumValueBuilder() {
                        z();
                        return C().e();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                        if (l2Var != null) {
                            return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                        }
                        NumberOuterClass.Number number = this.maximumValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public NumberOuterClass.Number getMinimumValue() {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                        if (l2Var != null) {
                            return l2Var.f();
                        }
                        NumberOuterClass.Number number = this.minimumValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }

                    public NumberOuterClass.Number.Builder getMinimumValueBuilder() {
                        z();
                        return E().e();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                        if (l2Var != null) {
                            return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                        }
                        NumberOuterClass.Number number = this.minimumValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public boolean hasMaximumValue() {
                        return (this.maximumValueBuilder_ == null && this.maximumValue_ == null) ? false : true;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public boolean hasMinimumValue() {
                        return (this.minimumValueBuilder_ == null && this.minimumValue_ == null) ? false : true;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    public Builder mergeMaximumValue(NumberOuterClass.Number number) {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                        if (l2Var != null) {
                            l2Var.h(number);
                            return this;
                        }
                        NumberOuterClass.Number number2 = this.maximumValue_;
                        if (number2 != null) {
                            this.maximumValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                        } else {
                            this.maximumValue_ = number;
                        }
                        z();
                        return this;
                    }

                    public Builder mergeMinimumValue(NumberOuterClass.Number number) {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                        if (l2Var != null) {
                            l2Var.h(number);
                            return this;
                        }
                        NumberOuterClass.Number number2 = this.minimumValue_;
                        if (number2 != null) {
                            this.minimumValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                        } else {
                            this.minimumValue_ = number;
                        }
                        z();
                        return this;
                    }

                    protected k0.g r() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable.d(Range.class, Builder.class);
                    }

                    public Builder setMaximumValue(NumberOuterClass.Number number) {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                        if (l2Var != null) {
                            l2Var.j(number);
                            return this;
                        }
                        number.getClass();
                        this.maximumValue_ = number;
                        z();
                        return this;
                    }

                    public Builder setMinimumValue(NumberOuterClass.Number number) {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                        if (l2Var != null) {
                            l2Var.j(number);
                            return this;
                        }
                        number.getClass();
                        this.minimumValue_ = number;
                        z();
                        return this;
                    }

                    private Builder() {
                    }

                    /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9338addRepeatedField(q.g gVar, Object obj) {
                        return (Builder) super.addRepeatedField(gVar, obj);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Range m9340build() throws v2 {
                        Range rangeM9342buildPartial = m9342buildPartial();
                        if (rangeM9342buildPartial.isInitialized()) {
                            return rangeM9342buildPartial;
                        }
                        throw com.google.protobuf.a.a.k(rangeM9342buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Range m9342buildPartial() {
                        Range range = new Range(this);
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                        if (l2Var == null) {
                            range.minimumValue_ = this.minimumValue_;
                        } else {
                            range.minimumValue_ = l2Var.b();
                        }
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var2 = this.maximumValueBuilder_;
                        if (l2Var2 == null) {
                            range.maximumValue_ = this.maximumValue_;
                        } else {
                            range.maximumValue_ = l2Var2.b();
                        }
                        y();
                        return range;
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9348clearField(q.g gVar) {
                        return (Builder) super.clearField(gVar);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Range mo9332getDefaultInstanceForType() {
                        return Range.getDefaultInstance();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9368setField(q.g gVar, Object obj) {
                        return (Builder) super.setField(gVar, obj);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9370setRepeatedField(q.g gVar, int i, Object obj) {
                        return (Builder) super.setRepeatedField(gVar, i, obj);
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m9372setUnknownFields(x2 x2Var) {
                        return (Builder) super.setUnknownFields(x2Var);
                    }

                    private Builder(k0.c cVar) {
                        super(cVar);
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9351clearOneof(q.l lVar) {
                        return (Builder) super.clearOneof(lVar);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m9366mergeUnknownFields(x2 x2Var) {
                        return (Builder) super.mergeUnknownFields(x2Var);
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9346clear() {
                        super.clear();
                        if (this.minimumValueBuilder_ == null) {
                            this.minimumValue_ = null;
                        } else {
                            this.minimumValue_ = null;
                            this.minimumValueBuilder_ = null;
                        }
                        if (this.maximumValueBuilder_ == null) {
                            this.maximumValue_ = null;
                            return this;
                        }
                        this.maximumValue_ = null;
                        this.maximumValueBuilder_ = null;
                        return this;
                    }

                    public Builder setMaximumValue(NumberOuterClass.Number.Builder builder) {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                        if (l2Var == null) {
                            this.maximumValue_ = builder.m8827build();
                            z();
                            return this;
                        }
                        l2Var.j(builder.m8827build());
                        return this;
                    }

                    public Builder setMinimumValue(NumberOuterClass.Number.Builder builder) {
                        l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                        if (l2Var == null) {
                            this.minimumValue_ = builder.m8827build();
                            z();
                            return this;
                        }
                        l2Var.j(builder.m8827build());
                        return this;
                    }

                    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9357clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9361mergeFrom(h1 h1Var) {
                        if (h1Var instanceof Range) {
                            return mergeFrom((Range) h1Var);
                        }
                        super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                        return this;
                    }

                    public Builder mergeFrom(Range range) {
                        if (range == Range.getDefaultInstance()) {
                            return this;
                        }
                        if (range.hasMinimumValue()) {
                            mergeMinimumValue(range.getMinimumValue());
                        }
                        if (range.hasMaximumValue()) {
                            mergeMaximumValue(range.getMaximumValue());
                        }
                        m9366mergeUnknownFields(range.getUnknownFields());
                        z();
                        return this;
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m9363mergeFrom(k kVar, z zVar) throws IOException {
                        zVar.getClass();
                        boolean z = false;
                        while (!z) {
                            try {
                                try {
                                    int iL = kVar.L();
                                    if (iL != 0) {
                                        if (iL == 10) {
                                            kVar.C(E().e(), zVar);
                                        } else if (iL != 18) {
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

                private Range(k0.b<?> bVar) {
                    super(bVar);
                    this.memoizedIsInitialized = (byte) -1;
                }

                public static Builder newBuilder(Range range) {
                    return DEFAULT_INSTANCE.m9336toBuilder().mergeFrom(range);
                }

                public static Range parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return (Range) PARSER.l(byteBuffer, zVar);
                }

                public static Range parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.B(PARSER, inputStream, zVar);
                }

                public static Range parseFrom(j jVar) throws n0 {
                    return (Range) PARSER.c(jVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public Range mo9332getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9334newBuilderForType() {
                    return newBuilder();
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9336toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                private Range() {
                    this.memoizedIsInitialized = (byte) -1;
                }

                public static Range parseFrom(j jVar, z zVar) throws n0 {
                    return (Range) PARSER.b(jVar, zVar);
                }

                public static Range parseFrom(byte[] bArr) throws n0 {
                    return (Range) PARSER.a(bArr);
                }

                public static Range parseFrom(byte[] bArr, z zVar) throws n0 {
                    return (Range) PARSER.m(bArr, zVar);
                }

                public static Range parseFrom(InputStream inputStream) throws IOException {
                    return k0.E(PARSER, inputStream);
                }

                public static Range parseFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.F(PARSER, inputStream, zVar);
                }

                public static Range parseFrom(k kVar) throws IOException {
                    return k0.C(PARSER, kVar);
                }

                public static Range parseFrom(k kVar, z zVar) throws IOException {
                    return k0.D(PARSER, kVar, zVar);
                }
            }

            public interface RangeOrBuilder extends n1 {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ h1 mo9332getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* bridge */ /* synthetic */ default k1 mo9332getDefaultInstanceForType() {
                    return super.getDefaultInstanceForType();
                }

                /* synthetic */ q.b getDescriptorForType();

                /* synthetic */ Object getField(q.g gVar);

                /* synthetic */ String getInitializationErrorString();

                NumberOuterClass.Number getMaximumValue();

                NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder();

                NumberOuterClass.Number getMinimumValue();

                NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder();

                /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

                /* synthetic */ Object getRepeatedField(q.g gVar, int i);

                /* synthetic */ int getRepeatedFieldCount(q.g gVar);

                /* synthetic */ x2 getUnknownFields();

                /* synthetic */ boolean hasField(q.g gVar);

                boolean hasMaximumValue();

                boolean hasMinimumValue();

                /* synthetic */ boolean hasOneof(q.l lVar);

                /* synthetic */ boolean isInitialized();
            }

            public enum StatesEnum implements m0.c {
                INVALID_ENUM_VALUE(0),
                OPEN(1),
                CLOSED(2),
                UNRECOGNIZED(-1);

                public static final int CLOSED_VALUE = 2;
                public static final int INVALID_ENUM_VALUE_VALUE = 0;
                public static final int OPEN_VALUE = 1;
                private final int value;
                private static final m0.d<StatesEnum> internalValueMap = new a();
                private static final StatesEnum[] VALUES = values();

                class a implements m0.d<StatesEnum> {
                    a() {
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public StatesEnum findValueByNumber(int i) {
                        return StatesEnum.forNumber(i);
                    }
                }

                StatesEnum(int i) {
                    this.value = i;
                }

                public static StatesEnum forNumber(int i) {
                    if (i == 0) {
                        return INVALID_ENUM_VALUE;
                    }
                    if (i == 1) {
                        return OPEN;
                    }
                    if (i != 2) {
                        return null;
                    }
                    return CLOSED;
                }

                public static final q.e getDescriptor() {
                    return (q.e) StateMappings.getDescriptor().j().get(0);
                }

                public static m0.d<StatesEnum> internalGetValueMap() {
                    return internalValueMap;
                }

                public final q.e getDescriptorForType() {
                    return getDescriptor();
                }

                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.value;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                public final q.f getValueDescriptor() {
                    if (this != UNRECOGNIZED) {
                        return (q.f) getDescriptor().j().get(ordinal());
                    }
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                }

                @Deprecated
                public static StatesEnum valueOf(int i) {
                    return forNumber(i);
                }

                public static StatesEnum valueOf(q.f fVar) {
                    if (fVar.g() == getDescriptor()) {
                        if (fVar.f() == -1) {
                            return UNRECOGNIZED;
                        }
                        return VALUES[fVar.f()];
                    }
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
            }

            public enum TypeCase implements m0.c {
                VALUE(2),
                RANGE(3),
                TYPE_NOT_SET(0);

                private final int value;

                TypeCase(int i) {
                    this.value = i;
                }

                public static TypeCase forNumber(int i) {
                    if (i == 0) {
                        return TYPE_NOT_SET;
                    }
                    if (i == 2) {
                        return VALUE;
                    }
                    if (i != 3) {
                        return null;
                    }
                    return RANGE;
                }

                public int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static TypeCase valueOf(int i) {
                    return forNumber(i);
                }
            }

            class a implements m0.h.a<Integer, StatesEnum> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public StatesEnum convert(Integer num) {
                    StatesEnum statesEnumValueOf = StatesEnum.valueOf(num.intValue());
                    return statesEnumValueOf == null ? StatesEnum.UNRECOGNIZED : statesEnumValueOf;
                }
            }

            class b extends com.google.protobuf.c<StateMappings> {
                b() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public StateMappings j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = StateMappings.newBuilder();
                    try {
                        builderNewBuilder.m9321mergeFrom(kVar, zVar);
                        return builderNewBuilder.m9300buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m9300buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m9300buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m9300buildPartial());
                    }
                }
            }

            public static StateMappings getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m9294toBuilder();
            }

            public static StateMappings parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static StateMappings parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (StateMappings) PARSER.i(byteBuffer);
            }

            public static y1<StateMappings> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof StateMappings)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                StateMappings stateMappings = (StateMappings) obj;
                if (!this.states_.equals(stateMappings.states_) || !getTypeCase().equals(stateMappings.getTypeCase())) {
                    return false;
                }
                int i = this.typeCase_;
                if (i != 2) {
                    if (i == 3 && !getRange().equals(stateMappings.getRange())) {
                        return false;
                    }
                } else if (!getValue().equals(stateMappings.getValue())) {
                    return false;
                }
                return getUnknownFields().equals(stateMappings.getUnknownFields());
            }

            public y1<StateMappings> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public Range getRange() {
                return this.typeCase_ == 3 ? (Range) this.type_ : Range.getDefaultInstance();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public RangeOrBuilder getRangeOrBuilder() {
                return this.typeCase_ == 3 ? (Range) this.type_ : Range.getDefaultInstance();
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iM = 0;
                for (int i2 = 0; i2 < this.states_.size(); i2++) {
                    iM += m.m(this.states_.get(i2).intValue());
                }
                int iY = !getStatesList().isEmpty() ? iM + 1 + m.Y(iM) : iM;
                this.statesMemoizedSerializedSize = iM;
                if (this.typeCase_ == 2) {
                    iY += m.h(2, (j) this.type_);
                }
                if (this.typeCase_ == 3) {
                    iY += m.G(3, (Range) this.type_);
                }
                int serializedSize = iY + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public StatesEnum getStates(int i) {
                return (StatesEnum) states_converter_.convert(this.states_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public int getStatesCount() {
                return this.states_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public List<StatesEnum> getStatesList() {
                return new m0.h(this.states_, states_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public int getStatesValue(int i) {
                return this.states_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public List<Integer> getStatesValueList() {
                return this.states_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public j getValue() {
                return this.typeCase_ == 2 ? (j) this.type_ : j.b;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public boolean hasRange() {
                return this.typeCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public boolean hasValue() {
                return this.typeCase_ == 2;
            }

            public int hashCode() {
                int i;
                int iHashCode;
                int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode2 = 779 + getDescriptor().hashCode();
                if (getStatesCount() > 0) {
                    iHashCode2 = (((iHashCode2 * 37) + 1) * 53) + this.states_.hashCode();
                }
                int i3 = this.typeCase_;
                if (i3 != 2) {
                    if (i3 == 3) {
                        i = ((iHashCode2 * 37) + 3) * 53;
                        iHashCode = getRange().hashCode();
                    }
                    int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
                    return iHashCode3;
                }
                i = ((iHashCode2 * 37) + 2) * 53;
                iHashCode = getValue().hashCode();
                iHashCode2 = i + iHashCode;
                int iHashCode4 = (iHashCode2 * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode4;
                return iHashCode4;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            protected k0.g r() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable.d(StateMappings.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                getSerializedSize();
                if (getStatesList().size() > 0) {
                    mVar.a1(10);
                    mVar.a1(this.statesMemoizedSerializedSize);
                }
                for (int i = 0; i < this.states_.size(); i++) {
                    mVar.u0(this.states_.get(i).intValue());
                }
                if (this.typeCase_ == 2) {
                    mVar.p0(2, (j) this.type_);
                }
                if (this.typeCase_ == 3) {
                    mVar.J0(3, (Range) this.type_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new StateMappings();
            }

            public static final class Builder extends k0.b<Builder> implements StateMappingsOrBuilder {
                private int bitField0_;
                private l2<Range, Range.Builder, RangeOrBuilder> rangeBuilder_;
                private List<Integer> states_;
                private int typeCase_;
                private Object type_;

                private void C() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.states_ = new ArrayList(this.states_);
                        this.bitField0_ |= 1;
                    }
                }

                private l2<Range, Range.Builder, RangeOrBuilder> E() {
                    if (this.rangeBuilder_ == null) {
                        if (this.typeCase_ != 3) {
                            this.type_ = Range.getDefaultInstance();
                        }
                        this.rangeBuilder_ = new l2<>((Range) this.type_, p(), w());
                        this.type_ = null;
                    }
                    this.typeCase_ = 3;
                    z();
                    return this.rangeBuilder_;
                }

                public static final q.b getDescriptor() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
                }

                public Builder addAllStates(Iterable<? extends StatesEnum> iterable) {
                    C();
                    Iterator<? extends StatesEnum> it = iterable.iterator();
                    while (it.hasNext()) {
                        this.states_.add(Integer.valueOf(it.next().getNumber()));
                    }
                    z();
                    return this;
                }

                public Builder addAllStatesValue(Iterable<Integer> iterable) {
                    C();
                    for (Integer num : iterable) {
                        num.intValue();
                        this.states_.add(num);
                    }
                    z();
                    return this;
                }

                public Builder addStates(StatesEnum statesEnum) {
                    statesEnum.getClass();
                    C();
                    this.states_.add(Integer.valueOf(statesEnum.getNumber()));
                    z();
                    return this;
                }

                public Builder addStatesValue(int i) {
                    C();
                    this.states_.add(Integer.valueOf(i));
                    z();
                    return this;
                }

                public Builder clearRange() {
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                    if (l2Var == null) {
                        if (this.typeCase_ == 3) {
                            this.typeCase_ = 0;
                            this.type_ = null;
                            z();
                        }
                        return this;
                    }
                    if (this.typeCase_ == 3) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                    }
                    l2Var.c();
                    return this;
                }

                public Builder clearStates() {
                    this.states_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    z();
                    return this;
                }

                public Builder clearType() {
                    this.typeCase_ = 0;
                    this.type_ = null;
                    z();
                    return this;
                }

                public Builder clearValue() {
                    if (this.typeCase_ == 2) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        z();
                    }
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public q.b getDescriptorForType() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public Range getRange() {
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                    if (l2Var == null) {
                        return this.typeCase_ == 3 ? (Range) this.type_ : Range.getDefaultInstance();
                    }
                    return this.typeCase_ == 3 ? l2Var.f() : Range.getDefaultInstance();
                }

                public Range.Builder getRangeBuilder() {
                    return E().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public RangeOrBuilder getRangeOrBuilder() {
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var;
                    int i = this.typeCase_;
                    if (i != 3 || (l2Var = this.rangeBuilder_) == null) {
                        return i == 3 ? (Range) this.type_ : Range.getDefaultInstance();
                    }
                    return (RangeOrBuilder) l2Var.g();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public StatesEnum getStates(int i) {
                    return (StatesEnum) StateMappings.states_converter_.convert(this.states_.get(i));
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public int getStatesCount() {
                    return this.states_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public List<StatesEnum> getStatesList() {
                    return new m0.h(this.states_, StateMappings.states_converter_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public int getStatesValue(int i) {
                    return this.states_.get(i).intValue();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public List<Integer> getStatesValueList() {
                    return Collections.unmodifiableList(this.states_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public TypeCase getTypeCase() {
                    return TypeCase.forNumber(this.typeCase_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public j getValue() {
                    return this.typeCase_ == 2 ? (j) this.type_ : j.b;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public boolean hasRange() {
                    return this.typeCase_ == 3;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public boolean hasValue() {
                    return this.typeCase_ == 2;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeRange(Range range) {
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                    if (l2Var == null) {
                        if (this.typeCase_ != 3 || this.type_ == Range.getDefaultInstance()) {
                            this.type_ = range;
                        } else {
                            this.type_ = Range.newBuilder((Range) this.type_).mergeFrom(range).m9342buildPartial();
                        }
                        z();
                    } else if (this.typeCase_ == 3) {
                        l2Var.h(range);
                    } else {
                        l2Var.j(range);
                    }
                    this.typeCase_ = 3;
                    return this;
                }

                protected k0.g r() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable.d(StateMappings.class, Builder.class);
                }

                public Builder setRange(Range range) {
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                    if (l2Var == null) {
                        range.getClass();
                        this.type_ = range;
                        z();
                    } else {
                        l2Var.j(range);
                    }
                    this.typeCase_ = 3;
                    return this;
                }

                public Builder setStates(int i, StatesEnum statesEnum) {
                    statesEnum.getClass();
                    C();
                    this.states_.set(i, Integer.valueOf(statesEnum.getNumber()));
                    z();
                    return this;
                }

                public Builder setStatesValue(int i, int i2) {
                    C();
                    this.states_.set(i, Integer.valueOf(i2));
                    z();
                    return this;
                }

                public Builder setValue(j jVar) {
                    jVar.getClass();
                    this.typeCase_ = 2;
                    this.type_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.typeCase_ = 0;
                    this.states_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9296addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public StateMappings m9298build() throws v2 {
                    StateMappings stateMappingsM9300buildPartial = m9300buildPartial();
                    if (stateMappingsM9300buildPartial.isInitialized()) {
                        return stateMappingsM9300buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(stateMappingsM9300buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public StateMappings m9300buildPartial() {
                    StateMappings stateMappings = new StateMappings(this);
                    if ((this.bitField0_ & 1) != 0) {
                        this.states_ = Collections.unmodifiableList(this.states_);
                        this.bitField0_ &= -2;
                    }
                    stateMappings.states_ = this.states_;
                    if (this.typeCase_ == 2) {
                        stateMappings.type_ = this.type_;
                    }
                    if (this.typeCase_ == 3) {
                        l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                        if (l2Var == null) {
                            stateMappings.type_ = this.type_;
                        } else {
                            stateMappings.type_ = l2Var.b();
                        }
                    }
                    stateMappings.typeCase_ = this.typeCase_;
                    y();
                    return stateMappings;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9306clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public StateMappings mo9290getDefaultInstanceForType() {
                    return StateMappings.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9326setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9328setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9330setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9309clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9324mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9304clear() {
                    super.clear();
                    this.states_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                    if (l2Var != null) {
                        l2Var.c();
                    }
                    this.typeCase_ = 0;
                    this.type_ = null;
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.typeCase_ = 0;
                    this.states_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9315clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9319mergeFrom(h1 h1Var) {
                    if (h1Var instanceof StateMappings) {
                        return mergeFrom((StateMappings) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder setRange(Range.Builder builder) {
                    l2<Range, Range.Builder, RangeOrBuilder> l2Var = this.rangeBuilder_;
                    if (l2Var == null) {
                        this.type_ = builder.m9340build();
                        z();
                    } else {
                        l2Var.j(builder.m9340build());
                    }
                    this.typeCase_ = 3;
                    return this;
                }

                public Builder mergeFrom(StateMappings stateMappings) {
                    if (stateMappings == StateMappings.getDefaultInstance()) {
                        return this;
                    }
                    if (!stateMappings.states_.isEmpty()) {
                        if (this.states_.isEmpty()) {
                            this.states_ = stateMappings.states_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.states_.addAll(stateMappings.states_);
                        }
                        z();
                    }
                    int i = a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase[stateMappings.getTypeCase().ordinal()];
                    if (i == 1) {
                        setValue(stateMappings.getValue());
                    } else if (i == 2) {
                        mergeRange(stateMappings.getRange());
                    }
                    m9324mergeUnknownFields(stateMappings.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9321mergeFrom(k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        int iU = kVar.u();
                                        C();
                                        this.states_.add(Integer.valueOf(iU));
                                    } else if (iL == 10) {
                                        int iQ = kVar.q(kVar.D());
                                        while (kVar.e() > 0) {
                                            int iU2 = kVar.u();
                                            C();
                                            this.states_.add(Integer.valueOf(iU2));
                                        }
                                        kVar.p(iQ);
                                    } else if (iL == 18) {
                                        this.type_ = kVar.s();
                                        this.typeCase_ = 2;
                                    } else if (iL != 26) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        kVar.C(E().e(), zVar);
                                        this.typeCase_ = 3;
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

            private StateMappings(k0.b<?> bVar) {
                super(bVar);
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(StateMappings stateMappings) {
                return DEFAULT_INSTANCE.m9294toBuilder().mergeFrom(stateMappings);
            }

            public static StateMappings parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (StateMappings) PARSER.l(byteBuffer, zVar);
            }

            public static StateMappings parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static StateMappings parseFrom(j jVar) throws n0 {
                return (StateMappings) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public StateMappings mo9290getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9292newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9294toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            public static StateMappings parseFrom(j jVar, z zVar) throws n0 {
                return (StateMappings) PARSER.b(jVar, zVar);
            }

            private StateMappings() {
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
                this.states_ = Collections.EMPTY_LIST;
            }

            public static StateMappings parseFrom(byte[] bArr) throws n0 {
                return (StateMappings) PARSER.a(bArr);
            }

            public static StateMappings parseFrom(byte[] bArr, z zVar) throws n0 {
                return (StateMappings) PARSER.m(bArr, zVar);
            }

            public static StateMappings parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static StateMappings parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static StateMappings parseFrom(k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static StateMappings parseFrom(k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface StateMappingsOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo9290getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo9290getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            /* synthetic */ Object getField(q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            StateMappings.Range getRange();

            StateMappings.RangeOrBuilder getRangeOrBuilder();

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            StateMappings.StatesEnum getStates(int i);

            int getStatesCount();

            List<StateMappings.StatesEnum> getStatesList();

            int getStatesValue(int i);

            List<Integer> getStatesValueList();

            StateMappings.TypeCase getTypeCase();

            /* synthetic */ x2 getUnknownFields();

            j getValue();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            boolean hasRange();

            boolean hasValue();

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<Semantics> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Semantics j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Semantics.newBuilder();
                try {
                    builderNewBuilder.m9279mergeFrom(kVar, zVar);
                    return builderNewBuilder.m9258buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m9258buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m9258buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m9258buildPartial());
                }
            }
        }

        public static Semantics getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9168toBuilder();
        }

        public static Semantics parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Semantics parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Semantics) PARSER.i(byteBuffer);
        }

        public static y1<Semantics> parser() {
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
            if (!(obj instanceof Semantics)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Semantics semantics = (Semantics) obj;
            return getActionMappingsList().equals(semantics.getActionMappingsList()) && getStateMappingsList().equals(semantics.getStateMappingsList()) && getUnknownFields().equals(semantics.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public ActionMappings getActionMappings(int i) {
            return this.actionMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public int getActionMappingsCount() {
            return this.actionMappings_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<ActionMappings> getActionMappingsList() {
            return this.actionMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public ActionMappingsOrBuilder getActionMappingsOrBuilder(int i) {
            return this.actionMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<? extends ActionMappingsOrBuilder> getActionMappingsOrBuilderList() {
            return this.actionMappings_;
        }

        public y1<Semantics> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.actionMappings_.size(); i2++) {
                iG += m.G(1, this.actionMappings_.get(i2));
            }
            for (int i3 = 0; i3 < this.stateMappings_.size(); i3++) {
                iG += m.G(2, this.stateMappings_.get(i3));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public StateMappings getStateMappings(int i) {
            return this.stateMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public int getStateMappingsCount() {
            return this.stateMappings_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<StateMappings> getStateMappingsList() {
            return this.stateMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public StateMappingsOrBuilder getStateMappingsOrBuilder(int i) {
            return this.stateMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<? extends StateMappingsOrBuilder> getStateMappingsOrBuilderList() {
            return this.stateMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getActionMappingsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getActionMappingsList().hashCode();
            }
            if (getStateMappingsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getStateMappingsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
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
            return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable.d(Semantics.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            for (int i = 0; i < this.actionMappings_.size(); i++) {
                mVar.J0(1, this.actionMappings_.get(i));
            }
            for (int i2 = 0; i2 < this.stateMappings_.size(); i2++) {
                mVar.J0(2, this.stateMappings_.get(i2));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Semantics();
        }

        public static final class Builder extends k0.b<Builder> implements SemanticsOrBuilder {
            private g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> actionMappingsBuilder_;
            private List<ActionMappings> actionMappings_;
            private int bitField0_;
            private g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> stateMappingsBuilder_;
            private List<StateMappings> stateMappings_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.actionMappings_ = new ArrayList(this.actionMappings_);
                    this.bitField0_ |= 1;
                }
            }

            private void E() {
                if ((this.bitField0_ & 2) == 0) {
                    this.stateMappings_ = new ArrayList(this.stateMappings_);
                    this.bitField0_ |= 2;
                }
            }

            private g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> F() {
                if (this.actionMappingsBuilder_ == null) {
                    this.actionMappingsBuilder_ = new g2<>(this.actionMappings_, (this.bitField0_ & 1) != 0, p(), w());
                    this.actionMappings_ = null;
                }
                return this.actionMappingsBuilder_;
            }

            private g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> G() {
                if (this.stateMappingsBuilder_ == null) {
                    this.stateMappingsBuilder_ = new g2<>(this.stateMappings_, (this.bitField0_ & 2) != 0, p(), w());
                    this.stateMappings_ = null;
                }
                return this.stateMappingsBuilder_;
            }

            public static final q.b getDescriptor() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
            }

            public Builder addActionMappings(ActionMappings actionMappings) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.f(actionMappings);
                    return this;
                }
                actionMappings.getClass();
                C();
                this.actionMappings_.add(actionMappings);
                z();
                return this;
            }

            public ActionMappings.Builder addActionMappingsBuilder() {
                return F().d(ActionMappings.getDefaultInstance());
            }

            public Builder addAllActionMappings(Iterable<? extends ActionMappings> iterable) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.actionMappings_);
                z();
                return this;
            }

            public Builder addAllStateMappings(Iterable<? extends StateMappings> iterable) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                E();
                com.google.protobuf.b.a.a(iterable, this.stateMappings_);
                z();
                return this;
            }

            public Builder addStateMappings(StateMappings stateMappings) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.f(stateMappings);
                    return this;
                }
                stateMappings.getClass();
                E();
                this.stateMappings_.add(stateMappings);
                z();
                return this;
            }

            public StateMappings.Builder addStateMappingsBuilder() {
                return G().d(StateMappings.getDefaultInstance());
            }

            public Builder clearActionMappings() {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.actionMappings_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearStateMappings() {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.stateMappings_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public ActionMappings getActionMappings(int i) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                return g2Var == null ? this.actionMappings_.get(i) : g2Var.o(i);
            }

            public ActionMappings.Builder getActionMappingsBuilder(int i) {
                return F().l(i);
            }

            public List<ActionMappings.Builder> getActionMappingsBuilderList() {
                return F().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public int getActionMappingsCount() {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                return g2Var == null ? this.actionMappings_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<ActionMappings> getActionMappingsList() {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.actionMappings_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public ActionMappingsOrBuilder getActionMappingsOrBuilder(int i) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                return g2Var == null ? this.actionMappings_.get(i) : (ActionMappingsOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<? extends ActionMappingsOrBuilder> getActionMappingsOrBuilderList() {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.actionMappings_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public q.b getDescriptorForType() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public StateMappings getStateMappings(int i) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                return g2Var == null ? this.stateMappings_.get(i) : g2Var.o(i);
            }

            public StateMappings.Builder getStateMappingsBuilder(int i) {
                return G().l(i);
            }

            public List<StateMappings.Builder> getStateMappingsBuilderList() {
                return G().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public int getStateMappingsCount() {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                return g2Var == null ? this.stateMappings_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<StateMappings> getStateMappingsList() {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.stateMappings_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public StateMappingsOrBuilder getStateMappingsOrBuilder(int i) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                return g2Var == null ? this.stateMappings_.get(i) : (StateMappingsOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<? extends StateMappingsOrBuilder> getStateMappingsOrBuilderList() {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.stateMappings_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable.d(Semantics.class, Builder.class);
            }

            public Builder removeActionMappings(int i) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.actionMappings_.remove(i);
                z();
                return this;
            }

            public Builder removeStateMappings(int i) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                E();
                this.stateMappings_.remove(i);
                z();
                return this;
            }

            public Builder setActionMappings(int i, ActionMappings actionMappings) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, actionMappings);
                    return this;
                }
                actionMappings.getClass();
                C();
                this.actionMappings_.set(i, actionMappings);
                z();
                return this;
            }

            public Builder setStateMappings(int i, StateMappings stateMappings) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, stateMappings);
                    return this;
                }
                stateMappings.getClass();
                E();
                this.stateMappings_.set(i, stateMappings);
                z();
                return this;
            }

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.actionMappings_ = list;
                this.stateMappings_ = list;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9254addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Semantics m9256build() throws v2 {
                Semantics semanticsM9258buildPartial = m9258buildPartial();
                if (semanticsM9258buildPartial.isInitialized()) {
                    return semanticsM9258buildPartial;
                }
                throw com.google.protobuf.a.a.k(semanticsM9258buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Semantics m9258buildPartial() {
                Semantics semantics = new Semantics(this);
                int i = this.bitField0_;
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.actionMappings_ = Collections.unmodifiableList(this.actionMappings_);
                        this.bitField0_ &= -2;
                    }
                    semantics.actionMappings_ = this.actionMappings_;
                } else {
                    semantics.actionMappings_ = g2Var.g();
                }
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var2 = this.stateMappingsBuilder_;
                if (g2Var2 == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.stateMappings_ = Collections.unmodifiableList(this.stateMappings_);
                        this.bitField0_ &= -3;
                    }
                    semantics.stateMappings_ = this.stateMappings_;
                } else {
                    semantics.stateMappings_ = g2Var2.g();
                }
                y();
                return semantics;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9264clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Semantics mo9164getDefaultInstanceForType() {
                return Semantics.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9284setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9286setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9288setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public ActionMappings.Builder addActionMappingsBuilder(int i) {
                return F().c(i, ActionMappings.getDefaultInstance());
            }

            public StateMappings.Builder addStateMappingsBuilder(int i) {
                return G().c(i, StateMappings.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9267clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9282mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9262clear() {
                super.clear();
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var == null) {
                    this.actionMappings_ = Collections.EMPTY_LIST;
                } else {
                    this.actionMappings_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var2 = this.stateMappingsBuilder_;
                if (g2Var2 == null) {
                    this.stateMappings_ = Collections.EMPTY_LIST;
                } else {
                    this.stateMappings_ = null;
                    g2Var2.h();
                }
                this.bitField0_ &= -3;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                List list = Collections.EMPTY_LIST;
                this.actionMappings_ = list;
                this.stateMappings_ = list;
            }

            public Builder addActionMappings(int i, ActionMappings actionMappings) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var == null) {
                    actionMappings.getClass();
                    C();
                    this.actionMappings_.add(i, actionMappings);
                    z();
                    return this;
                }
                g2Var.e(i, actionMappings);
                return this;
            }

            public Builder addStateMappings(int i, StateMappings stateMappings) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var == null) {
                    stateMappings.getClass();
                    E();
                    this.stateMappings_.add(i, stateMappings);
                    z();
                    return this;
                }
                g2Var.e(i, stateMappings);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9273clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9277mergeFrom(h1 h1Var) {
                if (h1Var instanceof Semantics) {
                    return mergeFrom((Semantics) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setActionMappings(int i, ActionMappings.Builder builder) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var == null) {
                    C();
                    this.actionMappings_.set(i, builder.m9178build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m9178build());
                return this;
            }

            public Builder setStateMappings(int i, StateMappings.Builder builder) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var == null) {
                    E();
                    this.stateMappings_.set(i, builder.m9298build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m9298build());
                return this;
            }

            public Builder mergeFrom(Semantics semantics) {
                if (semantics == Semantics.getDefaultInstance()) {
                    return this;
                }
                if (this.actionMappingsBuilder_ == null) {
                    if (!semantics.actionMappings_.isEmpty()) {
                        if (this.actionMappings_.isEmpty()) {
                            this.actionMappings_ = semantics.actionMappings_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.actionMappings_.addAll(semantics.actionMappings_);
                        }
                        z();
                    }
                } else if (!semantics.actionMappings_.isEmpty()) {
                    if (this.actionMappingsBuilder_.u()) {
                        this.actionMappingsBuilder_.i();
                        this.actionMappingsBuilder_ = null;
                        this.actionMappings_ = semantics.actionMappings_;
                        this.bitField0_ &= -2;
                        this.actionMappingsBuilder_ = k0.alwaysUseFieldBuilders ? F() : null;
                    } else {
                        this.actionMappingsBuilder_.b(semantics.actionMappings_);
                    }
                }
                if (this.stateMappingsBuilder_ == null) {
                    if (!semantics.stateMappings_.isEmpty()) {
                        if (this.stateMappings_.isEmpty()) {
                            this.stateMappings_ = semantics.stateMappings_;
                            this.bitField0_ &= -3;
                        } else {
                            E();
                            this.stateMappings_.addAll(semantics.stateMappings_);
                        }
                        z();
                    }
                } else if (!semantics.stateMappings_.isEmpty()) {
                    if (this.stateMappingsBuilder_.u()) {
                        this.stateMappingsBuilder_.i();
                        this.stateMappingsBuilder_ = null;
                        this.stateMappings_ = semantics.stateMappings_;
                        this.bitField0_ &= -3;
                        this.stateMappingsBuilder_ = k0.alwaysUseFieldBuilders ? G() : null;
                    } else {
                        this.stateMappingsBuilder_.b(semantics.stateMappings_);
                    }
                }
                m9282mergeUnknownFields(semantics.getUnknownFields());
                z();
                return this;
            }

            public Builder addActionMappings(ActionMappings.Builder builder) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var == null) {
                    C();
                    this.actionMappings_.add(builder.m9178build());
                    z();
                    return this;
                }
                g2Var.f(builder.m9178build());
                return this;
            }

            public Builder addStateMappings(StateMappings.Builder builder) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var == null) {
                    E();
                    this.stateMappings_.add(builder.m9298build());
                    z();
                    return this;
                }
                g2Var.f(builder.m9298build());
                return this;
            }

            public Builder addActionMappings(int i, ActionMappings.Builder builder) {
                g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                if (g2Var == null) {
                    C();
                    this.actionMappings_.add(i, builder.m9178build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m9178build());
                return this;
            }

            public Builder addStateMappings(int i, StateMappings.Builder builder) {
                g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var = this.stateMappingsBuilder_;
                if (g2Var == null) {
                    E();
                    this.stateMappings_.add(i, builder.m9298build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m9298build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9279mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    ActionMappings actionMappingsB = kVar.B(ActionMappings.parser(), zVar);
                                    g2<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> g2Var = this.actionMappingsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.actionMappings_.add(actionMappingsB);
                                    } else {
                                        g2Var.f(actionMappingsB);
                                    }
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    StateMappings stateMappingsB = kVar.B(StateMappings.parser(), zVar);
                                    g2<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> g2Var2 = this.stateMappingsBuilder_;
                                    if (g2Var2 == null) {
                                        E();
                                        this.stateMappings_.add(stateMappingsB);
                                    } else {
                                        g2Var2.f(stateMappingsB);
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

        private Semantics(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Semantics semantics) {
            return DEFAULT_INSTANCE.m9168toBuilder().mergeFrom(semantics);
        }

        public static Semantics parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Semantics) PARSER.l(byteBuffer, zVar);
        }

        public static Semantics parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Semantics parseFrom(j jVar) throws n0 {
            return (Semantics) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Semantics mo9164getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9166newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9168toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Semantics() {
            this.memoizedIsInitialized = (byte) -1;
            List list = Collections.EMPTY_LIST;
            this.actionMappings_ = list;
            this.stateMappings_ = list;
        }

        public static Semantics parseFrom(j jVar, z zVar) throws n0 {
            return (Semantics) PARSER.b(jVar, zVar);
        }

        public static Semantics parseFrom(byte[] bArr) throws n0 {
            return (Semantics) PARSER.a(bArr);
        }

        public static Semantics parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Semantics) PARSER.m(bArr, zVar);
        }

        public static Semantics parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Semantics parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Semantics parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Semantics parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SemanticsOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        Semantics.ActionMappings getActionMappings(int i);

        int getActionMappingsCount();

        List<Semantics.ActionMappings> getActionMappingsList();

        Semantics.ActionMappingsOrBuilder getActionMappingsOrBuilder(int i);

        List<? extends Semantics.ActionMappingsOrBuilder> getActionMappingsOrBuilderList();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo9164getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo9164getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        Semantics.StateMappings getStateMappings(int i);

        int getStateMappingsCount();

        List<Semantics.StateMappings> getStateMappingsList();

        Semantics.StateMappingsOrBuilder getStateMappingsOrBuilder(int i);

        List<? extends Semantics.StateMappingsOrBuilder> getStateMappingsOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase;

        static {
            int[] iArr = new int[Semantics.StateMappings.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase = iArr;
            try {
                iArr[Semantics.StateMappings.TypeCase.VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase[Semantics.StateMappings.TypeCase.RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase[Semantics.StateMappings.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Semantics.ActionMappings.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase = iArr2;
            try {
                iArr2[Semantics.ActionMappings.TypeCase.DIRECTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase[Semantics.ActionMappings.TypeCase.TYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable = new k0.g(bVar, new String[]{"ActionMappings", "StateMappings"});
        q.b bVar2 = (q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable = new k0.g(bVar2, new String[]{"Actions", "Directive", "Type"});
        q.b bVar3 = (q.b) bVar2.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable = new k0.g(bVar3, new String[]{"Name", "Payload"});
        q.b bVar4 = (q.b) bVar.l().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable = new k0.g(bVar4, new String[]{"States", "Value", "Range", "Type"});
        q.b bVar5 = (q.b) bVar4.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable = new k0.g(bVar5, new String[]{"MinimumValue", "MaximumValue"});
        NumberOuterClass.getDescriptor();
    }

    private SemanticsOuterClass() {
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
