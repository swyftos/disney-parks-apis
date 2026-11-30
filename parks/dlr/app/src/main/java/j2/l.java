package j2;

import apptentive.com.android.feedback.Apptentive;
import be.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR/\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\bR/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\fR\u001b\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001b\u0010%\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 R\u001b\u0010(\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 ¨\u0006)"}, d2 = {"Lfe/l;", "Lfe/k;", "<init>", "()V", "Lbe/j;", "composition", "", "k", "(Lbe/j;)V", "", "error", "q", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/x;", "a", "Lkotlinx/coroutines/x;", "compositionDeferred", "<set-?>", "b", "Ln1/b2;", "v", "()Lbe/j;", "C", "value", "c", "s", "()Ljava/lang/Throwable;", "B", "", "d", "Ln1/v4;", "isLoading", "()Z", "e", "z", "isComplete", "f", "isFailure", "g", "A", "isSuccess", "lottie-compose_release"}, k = 1, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieCompositionResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieCompositionResult.kt\ncom/airbnb/lottie/compose/LottieCompositionResultImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,128:1\n81#2:129\n107#2,2:130\n81#2:132\n107#2,2:133\n81#2:135\n81#2:136\n81#2:137\n81#2:138\n*S KotlinDebug\n*F\n+ 1 LottieCompositionResult.kt\ncom/airbnb/lottie/compose/LottieCompositionResultImpl\n*L\n95#1:129\n95#1:130,2\n98#1:132\n98#1:133,2\n101#1:135\n103#1:136\n105#1:137\n107#1:138\n*E\n"})
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final x<j> compositionDeferred = z.c((f2) null, 1, (Object) null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final b2 value = j4.i((Object) null, (i4) null, 2, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b2 error = j4.i((Object) null, (i4) null, 2, (Object) null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final v4 isLoading = j4.d(new c());

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final v4 isComplete = j4.d(new a());

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final v4 isFailure = j4.d(new b());

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final v4 isSuccess = j4.d(new d());

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class a extends Lambda implements Function0<Boolean> {
        a() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m218invoke() {
            return Boolean.valueOf((l.this.getValue() == null && l.this.s() == null) ? false : true);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class b extends Lambda implements Function0<Boolean> {
        b() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m219invoke() {
            return Boolean.valueOf(l.this.s() != null);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class c extends Lambda implements Function0<Boolean> {
        c() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m220invoke() {
            return Boolean.valueOf(l.this.getValue() == null && l.this.s() == null);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class d extends Lambda implements Function0<Boolean> {
        d() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m221invoke() {
            return Boolean.valueOf(l.this.getValue() != null);
        }
    }

    private void B(Throwable th) {
        this.error.setValue(th);
    }

    private void C(j jVar) {
        this.value.setValue(jVar);
    }

    public boolean A() {
        return ((Boolean) this.isSuccess.getValue()).booleanValue();
    }

    public final synchronized void k(@NotNull j composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        if (z()) {
            return;
        }
        C(composition);
        this.compositionDeferred.D(composition);
    }

    public final synchronized void q(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (z()) {
            return;
        }
        B(error);
        this.compositionDeferred.a(error);
    }

    @Nullable
    public Throwable s() {
        return (Throwable) this.error.getValue();
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public j getValue() {
        return (j) this.value.getValue();
    }

    public boolean z() {
        return ((Boolean) this.isComplete.getValue()).booleanValue();
    }
}
