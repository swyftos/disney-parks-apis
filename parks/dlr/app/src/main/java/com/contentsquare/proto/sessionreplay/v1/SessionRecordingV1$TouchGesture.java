package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$TouchGesture extends GeneratedMessageLite<SessionRecordingV1$TouchGesture, a> implements l1 {
    private static final SessionRecordingV1$TouchGesture DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$TouchGesture> PARSER = null;
    public static final int UNIX_TIMESTAMPS_MS_FIELD_NUMBER = 1;
    public static final int X_POSITIONS_FIELD_NUMBER = 2;
    public static final int Y_POSITIONS_FIELD_NUMBER = 3;
    private int unixTimestampsMsMemoizedSerializedSize = -1;
    private int xPositionsMemoizedSerializedSize = -1;
    private int yPositionsMemoizedSerializedSize = -1;
    private m0.i unixTimestampsMs_ = GeneratedMessageLite.emptyLongList();
    private m0.g xPositions_ = GeneratedMessageLite.emptyIntList();
    private m0.g yPositions_ = GeneratedMessageLite.emptyIntList();

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$TouchGesture, a> implements l1 {
        public a u(Iterable<? extends Long> iterable) {
            i();
            ((SessionRecordingV1$TouchGesture) ((GeneratedMessageLite.a) this).b).e(iterable);
            return this;
        }

        public a v(Iterable<? extends Integer> iterable) {
            i();
            ((SessionRecordingV1$TouchGesture) ((GeneratedMessageLite.a) this).b).f(iterable);
            return this;
        }

        public a w(Iterable<? extends Integer> iterable) {
            i();
            ((SessionRecordingV1$TouchGesture) ((GeneratedMessageLite.a) this).b).g(iterable);
            return this;
        }

        public List<Long> x() {
            return Collections.unmodifiableList(((SessionRecordingV1$TouchGesture) ((GeneratedMessageLite.a) this).b).k());
        }

        public List<Integer> y() {
            return Collections.unmodifiableList(((SessionRecordingV1$TouchGesture) ((GeneratedMessageLite.a) this).b).l());
        }

        public List<Integer> z() {
            return Collections.unmodifiableList(((SessionRecordingV1$TouchGesture) ((GeneratedMessageLite.a) this).b).m());
        }

        private a() {
            super(SessionRecordingV1$TouchGesture.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$TouchGesture sessionRecordingV1$TouchGesture = new SessionRecordingV1$TouchGesture();
        DEFAULT_INSTANCE = sessionRecordingV1$TouchGesture;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$TouchGesture.class, sessionRecordingV1$TouchGesture);
    }

    private SessionRecordingV1$TouchGesture() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Iterable<? extends Long> iterable) {
        h();
        com.google.protobuf.b.addAll(iterable, this.unixTimestampsMs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Iterable<? extends Integer> iterable) {
        i();
        com.google.protobuf.b.addAll(iterable, this.xPositions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Iterable<? extends Integer> iterable) {
        j();
        com.google.protobuf.b.addAll(iterable, this.yPositions_);
    }

    private void h() {
        m0.i iVar = this.unixTimestampsMs_;
        if (iVar.isModifiable()) {
            return;
        }
        this.unixTimestampsMs_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    private void i() {
        m0.g gVar = this.xPositions_;
        if (gVar.isModifiable()) {
            return;
        }
        this.xPositions_ = GeneratedMessageLite.mutableCopy(gVar);
    }

    private void j() {
        m0.g gVar = this.yPositions_;
        if (gVar.isModifiable()) {
            return;
        }
        this.yPositions_ = GeneratedMessageLite.mutableCopy(gVar);
    }

    public static a n() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$TouchGesture();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0000\u0001&\u0002/\u0003/", new Object[]{"unixTimestampsMs_", "xPositions_", "yPositions_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$TouchGesture> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$TouchGesture.class) {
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

    public List<Long> k() {
        return this.unixTimestampsMs_;
    }

    public List<Integer> l() {
        return this.xPositions_;
    }

    public List<Integer> m() {
        return this.yPositions_;
    }
}
