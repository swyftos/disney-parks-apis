package com.disney.wdpro.qr_core.scan.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t50.GetProfileByQRCodeResponse;
import t50.LinkAccountByQRCodeResponse;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010!R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\"8\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b.\u0010&R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020'0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010!R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010&R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010!R\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002020\"8\u0006¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b5\u0010&R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020'0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010!R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\f\n\u0004\b7\u0010$\u001a\u0004\b8\u0010&¨\u00069"}, d2 = {"Lcom/disney/wdpro/qr_core/scan/ui/a;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/qr_core/scan/a;", "qrScanManager", "<init>", "(Lcom/disney/wdpro/qr_core/scan/a;)V", "", "qrCode", "", "B", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "swid", "Lkotlinx/coroutines/f2;", "y", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "guid", "G", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;)V", "firstName", "lastName", "", "age", "dateOfBirth", "H", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "I", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;)V", "Lcom/disney/wdpro/qr_core/scan/a;", "Lm90/b;", "Lt50/a;", "mProfileSuccess", "Lm90/b;", "Landroidx/lifecycle/m0;", "profileSuccess", "Landroidx/lifecycle/m0;", "D", "()Landroidx/lifecycle/m0;", "Lp50/b;", "mProfileFailure", "profileFailure", "C", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "mQRLinkStatusSucccess", "qrLinkStatusSuccess", "F", "mQRLinkStatusFailure", "qrLinkStatusFailure", "E", "Lt50/d;", "mLinkSuccess", "linkSuccess", "A", "mLinkFailure", "linkFailure", "z", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 {

    @NotNull
    private final m0<p50.b> linkFailure;

    @NotNull
    private final m0<LinkAccountByQRCodeResponse> linkSuccess;

    @NotNull
    private final m90.b<p50.b> mLinkFailure;

    @NotNull
    private final m90.b<LinkAccountByQRCodeResponse> mLinkSuccess;

    @NotNull
    private final m90.b<p50.b> mProfileFailure;

    @NotNull
    private final m90.b<GetProfileByQRCodeResponse> mProfileSuccess;

    @NotNull
    private final m90.b<p50.b> mQRLinkStatusFailure;

    @NotNull
    private final m90.b<QRStatus> mQRLinkStatusSucccess;

    @NotNull
    private final m0<p50.b> profileFailure;

    @NotNull
    private final m0<GetProfileByQRCodeResponse> profileSuccess;

    @NotNull
    private final m0<p50.b> qrLinkStatusFailure;

    @NotNull
    private final m0<QRStatus> qrLinkStatusSuccess;

    @NotNull
    private final com.disney.wdpro.qr_core.scan.a qrScanManager;

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.scan.ui.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.ui.QRCodeScanViewModel$checkQRLinkStatus$1", f = "QRCodeScanViewModel.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0039a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $swid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0039a(AgeBand ageBand, String str, Continuation<? super C0039a> continuation) {
            super(2, continuation);
            this.$ageBand = ageBand;
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0039a(this.$ageBand, this.$swid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            m90.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    m90.b bVar2 = a.this.mQRLinkStatusSucccess;
                    com.disney.wdpro.qr_core.scan.a aVar = a.this.qrScanManager;
                    AgeBand ageBand = this.$ageBand;
                    String str = this.$swid;
                    this.L$0 = bVar2;
                    this.label = 1;
                    Object objF = aVar.f(ageBand, str, this);
                    if (objF == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = objF;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (m90.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (p50.c e) {
                a.this.mQRLinkStatusFailure.postValue(e.getErrorCode());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.ui.QRCodeScanViewModel$getProfileByQrCode$1", f = "QRCodeScanViewModel.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $qrCode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$qrCode = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.$qrCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            m90.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    m90.b bVar2 = a.this.mProfileSuccess;
                    com.disney.wdpro.qr_core.scan.a aVar = a.this.qrScanManager;
                    String str = this.$qrCode;
                    this.L$0 = bVar2;
                    this.label = 1;
                    Object objI = aVar.i(str, this);
                    if (objI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = objI;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (m90.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (p50.c e) {
                a.this.mProfileFailure.postValue(e.getErrorCode());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.ui.QRCodeScanViewModel$linkFriendByQrCode$1", f = "QRCodeScanViewModel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $guid;
        final /* synthetic */ String $qrCode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AgeBand ageBand, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$ageBand = ageBand;
            this.$guid = str;
            this.$qrCode = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(this.$ageBand, this.$guid, this.$qrCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            m90.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    m90.b bVar2 = a.this.mLinkSuccess;
                    com.disney.wdpro.qr_core.scan.a aVar = a.this.qrScanManager;
                    AgeBand ageBand = this.$ageBand;
                    String str = this.$guid;
                    String str2 = this.$qrCode;
                    this.L$0 = bVar2;
                    this.label = 1;
                    Object objL = aVar.l(ageBand, str, str2, this);
                    if (objL == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = objL;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (m90.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (p50.c e) {
                a.this.mLinkFailure.postValue(e.getErrorCode());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.ui.QRCodeScanViewModel$linkNewFriendByQrCode$1", f = "QRCodeScanViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $age;
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $dateOfBirth;
        final /* synthetic */ String $firstName;
        final /* synthetic */ String $lastName;
        final /* synthetic */ String $qrCode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(AgeBand ageBand, String str, String str2, String str3, int i, String str4, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$ageBand = ageBand;
            this.$qrCode = str;
            this.$firstName = str2;
            this.$lastName = str3;
            this.$age = i;
            this.$dateOfBirth = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(this.$ageBand, this.$qrCode, this.$firstName, this.$lastName, this.$age, this.$dateOfBirth, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            d dVar;
            m90.b bVar;
            p50.c cVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    m90.b bVar2 = a.this.mLinkSuccess;
                    com.disney.wdpro.qr_core.scan.a aVar = a.this.qrScanManager;
                    AgeBand ageBand = this.$ageBand;
                    String str = this.$qrCode;
                    String str2 = this.$firstName;
                    String str3 = this.$lastName;
                    int i2 = this.$age;
                    String str4 = this.$dateOfBirth;
                    this.L$0 = bVar2;
                    this.label = 1;
                    dVar = this;
                    try {
                        Object objM = aVar.m(ageBand, str, str2, str3, i2, str4, dVar);
                        if (objM == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bVar = bVar2;
                        obj = objM;
                    } catch (p50.c e) {
                        e = e;
                        cVar = e;
                        a.this.mLinkFailure.postValue(cVar.getErrorCode());
                    }
                } catch (p50.c e2) {
                    e = e2;
                    dVar = this;
                    cVar = e;
                    a.this.mLinkFailure.postValue(cVar.getErrorCode());
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (m90.b) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    dVar = this;
                } catch (p50.c e3) {
                    cVar = e3;
                    dVar = this;
                    a.this.mLinkFailure.postValue(cVar.getErrorCode());
                }
            }
            bVar.postValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.ui.QRCodeScanViewModel$linkRegisteredGuestByQrCode$1", f = "QRCodeScanViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $qrCode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AgeBand ageBand, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$ageBand = ageBand;
            this.$qrCode = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.$ageBand, this.$qrCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            m90.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    m90.b bVar2 = a.this.mLinkSuccess;
                    com.disney.wdpro.qr_core.scan.a aVar = a.this.qrScanManager;
                    AgeBand ageBand = this.$ageBand;
                    String str = this.$qrCode;
                    this.L$0 = bVar2;
                    this.label = 1;
                    Object objN = aVar.n(ageBand, str, this);
                    if (objN == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = objN;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (m90.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (p50.c e) {
                a.this.mLinkFailure.postValue(e.getErrorCode());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull com.disney.wdpro.qr_core.scan.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "qrScanManager");
        this.qrScanManager = aVar;
        m90.b<GetProfileByQRCodeResponse> bVar = new m90.b<>();
        this.mProfileSuccess = bVar;
        this.profileSuccess = bVar;
        m90.b<p50.b> bVar2 = new m90.b<>();
        this.mProfileFailure = bVar2;
        this.profileFailure = bVar2;
        m90.b<QRStatus> bVar3 = new m90.b<>();
        this.mQRLinkStatusSucccess = bVar3;
        this.qrLinkStatusSuccess = bVar3;
        m90.b<p50.b> bVar4 = new m90.b<>();
        this.mQRLinkStatusFailure = bVar4;
        this.qrLinkStatusFailure = bVar4;
        m90.b<LinkAccountByQRCodeResponse> bVar5 = new m90.b<>();
        this.mLinkSuccess = bVar5;
        this.linkSuccess = bVar5;
        m90.b<p50.b> bVar6 = new m90.b<>();
        this.mLinkFailure = bVar6;
        this.linkFailure = bVar6;
    }

    @NotNull
    public final m0<LinkAccountByQRCodeResponse> A() {
        return this.linkSuccess;
    }

    public final void B(@NotNull String qrCode) {
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new b(qrCode, null), 3, (Object) null);
    }

    @NotNull
    public final m0<p50.b> C() {
        return this.profileFailure;
    }

    @NotNull
    public final m0<GetProfileByQRCodeResponse> D() {
        return this.profileSuccess;
    }

    @NotNull
    public final m0<p50.b> E() {
        return this.qrLinkStatusFailure;
    }

    @NotNull
    public final m0<QRStatus> F() {
        return this.qrLinkStatusSuccess;
    }

    public final void G(@NotNull AgeBand ageBand, @NotNull String qrCode, @NotNull String guid) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        Intrinsics.checkNotNullParameter(guid, "guid");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new c(ageBand, guid, qrCode, null), 3, (Object) null);
    }

    public final void H(@NotNull AgeBand ageBand, @NotNull String qrCode, @NotNull String firstName, @NotNull String lastName, int age, @Nullable String dateOfBirth) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new d(ageBand, qrCode, firstName, lastName, age, dateOfBirth, null), 3, (Object) null);
    }

    public final void I(@NotNull AgeBand ageBand, @NotNull String qrCode) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new e(ageBand, qrCode, null), 3, (Object) null);
    }

    @NotNull
    public final f2 y(@NotNull AgeBand ageBand, @NotNull String swid) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        Intrinsics.checkNotNullParameter(swid, "swid");
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C0039a(ageBand, swid, null), 3, (Object) null);
    }

    @NotNull
    public final m0<p50.b> z() {
        return this.linkFailure;
    }
}
