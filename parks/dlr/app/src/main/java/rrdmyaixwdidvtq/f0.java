package rrdmyaixwdidvtq;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/core/ids/AFATokenProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Lcom/inmobile/sse/core/InMobileService;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "generateAFAToken", "()Ljava/lang/String;", "getAFAToken", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAFATokenProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFATokenProvider.kt\ncom/inmobile/sse/core/ids/AFATokenProvider\n+ 2 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImplKt\n*L\n1#1,35:1\n170#2,7:36\n*S KotlinDebug\n*F\n+ 1 AFATokenProvider.kt\ncom/inmobile/sse/core/ids/AFATokenProvider\n*L\n22#1:36,7\n*E\n"})
public final class f0 extends jq0.d<String> implements jq0.q0 {

    @NotNull
    private static final a i = new a(null);
    public static int j = 37;
    public static int k = 0;
    public static int l = 1;
    public static int m = 2;

    @NotNull
    private final jq0.h0 h;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/ids/AFATokenProvider$Companion;", "", "<init>", "()V", "", "storageKey_AFAToken", "Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i2 = j;
        if ((i2 * (l + i2)) % i() != 0) {
            j = 42;
            k = 52;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(@NotNull jq0.h0 h0Var) {
        super(rrdmyaixwdidvtq.a.b.a.d(), null, 2, null);
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        this.h = h0Var;
    }

    public static int i() {
        return 2;
    }

    public static int j() {
        return 42;
    }

    public static int k() {
        return 1;
    }

    private final String m() {
        jq0.h0 h0Var = this.h;
        jq0.d0 d0Var = jq0.d0.f10041C041C;
        int i2 = j;
        int i3 = l;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % m != k) {
            j = j();
            k = j();
        }
        if ((i2 * i4) % i() != 0) {
            j = 53;
            k = 90;
        }
        return jq0.h0.h(h0Var, d0Var, "5230360F-22E4-46B8-AA27-DB912BB29E9F", null, 4, null);
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        String strM = m();
        int i2 = j;
        if (((k() + i2) * i2) % m != 0) {
            j = j();
            k = 19;
        }
        int i3 = l;
        int i4 = j;
        if ((i4 * (k() + i4)) % m != 0) {
            j = j();
            k = j();
        }
        if (((i2 + i3) * j) % m != k) {
            j = j();
            k = j();
        }
        return strM;
    }

    @NotNull
    public final String l() {
        jq0.h0 h0Var = this.h;
        jq0.d0 d0Var = jq0.d0.f10041C041C;
        String strH = jq0.h0.h(h0Var, d0Var, "5230360F-22E4-46B8-AA27-DB912BB29E9F", null, 4, null);
        if (strH == null) {
            strH = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(strH, "randomUUID().toString()");
            h0Var.u(d0Var, "5230360F-22E4-46B8-AA27-DB912BB29E9F", strH);
        }
        int i2 = j;
        if ((i2 * (l + i2)) % m != 0) {
            j = j();
            k = 22;
        }
        int i3 = j;
        if ((i3 * (l + i3)) % m != 0) {
            j = j();
            k = j();
        }
        return strH;
    }
}
