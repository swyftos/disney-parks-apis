package com.disney.wdpro.hawkeye.ui.scanner;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.k;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/f;", "Landroidx/lifecycle/r1;", "Lws/a;", "nfcScanUseCase", "Lvy/a;", "analyticsHelper", "<init>", "(Lws/a;Lvy/a;)V", "Lkotlinx/coroutines/f2;", "x", "()Lkotlinx/coroutines/f2;", "", "v", "()V", "y", "Lws/a;", "Lvy/a;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;", "_deviceInformationLiveData", "Landroidx/lifecycle/r0;", "deviceInformationListeningJob", "Lkotlinx/coroutines/f2;", "Landroidx/lifecycle/m0;", "w", "()Landroidx/lifecycle/m0;", "deviceInformationLiveData", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeNfcDeviceScanningViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeNfcDeviceScanningViewModel.kt\ncom/disney/wdpro/hawkeye/ui/scanner/HawkeyeNfcDeviceScanningViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class f extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<a> _deviceInformationLiveData;

    @NotNull
    private final vy.a analyticsHelper;

    @Nullable
    private f2 deviceInformationListeningJob;

    @NotNull
    private final ws.a nfcScanUseCase;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;", "", "<init>", "()V", "a", "c", "b", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.scanner.f$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;", "Lfu/a;", "readerResponse", "<init>", "(Lfu/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lfu/a;", "a", "()Lfu/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeviceScanned extends a {
            public static final int $stable = 8;

            @NotNull
            private final fu.a readerResponse;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceScanned(@NotNull fu.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "readerResponse");
                this.readerResponse = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final fu.a getReaderResponse() {
                return this.readerResponse;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeviceScanned) && Intrinsics.areEqual(this.readerResponse, ((DeviceScanned) other).readerResponse);
            }

            public int hashCode() {
                return this.readerResponse.hashCode();
            }

            @NotNull
            public String toString() {
                return "DeviceScanned(readerResponse=" + this.readerResponse + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.scanner.f$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;", "Lxy/a;", "type", "<init>", "(Lxy/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lxy/a;", "a", "()Lxy/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NfcError extends a {
            public static final int $stable = 0;

            @NotNull
            private final xy.a type;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NfcError(@NotNull xy.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "type");
                this.type = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final xy.a getType() {
                return this.type;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NfcError) && this.type == ((NfcError) other).type;
            }

            public int hashCode() {
                return this.type.hashCode();
            }

            @NotNull
            public String toString() {
                return "NfcError(type=" + this.type + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/f$a$c;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {
            public static final int $stable = 0;

            @NotNull
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.scanner.HawkeyeNfcDeviceScanningViewModel$startScanningForDevices$1", f = "HawkeyeNfcDeviceScanningViewModel.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.scanner.HawkeyeNfcDeviceScanningViewModel$startScanningForDevices$1$1", f = "HawkeyeNfcDeviceScanningViewModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ ws.a.a $attachResult;
            int label;
            final /* synthetic */ f this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ws.a.a aVar, f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$attachResult = aVar;
                this.this$0 = fVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$attachResult, this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVarA = this.$attachResult.a();
                    this.label = 1;
                    obj = k.D(iVarA, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                fu.a aVar = (fu.a) obj;
                if (aVar == null) {
                    this.this$0._deviceInformationLiveData.setValue(new a.NfcError(xy.a.UNKNOWN));
                } else {
                    this.this$0._deviceInformationLiveData.setValue(new a.DeviceScanned(aVar));
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new b(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f.this.analyticsHelper.c();
                ws.a aVar = f.this.nfcScanUseCase;
                this.label = 1;
                obj = aVar.a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ws.a.a.a aVar2 = (ws.a.a) obj;
            if (aVar2 instanceof ws.a.a.b) {
                f fVar = f.this;
                fVar.deviceInformationListeningJob = kotlinx.coroutines.i.d(s1.a(fVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(aVar2, f.this, null), 3, (Object) null);
            } else {
                if (!(aVar2 instanceof ws.a.a.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                f.this._deviceInformationLiveData.setValue(new a.NfcError(aVar2.a() instanceof com.disney.wdpro.hawkeye.headless.nfc.b.b.b ? xy.a.DISABLED : xy.a.UNKNOWN));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public f(@NotNull ws.a aVar, @NotNull vy.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "nfcScanUseCase");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        this.nfcScanUseCase = aVar;
        this.analyticsHelper = aVar2;
        this._deviceInformationLiveData = new r0<>();
    }

    public final void v() {
        y();
        this.analyticsHelper.b();
        this._deviceInformationLiveData.setValue(a.c.INSTANCE);
    }

    @NotNull
    public final m0<a> w() {
        return this._deviceInformationLiveData;
    }

    @NotNull
    public final f2 x() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    public final void y() {
        f2 f2Var = this.deviceInformationListeningJob;
        if (f2Var != null) {
            if (!f2Var.isActive()) {
                f2Var = null;
            }
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
        }
    }
}
