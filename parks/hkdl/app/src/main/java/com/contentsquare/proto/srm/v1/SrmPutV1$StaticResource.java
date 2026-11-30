package com.contentsquare.proto.srm.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.h;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SrmPutV1$StaticResource extends GeneratedMessageLite<SrmPutV1$StaticResource, a> implements r0 {
    public static final int CONTENT_TYPE_FIELD_NUMBER = 5;
    private static final SrmPutV1$StaticResource DEFAULT_INSTANCE;
    public static final int ENCODING_TYPE_FIELD_NUMBER = 4;
    public static final int FORMAT_FIELD_NUMBER = 3;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile y0<SrmPutV1$StaticResource> PARSER = null;
    public static final int RESOURCE_FIELD_NUMBER = 2;
    private int encodingType_;
    private int format_;
    private String hash_ = C4Constants.LogDomain.DEFAULT;
    private h resource_ = h.b;
    private String contentType_ = C4Constants.LogDomain.DEFAULT;

    public static final class a extends GeneratedMessageLite.a<SrmPutV1$StaticResource, a> implements r0 {
        public a t(String str) {
            k();
            ((SrmPutV1$StaticResource) ((GeneratedMessageLite.a) this).b).g(str);
            return this;
        }

        public a u(String str) {
            k();
            ((SrmPutV1$StaticResource) ((GeneratedMessageLite.a) this).b).h(str);
            return this;
        }

        public a v(h hVar) {
            k();
            ((SrmPutV1$StaticResource) ((GeneratedMessageLite.a) this).b).i(hVar);
            return this;
        }

        private a() {
            super(SrmPutV1$StaticResource.DEFAULT_INSTANCE);
        }
    }

    static {
        SrmPutV1$StaticResource srmPutV1$StaticResource = new SrmPutV1$StaticResource();
        DEFAULT_INSTANCE = srmPutV1$StaticResource;
        GeneratedMessageLite.registerDefaultInstance(SrmPutV1$StaticResource.class, srmPutV1$StaticResource);
    }

    private SrmPutV1$StaticResource() {
    }

    public static a e() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str) {
        str.getClass();
        this.contentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str) {
        str.getClass();
        this.hash_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(h hVar) {
        hVar.getClass();
        this.resource_ = hVar;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = com.contentsquare.proto.srm.v1.a.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SrmPutV1$StaticResource();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f\u0004\f\u0005Ȉ", new Object[]{"hash_", "resource_", "format_", "encodingType_", "contentType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SrmPutV1$StaticResource> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SrmPutV1$StaticResource.class) {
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
