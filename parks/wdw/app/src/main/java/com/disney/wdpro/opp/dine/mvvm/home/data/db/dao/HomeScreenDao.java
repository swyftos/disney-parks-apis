package com.disney.wdpro.opp.dine.mvvm.home.data.db.dao;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindows;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.ext.DBExtensionsKt;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0011J*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0097@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0097@¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "getArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindows;", "type", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toggleArrivalWindows", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cleanArrivalWindows", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveArrivalWindows", "next", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToggleArrivalWindows", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HomeScreenDao {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao$saveArrivalWindows$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao", f = "HomeScreenDao.kt", i = {0, 0, 0, 1, 1, 1}, l = {37, 38}, m = "saveArrivalWindows$suspendImpl", n = {"$this", "toggleArrivalWindows", "next", "$this", "toggleArrivalWindows", "next"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeScreenDao.saveArrivalWindows$suspendImpl(HomeScreenDao.this, false, null, this);
        }
    }

    static /* synthetic */ Object getToggleArrivalWindows$suspendImpl(HomeScreenDao homeScreenDao, boolean z, Continuation<? super List<DBToggleArrivalWindows>> continuation) {
        return homeScreenDao.getArrivalWindows(DBExtensionsKt.toDBToggleArrivalWindowsType(z).name(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object saveArrivalWindows$suspendImpl(HomeScreenDao homeScreenDao, boolean z, List<DBToggleArrivalWindows> list, Continuation<? super List<Long>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = homeScreenDao.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = homeScreenDao.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strName = DBExtensionsKt.toDBToggleArrivalWindowsType(z).name();
            anonymousClass1.L$0 = homeScreenDao;
            anonymousClass1.L$1 = list;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            if (homeScreenDao.deleteArrivalWindows(strName, anonymousClass1) != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        z = anonymousClass1.Z$0;
        list = (List) anonymousClass1.L$1;
        homeScreenDao = (HomeScreenDao) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(homeScreenDao);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list);
        anonymousClass1.Z$0 = z;
        anonymousClass1.label = 2;
        Object objInsertArrivalWindows = homeScreenDao.insertArrivalWindows(list, anonymousClass1);
        return objInsertArrivalWindows == coroutine_suspended ? coroutine_suspended : objInsertArrivalWindows;
    }

    @Nullable
    public abstract Object cleanArrivalWindows(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object deleteArrivalWindows(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object getArrivalWindows(@NotNull String str, @NotNull Continuation<? super List<DBToggleArrivalWindows>> continuation);

    @Nullable
    public Object getToggleArrivalWindows(boolean z, @NotNull Continuation<? super List<DBToggleArrivalWindows>> continuation) {
        return getToggleArrivalWindows$suspendImpl(this, z, continuation);
    }

    @Nullable
    public abstract Object insertArrivalWindows(@NotNull List<DBToggleArrivalWindows> list, @NotNull Continuation<? super List<Long>> continuation);

    @Nullable
    public Object saveArrivalWindows(boolean z, @NotNull List<DBToggleArrivalWindows> list, @NotNull Continuation<? super List<Long>> continuation) {
        return saveArrivalWindows$suspendImpl(this, z, list, continuation);
    }
}
