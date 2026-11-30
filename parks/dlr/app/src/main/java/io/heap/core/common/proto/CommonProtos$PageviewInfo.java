package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.r2;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class CommonProtos$PageviewInfo extends GeneratedMessageLite<CommonProtos$PageviewInfo, a> implements l1 {
    public static final int COMPONENT_OR_CLASS_NAME_FIELD_NUMBER = 3;
    private static final CommonProtos$PageviewInfo DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile y1<CommonProtos$PageviewInfo> PARSER = null;
    public static final int PREVIOUS_PAGE_FIELD_NUMBER = 7;
    public static final int PROPERTIES_FIELD_NUMBER = 8;
    public static final int SOURCE_PROPERTIES_FIELD_NUMBER = 6;
    public static final int TIME_FIELD_NUMBER = 2;
    public static final int TITLE_FIELD_NUMBER = 4;
    public static final int URL_FIELD_NUMBER = 5;
    private int bitField0_;
    private r2 time_;
    private Url url_;
    private b1<String, CommonProtos$Value> sourceProperties_ = b1.i();
    private b1<String, CommonProtos$Value> properties_ = b1.i();
    private String id_ = Utils.Str.EMPTY_STRING;
    private String componentOrClassName_ = Utils.Str.EMPTY_STRING;
    private String title_ = Utils.Str.EMPTY_STRING;
    private String previousPage_ = Utils.Str.EMPTY_STRING;

    public static final class Url extends GeneratedMessageLite<Url, a> implements l1 {
        private static final Url DEFAULT_INSTANCE;
        public static final int DOMAIN_FIELD_NUMBER = 1;
        public static final int HASH_FIELD_NUMBER = 4;
        private static volatile y1<Url> PARSER = null;
        public static final int PATH_FIELD_NUMBER = 2;
        public static final int QUERY_FIELD_NUMBER = 3;
        private String domain_ = Utils.Str.EMPTY_STRING;
        private String path_ = Utils.Str.EMPTY_STRING;
        private String query_ = Utils.Str.EMPTY_STRING;
        private String hash_ = Utils.Str.EMPTY_STRING;

        public static final class a extends GeneratedMessageLite.a<Url, a> implements l1 {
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
                    y1<Url> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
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

    public static final class a extends GeneratedMessageLite.a<CommonProtos$PageviewInfo, a> implements l1 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$PageviewInfo.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final z0<String, CommonProtos$Value> a = z0.d(e3.b.STRING, Utils.Str.EMPTY_STRING, e3.b.MESSAGE, CommonProtos$Value.b());
    }

    private static final class c {
        static final z0<String, CommonProtos$Value> a = z0.d(e3.b.STRING, Utils.Str.EMPTY_STRING, e3.b.MESSAGE, CommonProtos$Value.b());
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
                y1<CommonProtos$PageviewInfo> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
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
