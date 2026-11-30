package com.disney.wdpro.eservices_ui.resort.data.impl;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.configuration.CountdownConfiguration;
import com.disney.wdpro.eservices_ui.resort.couchbase.repository.ConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.data.ConfigurationModel;
import com.disney.wdpro.eservices_ui.resort.data.CountdownRepository;
import com.disney.wdpro.eservices_ui.resort.mvp.model.CountdownModel;
import com.disney.wdpro.eservices_ui.resort.utils.Result;
import com.disney.wdpro.httpclient.h;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/data/impl/CountdownRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/resort/data/CountdownRepository;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "countdownConfiguration", "Lcom/disney/wdpro/eservices_ui/resort/configuration/CountdownConfiguration;", "configurationRepository", "Lcom/disney/wdpro/eservices_ui/resort/couchbase/repository/ConfigurationRepository;", "newRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;Lcom/disney/wdpro/eservices_ui/resort/configuration/CountdownConfiguration;Lcom/disney/wdpro/eservices_ui/resort/couchbase/repository/ConfigurationRepository;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;)V", "getCountdownModel", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fillCountdownModel", "configuration", "Lcom/disney/wdpro/eservices_ui/resort/data/ConfigurationModel;", "getDefaultCountdownModel", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCountdownRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountdownRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/resort/data/impl/CountdownRepositoryImpl\n+ 2 TransformationUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/TransformationUtilsKt\n*L\n1#1,66:1\n8#2,3:67\n*S KotlinDebug\n*F\n+ 1 CountdownRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/resort/data/impl/CountdownRepositoryImpl\n*L\n53#1:67,3\n*E\n"})
public final class CountdownRepositoryImpl implements CountdownRepository {

    @NotNull
    public static final String DATA_EXCEPTION = "DScribeData";

    @NotNull
    private final ConfigurationRepository configurationRepository;

    @NotNull
    private final CountdownConfiguration countdownConfiguration;

    @NotNull
    private final Executor executor;

    @NotNull
    private final CommonNewRelicUtils newRelicUtils;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.data.impl.CountdownRepositoryImpl$getCountdownModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.data.impl.CountdownRepositoryImpl$getCountdownModel$2", f = "CountdownRepositoryImpl.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends CountdownModel>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CountdownRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Result resultFillCountdownModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConfigurationRepository configurationRepository = CountdownRepositoryImpl.this.configurationRepository;
                this.label = 1;
                obj = configurationRepository.getConfiguration(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ConfigurationModel configurationModel = (ConfigurationModel) obj;
            return (configurationModel == null || (resultFillCountdownModel = CountdownRepositoryImpl.this.fillCountdownModel(configurationModel)) == null) ? CountdownRepositoryImpl.this.getDefaultCountdownModel() : resultFillCountdownModel;
        }

        public final Object invoke(Continuation<? super Result<? extends CountdownModel>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CountdownRepositoryImpl(@NotNull Executor executor, @NotNull CountdownConfiguration countdownConfiguration, @NotNull ConfigurationRepository configurationRepository, @NotNull CommonNewRelicUtils commonNewRelicUtils) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(countdownConfiguration, "countdownConfiguration");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "newRelicUtils");
        this.executor = executor;
        this.countdownConfiguration = countdownConfiguration;
        this.configurationRepository = configurationRepository;
        this.newRelicUtils = commonNewRelicUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result<CountdownModel> fillCountdownModel(ConfigurationModel configuration) {
        CountdownModel countdownModel = new CountdownModel(null, null, false, null, null, null, null, 127, null);
        countdownModel.setCountdownEnabled(configuration.getCountdownEnabled());
        countdownModel.setArrivalDayMessage(configuration.getArrivalDayMessage());
        countdownModel.setPreArrivalDayMessage(configuration.getPreArrivalDayMessage());
        countdownModel.setDaysMessage(configuration.getDaysMessage());
        countdownModel.setSponsor(configuration.getSponsor());
        countdownModel.setFacilities(configuration.getFacilities());
        ArrayList<String> disabledResort = configuration.getDisabledResort();
        if (disabledResort == null) {
            disabledResort = new ArrayList<>();
        }
        countdownModel.setDisabledResorts(disabledResort);
        try {
            countdownModel.checkIsValid();
            return new Result.Success(countdownModel);
        } catch (IllegalStateException e) {
            this.newRelicUtils.trackCountdownConfigurationError(DATA_EXCEPTION, e);
            return getDefaultCountdownModel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Result<CountdownModel> getDefaultCountdownModel() {
        try {
            String defaultDataFile = this.countdownConfiguration.getDefaultDataFile();
            h.a aVar = new h.a();
            ClassLoader classLoader = CountdownRepositoryImpl.class.getClassLoader();
            Object objDecode = aVar.decode(classLoader != null ? classLoader.getResourceAsStream(defaultDataFile) : null, CountdownModel.class);
            if (objDecode == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.mvp.model.CountdownModel");
            }
            CountdownModel countdownModel = (CountdownModel) objDecode;
            Intrinsics.checkNotNull(countdownModel, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.mvp.model.CountdownModel");
            return new Result.Success(countdownModel);
        } catch (Exception e) {
            return new Result.Failure(new NullPointerException("Error loading Default Model : " + e.getMessage()));
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.data.CountdownRepository
    @Nullable
    public Object getCountdownModel(@NotNull Continuation<? super Result<? extends CountdownModel>> continuation) {
        return this.executor.launchRunBlocking(new AnonymousClass2(null));
    }
}
