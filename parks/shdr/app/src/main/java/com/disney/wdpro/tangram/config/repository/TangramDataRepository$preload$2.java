package com.disney.wdpro.tangram.config.repository;

import androidx.room.RoomDatabaseKt;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.disney.wdpro.tangram.config.storage.LoadedVersionDao;
import com.disney.wdpro.tangram.config.storage.TangramRoomDataBase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository$preload$2", f = "TangramDataRepository.kt", l = {338}, m = "invokeSuspend")
final class TangramDataRepository$preload$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ LoadedVersionDao $loadedVersionDao;
    final /* synthetic */ String $md5Str;
    final /* synthetic */ String $rawKey;
    final /* synthetic */ RemoteStructureBean $remoteStructureBean;
    final /* synthetic */ int $versionCode;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$preload$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository$preload$2$1", f = "TangramDataRepository.kt", l = {340, 341}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ LoadedVersionDao $loadedVersionDao;
        final /* synthetic */ String $md5Str;
        final /* synthetic */ String $rawKey;
        final /* synthetic */ RemoteStructureBean $remoteStructureBean;
        final /* synthetic */ int $versionCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RemoteStructureBean remoteStructureBean, LoadedVersionDao loadedVersionDao, String str, int i, String str2, Continuation continuation) {
            super(1, continuation);
            this.$remoteStructureBean = remoteStructureBean;
            this.$loadedVersionDao = loadedVersionDao;
            this.$rawKey = str;
            this.$versionCode = i;
            this.$md5Str = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.$remoteStructureBean, this.$loadedVersionDao, this.$rawKey, this.$versionCode, this.$md5Str, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (r7.insertOrUpdate(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L57
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L41
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                com.disney.wdpro.tangram.config.repository.TangramDataRepository r7 = com.disney.wdpro.tangram.config.repository.TangramDataRepository.INSTANCE
                android.app.Application r1 = r7.getApplication()
                com.disney.wdpro.tangram.TangramBuilder$InnerBuilder r1 = com.disney.wdpro.tangram.TangramBuilder.newInnerBuilder(r1)
                com.disney.wdpro.tangram.TangramEngine r1 = r1.build()
                com.disney.wdpro.tangram.config.model.RemoteStructureBean r4 = r6.$remoteStructureBean
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                r6.label = r3
                java.lang.Object r7 = r7.insertOrUpdateStructureData(r4, r1, r6)
                if (r7 != r0) goto L41
                goto L56
            L41:
                com.disney.wdpro.tangram.config.storage.LoadedVersionDao r7 = r6.$loadedVersionDao
                com.disney.wdpro.tangram.config.storage.LoadedVersionEntity r1 = new com.disney.wdpro.tangram.config.storage.LoadedVersionEntity
                java.lang.String r3 = r6.$rawKey
                int r4 = r6.$versionCode
                java.lang.String r5 = r6.$md5Str
                r1.<init>(r3, r4, r5)
                r6.label = r2
                java.lang.Object r6 = r7.insertOrUpdate(r1, r6)
                if (r6 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.tangram.config.repository.TangramDataRepository$preload$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TangramDataRepository$preload$2(RemoteStructureBean remoteStructureBean, LoadedVersionDao loadedVersionDao, String str, int i, String str2, Continuation continuation) {
        super(2, continuation);
        this.$remoteStructureBean = remoteStructureBean;
        this.$loadedVersionDao = loadedVersionDao;
        this.$rawKey = str;
        this.$versionCode = i;
        this.$md5Str = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TangramDataRepository$preload$2(this.$remoteStructureBean, this.$loadedVersionDao, this.$rawKey, this.$versionCode, this.$md5Str, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TangramDataRepository$preload$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TangramRoomDataBase tangramRoomDataBaseTangramRoomDB = TangramDataRepository.INSTANCE.tangramRoomDB();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$remoteStructureBean, this.$loadedVersionDao, this.$rawKey, this.$versionCode, this.$md5Str, null);
            this.label = 1;
            if (RoomDatabaseKt.withTransaction(tangramRoomDataBaseTangramRoomDB, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
