package com.disney.wdpro.transportation.car_finder_ui.data;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.transportation.car_finder_ui.data.configuration.CarLocatorConfiguration;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ParkRepository;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ConfigurationModel;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkDataModel;
import com.disney.wdpro.transportation.car_finder_ui.data.model.ParkingLotProperties;
import com.disney.wdpro.transportation.car_finder_ui.data.remote.GuestParkingDetailRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.mapper.ParkListModelMapper;
import com.disney.wdpro.transportation.car_finder_ui.domain.mapper.ParkModelMapper;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkingItemModel;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.DecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.Executor;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0096@¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0017H\u0096@¢\u0006\u0002\u0010\u0019J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00172\u0006\u0010#\u001a\u00020 H\u0096@¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u0017H\u0096@¢\u0006\u0002\u0010\u0019J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u0010)J \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepositoryImpl;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepository;", "executor", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Executor;", "newRelicUtils", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;", "carLocatorConfiguration", "Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration;", "configurationRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationRepository;", "guestParkingDetailRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepository;", "parkRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkRepository;", "parkingModelMapper", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkModelMapper;", "parkListModelMapper", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkListModelMapper;", "decryptionHandler", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/util/Executor;Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration;Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ConfigurationRepository;Lcom/disney/wdpro/transportation/car_finder_ui/data/remote/GuestParkingDetailRepository;Lcom/disney/wdpro/transportation/car_finder_ui/data/couchbase/ParkRepository;Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkModelMapper;Lcom/disney/wdpro/transportation/car_finder_ui/domain/mapper/ParkListModelMapper;Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;)V", "getCarFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "parkingId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "saveGuestParkingModel", "", "guestParkingModel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGuestParkingModel", "fillCarFinderModel", "configuration", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel;", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/model/ConfigurationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDefaultCarFinderModel", "parkingList", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingItemModel;", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCarFinderRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarFinderRepositoryImpl.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepositoryImpl\n+ 2 TransformationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/TransformationUtilsKt\n*L\n1#1,164:1\n86#2,2:165\n*S KotlinDebug\n*F\n+ 1 CarFinderRepositoryImpl.kt\ncom/disney/wdpro/transportation/car_finder_ui/data/CarFinderRepositoryImpl\n*L\n145#1:165,2\n*E\n"})
public final class CarFinderRepositoryImpl implements CarFinderRepository {

    @NotNull
    private static final String WDW_ENV = "wdw";

    @NotNull
    private static final String WDW_STATIC_FILENAME = "wdw_static_data_model";

    @NotNull
    private final CarLocatorConfiguration carLocatorConfiguration;

    @NotNull
    private final ConfigurationRepository configurationRepository;

    @NotNull
    private final DecryptionHandler decryptionHandler;

    @NotNull
    private final Executor executor;

    @NotNull
    private final GuestParkingDetailRepository guestParkingDetailRepository;

    @NotNull
    private final CarLocatorNewRelicUtils newRelicUtils;

    @NotNull
    private final ParkListModelMapper parkListModelMapper;

    @NotNull
    private final ParkRepository parkRepository;

