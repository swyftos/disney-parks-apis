package com.disney.wdpro.support.ftue;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import com.disney.wdpro.facility.feature.permissions.model.StepModel;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.ftue.full_stack.multi.MultiPermissionItemModel;
import com.disney.wdpro.support.ftue.full_stack.multi.MultiPermissionModel;
import com.disney.wdpro.support.ftue.full_stack.single.SinglePermissionModel;
import com.disney.wdpro.support.ftue.half_stack.HalfStackModel;
import com.disney.wdpro.support.ftue.step_by_step.StepByStepItemModel;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfModel;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MapDtoToModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a,\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007\u001a\u0016\u0010\u0000\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0016\u0010\u0000\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u000e\u0010\u0000\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0016¨\u0006\u0017"}, d2 = {"mapDtoToModel", "Lcom/disney/wdpro/support/ftue/ActionModel;", "dto", "Lcom/disney/wdpro/facility/feature/permissions/model/ActionModel;", "Lcom/disney/wdpro/support/ftue/half_stack/HalfStackModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "isComplete", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "permissionList", "", "Lcom/disney/wdpro/support/ftue/full_stack/multi/MultiPermissionItemModel;", "areRequiredCompleted", "Lcom/disney/wdpro/facility/feature/permissions/model/PermissionItemModel;", "Lcom/disney/wdpro/support/ftue/full_stack/single/SinglePermissionModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "Lcom/disney/wdpro/support/ftue/step_by_step/half/StepByStepHalfModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "Lcom/disney/wdpro/support/ftue/step_by_step/single/StepByStepSingleModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepItemModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/StepModel;", "disney-support-lib_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMapDtoToModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapDtoToModel.kt\ncom/disney/wdpro/support/ftue/MapDtoToModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1549#2:154\n1620#2,3:155\n1549#2:159\n1620#2,3:160\n1#3:158\n*S KotlinDebug\n*F\n+ 1 MapDtoToModel.kt\ncom/disney/wdpro/support/ftue/MapDtoToModelKt\n*L\n41#1:154\n41#1:155,3\n128#1:159\n128#1:160,3\n*E\n"})
public final class MapDtoToModelKt {
    public static final StepByStepItemModel mapDtoToModel(StepModel stepModel) {
        Intrinsics.checkNotNullParameter(stepModel, "dto");
        ImageDefinition imageDefinition = new ImageDefinition(stepModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = stepModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.title.text");
        return new StepByStepItemModel(imageDefinition, new Text(text, stepModel.getTitle().getAccessibility(), null, null, null, null, 60, null));
    }

    public static final StepByStepSingleModel mapDtoToModel(com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel stepByStepSingleModel, boolean z) {
        Intrinsics.checkNotNullParameter(stepByStepSingleModel, "dto");
        GradientModel gradient = stepByStepSingleModel.getGradient();
        Intrinsics.checkNotNullExpressionValue(gradient, "dto.gradient");
        ImageDefinition imageDefinition = new ImageDefinition(stepByStepSingleModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = stepByStepSingleModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.title.text");
        Text text2 = new Text(text, stepByStepSingleModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text3 = stepByStepSingleModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "dto.description.text");
        DescriptionModel descriptionModel = new DescriptionModel(new Text(text3, stepByStepSingleModel.getDescription().getAccessibility(), null, null, null, null, 60, null), stepByStepSingleModel.getDescription().getIcon(), stepByStepSingleModel.getDescription().getUrl(), stepByStepSingleModel.getDescription().getAnalytics(), null, 16, null);
        List<StepModel> steps = stepByStepSingleModel.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "dto.steps");
        List<StepModel> list = steps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StepModel stepModel : list) {
            Intrinsics.checkNotNull(stepModel, "null cannot be cast to non-null type com.disney.wdpro.facility.feature.permissions.model.StepModel");
            arrayList.add(mapDtoToModel(stepModel));
        }
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = stepByStepSingleModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "dto.action");
        return new StepByStepSingleModel(gradient, imageDefinition, text2, descriptionModel, arrayList, mapDtoToModel(action), z);
    }

    public static final MultiPermissionItemModel mapDtoToModel(PermissionItemModel permissionItemModel, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(permissionItemModel, "dto");
        if (z) {
            str = "Checked";
        } else if (!z) {
            str = "Unchecked";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        String id = permissionItemModel.getId();
        Intrinsics.checkNotNullExpressionValue(id, "dto.id");
        String text = permissionItemModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.title.text");
        Text text2 = new Text(text, str + " " + permissionItemModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String icon = permissionItemModel.getTitle().getIcon();
        if (icon == null) {
            icon = "";
        }
        DescriptionModel descriptionModel = new DescriptionModel(text2, icon, permissionItemModel.getTitle().getUrl(), permissionItemModel.getTitle().getAnalytics(), null, 16, null);
        String text3 = permissionItemModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "dto.description.text");
        Text text4 = new Text(text3, permissionItemModel.getDescription().getAccessibility(), null, null, null, null, 60, null);
        com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel stepByStep = permissionItemModel.getStepByStep();
        StepByStepSingleModel stepByStepSingleModelMapDtoToModel = stepByStep != null ? mapDtoToModel(stepByStep, z) : null;
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = permissionItemModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "dto.action");
        return new MultiPermissionItemModel(id, descriptionModel, text4, stepByStepSingleModelMapDtoToModel, mapDtoToModel(action), z);
    }

    public static final MultiPermissionModel mapDtoToModel(MultiModel multiModel, List<MultiPermissionItemModel> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(multiModel, "dto");
        Intrinsics.checkNotNullParameter(list, "permissionList");
        GradientModel gradient = multiModel.getGradient();
        Intrinsics.checkNotNullExpressionValue(gradient, "dto.gradient");
        ImageDefinition imageDefinition = new ImageDefinition(multiModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = multiModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.title.text");
        Text text2 = new Text(text, multiModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text3 = multiModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "dto.description.text");
        DescriptionModel descriptionModel = new DescriptionModel(new Text(text3, multiModel.getDescription().getAccessibility(), null, null, null, null, 60, null), multiModel.getDescription().getIcon(), multiModel.getDescription().getUrl(), multiModel.getDescription().getAnalytics(), null, 16, null);
        String text4 = multiModel.getAction().getIncomplete().getText();
        Intrinsics.checkNotNullExpressionValue(text4, "dto.action.incomplete.text");
        Text text5 = new Text(text4, multiModel.getAction().getIncomplete().getAccessibility(), null, null, null, null, 60, null);
        String url = multiModel.getAction().getUrl();
        if (url == null) {
            url = "";
        }
        Action.DeepLink deepLink = new Action.DeepLink(url, null, null, 6, null);
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = multiModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "dto.action");
        return new MultiPermissionModel(gradient, imageDefinition, text2, descriptionModel, list, new CTA(text5, deepLink, mapDtoToModel(action).getActionIncomplete().getAnalytics(), null, null, false, null, null, null, null, null, null, null, null, null, null, null, 131064, null), z, z2);
    }

    public static final ActionModel mapDtoToModel(com.disney.wdpro.facility.feature.permissions.model.ActionModel actionModel) {
        Intrinsics.checkNotNullParameter(actionModel, "dto");
        String text = actionModel.getIncomplete().getText();
        if (text == null) {
            text = "";
        }
        String accessibility = actionModel.getIncomplete().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        Text text2 = new Text(text, accessibility, null, null, null, null, 60, null);
        String url = actionModel.getUrl();
        if (url == null) {
            url = "";
        }
        CTA cta = new CTA(text2, new Action.DeepLink(url, null, null, 6, null), null, null, null, false, null, null, null, null, null, null, null, null, null, actionModel.getAnalytics(), null, 98300, null);
        String text3 = actionModel.getComplete().getText();
        if (text3 == null) {
            text3 = "";
        }
        String accessibility2 = actionModel.getComplete().getAccessibility();
        if (accessibility2 == null) {
            accessibility2 = "";
        }
        Text text4 = new Text(text3, accessibility2, null, null, null, null, 60, null);
        String url2 = actionModel.getUrl();
        if (url2 == null) {
            url2 = "";
        }
        return new ActionModel(cta, new CTA(text4, new Action.DeepLink(url2, null, null, 6, null), null, null, null, false, null, null, null, null, null, null, null, null, null, actionModel.getAnalytics(), null, 98300, null));
    }

    public static final SinglePermissionModel mapDtoToModel(SingleModel singleModel, boolean z) {
        boolean z2;
        StepByStepSingleModel stepByStepSingleModelMapDtoToModel;
        Intrinsics.checkNotNullParameter(singleModel, "dto");
        GradientModel gradient = singleModel.getGradient();
        Intrinsics.checkNotNullExpressionValue(gradient, "dto.gradient");
        ImageDefinition imageDefinition = new ImageDefinition(singleModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = singleModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.title.text");
        Text text2 = new Text(text, singleModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text3 = singleModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "dto.description.text");
        DescriptionModel descriptionModel = new DescriptionModel(new Text(text3, singleModel.getDescription().getAccessibility(), null, null, null, null, 60, null), singleModel.getDescription().getIcon(), singleModel.getDescription().getUrl(), singleModel.getDescription().getAnalytics(), singleModel.getDescription().getDescriptionRichText());
        StepByStepModel stepByStep = singleModel.getStepByStep();
        if (stepByStep != null) {
            z2 = z;
            stepByStepSingleModelMapDtoToModel = mapDtoToModel((com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel) stepByStep, z2);
        } else {
            z2 = z;
            stepByStepSingleModelMapDtoToModel = null;
        }
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = singleModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "dto.action");
        ActionModel actionModelMapDtoToModel = mapDtoToModel(action);
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action2 = singleModel.getAction2();
        return new SinglePermissionModel(gradient, imageDefinition, text2, descriptionModel, stepByStepSingleModelMapDtoToModel, actionModelMapDtoToModel, action2 != null ? mapDtoToModel(action2) : null, z2);
    }

    public static final StepByStepHalfModel mapDtoToModel(com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel stepByStepHalfModel, boolean z) {
        Intrinsics.checkNotNullParameter(stepByStepHalfModel, "dto");
        String text = stepByStepHalfModel.getClose().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.close.text");
        ImageDefinition imageDefinition = new ImageDefinition(stepByStepHalfModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text2 = stepByStepHalfModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "dto.title.text");
        Text text3 = new Text(text2, stepByStepHalfModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text4 = stepByStepHalfModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text4, "dto.description.text");
        DescriptionModel descriptionModel = new DescriptionModel(new Text(text4, stepByStepHalfModel.getDescription().getAccessibility(), null, null, null, null, 60, null), stepByStepHalfModel.getDescription().getIcon(), stepByStepHalfModel.getDescription().getUrl(), stepByStepHalfModel.getDescription().getAnalytics(), null, 16, null);
        List<StepModel> steps = stepByStepHalfModel.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "dto.steps");
        List<StepModel> list = steps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StepModel stepModel : list) {
            Intrinsics.checkNotNullExpressionValue(stepModel, "it");
            arrayList.add(mapDtoToModel(stepModel));
        }
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = stepByStepHalfModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "dto.action");
        return new StepByStepHalfModel(text, imageDefinition, text3, descriptionModel, arrayList, mapDtoToModel(action), z);
    }

    public static final HalfStackModel mapDtoToModel(HalfModel halfModel, boolean z) {
        boolean z2;
        StepByStepHalfModel stepByStepHalfModelMapDtoToModel;
        Intrinsics.checkNotNullParameter(halfModel, "dto");
        String text = halfModel.getClose().getText();
        Intrinsics.checkNotNullExpressionValue(text, "dto.close.text");
        ImageDefinition imageDefinition = new ImageDefinition(halfModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text2 = halfModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "dto.title.text");
        Text text3 = new Text(text2, halfModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text4 = halfModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text4, "dto.description.text");
        DescriptionModel descriptionModel = new DescriptionModel(new Text(text4, halfModel.getDescription().getAccessibility(), null, null, null, null, 60, null), halfModel.getDescription().getIcon(), halfModel.getDescription().getUrl(), halfModel.getDescription().getAnalytics(), null, 16, null);
        StepByStepModel stepByStep = halfModel.getStepByStep();
        if (stepByStep != null) {
            z2 = z;
            stepByStepHalfModelMapDtoToModel = mapDtoToModel((com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel) stepByStep, z2);
        } else {
            z2 = z;
            stepByStepHalfModelMapDtoToModel = null;
        }
        StepByStepHalfModel stepByStepHalfModel = stepByStepHalfModelMapDtoToModel;
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = halfModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "dto.action");
        return new HalfStackModel(text, imageDefinition, text3, descriptionModel, stepByStepHalfModel, mapDtoToModel(action), z2);
    }
}
