package com.contentsquare.proto.srm.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class SrmPutV1$StaticResources extends GeneratedMessageLite<SrmPutV1$StaticResources, a> implements l1 {
    public static final int APP_VERSION_FIELD_NUMBER = 4;
    private static final SrmPutV1$StaticResources DEFAULT_INSTANCE;
    private static volatile y1<SrmPutV1$StaticResources> PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 2;
    public static final int PROJECT_ID_FIELD_NUMBER = 1;
    public static final int RESOURCES_FIELD_NUMBER = 6;
    public static final int SDK_METADATA_FIELD_NUMBER = 5;
    public static final int SDK_VERSION_FIELD_NUMBER = 3;
    private int platform_;
    private int projectId_;
    private String sdkVersion_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String appVersion_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String sdkMetadata_ = ResidentOffersDataFactory.EMPTY_STRING;
    private m0.j<SrmPutV1$StaticResource> resources_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<SrmPutV1$StaticResources, a> implements l1 {
        public a u(Iterable<? extends SrmPutV1$StaticResource> iterable) {
            i();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).g(iterable);
            return this;
        }

        public List<SrmPutV1$StaticResource> v() {
            return Collections.unmodifiableList(((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).i());
        }

        public a w(String str) {
            i();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).k(str);
            return this;
        }

        public a x(hk.a aVar) {
            i();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).l(aVar);
            return this;
        }

        public a y(int i) {
            i();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).m(i);
            return this;
        }

        public a z(String str) {
            i();
            ((SrmPutV1$StaticResources) ((GeneratedMessageLite.a) this).b).n(str);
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
    public void g(Iterable<? extends SrmPutV1$StaticResource> iterable) {
        h();
        com.google.protobuf.b.addAll(iterable, this.resources_);
    }

    private void h() {
        m0.j<SrmPutV1$StaticResource> jVar = this.resources_;
        if (jVar.isModifiable()) {
            return;
        }
        this.resources_ = GeneratedMessageLite.mutableCopy(jVar);
    }

    public static a j() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        str.getClass();
        this.appVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(hk.a aVar) {
        this.platform_ = aVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i) {
        this.projectId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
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
                y1<SrmPutV1$StaticResources> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SrmPutV1$StaticResources.class) {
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

    public List<SrmPutV1$StaticResource> i() {
        return this.resources_;
    }
}
