package com.disney.wdpro.ma.orion.cms.dynamicdata.plans;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PlanType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005J.\u0010\t\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\nj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b`\u000eR\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplatesRepository;", "", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getDynamicData", "getPlanTemplates", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplate;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPlanDescriptionTemplatesRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPlanDescriptionTemplatesRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplatesRepository\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n136#2,9:41\n216#2:50\n217#2:52\n145#2:53\n1#3:51\n*S KotlinDebug\n*F\n+ 1 OrionPlanDescriptionTemplatesRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/plans/OrionPlanDescriptionTemplatesRepository\n*L\n25#1:41,9\n25#1:50\n25#1:52\n25#1:53\n25#1:51\n*E\n"})
public final class OrionPlanDescriptionTemplatesRepository {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicData;

    @Inject
    public OrionPlanDescriptionTemplatesRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    @NotNull
    public final MagicAccessDynamicData<OrionCMSDocument> getDynamicData() {
        return this.dynamicData;
    }

    @NotNull
    public final Result<Map<String, OrionPlanDescriptionTemplate>> getPlanTemplates() {
        Map<String, PlanType> planTypes;
        Pair pair;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) getDynamicData().getDocument();
        if (orionCMSDocument == null || (planTypes = orionCMSDocument.getPlanTypes()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicData.getDocumentId(), "planTypes", (String) null, 4, (DefaultConstructorMarker) null));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, PlanType> entry : planTypes.entrySet()) {
            String key = entry.getKey();
            PlanType value = entry.getValue();
            String template = value.getTemplate();
            if (template == null) {
                pair = null;
            } else {
                String accessibility = value.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                pair = TuplesKt.to(key, new OrionPlanDescriptionTemplate(template, accessibility));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        return map.isEmpty() ? new Result.Failure(new IllegalStateException("Could not map successfully any plan types")) : new Result.Success(map);
    }
}
