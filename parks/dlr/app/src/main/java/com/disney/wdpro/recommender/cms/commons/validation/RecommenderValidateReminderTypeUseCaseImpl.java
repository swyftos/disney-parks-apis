package com.disney.wdpro.recommender.cms.commons.validation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfigurationContent;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCaseImpl;", "Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCase;", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "config", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "reminderType", "", "invoke", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;)Z", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "Lcom/disney/wdpro/analytics/o;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderValidateReminderTypeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderValidateReminderTypeUseCase.kt\ncom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCaseImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n27#2,2:31\n29#2,3:36\n1761#3,3:33\n*S KotlinDebug\n*F\n+ 1 RecommenderValidateReminderTypeUseCase.kt\ncom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCaseImpl\n*L\n21#1:31,2\n21#1:36,3\n26#1:33,3\n*E\n"})
public final class RecommenderValidateReminderTypeUseCaseImpl implements RecommenderValidateReminderTypeUseCase {

    @NotNull
    private final GenieRecommenderConfiguration config;

    @NotNull
    private final o crashHelper;

    @Inject
    public RecommenderValidateReminderTypeUseCaseImpl(@NotNull GenieRecommenderConfiguration genieRecommenderConfiguration, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(genieRecommenderConfiguration, "config");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.config = genieRecommenderConfiguration;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.cms.commons.validation.RecommenderValidateReminderTypeUseCase
    public boolean invoke(@NotNull RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType) {
        Result.Success failure;
        Intrinsics.checkNotNullParameter(reminderType, "reminderType");
        o oVar = this.crashHelper;
        try {
            Object objMo1getConfigurationd1pmJ48 = this.config.mo1getConfigurationd1pmJ48();
            ResultKt.throwOnFailure(objMo1getConfigurationd1pmJ48);
            List<String> enabledGeniePlusReminderTypes = ((GenieRecommenderConfigurationContent) objMo1getConfigurationd1pmJ48).getEnabledGeniePlusReminderTypes();
            boolean z = false;
            if (!(enabledGeniePlusReminderTypes instanceof Collection) || !enabledGeniePlusReminderTypes.isEmpty()) {
                Iterator<T> it = enabledGeniePlusReminderTypes.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual((String) it.next(), reminderType.name())) {
                        z = true;
                        break;
                    }
                }
            }
            failure = new Result.Success(Boolean.valueOf(z));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return ((Boolean) com.disney.wdpro.ma.support.core.result.ResultKt.successOr(failure, Boolean.FALSE)).booleanValue();
    }
}
