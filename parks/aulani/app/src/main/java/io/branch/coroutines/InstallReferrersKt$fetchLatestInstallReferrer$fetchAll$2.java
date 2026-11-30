package io.branch.coroutines;

import android.content.Context;
import io.branch.data.InstallReferrerResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: InstallReferrers.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2", f = "InstallReferrers.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3}, l = {360, 361, 362, 363, 364}, m = "invokeSuspend", n = {"huaweiReferrer", "samsungReferrer", "xiaomiReferrer", "metaReferrer", "samsungReferrer", "xiaomiReferrer", "metaReferrer", "xiaomiReferrer", "metaReferrer", "metaReferrer"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
final class InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2(Context context, Continuation<? super InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> installReferrersKt$fetchLatestInstallReferrer$fetchAll$2 = new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2(this.$context, continuation);
        installReferrersKt$fetchLatestInstallReferrer$fetchAll$2.L$0 = obj;
        return installReferrersKt$fetchLatestInstallReferrer$fetchAll$2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x016f  */
    /* JADX WARN: Code duplicated, block: B:31:0x018d  */
    /* JADX WARN: Code duplicated, block: B:35:0x01a6  */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        InstallReferrerResult[] installReferrerResultArr;
        int i;
        Object objAwait;
        Deferred deferred;
        InstallReferrerResult[] installReferrerResultArr2;
        Deferred deferred2;
        Object objAwait2;
        Deferred deferred3;
        InstallReferrerResult[] installReferrerResultArr3;
        Object objAwait3;
        Deferred deferred4;
        InstallReferrerResult[] installReferrerResultArr4;
        int i2;
        int i3;
        Object objAwait4;
        InstallReferrerResult[] installReferrerResultArr5;
        Object objAwait5;
        int i4;
        InstallReferrerResult[] installReferrerResultArr6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        int i6 = 2;
        int i7 = 1;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Deferred deferredAsync$default3 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$googleReferrer$1(this.$context, null), 3, (Object) null);
            Deferred deferredAsync$default4 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$huaweiReferrer$1(this.$context, null), 3, (Object) null);
            deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$samsungReferrer$1(this.$context, null), 3, (Object) null);
            deferredAsync$default2 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$xiaomiReferrer$1(this.$context, null), 3, (Object) null);
            Deferred deferredAsync$default5 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$metaReferrer$1(this.$context, null), 3, (Object) null);
            installReferrerResultArr = new InstallReferrerResult[5];
            this.L$0 = deferredAsync$default4;
            this.L$1 = deferredAsync$default;
            this.L$2 = deferredAsync$default2;
            this.L$3 = deferredAsync$default5;
            this.L$4 = installReferrerResultArr;
            this.L$5 = installReferrerResultArr;
            i = 0;
            this.I$0 = 0;
            this.label = 1;
            objAwait = deferredAsync$default3.await((Continuation) this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default5;
                installReferrerResultArr2 = installReferrerResultArr;
                deferred2 = deferredAsync$default4;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            int i8 = this.I$0;
            installReferrerResultArr2 = (InstallReferrerResult[]) this.L$5;
            installReferrerResultArr = (InstallReferrerResult[]) this.L$4;
            deferred = (Deferred) this.L$3;
            Deferred deferred5 = (Deferred) this.L$2;
            Deferred deferred6 = (Deferred) this.L$1;
            deferred2 = (Deferred) this.L$0;
            ResultKt.throwOnFailure(obj);
            deferredAsync$default2 = deferred5;
            deferredAsync$default = deferred6;
            i = i8;
            objAwait = obj;
        } else {
            if (i5 == 2) {
                i7 = this.I$0;
                InstallReferrerResult[] installReferrerResultArr7 = (InstallReferrerResult[]) this.L$4;
                installReferrerResultArr3 = (InstallReferrerResult[]) this.L$3;
                Deferred deferred7 = (Deferred) this.L$2;
                Deferred deferred8 = (Deferred) this.L$1;
                deferred3 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                deferredAsync$default2 = deferred8;
                deferred = deferred7;
                installReferrerResultArr = installReferrerResultArr7;
                objAwait2 = obj;
                installReferrerResultArr[i7] = (InstallReferrerResult) objAwait2;
                this.L$0 = deferredAsync$default2;
                this.L$1 = deferred;
                this.L$2 = installReferrerResultArr3;
                this.L$3 = installReferrerResultArr3;
                this.L$4 = null;
                this.I$0 = 2;
                this.label = 3;
                objAwait3 = deferred3.await((Continuation) this);
                if (objAwait3 != coroutine_suspended) {
                    deferred4 = deferredAsync$default2;
                    installReferrerResultArr4 = installReferrerResultArr3;
                    installReferrerResultArr3[i6] = (InstallReferrerResult) objAwait3;
                    this.L$0 = deferred;
                    this.L$1 = installReferrerResultArr4;
                    this.L$2 = installReferrerResultArr4;
                    this.L$3 = null;
                    i2 = 3;
                    this.I$0 = 3;
                    i3 = 4;
                    this.label = 4;
                    objAwait4 = deferred4.await((Continuation) this);
                    if (objAwait4 != coroutine_suspended) {
                        installReferrerResultArr5 = installReferrerResultArr4;
                        installReferrerResultArr4[i2] = (InstallReferrerResult) objAwait4;
                        this.L$0 = installReferrerResultArr5;
                        this.L$1 = installReferrerResultArr5;
                        this.L$2 = null;
                        this.I$0 = i3;
                        this.label = 5;
                        objAwait5 = deferred.await((Continuation) this);
                        if (objAwait5 != coroutine_suspended) {
                            i4 = i3;
                            installReferrerResultArr6 = installReferrerResultArr5;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i5 == 3) {
                i6 = this.I$0;
                InstallReferrerResult[] installReferrerResultArr8 = (InstallReferrerResult[]) this.L$3;
                installReferrerResultArr4 = (InstallReferrerResult[]) this.L$2;
                Deferred deferred9 = (Deferred) this.L$1;
                deferred4 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                deferred = deferred9;
                installReferrerResultArr3 = installReferrerResultArr8;
                objAwait3 = obj;
                installReferrerResultArr3[i6] = (InstallReferrerResult) objAwait3;
                this.L$0 = deferred;
                this.L$1 = installReferrerResultArr4;
                this.L$2 = installReferrerResultArr4;
                this.L$3 = null;
                i2 = 3;
                this.I$0 = 3;
                i3 = 4;
                this.label = 4;
                objAwait4 = deferred4.await((Continuation) this);
                if (objAwait4 != coroutine_suspended) {
                    installReferrerResultArr5 = installReferrerResultArr4;
                    installReferrerResultArr4[i2] = (InstallReferrerResult) objAwait4;
                    this.L$0 = installReferrerResultArr5;
                    this.L$1 = installReferrerResultArr5;
                    this.L$2 = null;
                    this.I$0 = i3;
                    this.label = 5;
                    objAwait5 = deferred.await((Continuation) this);
                    if (objAwait5 != coroutine_suspended) {
                        i4 = i3;
                        installReferrerResultArr6 = installReferrerResultArr5;
                    }
                }
                return coroutine_suspended;
            }
            if (i5 == 4) {
                int i9 = this.I$0;
                InstallReferrerResult[] installReferrerResultArr9 = (InstallReferrerResult[]) this.L$2;
                installReferrerResultArr5 = (InstallReferrerResult[]) this.L$1;
                Deferred deferred10 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = 4;
                i2 = i9;
                deferred = deferred10;
                installReferrerResultArr4 = installReferrerResultArr9;
                objAwait4 = obj;
                installReferrerResultArr4[i2] = (InstallReferrerResult) objAwait4;
                this.L$0 = installReferrerResultArr5;
                this.L$1 = installReferrerResultArr5;
                this.L$2 = null;
                this.I$0 = i3;
                this.label = 5;
                objAwait5 = deferred.await((Continuation) this);
                if (objAwait5 != coroutine_suspended) {
                    i4 = i3;
                    installReferrerResultArr6 = installReferrerResultArr5;
                }
                return coroutine_suspended;
            }
            if (i5 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = this.I$0;
            installReferrerResultArr6 = (InstallReferrerResult[]) this.L$1;
            InstallReferrerResult[] installReferrerResultArr10 = (InstallReferrerResult[]) this.L$0;
            ResultKt.throwOnFailure(obj);
            installReferrerResultArr5 = installReferrerResultArr10;
            objAwait5 = obj;
        }
        installReferrerResultArr6[i4] = (InstallReferrerResult) objAwait5;
        return InstallReferrersKt.getLatestValidReferrerStore(CollectionsKt.listOf(installReferrerResultArr5));
        installReferrerResultArr2[i] = (InstallReferrerResult) objAwait;
        this.L$0 = deferredAsync$default;
        this.L$1 = deferredAsync$default2;
        this.L$2 = deferred;
        this.L$3 = installReferrerResultArr;
        this.L$4 = installReferrerResultArr;
        this.L$5 = null;
        this.I$0 = 1;
        this.label = 2;
        objAwait2 = deferred2.await((Continuation) this);
        if (objAwait2 != coroutine_suspended) {
            deferred3 = deferredAsync$default;
            installReferrerResultArr3 = installReferrerResultArr;
            installReferrerResultArr[i7] = (InstallReferrerResult) objAwait2;
            this.L$0 = deferredAsync$default2;
            this.L$1 = deferred;
            this.L$2 = installReferrerResultArr3;
            this.L$3 = installReferrerResultArr3;
            this.L$4 = null;
            this.I$0 = 2;
            this.label = 3;
            objAwait3 = deferred3.await((Continuation) this);
            if (objAwait3 != coroutine_suspended) {
                deferred4 = deferredAsync$default2;
                installReferrerResultArr4 = installReferrerResultArr3;
                installReferrerResultArr3[i6] = (InstallReferrerResult) objAwait3;
                this.L$0 = deferred;
                this.L$1 = installReferrerResultArr4;
                this.L$2 = installReferrerResultArr4;
                this.L$3 = null;
                i2 = 3;
                this.I$0 = 3;
                i3 = 4;
                this.label = 4;
                objAwait4 = deferred4.await((Continuation) this);
                if (objAwait4 != coroutine_suspended) {
                    installReferrerResultArr5 = installReferrerResultArr4;
                    installReferrerResultArr4[i2] = (InstallReferrerResult) objAwait4;
                    this.L$0 = installReferrerResultArr5;
                    this.L$1 = installReferrerResultArr5;
                    this.L$2 = null;
                    this.I$0 = i3;
                    this.label = 5;
                    objAwait5 = deferred.await((Continuation) this);
                    if (objAwait5 != coroutine_suspended) {
                        i4 = i3;
                        installReferrerResultArr6 = installReferrerResultArr5;
                        installReferrerResultArr6[i4] = (InstallReferrerResult) objAwait5;
                        return InstallReferrersKt.getLatestValidReferrerStore(CollectionsKt.listOf(installReferrerResultArr5));
                    }
                }
            }
        }
        return coroutine_suspended;
    }
}
