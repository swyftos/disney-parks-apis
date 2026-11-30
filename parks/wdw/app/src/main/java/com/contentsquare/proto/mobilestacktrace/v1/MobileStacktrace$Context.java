package com.contentsquare.proto.mobilestacktrace.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class MobileStacktrace$Context extends GeneratedMessageLite<MobileStacktrace$Context, a> implements l1 {
    private static final MobileStacktrace$Context DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 5;
    private static volatile y1<MobileStacktrace$Context> PARSER = null;
    public static final int PROJECT_ID_FIELD_NUMBER = 1;
    public static final int SESSION_NUMBER_FIELD_NUMBER = 2;
    public static final int USER_ID_FIELD_NUMBER = 4;
    public static final int VIEW_NUMBER_FIELD_NUMBER = 3;
    private int bitField0_;
    private int projectId_;
    private int sessionNumber_;
    private int viewNumber_;
    private String userId_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String errorSource_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$Context, a> implements l1 {
        public a u(String str) {
            i();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).l(str);
            return this;
        }

        public a v(int i) {
            i();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).m(i);
            return this;
        }

        public a w(int i) {
            i();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).n(i);
            return this;
        }

        public a x(String str) {
            i();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).o(str);
            return this;
        }

        public a y(int i) {
            i();
            ((MobileStacktrace$Context) ((GeneratedMessageLite.a) this).b).p(i);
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

    public static MobileStacktrace$Context g() {
        return DEFAULT_INSTANCE;
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i) {
        this.projectId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i) {
        this.sessionNumber_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        str.getClass();
        this.userId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i) {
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
                y1<MobileStacktrace$Context> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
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

    public String getUserId() {
        return this.userId_;
    }

    public String h() {
        return this.errorSource_;
    }

    public int i() {
        return this.sessionNumber_;
    }

    public int j() {
        return this.viewNumber_;
    }
}
