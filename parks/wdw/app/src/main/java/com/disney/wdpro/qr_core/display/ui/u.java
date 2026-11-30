package com.disney.wdpro.qr_core.display.ui;

import android.graphics.Bitmap;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.qr_core.display.data.QRCodeData;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R#\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0016R#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00130\u00178\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001bR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00178\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001b¨\u0006'"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/u;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/qr_core/display/data/a;", "manager", "<init>", "(Lcom/disney/wdpro/qr_core/display/data/a;)V", "", "data", "Landroid/graphics/Bitmap;", "D", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "", "y", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;)V", "x", "Lcom/disney/wdpro/qr_core/display/data/a;", "Landroidx/lifecycle/r0;", "Lkotlin/Result;", "Lcom/disney/wdpro/qr_core/display/data/QRCodeData;", "mQRCode", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "qrCode", "Landroidx/lifecycle/m0;", "z", "()Landroidx/lifecycle/m0;", "mQRCodeImage", "qrCodeImage", "A", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "mQRCodeStatus", "qrStatus", "B", "", "mIsLoading", "isLoading", "C", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRShowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRShowViewModel.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n84#1,9:108\n84#1,9:117\n1#2:107\n*S KotlinDebug\n*F\n+ 1 QRShowViewModel.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowViewModel\n*L\n59#1:108,9\n73#1:117,9\n*E\n"})
public final class u extends r1 {

    @NotNull
    private final m0<Boolean> isLoading;

    @NotNull
    private final r0<Boolean> mIsLoading;

    @NotNull
    private final r0<Result<QRCodeData>> mQRCode;

    @NotNull
    private final r0<Result<Bitmap>> mQRCodeImage;

    @NotNull
    private final r0<Result<QRStatus>> mQRCodeStatus;

    @NotNull
    private final com.disney.wdpro.qr_core.display.data.a manager;

    @NotNull
    private final m0<Result<QRCodeData>> qrCode;

    @NotNull
    private final m0<Result<Bitmap>> qrCodeImage;

    @NotNull
    private final m0<Result<QRStatus>> qrStatus;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.display.ui.QRShowViewModel$checkQRStatus$$inlined$withLoading$1", f = "QRShowViewModel.kt", i = {0, 0}, l = {108}, m = "invokeSuspend", n = {"$completion", "$i$a$-withLoading-QRShowViewModel$checkQRStatus$1"}, s = {"L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nQRShowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRShowViewModel.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowViewModel$withLoading$1\n+ 2 QRShowViewModel.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowViewModel\n*L\n1#1,106:1\n74#2,7:107\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgeBand $ageBand$inlined;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ u this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, u uVar, AgeBand ageBand) {
            super(2, continuation);
            this.this$0 = uVar;
            this.$ageBand$inlined = ageBand;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new a(continuation, this.this$0, this.$ageBand$inlined);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.qr_core.display.data.a aVar = this.this$0.manager;
                    AgeBand ageBand = this.$ageBand$inlined;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(this);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = aVar.d(ageBand, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.mQRCodeStatus.postValue(Result.box-impl(Result.constructor-impl((QRStatus) obj)));
            } catch (p50.c e) {
                r0 r0Var = this.this$0.mQRCodeStatus;
                Result.Companion companion = Result.Companion;
                r0Var.postValue(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(e))));
            } finally {
                u.this.mIsLoading.postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.display.ui.QRShowViewModel$generateQRCode$$inlined$withLoading$1", f = "QRShowViewModel.kt", i = {0, 0}, l = {108}, m = "invokeSuspend", n = {"$completion", "$i$a$-withLoading-QRShowViewModel$generateQRCode$1"}, s = {"L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nQRShowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRShowViewModel.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowViewModel$withLoading$1\n+ 2 QRShowViewModel.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowViewModel\n*L\n1#1,106:1\n60#2,8:107\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ u this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, u uVar) {
            super(2, continuation);
            this.this$0 = uVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new b(continuation, this.this$0);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.disney.wdpro.qr_core.display.data.a aVar = this.this$0.manager;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(this);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = aVar.e(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                QRCodeData qRCodeData = (QRCodeData) obj;
                r0 r0Var = this.this$0.mQRCodeImage;
                Result.Companion companion = Result.Companion;
                r0Var.postValue(Result.box-impl(Result.constructor-impl(this.this$0.D(qRCodeData.getDeepLink()))));
                this.this$0.mQRCode.postValue(Result.box-impl(Result.constructor-impl(qRCodeData)));
            } catch (p50.c e) {
                r0 r0Var2 = this.this$0.mQRCode;
                Result.Companion companion2 = Result.Companion;
                r0Var2.postValue(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(e))));
            } finally {
                u.this.mIsLoading.postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public u(@NotNull com.disney.wdpro.qr_core.display.data.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "manager");
        this.manager = aVar;
        r0<Result<QRCodeData>> r0Var = new r0<>();
        this.mQRCode = r0Var;
        this.qrCode = r0Var;
        r0<Result<Bitmap>> r0Var2 = new r0<>();
        this.mQRCodeImage = r0Var2;
        this.qrCodeImage = r0Var2;
        r0<Result<QRStatus>> r0Var3 = new r0<>();
        this.mQRCodeStatus = r0Var3;
        this.qrStatus = r0Var3;
        r0<Boolean> r0Var4 = new r0<>();
        r0Var4.setValue(Boolean.FALSE);
        this.mIsLoading = r0Var4;
        this.isLoading = r0Var4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap D(String data) {
        qe0.b bVarA = new if0.b().a(data, com.google.zxing.a.QR_CODE, 800, 800, MapsKt.mapOf(TuplesKt.to(com.google.zxing.g.MARGIN, 1)));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVarA.m(), bVarA.i(), Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int iM = bVarA.m();
        for (int i = 0; i < iM; i++) {
            int i2 = bVarA.i();
            for (int i3 = 0; i3 < i2; i3++) {
                bitmapCreateBitmap.setPixel(i, i3, bVarA.f(i, i3) ? PhotoPassExtensionsUtils.QR_DEFAULT_FILLED_COLOR : -1);
            }
        }
        return bitmapCreateBitmap;
    }

    @NotNull
    public final m0<Result<Bitmap>> A() {
        return this.qrCodeImage;
    }

    @NotNull
    public final m0<Result<QRStatus>> B() {
        return this.qrStatus;
    }

    @NotNull
    public final m0<Boolean> C() {
        return this.isLoading;
    }

    public final void x(@NotNull AgeBand ageBand) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        this.mIsLoading.postValue(Boolean.TRUE);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(null, this, ageBand), 3, (Object) null);
    }

    public final void y(@NotNull AgeBand ageBand) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        this.mIsLoading.postValue(Boolean.TRUE);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null, this), 3, (Object) null);
    }

    @NotNull
    public final m0<Result<QRCodeData>> z() {
        return this.qrCode;
    }
}
