package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Timestamp;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CommonProtos$PageviewInfo extends GeneratedMessageLite<CommonProtos$PageviewInfo, a> implements r0 {
    public static final int COMPONENT_OR_CLASS_NAME_FIELD_NUMBER = 3;
    private static final CommonProtos$PageviewInfo DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile y0<CommonProtos$PageviewInfo> PARSER = null;
    public static final int PREVIOUS_PAGE_FIELD_NUMBER = 7;
    public static final int PROPERTIES_FIELD_NUMBER = 8;
    public static final int SOURCE_PROPERTIES_FIELD_NUMBER = 6;
    public static final int TIME_FIELD_NUMBER = 2;
    public static final int TITLE_FIELD_NUMBER = 4;
    public static final int URL_FIELD_NUMBER = 5;
    private int bitField0_;
    private Timestamp time_;
    private Url url_;
    private k0<String, CommonProtos$Value> sourceProperties_ = k0.h();
    private k0<String, CommonProtos$Value> properties_ = k0.h();
    private String id_ = "";
    private String componentOrClassName_ = "";
    private String title_ = "";
    private String previousPage_ = "";

    public static final class Url extends GeneratedMessageLite<Url, a> implements r0 {
        private static final Url DEFAULT_INSTANCE;
        public static final int DOMAIN_FIELD_NUMBER = 1;
        public static final int HASH_FIELD_NUMBER = 4;
        private static volatile y0<Url> PARSER = null;
        public static final int PATH_FIELD_NUMBER = 2;
        public static final int QUERY_FIELD_NUMBER = 3;
        private String domain_ = "";
        private String path_ = "";
        private String query_ = "";
        private String hash_ = "";

        public static final class a extends GeneratedMessageLite.a<Url, a> implements r0 {
            /* synthetic */ a(io.heap.core.common.proto.a aVar) {
                this();
            }

            private a() {
                super(Url.DEFAULT_INSTANCE);
            }
        }

        static {
            Url url = new Url();
            DEFAULT_INSTANCE = url;
            GeneratedMessageLite.registerDefaultInstance(Url.class, url);
        }

        private Url() {
        }

        protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
            io.heap.core.common.proto.a aVar = null;
            switch (i) {
                case 1:
                    return new Url();
                case 2:
                    return new a(aVar);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"domain_", "path_", "query_", "hash_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Url> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Url.class) {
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

    public static final class a extends GeneratedMessageLite.a<CommonProtos$PageviewInfo, a> implements r0 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$PageviewInfo.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
    }

    private static final class c {
        static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
    }

    static {
        CommonProtos$PageviewInfo commonProtos$PageviewInfo = new CommonProtos$PageviewInfo();
        DEFAULT_INSTANCE = commonProtos$PageviewInfo;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$PageviewInfo.class, commonProtos$PageviewInfo);
    }

    private CommonProtos$PageviewInfo() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$PageviewInfo();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0002\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ለ\u0001\u0004ለ\u0002\u0005ဉ\u0003\u00062\u0007ለ\u0004\b2", new Object[]{"bitField0_", "id_", "time_", "componentOrClassName_", "title_", "url_", "sourceProperties_", c.a, "previousPage_", "properties_", b.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<CommonProtos$PageviewInfo> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (CommonProtos$PageviewInfo.class) {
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
