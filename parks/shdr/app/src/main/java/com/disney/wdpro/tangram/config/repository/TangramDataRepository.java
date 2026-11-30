package com.disney.wdpro.tangram.config.repository;

import android.text.TextUtils;
import androidx.room.Room;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.config.model.RemoteDataSourceBean;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.StyleScheme;
import com.disney.wdpro.tangram.config.model.TabBean;
import com.disney.wdpro.tangram.config.storage.DataSourceEntity;
import com.disney.wdpro.tangram.config.storage.PageEntity;
import com.disney.wdpro.tangram.config.storage.StyleEntity;
import com.disney.wdpro.tangram.config.storage.TabEntity;
import com.disney.wdpro.tangram.config.storage.TangramRoomDataBase;
import com.disney.wdpro.tangram.core.service.PageDataManager;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.core.service.SourceDataManager;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.core.service.TabDataManager;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import java.io.Closeable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\tH\u0002J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0086@¢\u0006\u0002\u0010\u001fJ\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a0!J\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0!J\u0018\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010%J\u001c\u0010&\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0086@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010-\u001a\u00020\u00122\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0086@¢\u0006\u0002\u0010(J\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001a2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aJ\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001aJ\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001aH\u0086@¢\u0006\u0002\u0010\u001fJ\u0012\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u001a0!J\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u001a0!J\u0018\u00105\u001a\u0004\u0018\u0001012\u0006\u0010$\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010%J\u001c\u00106\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u0002010\u001aH\u0086@¢\u0006\u0002\u0010(J\u0016\u00107\u001a\u00020\u00122\u0006\u0010*\u001a\u000201H\u0086@¢\u0006\u0002\u00108J\u0014\u00109\u001a\b\u0012\u0004\u0012\u0002040\u001aH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010:\u001a\u00020\u00122\u000e\u0010'\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u001aH\u0086@¢\u0006\u0002\u0010(J\u001e\u0010;\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u001a2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u001aJ\u001c\u0010<\u001a\b\u0012\u0004\u0012\u0002040\u001a2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u001aJ\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u001aH\u0086@¢\u0006\u0002\u0010\u001fJ\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\u001a0!J\u0012\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u001a0!J\u0018\u0010B\u001a\u0004\u0018\u00010>2\u0006\u0010$\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010%J\u001c\u0010C\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020>0\u001aH\u0086@¢\u0006\u0002\u0010(J\u0016\u0010D\u001a\u00020\u00122\u0006\u0010*\u001a\u00020>H\u0086@¢\u0006\u0002\u0010EJ\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020A0\u001aH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010G\u001a\u00020\u00122\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u001aH\u0086@¢\u0006\u0002\u0010(J\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\u001a2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u001aJ\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020A0\u001a2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\u001aJ\u0016\u0010J\u001a\u00020\u00122\u0006\u0010K\u001a\u00020LH\u0086@¢\u0006\u0002\u0010MJ\u001a\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0\u001a0!H\u0086@¢\u0006\u0002\u0010\u001fJ2\u0010P\u001a\u00020\u00122\b\b\u0001\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020R2\b\b\u0002\u0010U\u001a\u00020VH\u0086@¢\u0006\u0002\u0010WJ(\u0010X\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020Z2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020RH\u0090@¢\u0006\u0004\b[\u0010\\J\b\u0010]\u001a\u00020\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006^"}, d2 = {"Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;", "Lcom/disney/wdpro/tangram/config/repository/BaseRepository;", "<init>", "()V", "rWLock", "Ljava/util/concurrent/locks/ReadWriteLock;", "dbMap", "", "", "Lcom/disney/wdpro/tangram/config/storage/TangramRoomDataBase;", "tangramRoomDB", "DB_NAME", "dataBaseName", "getDataBaseName", "()Ljava/lang/String;", "dataBaseName$delegate", "Lkotlin/Lazy;", "insertOrUpdateStructureData", "", "remoteBean", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "(Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;Lcom/disney/wdpro/tangram/core/service/ServiceManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrUpdateRemoteData", "remoteDataList", "", "Lcom/disney/wdpro/tangram/config/model/RemoteDataSourceBean;", "(Ljava/util/List;Lcom/disney/wdpro/tangram/core/service/ServiceManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSourceEntityList", "Lcom/disney/wdpro/tangram/config/storage/DataSourceEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSourceEntitiesFlow", "Lkotlinx/coroutines/flow/Flow;", "getDataSourceBeanFlow", "getDataSourceEntityById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDataSourceEntityList", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDataSourceEntity", "data", "(Lcom/disney/wdpro/tangram/config/storage/DataSourceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRemoteDataSourceList", "insertRemoteDataSourceList", "transDasRemoteToEntityList", "transDasEntityToRemoteList", "getPageEntityList", "Lcom/disney/wdpro/tangram/config/storage/PageEntity;", "getPageEntitiesFlow", "getPageBeansFlow", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "getPageEntityById", "insertPageEntityList", "insertPageEntity", "(Lcom/disney/wdpro/tangram/config/storage/PageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRemotePageBeanList", "insertRemotePageList", "transPageRemoteToEntityList", "transPageEntityToRemoteList", "getStyleEntityList", "Lcom/disney/wdpro/tangram/config/storage/StyleEntity;", "getStyleEntitiesFlow", "getStyleSchemesFlow", "Lcom/disney/wdpro/tangram/config/model/StyleScheme;", "getStyleEntityById", "insertStyleEntityList", "insertStyleEntity", "(Lcom/disney/wdpro/tangram/config/storage/StyleEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRemoteStyleList", "insertRemoteStyleList", "transStyleRemoteToEntityList", "transStyleEntityToRemoteList", "insertOrUpdateTab", "tabBean", "Lcom/disney/wdpro/tangram/config/model/TabBean;", "(Lcom/disney/wdpro/tangram/config/model/TabBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTabs", "Lcom/disney/wdpro/tangram/config/storage/TabEntity;", "preloadFormRaw", "rawId", "", "rawKey", "versionCode", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(ILjava/lang/String;ILkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preload", "byteArray", "", "preload$tangram_release", "([BLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDestroy", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramDataRepository extends BaseRepository {
    private static final String DB_NAME = "tangram.db";
    public static final TangramDataRepository INSTANCE = new TangramDataRepository();
    private static final ReadWriteLock rWLock = new ReentrantReadWriteLock();
    private static final Map<String, TangramRoomDataBase> dbMap = new LinkedHashMap();

    /* JADX INFO: renamed from: dataBaseName$delegate, reason: from kotlin metadata */
    private static final Lazy dataBaseName = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.config.repository.TangramDataRepository$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return TangramDataRepository.dataBaseName_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getRemoteDataSourceList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository", f = "TangramDataRepository.kt", l = {134}, m = "getRemoteDataSourceList")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TangramDataRepository.this.getRemoteDataSourceList(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getRemotePageBeanList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository", f = "TangramDataRepository.kt", l = {191}, m = "getRemotePageBeanList")
    static final class C04531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04531(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TangramDataRepository.this.getRemotePageBeanList(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getRemoteStyleList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository", f = "TangramDataRepository.kt", l = {249}, m = "getRemoteStyleList")
    static final class C04541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04541(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TangramDataRepository.this.getRemoteStyleList(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$preloadFormRaw$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository$preloadFormRaw$2", f = "TangramDataRepository.kt", l = {294}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $rawId;
        final /* synthetic */ String $rawKey;
        final /* synthetic */ int $versionCode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, String str, int i2, Continuation continuation) {
            super(2, continuation);
            this.$rawId = i;
            this.$rawKey = str;
            this.$versionCode = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$rawId, this.$rawKey, this.$versionCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM3346constructorimpl;
            Throwable th;
            Closeable closeable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.$rawId;
                    String str = this.$rawKey;
                    int i3 = this.$versionCode;
                    Result.Companion companion = Result.Companion;
                    TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                    InputStream inputStreamOpenRawResource = tangramDataRepository.getApplication().getResources().openRawResource(i2);
                    try {
                        Intrinsics.checkNotNull(inputStreamOpenRawResource);
                        byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                        this.L$0 = inputStreamOpenRawResource;
                        this.label = 1;
                        if (tangramDataRepository.preload$tangram_release(bytes, str, i3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        closeable = inputStreamOpenRawResource;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = inputStreamOpenRawResource;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable = (Closeable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th4;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, null);
                objM3346constructorimpl = Result.m3346constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion2 = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th5));
            }
            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
            if (thM3348exceptionOrNullimpl != null) {
                HelperKt.tangramHandle(thM3348exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    private TangramDataRepository() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String dataBaseName_delegate$lambda$2() {
        String string = INSTANCE.getApplication().getResources().getString(R.string.environment_language);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string + "_tangram.db";
    }

    private final String getDataBaseName() {
        return (String) dataBaseName.getValue();
    }

    public static final void onDestroy() {
        Iterator<Map.Entry<String, TangramRoomDataBase>> it = dbMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().close();
        }
    }

    public static /* synthetic */ Object preloadFormRaw$default(TangramDataRepository tangramDataRepository, int i, String str, int i2, CoroutineDispatcher coroutineDispatcher, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            coroutineDispatcher = Dispatchers.getIO();
        }
        return tangramDataRepository.preloadFormRaw(i, str, i2, coroutineDispatcher, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TangramRoomDataBase tangramRoomDB() {
        String str = LanguageChangeManager.INSTANCE.getAppLanguage(getApplication()) + "_tangram.db";
        Map<String, TangramRoomDataBase> map = dbMap;
        if (!map.containsKey(str)) {
            Lock lockWriteLock = rWLock.writeLock();
            Intrinsics.checkNotNullExpressionValue(lockWriteLock, "writeLock(...)");
            lockWriteLock.lock();
            try {
                TangramDataRepository tangramDataRepository = INSTANCE;
                map.put(str, (TangramRoomDataBase) Room.databaseBuilder(tangramDataRepository.getApplication(), TangramRoomDataBase.class, tangramDataRepository.getDataBaseName()).fallbackToDestructiveMigration().build());
                Unit unit = Unit.INSTANCE;
                lockWriteLock.unlock();
            } catch (Throwable th) {
                lockWriteLock.unlock();
                throw th;
            }
        }
        Lock lock = rWLock.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readLock(...)");
        lock.lock();
        try {
            TangramRoomDataBase tangramRoomDataBase = map.get(str);
            if (tangramRoomDataBase != null) {
                lock.unlock();
                return tangramRoomDataBase;
            }
            throw new RuntimeException("create " + str + " db error.");
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public final Flow getDataSourceBeanFlow() {
        final Flow dataSourceEntitiesFlow = getDataSourceEntitiesFlow();
        return new Flow() { // from class: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getDataSourceBeanFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getDataSourceBeanFlow$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getDataSourceBeanFlow$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository$getDataSourceBeanFlow$$inlined$map$1$2", f = "TangramDataRepository.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            RemoteDataSourceBean dataSource = ((DataSourceEntity) it.next()).getDataSource();
                            if (dataSource != null) {
                                arrayList.add(dataSource);
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = dataSourceEntitiesFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow getDataSourceEntitiesFlow() {
        return tangramRoomDB().getDataSourceDao().getDataSourceEntitiesFlow();
    }

    public final Object getDataSourceEntityById(String str, Continuation continuation) {
        return tangramRoomDB().getDataSourceDao().getDataSourceEntityById(str, continuation);
    }

    public final Object getDataSourceEntityList(Continuation continuation) {
        return tangramRoomDB().getDataSourceDao().getDataSourceEntityList(continuation);
    }

    public final Flow getPageBeansFlow() {
        final Flow pageEntitiesFlow = tangramRoomDB().getPageDao().getPageEntitiesFlow();
        return new Flow() { // from class: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getPageBeansFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getPageBeansFlow$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getPageBeansFlow$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository$getPageBeansFlow$$inlined$map$1$2", f = "TangramDataRepository.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            PageBean pageBean = ((PageEntity) it.next()).getPageBean();
                            if (pageBean != null) {
                                arrayList.add(pageBean);
                            }
                        }
                        List list = CollectionsKt.toList(arrayList);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(list, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = pageEntitiesFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow getPageEntitiesFlow() {
        return tangramRoomDB().getPageDao().getPageEntitiesFlow();
    }

    public final Object getPageEntityById(String str, Continuation continuation) {
        return tangramRoomDB().getPageDao().getPageEntityById(str, continuation);
    }

    public final Object getPageEntityList(Continuation continuation) {
        return tangramRoomDB().getPageDao().getPageEntityList(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getRemoteDataSourceList(Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object dataSourceEntityList = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(dataSourceEntityList);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            dataSourceEntityList = getDataSourceEntityList(anonymousClass1);
            if (dataSourceEntityList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (TangramDataRepository) anonymousClass1.L$0;
            ResultKt.throwOnFailure(dataSourceEntityList);
        }
        return this.transDasEntityToRemoteList((List) dataSourceEntityList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getRemotePageBeanList(Continuation continuation) {
        C04531 c04531;
        if (continuation instanceof C04531) {
            c04531 = (C04531) continuation;
            int i = c04531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04531.label = i - Integer.MIN_VALUE;
            } else {
                c04531 = new C04531(continuation);
            }
        } else {
            c04531 = new C04531(continuation);
        }
        Object pageEntityList = c04531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(pageEntityList);
            c04531.L$0 = this;
            c04531.label = 1;
            pageEntityList = getPageEntityList(c04531);
            if (pageEntityList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (TangramDataRepository) c04531.L$0;
            ResultKt.throwOnFailure(pageEntityList);
        }
        return this.transPageEntityToRemoteList((List) pageEntityList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getRemoteStyleList(Continuation continuation) {
        C04541 c04541;
        if (continuation instanceof C04541) {
            c04541 = (C04541) continuation;
            int i = c04541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04541.label = i - Integer.MIN_VALUE;
            } else {
                c04541 = new C04541(continuation);
            }
        } else {
            c04541 = new C04541(continuation);
        }
        Object styleEntityList = c04541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(styleEntityList);
            c04541.L$0 = this;
            c04541.label = 1;
            styleEntityList = getStyleEntityList(c04541);
            if (styleEntityList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (TangramDataRepository) c04541.L$0;
            ResultKt.throwOnFailure(styleEntityList);
        }
        return this.transStyleEntityToRemoteList((List) styleEntityList);
    }

    public final Flow getStyleEntitiesFlow() {
        return tangramRoomDB().getStyleDao().getStyleEntitiesFlow();
    }

    public final Object getStyleEntityById(String str, Continuation continuation) {
        return tangramRoomDB().getStyleDao().getStyleEntityById(str, continuation);
    }

    public final Object getStyleEntityList(Continuation continuation) {
        return tangramRoomDB().getStyleDao().getStyleEntityList(continuation);
    }

    public final Flow getStyleSchemesFlow() {
        final Flow styleEntitiesFlow = getStyleEntitiesFlow();
        return new Flow() { // from class: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getStyleSchemesFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getStyleSchemesFlow$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.repository.TangramDataRepository$getStyleSchemesFlow$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository$getStyleSchemesFlow$$inlined$map$1$2", f = "TangramDataRepository.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            StyleScheme style = ((StyleEntity) it.next()).getStyle();
                            if (style != null) {
                                arrayList.add(style);
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = styleEntitiesFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Object getTabs(Continuation continuation) {
        return tangramRoomDB().getTabDao().getTabEntitiesFlow();
    }

    public final Object insertDataSourceEntity(DataSourceEntity dataSourceEntity, Continuation continuation) {
        Object objInsertEntity = tangramRoomDB().getDataSourceDao().insertEntity(dataSourceEntity, continuation);
        return objInsertEntity == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertEntity : Unit.INSTANCE;
    }

    public final Object insertDataSourceEntityList(List<DataSourceEntity> list, Continuation continuation) {
        Object objInsertList = tangramRoomDB().getDataSourceDao().insertList(list, continuation);
        return objInsertList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertList : Unit.INSTANCE;
    }

    public final Object insertOrUpdateRemoteData(List<RemoteDataSourceBean> list, ServiceManager serviceManager, Continuation continuation) {
        SourceDataManager sourceDataManager = (SourceDataManager) serviceManager.getService(SourceDataManager.class);
        if (sourceDataManager == null) {
            throw new RuntimeException("Muster register sourceDataManager first");
        }
        sourceDataManager.addNewData(list);
        return Unit.INSTANCE;
    }

    public final Object insertOrUpdateStructureData(RemoteStructureBean remoteStructureBean, ServiceManager serviceManager, Continuation continuation) {
        List<SegmentBean> segmentsList;
        List<BaseData> items;
        List<RemoteDataSourceBean> dataSource = remoteStructureBean.getDataSource();
        if (dataSource != null && (!dataSource.isEmpty())) {
            SourceDataManager sourceDataManager = (SourceDataManager) serviceManager.getService(SourceDataManager.class);
            if (sourceDataManager == null) {
                throw new RuntimeException("Muster register sourceDataManager first");
            }
            sourceDataManager.addNewData(remoteStructureBean.getDataSource());
        }
        List<StyleScheme> styles = remoteStructureBean.getStyles();
        if (styles != null && (!styles.isEmpty())) {
            StyleDataManager styleDataManager = (StyleDataManager) serviceManager.getService(StyleDataManager.class);
            if (styleDataManager == null) {
                throw new RuntimeException("Muster register StyleDataManager first");
            }
            styleDataManager.addNewData(remoteStructureBean.getStyles());
        }
        List<PageBean> pages = remoteStructureBean.getPages();
        if (pages != null && (!pages.isEmpty())) {
            PageDataManager pageDataManager = (PageDataManager) serviceManager.getService(PageDataManager.class);
            if (pageDataManager == null) {
                throw new RuntimeException("Muster register PageDataManager first");
            }
            pageDataManager.addNewData(remoteStructureBean.getPages());
        }
        TabBean tab = remoteStructureBean.getTab();
        if (tab != null && !TextUtils.isEmpty(tab.getId()) && (segmentsList = tab.getSegmentsList()) != null && (!segmentsList.isEmpty()) && (items = tab.getSegmentsList().get(0).getItems()) != null && (!items.isEmpty())) {
            TabDataManager tabDataManager = (TabDataManager) serviceManager.getService(TabDataManager.class);
            if (tabDataManager == null) {
                throw new RuntimeException("Muster register TabDataManager first");
            }
            tabDataManager.addNewData(tab);
        }
        return Unit.INSTANCE;
    }

    public final Object insertOrUpdateTab(TabBean tabBean, Continuation continuation) {
        String id = tabBean.getId();
        if (id == null) {
            id = "";
        }
        Object objInsertOrUpdateTab = tangramRoomDB().getTabDao().insertOrUpdateTab(new TabEntity(id, tabBean), continuation);
        return objInsertOrUpdateTab == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertOrUpdateTab : Unit.INSTANCE;
    }

    public final Object insertPageEntity(PageEntity pageEntity, Continuation continuation) {
        Object objInsertEntity = tangramRoomDB().getPageDao().insertEntity(pageEntity, continuation);
        return objInsertEntity == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertEntity : Unit.INSTANCE;
    }

    public final Object insertPageEntityList(List<PageEntity> list, Continuation continuation) {
        Object objInsertList = tangramRoomDB().getPageDao().insertList(list, continuation);
        return objInsertList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertList : Unit.INSTANCE;
    }

    public final Object insertRemoteDataSourceList(List<RemoteDataSourceBean> list, Continuation continuation) {
        Object objInsertDataSourceEntityList;
        List<DataSourceEntity> listTransDasRemoteToEntityList = transDasRemoteToEntityList(list);
        return (listTransDasRemoteToEntityList == null || (objInsertDataSourceEntityList = INSTANCE.insertDataSourceEntityList(listTransDasRemoteToEntityList, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertDataSourceEntityList;
    }

    public final Object insertRemotePageList(List<PageBean> list, Continuation continuation) {
        Object objInsertPageEntityList;
        List<PageEntity> listTransPageRemoteToEntityList = transPageRemoteToEntityList(list);
        return (listTransPageRemoteToEntityList == null || (objInsertPageEntityList = INSTANCE.insertPageEntityList(listTransPageRemoteToEntityList, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertPageEntityList;
    }

    public final Object insertRemoteStyleList(List<StyleScheme> list, Continuation continuation) {
        Object objInsertStyleEntityList;
        List<StyleEntity> listTransStyleRemoteToEntityList = transStyleRemoteToEntityList(list);
        return (listTransStyleRemoteToEntityList == null || (objInsertStyleEntityList = INSTANCE.insertStyleEntityList(listTransStyleRemoteToEntityList, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertStyleEntityList;
    }

    public final Object insertStyleEntity(StyleEntity styleEntity, Continuation continuation) {
        Object objInsertEntity = tangramRoomDB().getStyleDao().insertEntity(styleEntity, continuation);
        return objInsertEntity == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertEntity : Unit.INSTANCE;
    }

    public final Object insertStyleEntityList(List<StyleEntity> list, Continuation continuation) {
        Object objInsertList = tangramRoomDB().getStyleDao().insertList(list, continuation);
        return objInsertList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertList : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #3 {all -> 0x0115, blocks: (B:58:0x0105, B:60:0x010d), top: B:87:0x0105, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0118 A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #1 {all -> 0x0113, blocks: (B:57:0x0100, B:61:0x010f, B:67:0x0118, B:71:0x0130, B:72:0x0133, B:58:0x0105, B:60:0x010d, B:69:0x012e), top: B:85:0x0100, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r6, r1) == r3) goto L80;
     */
    @Override // com.disney.wdpro.tangram.config.repository.BaseRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object preload$tangram_release(byte[] r25, java.lang.String r26, int r27, kotlin.coroutines.Continuation r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.tangram.config.repository.TangramDataRepository.preload$tangram_release(byte[], java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object preloadFormRaw(int i, String str, int i2, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, new AnonymousClass2(i, str, i2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final List<RemoteDataSourceBean> transDasEntityToRemoteList(List<DataSourceEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                RemoteDataSourceBean dataSource = ((DataSourceEntity) it.next()).getDataSource();
                if (dataSource != null) {
                    arrayList.add(dataSource);
                }
            }
        }
        return arrayList;
    }

    public final List<DataSourceEntity> transDasRemoteToEntityList(List<RemoteDataSourceBean> list) {
        if (list == null) {
            return null;
        }
        List<RemoteDataSourceBean> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (RemoteDataSourceBean remoteDataSourceBean : list2) {
            arrayList.add(new DataSourceEntity(remoteDataSourceBean.getCode(), remoteDataSourceBean));
        }
        return arrayList;
    }

    public final List<PageBean> transPageEntityToRemoteList(List<PageEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                PageBean pageBean = ((PageEntity) it.next()).getPageBean();
                if (pageBean != null) {
                    arrayList.add(pageBean);
                }
            }
        }
        return arrayList;
    }

    public final List<PageEntity> transPageRemoteToEntityList(List<PageBean> list) {
        if (list == null) {
            return null;
        }
        List<PageBean> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (PageBean pageBean : list2) {
            arrayList.add(new PageEntity(pageBean.getPageCategory(), pageBean));
        }
        return arrayList;
    }

    public final List<StyleScheme> transStyleEntityToRemoteList(List<StyleEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                StyleScheme style = ((StyleEntity) it.next()).getStyle();
                if (style != null) {
                    arrayList.add(style);
                }
            }
        }
        return arrayList;
    }

    public final List<StyleEntity> transStyleRemoteToEntityList(List<StyleScheme> list) {
        if (list == null) {
            return null;
        }
        List<StyleScheme> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (StyleScheme styleScheme : list2) {
            arrayList.add(new StyleEntity(styleScheme.getId(), styleScheme));
        }
        return arrayList;
    }
}
