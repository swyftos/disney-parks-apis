package com.contentsquare.proto.mobilestacktrace.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006 "}, d2 = {"Lcom/contentsquare/proto/mobilestacktrace/v1/c;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context$a;)V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;", "a", "()Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context$a;", ResidentOffersDataFactory.EMPTY_STRING, "value", "getProjectId", "()I", "c", "(I)V", "projectId", "getSessionNumber", "d", "sessionNumber", "getViewNumber", "f", "viewNumber", ResidentOffersDataFactory.EMPTY_STRING, "getUserId", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "userId", "getErrorSource", "b", "errorSource", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final MobileStacktrace$Context.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.mobilestacktrace.v1.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/mobilestacktrace/v1/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context$a;", "builder", "Lcom/contentsquare/proto/mobilestacktrace/v1/c;", "a", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context$a;)Lcom/contentsquare/proto/mobilestacktrace/v1/c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ c a(MobileStacktrace$Context.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new c(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ c(MobileStacktrace$Context.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ MobileStacktrace$Context a() {
        GeneratedMessageLite generatedMessageLiteF = this._builder.f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "_builder.build()");
        return (MobileStacktrace$Context) generatedMessageLiteF;
    }

    @JvmName(name = "setErrorSource")
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.u(str);
    }

    @JvmName(name = "setProjectId")
    public final void c(int i) {
        this._builder.v(i);
    }

    @JvmName(name = "setSessionNumber")
    public final void d(int i) {
        this._builder.w(i);
    }

    @JvmName(name = "setUserId")
    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this._builder.x(str);
    }

    @JvmName(name = "setViewNumber")
    public final void f(int i) {
        this._builder.y(i);
    }

    private c(MobileStacktrace$Context.a aVar) {
        this._builder = aVar;
    }
}
