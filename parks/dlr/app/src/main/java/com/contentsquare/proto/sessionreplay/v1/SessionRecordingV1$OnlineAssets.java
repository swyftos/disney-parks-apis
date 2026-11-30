package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$OnlineAssets extends GeneratedMessageLite<SessionRecordingV1$OnlineAssets, a> implements l1 {
    private static final SessionRecordingV1$OnlineAssets DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$OnlineAssets> PARSER = null;
    public static final int URLS_FIELD_NUMBER = 1;
    private m0.j<String> urls_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$OnlineAssets, a> implements l1 {
        public a u(String str) {
            i();
            ((SessionRecordingV1$OnlineAssets) ((GeneratedMessageLite.a) this).b).c(str);
            return this;
        }

        public List<String> v() {
            return Collections.unmodifiableList(((SessionRecordingV1$OnlineAssets) ((GeneratedMessageLite.a) this).b).e());
        }

        private a() {
            super(SessionRecordingV1$OnlineAssets.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$OnlineAssets sessionRecordingV1$OnlineAssets = new SessionRecordingV1$OnlineAssets();
        DEFAULT_INSTANCE = sessionRecordingV1$OnlineAssets;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$OnlineAssets.class, sessionRecordingV1$OnlineAssets);
    }

    private SessionRecordingV1$OnlineAssets() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        str.getClass();
        d();
        this.urls_.add(str);
    }

    private void d() {
        m0.j<String> jVar = this.urls_;
        if (jVar.isModifiable()) {
            return;
        }
        this.urls_ = GeneratedMessageLite.mutableCopy(jVar);
    }

    public static a f() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$OnlineAssets();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"urls_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$OnlineAssets> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$OnlineAssets.class) {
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

    public List<String> e() {
        return this.urls_;
    }
}
