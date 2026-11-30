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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010%\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/contentsquare/proto/mobilestacktrace/v1/d;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash$a;", "_builder", "<init>", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash$a;)V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "a", "()Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash$a;", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;", "value", "getContext", "()Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;", "b", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Context;)V", "context", "Lek/a;", "getOs", "()Lek/a;", "d", "(Lek/a;)V", "os", ResidentOffersDataFactory.EMPTY_STRING, "getCrashId", "()J", "c", "(J)V", "crashId", "getRelativeTime", "e", "relativeTime", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;", "getThreadReport", "()Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;", "f", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$ThreadReport;)V", "threadReport", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final MobileStacktrace$Crash.a _builder;

    /* JADX INFO: renamed from: com.contentsquare.proto.mobilestacktrace.v1.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/proto/mobilestacktrace/v1/d$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash$a;", "builder", "Lcom/contentsquare/proto/mobilestacktrace/v1/d;", "a", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash$a;)Lcom/contentsquare/proto/mobilestacktrace/v1/d;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @PublishedApi
        public final /* synthetic */ d a(MobileStacktrace$Crash.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return new d(builder, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ d(MobileStacktrace$Crash.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @PublishedApi
    public final /* synthetic */ MobileStacktrace$Crash a() {
        GeneratedMessageLite generatedMessageLiteF = this._builder.f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "_builder.build()");
        return (MobileStacktrace$Crash) generatedMessageLiteF;
    }

    @JvmName(name = "setContext")
    public final void b(MobileStacktrace$Context mobileStacktrace$Context) {
        Intrinsics.checkNotNullParameter(mobileStacktrace$Context, "value");
        this._builder.u(mobileStacktrace$Context);
    }

    @JvmName(name = "setCrashId")
    public final void c(long j) {
        this._builder.v(j);
    }

    @JvmName(name = "setOs")
    public final void d(ek.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "value");
        this._builder.w(aVar);
    }

    @JvmName(name = "setRelativeTime")
    public final void e(long j) {
        this._builder.x(j);
    }

    @JvmName(name = "setThreadReport")
    public final void f(MobileStacktrace$ThreadReport mobileStacktrace$ThreadReport) {
        Intrinsics.checkNotNullParameter(mobileStacktrace$ThreadReport, "value");
        this._builder.y(mobileStacktrace$ThreadReport);
    }

    private d(MobileStacktrace$Crash.a aVar) {
        this._builder = aVar;
    }
}
