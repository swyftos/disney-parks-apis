package com.disney.wdpro.eservices_ui.olci.viewmodels;

import android.icu.util.Calendar;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.olci.data.CleanManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManagerImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.utils.RealTimeHelper;
import fb.m;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001+B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020$0'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper;", "realTimeHelper", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;", "resortCheckInRepository", "Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;", "cleanManager", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "paymentManager", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;)V", "Lkotlin/Pair;", "", "pair", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "resortItemList", "", "redirectToScreens", "(Lkotlin/Pair;Ljava/util/List;)V", "pageKey", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "onCreate", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;", "paymentEvent", "sendPaymentEvent", "(Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent;)V", "onCleared", "()V", "Lcom/disney/wdpro/eservices_ui/olci/utils/RealTimeHelper;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;", "Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "Lzm0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState;", "_resortCheckInState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "getResortCheckInState", "()Lkotlinx/coroutines/flow/StateFlow;", "resortCheckInState", "ResortCheckInState", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCheckInViewmodel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCheckInViewmodel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n230#3,2:93\n*S KotlinDebug\n*F\n+ 1 ResortCheckInViewmodel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel\n*L\n74#1:93,2\n*E\n"})
public final class ResortCheckInViewmodel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<ResortCheckInState> _resortCheckInState;

    @NotNull
    private final CleanManager cleanManager;

    @NotNull
    private final PaymentManager paymentManager;

    @NotNull
    private final RealTimeHelper realTimeHelper;

    @NotNull
    private final ResortCheckInRepository resortCheckInRepository;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState;", "", "<init>", "()V", AccommodationProfile.NONE, "NavigateFragment", "NavigateUri", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState$NavigateFragment;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState$NavigateUri;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState$None;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ResortCheckInState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState$NavigateFragment;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateFragment extends ResortCheckInState {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateFragment INSTANCE = new NavigateFragment();

            private NavigateFragment() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState$NavigateUri;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState;", "uri", "", "<init>", "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NavigateUri extends ResortCheckInState {
            public static final int $stable = 0;

            @NotNull
            private final String uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateUri(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "uri");
                this.uri = str;
            }

            public static /* synthetic */ NavigateUri copy$default(NavigateUri navigateUri, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = navigateUri.uri;
                }
                return navigateUri.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            @NotNull
            public final NavigateUri copy(@NotNull String uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return new NavigateUri(uri);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigateUri) && Intrinsics.areEqual(this.uri, ((NavigateUri) other).uri);
            }

            @NotNull
            public final String getUri() {
                return this.uri;
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavigateUri(uri=" + this.uri + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState$None;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel$ResortCheckInState;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class None extends ResortCheckInState {
            public static final int $stable = 0;

            @NotNull
            public static final None INSTANCE = new None();

            private None() {
                super(null);
            }
        }

        public /* synthetic */ ResortCheckInState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ResortCheckInState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel$onCreate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel$onCreate$1", f = "ResortCheckInViewmodel.kt", i = {2, 2}, l = {41, 47, 48}, m = "invokeSuspend", n = {"it", "$i$a$-onSuccess-ResortCheckInViewmodel$onCreate$1$3"}, s = {"L$2", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $pageKey;
        final /* synthetic */ String $reservationNumber;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ResortCheckInViewmodel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, ResortCheckInViewmodel resortCheckInViewmodel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pageKey = str;
            this.$reservationNumber = str2;
            this.this$0 = resortCheckInViewmodel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pageKey, this.$reservationNumber, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d5 A[PHI: r8
  0x00d5: PHI (r8v15 java.lang.Object) = (r8v13 java.lang.Object), (r8v18 java.lang.Object) binds: [B:31:0x009f, B:36:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        
            if (r8 == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo183fetchResortItemListIoAF18A;
            ResortCheckInViewmodel resortCheckInViewmodel;
            List<? extends DisneyResortItem> list;
            ResortCheckInRepository resortCheckInRepository;
            Date time;
            Object obj2;
            List<? extends DisneyResortItem> list2;
            ResortCheckInViewmodel resortCheckInViewmodel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$pageKey;
                if (str != null && StringsKt.equals(str, ResortCheckInActivity.WEB_LINK, true)) {
                    if (m.b(this.$reservationNumber)) {
                        ResortCheckInRepository resortCheckInRepository2 = this.this$0.resortCheckInRepository;
                        String str2 = this.$reservationNumber;
                        this.label = 1;
                        objMo183fetchResortItemListIoAF18A = resortCheckInRepository2.mo182fetchResortItemgIAlus(str2, this);
                    } else {
                        ResortCheckInRepository resortCheckInRepository3 = this.this$0.resortCheckInRepository;
                        this.label = 2;
                        objMo183fetchResortItemListIoAF18A = resortCheckInRepository3.mo183fetchResortItemListIoAF18A(this);
                        if (objMo183fetchResortItemListIoAF18A != coroutine_suspended) {
                            resortCheckInViewmodel = this.this$0;
                            if (Result.isSuccess-impl(objMo183fetchResortItemListIoAF18A)) {
                                list = (List) objMo183fetchResortItemListIoAF18A;
                                resortCheckInRepository = resortCheckInViewmodel.resortCheckInRepository;
                                time = Calendar.getInstance().getTime();
                                Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                                this.L$0 = objMo183fetchResortItemListIoAF18A;
                                this.L$1 = resortCheckInViewmodel;
                                this.L$2 = list;
                                this.I$0 = 0;
                                this.label = 3;
                                if (resortCheckInRepository.saveTimeQRScanned(time, this) != coroutine_suspended) {
                                    obj2 = objMo183fetchResortItemListIoAF18A;
                                    list2 = list;
                                    resortCheckInViewmodel.redirectToScreens(resortCheckInViewmodel.realTimeHelper.getUrlFromQRScan(list2), list2);
                                    objMo183fetchResortItemListIoAF18A = obj2;
                                    resortCheckInViewmodel2 = this.this$0;
                                    if (Result.exceptionOrNull-impl(objMo183fetchResortItemListIoAF18A) != null) {
                                        resortCheckInViewmodel2._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                                    }
                                }
                            } else {
                                resortCheckInViewmodel2 = this.this$0;
                                if (Result.exceptionOrNull-impl(objMo183fetchResortItemListIoAF18A) != null) {
                                    resortCheckInViewmodel2._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                                }
                            }
                            Result.box-impl(objMo183fetchResortItemListIoAF18A);
                        }
                    }
                    return coroutine_suspended;
                }
                this.this$0._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
            } else if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    objMo183fetchResortItemListIoAF18A = ((Result) obj).unbox-impl();
                    resortCheckInViewmodel = this.this$0;
                    if (Result.isSuccess-impl(objMo183fetchResortItemListIoAF18A)) {
                        list = (List) objMo183fetchResortItemListIoAF18A;
                        resortCheckInRepository = resortCheckInViewmodel.resortCheckInRepository;
                        time = Calendar.getInstance().getTime();
                        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                        this.L$0 = objMo183fetchResortItemListIoAF18A;
                        this.L$1 = resortCheckInViewmodel;
                        this.L$2 = list;
                        this.I$0 = 0;
                        this.label = 3;
                        if (resortCheckInRepository.saveTimeQRScanned(time, this) != coroutine_suspended) {
                            obj2 = objMo183fetchResortItemListIoAF18A;
                            list2 = list;
                        }
                        return coroutine_suspended;
                    }
                    resortCheckInViewmodel2 = this.this$0;
                    if (Result.exceptionOrNull-impl(objMo183fetchResortItemListIoAF18A) != null) {
                        resortCheckInViewmodel2._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                    }
                    Result.box-impl(objMo183fetchResortItemListIoAF18A);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) this.L$2;
                    resortCheckInViewmodel = (ResortCheckInViewmodel) this.L$1;
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                resortCheckInViewmodel.redirectToScreens(resortCheckInViewmodel.realTimeHelper.getUrlFromQRScan(list2), list2);
                objMo183fetchResortItemListIoAF18A = obj2;
                resortCheckInViewmodel2 = this.this$0;
                if (Result.exceptionOrNull-impl(objMo183fetchResortItemListIoAF18A) != null) {
                    resortCheckInViewmodel2._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                }
                Result.box-impl(objMo183fetchResortItemListIoAF18A);
            } else {
                ResultKt.throwOnFailure(obj);
                objMo183fetchResortItemListIoAF18A = ((Result) obj).unbox-impl();
                ResortCheckInViewmodel resortCheckInViewmodel3 = this.this$0;
                if (Result.isSuccess-impl(objMo183fetchResortItemListIoAF18A)) {
                    resortCheckInViewmodel3._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                }
                ResortCheckInViewmodel resortCheckInViewmodel4 = this.this$0;
                if (Result.exceptionOrNull-impl(objMo183fetchResortItemListIoAF18A) != null) {
                    resortCheckInViewmodel4._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                }
                Result.box-impl(objMo183fetchResortItemListIoAF18A);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel$sendPaymentEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel$sendPaymentEvent$1", f = "ResortCheckInViewmodel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00311 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PaymentManagerImpl.PaymentEvent $paymentEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00311(PaymentManagerImpl.PaymentEvent paymentEvent, Continuation<? super C00311> continuation) {
            super(2, continuation);
            this.$paymentEvent = paymentEvent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortCheckInViewmodel.this.new C00311(this.$paymentEvent, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaymentManager paymentManager = ResortCheckInViewmodel.this.paymentManager;
                PaymentManagerImpl.PaymentEvent paymentEvent = this.$paymentEvent;
                this.label = 1;
                if (paymentManager.sendEvent(paymentEvent, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ResortCheckInViewmodel(@NotNull RealTimeHelper realTimeHelper, @NotNull ResortCheckInRepository resortCheckInRepository, @NotNull CleanManager cleanManager, @NotNull PaymentManager paymentManager) {
        Intrinsics.checkNotNullParameter(realTimeHelper, "realTimeHelper");
        Intrinsics.checkNotNullParameter(resortCheckInRepository, "resortCheckInRepository");
        Intrinsics.checkNotNullParameter(cleanManager, "cleanManager");
        Intrinsics.checkNotNullParameter(paymentManager, "paymentManager");
        this.realTimeHelper = realTimeHelper;
        this.resortCheckInRepository = resortCheckInRepository;
        this.cleanManager = cleanManager;
        this.paymentManager = paymentManager;
        this._resortCheckInState = s0.a(ResortCheckInState.None.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void redirectToScreens(Pair<String, String> pair, List<? extends DisneyResortItem> resortItemList) {
        if (Intrinsics.areEqual((String) pair.getFirst(), RealTimeHelper.URI)) {
            String str = (String) pair.getSecond();
            if (str != null) {
                this._resortCheckInState.setValue(new ResortCheckInState.NavigateUri(str));
                return;
            }
            return;
        }
        for (DisneyResortItem disneyResortItem : resortItemList) {
            if (StringsKt.equals$default(disneyResortItem.getReservationNumber(), (String) pair.getSecond(), false, 2, (Object) null)) {
                if (disneyResortItem.getResortItem() != null) {
                    this._resortCheckInState.setValue(ResortCheckInState.NavigateFragment.INSTANCE);
                    return;
                }
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    public final StateFlow<ResortCheckInState> getResortCheckInState() {
        return this._resortCheckInState;
    }

    protected void onCleared() {
        this.cleanManager.cleanDataSources();
        super.onCleared();
    }

    public final void onCreate(@Nullable String pageKey, @Nullable String reservationNumber) {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(pageKey, reservationNumber, this, null), 3, (Object) null);
    }

    public final void sendPaymentEvent(@NotNull PaymentManagerImpl.PaymentEvent paymentEvent) {
        Intrinsics.checkNotNullParameter(paymentEvent, "paymentEvent");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00311(paymentEvent, null), 3, (Object) null);
    }
}
