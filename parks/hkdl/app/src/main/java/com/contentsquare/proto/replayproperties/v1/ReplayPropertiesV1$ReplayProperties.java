package com.contentsquare.proto.replayproperties.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ReplayPropertiesV1$ReplayProperties extends GeneratedMessageLite<ReplayPropertiesV1$ReplayProperties, a> implements r0 {
    private static final ReplayPropertiesV1$ReplayProperties DEFAULT_INSTANCE;
    public static final int PAGEVIEW_NUMBER_FIELD_NUMBER = 5;
    private static volatile y0<ReplayPropertiesV1$ReplayProperties> PARSER = null;
    public static final int PROJECT_ID_FIELD_NUMBER = 2;
    public static final int RELATIVE_TIME_MS_FIELD_NUMBER = 6;
    public static final int SCHEMA_VERSION_FIELD_NUMBER = 1;
    public static final int SESSION_NUMBER_FIELD_NUMBER = 4;
    public static final int VISITOR_ID_FIELD_NUMBER = 3;
    private int pageviewNumber_;
    private int projectId_;
    private long relativeTimeMs_;
    private int sessionNumber_;
    private String schemaVersion_ = "";
    private String visitorId_ = "";

    public static final class a extends GeneratedMessageLite.a<ReplayPropertiesV1$ReplayProperties, a> implements r0 {
        public a t(int i) {
            k();
            ((ReplayPropertiesV1$ReplayProperties) ((GeneratedMessageLite.a) this).b).l(i);
            return this;
        }

        public a u(int i) {
            k();
            ((ReplayPropertiesV1$ReplayProperties) ((GeneratedMessageLite.a) this).b).m(i);
            return this;
        }

        public a v(long j) {
            k();
            ((ReplayPropertiesV1$ReplayProperties) ((GeneratedMessageLite.a) this).b).n(j);
            return this;
        }

        public a w(int i) {
            k();
            ((ReplayPropertiesV1$ReplayProperties) ((GeneratedMessageLite.a) this).b).o(i);
            return this;
        }

        public a x(String str) {
            k();
            ((ReplayPropertiesV1$ReplayProperties) ((GeneratedMessageLite.a) this).b).p(str);
            return this;
        }

        private a() {
            super(ReplayPropertiesV1$ReplayProperties.DEFAULT_INSTANCE);
        }
    }

    static {
        ReplayPropertiesV1$ReplayProperties replayPropertiesV1$ReplayProperties = new ReplayPropertiesV1$ReplayProperties();
        DEFAULT_INSTANCE = replayPropertiesV1$ReplayProperties;
        GeneratedMessageLite.registerDefaultInstance(ReplayPropertiesV1$ReplayProperties.class, replayPropertiesV1$ReplayProperties);
    }

    private ReplayPropertiesV1$ReplayProperties() {
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i) {
        this.pageviewNumber_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i) {
        this.projectId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(long j) {
        this.relativeTimeMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i) {
        this.sessionNumber_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str) {
        str.getClass();
        this.visitorId_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = b.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new ReplayPropertiesV1$ReplayProperties();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003Ȉ\u0004\u000b\u0005\u000b\u0006\u0003", new Object[]{"schemaVersion_", "projectId_", "visitorId_", "sessionNumber_", "pageviewNumber_", "relativeTimeMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<ReplayPropertiesV1$ReplayProperties> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (ReplayPropertiesV1$ReplayProperties.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int h() {
        return this.projectId_;
    }

    public int i() {
        return this.sessionNumber_;
    }

    public String j() {
        return this.visitorId_;
    }
}
