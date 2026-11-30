package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContent;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096B¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCaseImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCase;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "recommenderConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;Lcom/disney/wdpro/analytics/o;)V", "", "", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class GetEnabledRecommendedActivityCardsUseCaseImpl implements GetEnabledRecommendedActivityCardsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final GenieRecommenderConfiguration recommenderConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCaseImpl$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCaseImpl$invoke$2", f = "GetEnabledRecommendedActivityCardsUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends String>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetEnabledRecommendedActivityCardsUseCaseImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List enabledActivityTypes;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = GetEnabledRecommendedActivityCardsUseCaseImpl.this.recommenderConfiguration.getConfiguration-d1pmJ48();
            if (!Result.isSuccess-impl(obj2)) {
                GetEnabledRecommendedActivityCardsUseCaseImpl.this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(Result.exceptionOrNull-impl(obj2)));
                return CollectionsKt.emptyList();
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            GenieRecommenderConfigurationContent genieRecommenderConfigurationContent = (GenieRecommenderConfigurationContent) obj2;
            if (genieRecommenderConfigurationContent != null && (enabledActivityTypes = genieRecommenderConfigurationContent.getEnabledActivityTypes()) != null) {
                return enabledActivityTypes;
            }
            List listEmptyList = CollectionsKt.emptyList();
            GetEnabledRecommendedActivityCardsUseCaseImpl.this.crashHelper.recordHandledException(new NullPointerException("Configuration is null"));
            return listEmptyList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public GetEnabledRecommendedActivityCardsUseCaseImpl(@NotNull GenieRecommenderConfiguration genieRecommenderConfiguration, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(genieRecommenderConfiguration, "recommenderConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.recommenderConfiguration = genieRecommenderConfiguration;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCase
    @Nullable
    public Object invoke(@NotNull Continuation<? super List<String>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }
}
