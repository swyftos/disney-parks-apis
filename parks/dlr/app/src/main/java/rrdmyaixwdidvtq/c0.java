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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/inmobile/sse/core/ids/ResilientIdProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "<init>", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResilientIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResilientIdProvider.kt\ncom/inmobile/sse/core/ids/ResilientIdProvider\n+ 2 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImplKt\n*L\n1#1,22:1\n170#2,7:23\n*S KotlinDebug\n*F\n+ 1 ResilientIdProvider.kt\ncom/inmobile/sse/core/ids/ResilientIdProvider\n*L\n18#1:23,7\n*E\n"})
public final class c0 extends jq0.d<String> {

    @NotNull
    private static final a i;
    public static int j = 19;
    public static int k = 1;
    public static int l = 2;
    public static int m;

    @NotNull
    private final jq0.h0 h;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/ids/ResilientIdProvider$Companion;", "", "<init>", "()V", "", "storageKey", "Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i2 = j;
        if (((k + i2) * i2) % l != m) {
            j = j();
            m = 58;
        }
        i = new a(null);
        int i3 = j;
        if (((k + i3) * i3) % l != m) {
            j = j();
            m = 17;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(@NotNull jq0.h0 h0Var) {
        super(rrdmyaixwdidvtq.a.b.a.i(), null, 2, null);
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        this.h = h0Var;
    }

    public static int i() {
        return 0;
    }

    public static int j() {
        return 76;
    }

    public static int k() {
        return 1;
    }

    public static int l() {
        return 2;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super String> continuation) {
        jq0.h0 h0Var = this.h;
        jq0.d0 d0Var = jq0.d0.f10041C041C;
        if (((j + k()) * j) % l() != i()) {
            j = 46;
            m = j();
        }
        String strH = jq0.h0.h(h0Var, d0Var, "f7624b8d-ee15-4ad8-bae4-6a552bb773e5", null, 4, null);
        if (strH == null) {
            strH = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(strH, "randomUUID().toString()");
            int i2 = j;
            if (((k + i2) * i2) % l != m) {
                j = j();
                m = j();
            }
            h0Var.u(d0Var, "f7624b8d-ee15-4ad8-bae4-6a552bb773e5", strH);
            int i3 = j;
            if ((i3 * (k + i3)) % l != 0) {
                j = 22;
                k = j();
            }
        }
        return strH;
    }
}
