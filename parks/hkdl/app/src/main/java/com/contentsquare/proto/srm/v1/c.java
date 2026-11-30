package com.contentsquare.proto.srm.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@ProtoDslMarker
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001d\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/contentsquare/proto/srm/v1/c;", C4Constants.LogDomain.DEFAULT, "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources$a;)V", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources;", "a", "()Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources;", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResource;", C4Constants.LogDomain.DEFAULT, "values", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources$a;", C4Constants.LogDomain.DEFAULT, "value", "getProjectId", "()I", "f", "(I)V", "projectId", "Lfk/a;", "getPlatform", "()Lfk/a;", "e", "(Lfk/a;)V", "platform", C4Constants.LogDomain.DEFAULT, "getSdkVersion", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", LocationServicesSDKClientVersion.SDK_VERSION_NAME, "getAppVersion", "d", "appVersion", "c", "()Lcom/google/protobuf/kotlin/DslList;", "resources", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SrmPutV1$StaticResources.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.srm.v1.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/srm/v1/c$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources$a;", "builder", "Lcom/contentsquare/proto/srm/v1/c;", "a", "(Lcom/contentsquare/proto/srm/v1/SrmPutV1$StaticResources$a;)Lcom/contentsquare/proto/srm/v1/c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ c a(SrmPutV1$StaticResources.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new c(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ c(SrmPutV1$StaticResources.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ SrmPutV1$StaticResources a() {
        GeneratedMessageLite generatedMessageLiteG = this._builder.g();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteG, "_builder.build()");
        return (SrmPutV1$StaticResources) generatedMessageLiteG;
    }

    @JvmName(name = "addAllResources")
    public final /* synthetic */ void b(DslList dslList, Iterable iterable) {
        Intrinsics.checkNotNullParameter(dslList, "<this>");
        Intrinsics.checkNotNullParameter(iterable, "values");
        this._builder.t(iterable);
    }

    public final /* synthetic */ DslList c() {
        List<SrmPutV1$StaticResource> listU = this._builder.u();
        Intrinsics.checkNotNullExpressionValue(listU, "_builder.getResourcesList()");
        return new DslList(listU);
    }

    @JvmName(name = "setAppVersion")
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.v(str);
    }

    @JvmName(name = "setPlatform")
    public final void e(fk.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "value");
        this._builder.w(aVar);
    }

    @JvmName(name = "setProjectId")
    public final void f(int i) {
        this._builder.x(i);
    }

    @JvmName(name = "setSdkVersion")
    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.y(str);
    }

    private c(SrmPutV1$StaticResources.a aVar) {
        this._builder = aVar;
    }
}
