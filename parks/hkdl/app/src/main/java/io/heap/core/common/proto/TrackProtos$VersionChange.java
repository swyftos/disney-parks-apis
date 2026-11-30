package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$VersionChange extends GeneratedMessageLite<TrackProtos$VersionChange, a> implements r0 {
    public static final int CURRENT_VERSION_FIELD_NUMBER = 2;
    private static final TrackProtos$VersionChange DEFAULT_INSTANCE;
    private static volatile y0<TrackProtos$VersionChange> PARSER = null;
    public static final int PREVIOUS_VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private CommonProtos$ApplicationInfo currentVersion_;
    private CommonProtos$ApplicationInfo previousVersion_;

    public static final class a extends GeneratedMessageLite.a<TrackProtos$VersionChange, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$VersionChange.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$VersionChange trackProtos$VersionChange = new TrackProtos$VersionChange();
        DEFAULT_INSTANCE = trackProtos$VersionChange;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$VersionChange.class, trackProtos$VersionChange);
    }

    private TrackProtos$VersionChange() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$VersionChange();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "previousVersion_", "currentVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$VersionChange> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$VersionChange.class) {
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
}
