package com.contentsquare.proto.mobilestacktrace.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class MobileStacktrace$Crash extends GeneratedMessageLite<MobileStacktrace$Crash, a> implements r0 {
    public static final int CONTEXT_FIELD_NUMBER = 1;
    public static final int CRASH_ID_FIELD_NUMBER = 3;
    private static final MobileStacktrace$Crash DEFAULT_INSTANCE;
    public static final int OS_FIELD_NUMBER = 2;
    private static volatile y0<MobileStacktrace$Crash> PARSER = null;
    public static final int RELATIVE_TIME_FIELD_NUMBER = 4;
    public static final int THREAD_REPORT_FIELD_NUMBER = 5;
    private int bitField0_;
    private MobileStacktrace$Context context_;
    private long crashId_;
    private int os_;
    private long relativeTime_;
    private MobileStacktrace$ThreadReport threadReport_;

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$Crash, a> implements r0 {
        public a t(MobileStacktrace$Context mobileStacktrace$Context) {
            k();
            ((MobileStacktrace$Crash) ((GeneratedMessageLite.a) this).b).m(mobileStacktrace$Context);
            return this;
        }

        public a u(long j) {
            k();
            ((MobileStacktrace$Crash) ((GeneratedMessageLite.a) this).b).n(j);
            return this;
        }

        public a v(ck.a aVar) {
            k();
            ((MobileStacktrace$Crash) ((GeneratedMessageLite.a) this).b).o(aVar);
            return this;
        }

        public a w(long j) {
            k();
            ((MobileStacktrace$Crash) ((GeneratedMessageLite.a) this).b).p(j);
            return this;
        }

        public a x(MobileStacktrace$ThreadReport mobileStacktrace$ThreadReport) {
            k();
            ((MobileStacktrace$Crash) ((GeneratedMessageLite.a) this).b).q(mobileStacktrace$ThreadReport);
            return this;
        }

        private a() {
            super(MobileStacktrace$Crash.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$Crash mobileStacktrace$Crash = new MobileStacktrace$Crash();
        DEFAULT_INSTANCE = mobileStacktrace$Crash;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$Crash.class, mobileStacktrace$Crash);
    }

    private MobileStacktrace$Crash() {
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static MobileStacktrace$Crash l(byte[] bArr) {
        return (MobileStacktrace$Crash) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(MobileStacktrace$Context mobileStacktrace$Context) {
        mobileStacktrace$Context.getClass();
        this.context_ = mobileStacktrace$Context;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(long j) {
        this.crashId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(ck.a aVar) {
        this.os_ = aVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(long j) {
        this.relativeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(MobileStacktrace$ThreadReport mobileStacktrace$ThreadReport) {
        mobileStacktrace$ThreadReport.getClass();
        this.threadReport_ = mobileStacktrace$ThreadReport;
        this.bitField0_ |= 2;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$Crash();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u0003\u0004\u0003\u0005ဉ\u0001", new Object[]{"bitField0_", "context_", "os_", "crashId_", "relativeTime_", "threadReport_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<MobileStacktrace$Crash> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (MobileStacktrace$Crash.class) {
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

    public MobileStacktrace$Context h() {
        MobileStacktrace$Context mobileStacktrace$Context = this.context_;
        return mobileStacktrace$Context == null ? MobileStacktrace$Context.h() : mobileStacktrace$Context;
    }

    public long i() {
        return this.crashId_;
    }

    public long j() {
        return this.relativeTime_;
    }
}
