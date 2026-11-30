package com.contentsquare.proto.srm.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;
import com.google.protobuf.z;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SrmPutV1$StaticResources extends GeneratedMessageLite<SrmPutV1$StaticResources, a> implements r0 {
    public static final int APP_VERSION_FIELD_NUMBER = 4;
    private static final SrmPutV1$StaticResources DEFAULT_INSTANCE;
    private static volatile y0<SrmPutV1$StaticResources> PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 2;
    public static final int PROJECT_ID_FIELD_NUMBER = 1;
    public static final int RESOURCES_FIELD_NUMBER = 6;
    public static final int SDK_METADATA_FIELD_NUMBER = 5;
    public static final int SDK_VERSION_FIELD_NUMBER = 3;
    private int platform_;
    private int projectId_;
    private String sdkVersion_ = C4Constants.LogDomain.DEFAULT;
    private String appVersion_ = C4Constants.LogDomain.DEFAULT;
    private String sdkMetadata_ = C4Constants.LogDomain.DEFAULT;
    private z.i<SrmPutV1$StaticResource> resources_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<SrmPutV1$StaticResources, a> implements r0 {
        public a t(Iterable<? extends SrmPutV1$StaticResource> iterable) {
            k();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).h(iterable);
            return this;
        }

        public List<SrmPutV1$StaticResource> u() {
            return Collections.unmodifiableList(((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).j());
        }

        public a v(String str) {
            k();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).l(str);
            return this;
        }

        public a w(fk.a aVar) {
            k();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).m(aVar);
            return this;
        }

        public a x(int i) {
            k();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).n(i);
            return this;
        }

        public a y(String str) {
            k();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).o(str);
            return this;
        }

        private a() {
            super(SrmPutV1$StaticResources.DEFAULT_INSTANCE);
        }
    }

    static {
        SrmPutV1$StaticResources srmPutV1$StaticResources = new SrmPutV1$StaticResources();
        DEFAULT_INSTANCE = srmPutV1$StaticResources;
        GeneratedMessageLite.registerDefaultInstance(SrmPutV1$StaticResources.class, srmPutV1$StaticResources);
    }

    private SrmPutV1$StaticResources() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Iterable<? extends SrmPutV1$StaticResource> iterable) {
        i();
        com.google.protobuf.a.addAll(iterable, this.resources_);
    }

    private void i() {
        z.i<SrmPutV1$StaticResource> iVar = this.resources_;
        if (iVar.l()) {
            return;
        }
        this.resources_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        str.getClass();
        this.appVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(fk.a aVar) {
        this.platform_ = aVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i) {
        this.projectId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) {
        str.getClass();
        this.sdkVersion_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = com.contentsquare.proto.srm.v1.a.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SrmPutV1$StaticResources();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u000b\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u001b", new Object[]{"projectId_", "platform_", "sdkVersion_", "appVersion_", "sdkMetadata_", "resources_", SrmPutV1$StaticResource.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SrmPutV1$StaticResources> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SrmPutV1$StaticResources.class) {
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

    public List<SrmPutV1$StaticResource> j() {
        return this.resources_;
    }
}
