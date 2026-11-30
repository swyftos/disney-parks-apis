package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$View extends GeneratedMessageLite<SessionRecordingV1$View, a> implements r0 {
    public static final int CHILDREN_FIELD_NUMBER = 4;
    private static final SessionRecordingV1$View DEFAULT_INSTANCE;
    public static final int FORMAT_FIELD_NUMBER = 1;
    public static final int METADATA_FIELD_NUMBER = 5;
    private static volatile y0<SessionRecordingV1$View> PARSER = null;
    public static final int RECORDING_ID_FIELD_NUMBER = 2;
    public static final int STYLE_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.z.i<SessionRecordingV1$View> children_ = GeneratedMessageLite.emptyProtobufList();
    private int format_;
    private SessionRecordingV1$GraphMetadata metadata_;
    private long recordingId_;
    private SessionRecordingV1$ViewStyle style_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$View, a> implements r0 {
        public a t(SessionRecordingV1$View sessionRecordingV1$View) {
            k();
            ((SessionRecordingV1$View) ((GeneratedMessageLite.a) this).b).h(sessionRecordingV1$View);
            return this;
        }

        public List<SessionRecordingV1$View> u() {
            return Collections.unmodifiableList(((SessionRecordingV1$View) ((GeneratedMessageLite.a) this).b).j());
        }

        public a v(b bVar) {
            k();
            ((SessionRecordingV1$View) ((GeneratedMessageLite.a) this).b).l(bVar);
            return this;
        }

        public a w(SessionRecordingV1$GraphMetadata sessionRecordingV1$GraphMetadata) {
            k();
            ((SessionRecordingV1$View) ((GeneratedMessageLite.a) this).b).m(sessionRecordingV1$GraphMetadata);
            return this;
        }

        public a x(long j) {
            k();
            ((SessionRecordingV1$View) ((GeneratedMessageLite.a) this).b).n(j);
            return this;
        }

        public a y(SessionRecordingV1$ViewStyle sessionRecordingV1$ViewStyle) {
            k();
            ((SessionRecordingV1$View) ((GeneratedMessageLite.a) this).b).o(sessionRecordingV1$ViewStyle);
            return this;
        }

        private a() {
            super(SessionRecordingV1$View.DEFAULT_INSTANCE);
        }
    }

    public enum b implements com.google.protobuf.z.c {
        FORMAT_UNSPECIFIED(0),
        FORMAT_WEB_ELEMENT(1),
        FORMAT_NATIVE_VIEW(2),
        FORMAT_WEB_VIEW_CONTAINER(3),
        UNRECOGNIZED(-1);

        public static final int FORMAT_NATIVE_VIEW_VALUE = 2;
        public static final int FORMAT_UNSPECIFIED_VALUE = 0;
        public static final int FORMAT_WEB_ELEMENT_VALUE = 1;
        public static final int FORMAT_WEB_VIEW_CONTAINER_VALUE = 3;
        private static final com.google.protobuf.z.d<b> internalValueMap = new a();
        private final int value;

        public class a implements com.google.protobuf.z.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$View$b$b, reason: collision with other inner class name */
        public static final class C0009b implements com.google.protobuf.z.e {
            static final com.google.protobuf.z.e a = new C0009b();

            private C0009b() {
            }

            public boolean a(int i) {
                return b.forNumber(i) != null;
            }
        }

        b(int i) {
            this.value = i;
        }

        public static b forNumber(int i) {
            if (i == 0) {
                return FORMAT_UNSPECIFIED;
            }
            if (i == 1) {
                return FORMAT_WEB_ELEMENT;
            }
            if (i == 2) {
                return FORMAT_NATIVE_VIEW;
            }
            if (i != 3) {
                return null;
            }
            return FORMAT_WEB_VIEW_CONTAINER;
        }

        public static com.google.protobuf.z.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.z.e internalGetVerifier() {
            return C0009b.a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        SessionRecordingV1$View sessionRecordingV1$View = new SessionRecordingV1$View();
        DEFAULT_INSTANCE = sessionRecordingV1$View;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$View.class, sessionRecordingV1$View);
    }

    private SessionRecordingV1$View() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(SessionRecordingV1$View sessionRecordingV1$View) {
        sessionRecordingV1$View.getClass();
        i();
        this.children_.add(sessionRecordingV1$View);
    }

    private void i() {
        com.google.protobuf.z.i<SessionRecordingV1$View> iVar = this.children_;
        if (iVar.l()) {
            return;
        }
        this.children_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(b bVar) {
        this.format_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(SessionRecordingV1$GraphMetadata sessionRecordingV1$GraphMetadata) {
        sessionRecordingV1$GraphMetadata.getClass();
        this.metadata_ = sessionRecordingV1$GraphMetadata;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(long j) {
        this.recordingId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(SessionRecordingV1$ViewStyle sessionRecordingV1$ViewStyle) {
        sessionRecordingV1$ViewStyle.getClass();
        this.style_ = sessionRecordingV1$ViewStyle;
        this.bitField0_ |= 1;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$View();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\f\u0002\u0010\u0003ဉ\u0000\u0004\u001b\u0005ဉ\u0001", new Object[]{"bitField0_", "format_", "recordingId_", "style_", "children_", SessionRecordingV1$View.class, "metadata_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$View> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$View.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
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

    public List<SessionRecordingV1$View> j() {
        return this.children_;
    }
}
