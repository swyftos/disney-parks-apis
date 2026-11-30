package com.disney.wdpro.qr_core.scan.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import h50.GetProfileByQRCodeResponse;
import h50.LinkAccountByQRCodeResponse;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020%0 8\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020)0 8\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010$R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020%0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020%0 8\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b/\u0010$R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001fR\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002000 8\u0006¢\u0006\f\n\u0004\b2\u0010\"\u001a\u0004\b3\u0010$R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020%0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001fR\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020%0 8\u0006¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010$¨\u00067"}, d2 = {"Lcom/disney/wdpro/qr_core/scan/ui/a;", "Landroidx/lifecycle/r1;", "", "qrCode", "", "B", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "swid", "Lkotlinx/coroutines/f2;", "y", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "guid", "G", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;)V", "firstName", "lastName", "", "age", "dateOfBirth", "H", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "I", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;)V", "Lcom/disney/wdpro/qr_core/scan/a;", "qrScanManager", "Lcom/disney/wdpro/qr_core/scan/a;", "Ll80/b;", "Lh50/a;", "mProfileSuccess", "Ll80/b;", "Landroidx/lifecycle/m0;", "profileSuccess", "Landroidx/lifecycle/m0;", "D", "()Landroidx/lifecycle/m0;", "Lc50/a;", "mProfileFailure", "profileFailure", "C", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "mQRLinkStatusSucccess", "qrLinkStatusSuccess", "F", "mQRLinkStatusFailure", "qrLinkStatusFailure", "E", "Lh50/d;", "mLinkSuccess", "linkSuccess", "A", "mLinkFailure", "linkFailure", "z", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 {

    @NotNull
    private final m0<c50.a> linkFailure;

    @NotNull
    private final m0<LinkAccountByQRCodeResponse> linkSuccess;

    @NotNull
    private final l80.b<c50.a> mLinkFailure;

    @NotNull
    private final l80.b<LinkAccountByQRCodeResponse> mLinkSuccess;

    @NotNull
    private final l80.b<c50.a> mProfileFailure;

    @NotNull
    private final l80.b<GetProfileByQRCodeResponse> mProfileSuccess;

    @NotNull
    private final l80.b<c50.a> mQRLinkStatusFailure;

    @NotNull
    private final l80.b<QRStatus> mQRLinkStatusSucccess;

    @NotNull
    private final m0<c50.a> profileFailure;

    @NotNull
    private final m0<GetProfileByQRCodeResponse> profileSuccess;

    @NotNull
    private final m0<c50.a> qrLinkStatusFailure;

    @NotNull
    private final m0<QRStatus> qrLinkStatusSuccess;

    @NotNull
    private final com.disney.wdpro.qr_core.scan.a qrScanManager;

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.scan.ui.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.ui.QRCodeScanViewModel$checkQRLinkStatus$1", f = "QRCodeScanViewModel.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0038a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $swid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0038a(AgeBand ageBand, String str, Continuation<? super C0038a> continuation) {
            super(2, continuation);
            this.$ageBand = ageBand;
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0038a(this.$ageBand, this.$swid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            l80.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    l80.b bVar2 = a.this.mQRLinkStatusSucccess;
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
                    bVar = (l80.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (c50.b e) {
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
            l80.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    l80.b bVar2 = a.this.mProfileSuccess;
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
                    bVar = (l80.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (c50.b e) {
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
            l80.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    l80.b bVar2 = a.this.mLinkSuccess;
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
                    bVar = (l80.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (c50.b e) {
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
            l80.b bVar;
            c50.b bVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    l80.b bVar3 = a.this.mLinkSuccess;
                    com.disney.wdpro.qr_core.scan.a aVar = a.this.qrScanManager;
                    AgeBand ageBand = this.$ageBand;
                    String str = this.$qrCode;
                    String str2 = this.$firstName;
                    String str3 = this.$lastName;
                    int i2 = this.$age;
                    String str4 = this.$dateOfBirth;
                    this.L$0 = bVar3;
                    this.label = 1;
                    dVar = this;
                    try {
                        Object objM = aVar.m(ageBand, str, str2, str3, i2, str4, dVar);
                        if (objM == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bVar = bVar3;
                        obj = objM;
                    } catch (c50.b e) {
                        e = e;
                        bVar2 = e;
                        a.this.mLinkFailure.postValue(bVar2.getErrorCode());
                    }
                } catch (c50.b e2) {
                    e = e2;
                    dVar = this;
                    bVar2 = e;
                    a.this.mLinkFailure.postValue(bVar2.getErrorCode());
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (l80.b) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    dVar = this;
                } catch (c50.b e3) {
                    bVar2 = e3;
                    dVar = this;
                    a.this.mLinkFailure.postValue(bVar2.getErrorCode());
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
            l80.b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    l80.b bVar2 = a.this.mLinkSuccess;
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
                    bVar = (l80.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                bVar.postValue(obj);
            } catch (c50.b e) {
                a.this.mLinkFailure.postValue(e.getErrorCode());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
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
    public final m0<c50.a> C() {
        return this.profileFailure;
    }

    @NotNull
    public final m0<GetProfileByQRCodeResponse> D() {
        return this.profileSuccess;
    }

    @NotNull
    public final m0<c50.a> E() {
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
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C0038a(ageBand, swid, null), 3, (Object) null);
    }

    @NotNull
    public final m0<c50.a> z() {
        return this.linkFailure;
    }
}
