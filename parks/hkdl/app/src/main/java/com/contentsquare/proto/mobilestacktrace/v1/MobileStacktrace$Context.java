package com.contentsquare.proto.mobilestacktrace.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class MobileStacktrace$Context extends GeneratedMessageLite<MobileStacktrace$Context, a> implements r0 {
    private static final MobileStacktrace$Context DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 5;
    private static volatile y0<MobileStacktrace$Context> PARSER = null;
    public static final int PROJECT_ID_FIELD_NUMBER = 1;
    public static final int SESSION_NUMBER_FIELD_NUMBER = 2;
    public static final int USER_ID_FIELD_NUMBER = 4;
    public static final int VIEW_NUMBER_FIELD_NUMBER = 3;
    private int bitField0_;
    private int projectId_;
    private int sessionNumber_;
    private int viewNumber_;
    private String userId_ = "";
    private String errorSource_ = "";

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$Context, a> implements r0 {
        public a t(String str) {
            k();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).n(str);
            return this;
        }

        public a u(int i) {
            k();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).o(i);
            return this;
        }

        public a v(int i) {
            k();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).p(i);
            return this;
        }

        public a w(String str) {
            k();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).q(str);
            return this;
        }

        public a x(int i) {
            k();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).r(i);
            return this;
        }

        private a() {
            super(MobileStacktrace$Context.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$Context mobileStacktrace$Context = new MobileStacktrace$Context();
        DEFAULT_INSTANCE = mobileStacktrace$Context;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$Context.class, mobileStacktrace$Context);
    }

    private MobileStacktrace$Context() {
    }

    public static MobileStacktrace$Context h() {
        return DEFAULT_INSTANCE;
    }

    public static a m() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i) {
        this.projectId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i) {
        this.sessionNumber_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str) {
        str.getClass();
        this.userId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i) {
        this.viewNumber_ = i;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$Context();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004Ȉ\u0005ለ\u0000", new Object[]{"bitField0_", "projectId_", "sessionNumber_", "viewNumber_", "userId_", "errorSource_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<MobileStacktrace$Context> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (MobileStacktrace$Context.class) {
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

    public String i() {
        return this.errorSource_;
    }

    public int j() {
        return this.sessionNumber_;
    }

    public String k() {
        return this.userId_;
    }

    public int l() {
        return this.viewNumber_;
    }
}