    @NotNull
    private final ParkModelMapper parkingModelMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$deleteGuestParkingModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", ""}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$deleteGuestParkingModel$2", f = "CarFinderRepositoryImpl.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Unit>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CarFinderRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GuestParkingDetailRepository guestParkingDetailRepository = CarFinderRepositoryImpl.this.guestParkingDetailRepository;
                    this.label = 1;
                    if (guestParkingDetailRepository.deleteGuestParkingDetail(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(Unit.INSTANCE);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<Unit>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$fillCarFinderModel$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl", f = "CarFinderRepositoryImpl.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {107}, m = "fillCarFinderModel", n = {"configuration", "$this$fillCarFinderModel_u24lambda_u240", "$i$a$-with-CarFinderRepositoryImpl$fillCarFinderModel$2"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CarFinderRepositoryImpl.this.fillCarFinderModel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$getCarFinderModel$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$getCarFinderModel$2", f = "CarFinderRepositoryImpl.kt", i = {1, 1}, l = {38, 39}, m = "invokeSuspend", n = {"configuration", "$i$a$-let-CarFinderRepositoryImpl$getCarFinderModel$2$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00002 extends SuspendLambda implements Function1<Continuation<? super Result<? extends CarFinderModel>>, Object> {
        int I$0;
        Object L$0;
        int label;

        C00002(Continuation<? super C00002> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CarFinderRepositoryImpl.this.new C00002(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
        
            if (r6 == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConfigurationRepository configurationRepository = CarFinderRepositoryImpl.this.configurationRepository;
                this.label = 1;
                obj = configurationRepository.getConfiguration(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result != null) {
                return result;
            }
            Result defaultCarFinderModel$default = CarFinderRepositoryImpl.getDefaultCarFinderModel$default(CarFinderRepositoryImpl.this, null, 1, null);
            CarFinderRepositoryImpl.this.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.COPIES, new NullPointerException("ConfigurationModel should not be null"));
            return defaultCarFinderModel$default;
            ConfigurationModel configurationModel = (ConfigurationModel) obj;
            if (configurationModel != null) {
                CarFinderRepositoryImpl carFinderRepositoryImpl = CarFinderRepositoryImpl.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(configurationModel);
                this.I$0 = 0;
                this.label = 2;
                obj = carFinderRepositoryImpl.fillCarFinderModel(configurationModel, this);
            }
            Result defaultCarFinderModel$default2 = CarFinderRepositoryImpl.getDefaultCarFinderModel$default(CarFinderRepositoryImpl.this, null, 1, null);
            CarFinderRepositoryImpl.this.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.COPIES, new NullPointerException("ConfigurationModel should not be null"));
            return defaultCarFinderModel$default2;
        }

        public final Object invoke(Continuation<? super Result<? extends CarFinderModel>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$getGuestParkingModel$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$getGuestParkingModel$2", f = "CarFinderRepositoryImpl.kt", i = {}, l = {TicketsAndPassesViewActivity.ALPHA_DISABLE_PERCENT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00012 extends SuspendLambda implements Function1<Continuation<? super Result<? extends GuestParkingModel>>, Object> {
        int label;

        C00012(Continuation<? super C00012> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CarFinderRepositoryImpl.this.new C00012(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GuestParkingDetailRepository guestParkingDetailRepository = CarFinderRepositoryImpl.this.guestParkingDetailRepository;
                    this.label = 1;
                    obj = guestParkingDetailRepository.getGuestParkingDetail(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(obj);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends GuestParkingModel>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$getParkModel$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$getParkModel$2", f = "CarFinderRepositoryImpl.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00022 extends SuspendLambda implements Function1<Continuation<? super Result<? extends ParkModel>>, Object> {
        final /* synthetic */ String $parkingId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00022(String str, Continuation<? super C00022> continuation) {
            super(1, continuation);
            this.$parkingId = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CarFinderRepositoryImpl.this.new C00022(this.$parkingId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ParkRepository parkRepository = CarFinderRepositoryImpl.this.parkRepository;
                String str = this.$parkingId;
                this.label = 1;
                obj = parkRepository.getParkModel(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ParkDataModel parkDataModel = (ParkDataModel) obj;
            if (parkDataModel == null) {
                return new Result.Failure(new NullPointerException("Park Model Should not be null"));
            }
            CarFinderRepositoryImpl carFinderRepositoryImpl = CarFinderRepositoryImpl.this;
            String str2 = this.$parkingId;
            try {
                parkDataModel.checkNotNullInformation();
                return new Result.Success(carFinderRepositoryImpl.parkingModelMapper.map(parkDataModel));
            } catch (Exception e) {
                return new Result.Failure(new NullPointerException("Error loading ParkModel of " + str2 + TicketsAndPassesAccessibilityUtil.LABEL_SEPARATOR + e.getMessage()));
            }
        }

        public final Object invoke(Continuation<? super Result<? extends ParkModel>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$saveGuestParkingModel$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", ""}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepositoryImpl$saveGuestParkingModel$2", f = "CarFinderRepositoryImpl.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00032 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ GuestParkingModel $guestParkingModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00032(GuestParkingModel guestParkingModel, Continuation<? super C00032> continuation) {
            super(1, continuation);
            this.$guestParkingModel = guestParkingModel;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CarFinderRepositoryImpl.this.new C00032(this.$guestParkingModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GuestParkingDetailRepository guestParkingDetailRepository = CarFinderRepositoryImpl.this.guestParkingDetailRepository;
                    GuestParkingModel guestParkingModel = this.$guestParkingModel;
                    this.label = 1;
                    if (guestParkingDetailRepository.saveGuestParkingDetail(guestParkingModel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(Unit.INSTANCE);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<Unit>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CarFinderRepositoryImpl(@NotNull Executor executor, @NotNull CarLocatorNewRelicUtils carLocatorNewRelicUtils, @NotNull CarLocatorConfiguration carLocatorConfiguration, @NotNull ConfigurationRepository configurationRepository, @NotNull GuestParkingDetailRepository guestParkingDetailRepository, @NotNull ParkRepository parkRepository, @NotNull ParkModelMapper parkModelMapper, @NotNull ParkListModelMapper parkListModelMapper, @NotNull DecryptionHandler decryptionHandler) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(carLocatorNewRelicUtils, "newRelicUtils");
        Intrinsics.checkNotNullParameter(carLocatorConfiguration, "carLocatorConfiguration");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(guestParkingDetailRepository, "guestParkingDetailRepository");
        Intrinsics.checkNotNullParameter(parkRepository, "parkRepository");
        Intrinsics.checkNotNullParameter(parkModelMapper, "parkingModelMapper");
        Intrinsics.checkNotNullParameter(parkListModelMapper, "parkListModelMapper");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        this.executor = executor;
        this.newRelicUtils = carLocatorNewRelicUtils;
        this.carLocatorConfiguration = carLocatorConfiguration;
        this.configurationRepository = configurationRepository;
        this.guestParkingDetailRepository = guestParkingDetailRepository;
        this.parkRepository = parkRepository;
        this.parkingModelMapper = parkModelMapper;
        this.parkListModelMapper = parkListModelMapper;
        this.decryptionHandler = decryptionHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object fillCarFinderModel(ConfigurationModel configurationModel, Continuation<? super Result<? extends CarFinderModel>> continuation) {
        AnonymousClass1 anonymousClass1;
        CarFinderModel carFinderModel;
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
        Object parkingLotProperties = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(parkingLotProperties);
            CarFinderModel carFinderModel2 = new CarFinderModel(null, null, null, null, null, null, null, null, 255, null);
            carFinderModel2.setTitle(configurationModel.getTitle());
            carFinderModel2.setToggles(configurationModel.getConfiguration());
            carFinderModel2.setFindParkingLocationCopiesModel(configurationModel.getFindParkingLocationCopies());
            carFinderModel2.setAboutCopiesModel(configurationModel.getAboutCopies());
            carFinderModel2.setLocationInfoCopiesModel(configurationModel.getLocationInfoCopies());
            carFinderModel2.setParkListCopiesModel(configurationModel.getParkListCopies());
            carFinderModel2.setParkListByPark(configurationModel.getParkListCopiesByPark());
            ParkRepository parkRepository = this.parkRepository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(configurationModel);
            anonymousClass1.L$1 = carFinderModel2;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            parkingLotProperties = parkRepository.getParkingLotProperties(anonymousClass1);
            if (parkingLotProperties == coroutine_suspended) {
                return coroutine_suspended;
            }
            carFinderModel = carFinderModel2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            carFinderModel = (CarFinderModel) anonymousClass1.L$1;
            ResultKt.throwOnFailure(parkingLotProperties);
        }
        ParkingLotProperties parkingLotProperties2 = (ParkingLotProperties) parkingLotProperties;
        if (parkingLotProperties2 != null) {
            carFinderModel.setParkingList(this.parkListModelMapper.map(parkingLotProperties2));
        } else {
            Result defaultCarFinderModel$default = getDefaultCarFinderModel$default(this, null, 1, null);
            this.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.COPIES, new NullPointerException("ParkingLotProperties should not be null"));
            if (defaultCarFinderModel$default instanceof Result.Success) {
                carFinderModel.setParkingList(((CarFinderModel) ((Result.Success) defaultCarFinderModel$default).getData()).getParkingList());
            }
        }
        try {
            carFinderModel.checkIsValid();
            return new Result.Success(carFinderModel);
        } catch (IllegalStateException e) {
            this.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.COPIES, e);
            return getDefaultCarFinderModel(carFinderModel.getParkingList());
        }
    }

    private final Result<CarFinderModel> getDefaultCarFinderModel(List<? extends ParkingItemModel> parkingList) {
        try {
            if (StringsKt.contains$default(this.carLocatorConfiguration.getDefaultDataFile(), WDW_ENV, false, 2, (Object) null)) {
                CarFinderModel carFinderModelEncryptedFileToModel = TransformationUtilsKt.encryptedFileToModel(WDW_STATIC_FILENAME, this.decryptionHandler);
                if (parkingList != null) {
                    carFinderModelEncryptedFileToModel.setParkingList(parkingList);
                }
                carFinderModelEncryptedFileToModel.checkIsValid();
                return new Result.Success(carFinderModelEncryptedFileToModel);
            }
            String defaultDataFile = this.carLocatorConfiguration.getDefaultDataFile();
            h.a aVar = new h.a();
            ClassLoader classLoader = CarFinderRepositoryImpl.class.getClassLoader();
            Object objDecode = aVar.decode(classLoader != null ? classLoader.getResourceAsStream(defaultDataFile) : null, CarFinderModel.class);
            if (objDecode == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel");
            }
            CarFinderModel carFinderModel = (CarFinderModel) objDecode;
            Intrinsics.checkNotNull(carFinderModel, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel");
            if (parkingList != null) {
                carFinderModel.setParkingList(parkingList);
            }
            carFinderModel.checkIsValid();
            return new Result.Success(carFinderModel);
        } catch (Exception e) {
            return new Result.Failure(new NullPointerException("Error loading Default Model : " + e.getMessage()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Result getDefaultCarFinderModel$default(CarFinderRepositoryImpl carFinderRepositoryImpl, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return carFinderRepositoryImpl.getDefaultCarFinderModel(list);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository
    @Nullable
    public Object deleteGuestParkingModel(@NotNull Continuation<? super Result<Unit>> continuation) {
        return this.executor.launchInThread(new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository
    @Nullable
    public Object getCarFinderModel(@NotNull Continuation<? super Result<? extends CarFinderModel>> continuation) {
        return this.executor.launchInThread(new C00002(null), continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository
    @Nullable
    public Object getGuestParkingModel(@NotNull Continuation<? super Result<? extends GuestParkingModel>> continuation) {
        return this.executor.launchInThread(new C00012(null), continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository
    @Nullable
    public Object getParkModel(@NotNull String str, @NotNull Continuation<? super Result<? extends ParkModel>> continuation) {
        return this.executor.launchInThread(new C00022(str, null), continuation);
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.CarFinderRepository
    @Nullable
    public Object saveGuestParkingModel(@NotNull GuestParkingModel guestParkingModel, @NotNull Continuation<? super Result<Unit>> continuation) {
        return this.executor.launchInThread(new C00032(guestParkingModel, null), continuation);
    }
}
