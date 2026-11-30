package com.disney.wdpro.transportation.car_finder_ui.data.remote;

import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.service.GuestParkingService;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.util.Executor;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepositoryImpl;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepository;", "guestParkingService", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingService;", "executor", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Executor;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/service/GuestParkingService;Lcom/disney/wdpro/transportation/car_finder_ui/util/Executor;)V", "getGuestParkingDetail", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveGuestParkingDetail", "", "guestParkingModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGuestParkingDetail", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class GuestParkingDetailRepositoryImpl implements GuestParkingDetailRepository {
    public static final int NOT_FOUND_STATUS = 404;
    public static final int OK_DELETE_STATUS = 204;
    public static final int OK_STATUS = 200;

    @NotNull
    private final Executor executor;

    @NotNull
    private final GuestParkingService guestParkingService;

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl$deleteGuestParkingDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl$deleteGuestParkingDetail$2", f = "GuestParkingDetailRepositoryImpl.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GuestParkingDetailRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0<Integer> w0VarDeleteAsync = GuestParkingDetailRepositoryImpl.this.guestParkingService.deleteAsync();
                    this.label = 1;
                    obj = w0VarDeleteAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Number) obj).intValue() == 204) {
                    return Unit.INSTANCE;
                }
                throw new IOException("There was a problem deleting the Guest Parking Info");
            } catch (Exception e) {
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl$getGuestParkingDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl$getGuestParkingDetail$2", f = "GuestParkingDetailRepositoryImpl.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00042 extends SuspendLambda implements Function1<Continuation<? super GuestParkingModel>, Object> {
        int label;

        C00042(Continuation<? super C00042> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GuestParkingDetailRepositoryImpl.this.new C00042(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.i0 */
        public final Object invokeSuspend(Object obj) throws i0, IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0<GuestParkingModel> w0VarFetchAsync = GuestParkingDetailRepositoryImpl.this.guestParkingService.fetchAsync();
                    this.label = 1;
                    obj = w0VarFetchAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (GuestParkingModel) obj;
            } catch (i0 e) {
                e.getLocalizedMessage();
                if (e.getStatusCode() == 404) {
                    return new GuestParkingModel(null, null, null, null, null, null, null, null, null, 511, null);
                }
                throw e;
            }
        }

        public final Object invoke(Continuation<? super GuestParkingModel> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl$saveGuestParkingDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepositoryImpl$saveGuestParkingDetail$2", f = "GuestParkingDetailRepositoryImpl.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00052 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ GuestParkingModel $guestParkingModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00052(GuestParkingModel guestParkingModel, Continuation<? super C00052> continuation) {
            super(1, continuation);
            this.$guestParkingModel = guestParkingModel;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GuestParkingDetailRepositoryImpl.this.new C00052(this.$guestParkingModel, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0<Integer> w0VarUpdateAsync = GuestParkingDetailRepositoryImpl.this.guestParkingService.updateAsync(this.$guestParkingModel);
                    this.label = 1;
                    obj = w0VarUpdateAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Number) obj).intValue() == 200) {
                    return Unit.INSTANCE;
                }
                throw new IOException("There was a problem saving the Guest Parking Info");
            } catch (Exception e) {
                e.getLocalizedMessage();
                throw e;
            }
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public GuestParkingDetailRepositoryImpl(@NotNull GuestParkingService guestParkingService, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(guestParkingService, "guestParkingService");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.guestParkingService = guestParkingService;
        this.executor = executor;
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepository
    @Nullable
    public Object deleteGuestParkingDetail(@NotNull Continuation<? super Unit> continuation) {
        Object objLaunchInThread = this.executor.launchInThread(new AnonymousClass2(null), continuation);
        return objLaunchInThread == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLaunchInThread : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepository
    @Nullable
    public Object getGuestParkingDetail(@NotNull Continuation<? super GuestParkingModel> continuation) {
        return this.executor.launchInThread(new C00042(null), continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepository
    @Nullable
    public Object saveGuestParkingDetail(@NotNull GuestParkingModel guestParkingModel, @NotNull Continuation<? super Unit> continuation) {
        Object objLaunchInThread = this.executor.launchInThread(new C00052(guestParkingModel, null), continuation);
        return objLaunchInThread == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLaunchInThread : Unit.INSTANCE;
    }
}
