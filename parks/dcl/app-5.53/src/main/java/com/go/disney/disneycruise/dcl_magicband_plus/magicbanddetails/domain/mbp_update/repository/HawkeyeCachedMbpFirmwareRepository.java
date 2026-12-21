package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HawkeyeMbpFirmwareRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeCachedMbpFirmwareRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareRepository;", "maDispatchers", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "fileSystemDatasource", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasource;", "hawkeyeMbpUpdateContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository;", "<init>", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasource;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository;)V", "get", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", SearchIntents.EXTRA_QUERY, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareQuery;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeCachedMbpFirmwareRepository implements HawkeyeMbpFirmwareRepository {
    private final HawkeyeMbpFirmwareFileSystemDatasource fileSystemDatasource;
    private final HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository;
    private final MADispatchers maDispatchers;

    public HawkeyeCachedMbpFirmwareRepository(MADispatchers mADispatchers, HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource, HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository) {
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(hawkeyeMbpFirmwareFileSystemDatasource, "fileSystemDatasource");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateContentRepository, "hawkeyeMbpUpdateContentRepository");
        this.maDispatchers = mADispatchers;
        this.fileSystemDatasource = hawkeyeMbpFirmwareFileSystemDatasource;
        this.hawkeyeMbpUpdateContentRepository = hawkeyeMbpUpdateContentRepository;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeCachedMbpFirmwareRepository$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMbpFirmwareRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeCachedMbpFirmwareRepository$get$2", f = "HawkeyeMbpFirmwareRepository.kt", i = {2, 3, 4}, l = {DelegateType.HEADER_OPTIONS, DelegateType.DISNEY_PLUS, DelegateType.HEALTH_FORM, DelegateType.CONNECT_TO_ATHOME_ONBOARD_CARD, DelegateType.RESERVATION_IMAGE_FOOTER}, m = "invokeSuspend", n = {"networkFwImage", "networkFwImage", "networkFwImage"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends byte[]>>, Object> {
        final /* synthetic */ HawkeyeMbpFirmwareQuery $query;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HawkeyeMbpFirmwareQuery hawkeyeMbpFirmwareQuery, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$query = hawkeyeMbpFirmwareQuery;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeCachedMbpFirmwareRepository.this.new AnonymousClass2(this.$query, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<byte[]>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:28:0x0087  */
        /* JADX WARN: Code duplicated, block: B:31:0x00af A[PHI: r1
  0x00af: PHI (r1v7 com.disney.wdpro.ma.support.core.result.Result) = (r1v6 com.disney.wdpro.ma.support.core.result.Result), (r1v10 com.disney.wdpro.ma.support.core.result.Result) binds: [B:29:0x00ac, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:34:0x00bc A[PHI: r1
  0x00bc: PHI (r1v8 com.disney.wdpro.ma.support.core.result.Result) = (r1v7 com.disney.wdpro.ma.support.core.result.Result), (r1v12 com.disney.wdpro.ma.support.core.result.Result) binds: [B:32:0x00b9, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:40:0x00de  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:46:0x00fe A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result result;
            HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource;
            String version;
            byte[] bytes;
            Result result2;
            byte[] bArr;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource2 = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                String version2 = this.$query.getVersion();
                this.label = 1;
                obj = hawkeyeMbpFirmwareFileSystemDatasource2.get(version2, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                    if (result instanceof Result.Success) {
                        hawkeyeMbpFirmwareFileSystemDatasource = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                        version = this.$query.getVersion();
                        bytes = ByteStreamsKt.readBytes(((ResponseBody) ((Result.Success) result).getData()).byteStream());
                        this.L$0 = result;
                        this.label = 3;
                        if (hawkeyeMbpFirmwareFileSystemDatasource.save(version, bytes, this) != coroutine_suspended) {
                            this.L$0 = result;
                            this.label = 4;
                            if (DelayKt.delay(2000L, this) != coroutine_suspended) {
                                HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource3 = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                                String version3 = this.$query.getVersion();
                                this.L$0 = result;
                                this.label = 5;
                                obj = hawkeyeMbpFirmwareFileSystemDatasource3.get(version3, this);
                                if (obj != coroutine_suspended) {
                                    result2 = result;
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (result instanceof Result.Failure) {
                        return result;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (i == 3) {
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = result;
                    this.label = 4;
                    if (DelayKt.delay(2000L, this) != coroutine_suspended) {
                        HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource4 = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                        String version4 = this.$query.getVersion();
                        this.L$0 = result;
                        this.label = 5;
                        obj = hawkeyeMbpFirmwareFileSystemDatasource4.get(version4, this);
                        if (obj != coroutine_suspended) {
                            result2 = result;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    result = (Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource5 = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                    String version5 = this.$query.getVersion();
                    this.L$0 = result;
                    this.label = 5;
                    obj = hawkeyeMbpFirmwareFileSystemDatasource5.get(version5, this);
                    if (obj != coroutine_suspended) {
                        result2 = result;
                    }
                    return coroutine_suspended;
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result2 = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            bArr = (byte[]) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
            if (bArr != null) {
                return new Result.Success(bArr);
            }
            return new Result.Success(ByteStreamsKt.readBytes(((ResponseBody) ((Result.Success) result2).getData()).byteStream()));
            byte[] bArr2 = (byte[]) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
            if (bArr2 == null) {
                HawkeyeMbpUpdateContentRepository hawkeyeMbpUpdateContentRepository = HawkeyeCachedMbpFirmwareRepository.this.hawkeyeMbpUpdateContentRepository;
                String downloadPath = this.$query.getDownloadPath();
                this.label = 2;
                obj = hawkeyeMbpUpdateContentRepository.getFirmwareUpdateFile(downloadPath, this);
                if (obj != coroutine_suspended) {
                    result = (Result) obj;
                    if (result instanceof Result.Success) {
                        hawkeyeMbpFirmwareFileSystemDatasource = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                        version = this.$query.getVersion();
                        bytes = ByteStreamsKt.readBytes(((ResponseBody) ((Result.Success) result).getData()).byteStream());
                        this.L$0 = result;
                        this.label = 3;
                        if (hawkeyeMbpFirmwareFileSystemDatasource.save(version, bytes, this) != coroutine_suspended) {
                            this.L$0 = result;
                            this.label = 4;
                            if (DelayKt.delay(2000L, this) != coroutine_suspended) {
                                HawkeyeMbpFirmwareFileSystemDatasource hawkeyeMbpFirmwareFileSystemDatasource6 = HawkeyeCachedMbpFirmwareRepository.this.fileSystemDatasource;
                                String version6 = this.$query.getVersion();
                                this.L$0 = result;
                                this.label = 5;
                                obj = hawkeyeMbpFirmwareFileSystemDatasource6.get(version6, this);
                                if (obj != coroutine_suspended) {
                                    result2 = result;
                                    bArr = (byte[]) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
                                    if (bArr != null) {
                                        return new Result.Success(bArr);
                                    }
                                    return new Result.Success(ByteStreamsKt.readBytes(((ResponseBody) ((Result.Success) result2).getData()).byteStream()));
                                }
                            }
                        }
                    } else {
                        if (result instanceof Result.Failure) {
                            return result;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return coroutine_suspended;
            }
            return new Result.Success(bArr2);
        }
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository
    public Object get(HawkeyeMbpFirmwareQuery hawkeyeMbpFirmwareQuery, Continuation<? super Result<byte[]>> continuation) {
        return BuildersKt.withContext(this.maDispatchers.getIoDispatcher(), new AnonymousClass2(hawkeyeMbpFirmwareQuery, null), continuation);
    }
}
