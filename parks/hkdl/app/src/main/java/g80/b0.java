package g80;

import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepModel;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import h80.MultiPermissionItemModel;
import h80.MultiPermissionModel;
import i80.SinglePermissionModel;
import j80.HalfStackModel;
import java.util.ArrayList;
import java.util.List;
import k80.StepByStepItemModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l80.StepByStepHalfModel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010!\u001a\u001d\u0010$\u001a\u00020#2\u0006\u0010\u0001\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/facility/feature/permissions/model/StepModel;", "dto", "Lk80/c;", "f", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepModel;)Lk80/c;", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;", "", "isComplete", "Lm80/f;", "h", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepSingleModel;Z)Lm80/f;", "Lcom/disney/wdpro/facility/feature/permissions/model/PermissionItemModel;", "Lh80/g;", "b", "(Lcom/disney/wdpro/facility/feature/permissions/model/PermissionItemModel;Z)Lh80/g;", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "", "permissionList", "areRequiredCompleted", "Lh80/h;", "c", "(Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;Ljava/util/List;ZZ)Lh80/h;", "Lcom/disney/wdpro/facility/feature/permissions/model/ActionModel;", "Lg80/a;", "a", "(Lcom/disney/wdpro/facility/feature/permissions/model/ActionModel;)Lg80/a;", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "Li80/g;", "d", "(Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;Z)Li80/g;", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;", "Ll80/g;", "g", "(Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepHalfModel;Z)Ll80/g;", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "Lj80/h;", "e", "(Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;Z)Lj80/h;", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapDtoToModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapDtoToModel.kt\ncom/disney/wdpro/support/ftue/MapDtoToModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1563#2:154\n1634#2,3:155\n1563#2:159\n1634#2,3:160\n1#3:158\n*S KotlinDebug\n*F\n+ 1 MapDtoToModel.kt\ncom/disney/wdpro/support/ftue/MapDtoToModelKt\n*L\n41#1:154\n41#1:155,3\n128#1:159\n128#1:160,3\n*E\n"})
public final class b0 {
    public static final ActionModel a(ActionModel actionModel) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final MultiPermissionItemModel b(PermissionItemModel permissionItemModel, boolean z) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(permissionItemModel, "dto");
        if (z) {
            str = "Checked";
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Unchecked";
        }
        String id = permissionItemModel.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String text = permissionItemModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Text text2 = new Text(text, str + " " + permissionItemModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String icon = permissionItemModel.getTitle().getIcon();
        if (icon == null) {
            icon = "";
        }
        c cVar = new c(text2, icon, permissionItemModel.getTitle().getUrl(), permissionItemModel.getTitle().getAnalytics(), null, 16, null);
        String text3 = permissionItemModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        Text text4 = new Text(text3, permissionItemModel.getDescription().getAccessibility(), null, null, null, null, 60, null);
        StepByStepSingleModel stepByStep = permissionItemModel.getStepByStep();
        m80.f fVarH = stepByStep != null ? h(stepByStep, z) : null;
        ActionModel action = permissionItemModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return new MultiPermissionItemModel(id, cVar, text4, fVarH, a(action), z);
    }

    public static final MultiPermissionModel c(MultiModel multiModel, List<MultiPermissionItemModel> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(multiModel, "dto");
        Intrinsics.checkNotNullParameter(list, "permissionList");
        GradientModel gradient = multiModel.getGradient();
        Intrinsics.checkNotNullExpressionValue(gradient, "getGradient(...)");
        ImageDefinition imageDefinition = new ImageDefinition(multiModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = multiModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Text text2 = new Text(text, multiModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text3 = multiModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        c cVar = new c(new Text(text3, multiModel.getDescription().getAccessibility(), null, null, null, null, 60, null), multiModel.getDescription().getIcon(), multiModel.getDescription().getUrl(), multiModel.getDescription().getAnalytics(), null, 16, null);
        String text4 = multiModel.getAction().getIncomplete().getText();
        Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
        Text text5 = new Text(text4, multiModel.getAction().getIncomplete().getAccessibility(), null, null, null, null, 60, null);
        String url = multiModel.getAction().getUrl();
        if (url == null) {
            url = "";
        }
        Action.DeepLink deepLink = new Action.DeepLink(url, null, null, 6, null);
        ActionModel action = multiModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return new MultiPermissionModel(gradient, imageDefinition, text2, cVar, list, new CTA(text5, deepLink, a(action).getActionIncomplete().getAnalytics(), null, null, false, null, null, null, null, null, null, null, null, null, null, null, 131064, null), z, z2);
    }

    public static final SinglePermissionModel d(SingleModel singleModel, boolean z) {
        boolean z2;
        m80.f fVarH;
        Intrinsics.checkNotNullParameter(singleModel, "dto");
        GradientModel gradient = singleModel.getGradient();
        Intrinsics.checkNotNullExpressionValue(gradient, "getGradient(...)");
        ImageDefinition imageDefinition = new ImageDefinition(singleModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = singleModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Text text2 = new Text(text, singleModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text3 = singleModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        c cVar = new c(new Text(text3, singleModel.getDescription().getAccessibility(), null, null, null, null, 60, null), singleModel.getDescription().getIcon(), singleModel.getDescription().getUrl(), singleModel.getDescription().getAnalytics(), singleModel.getDescription().getDescriptionRichText());
        StepByStepSingleModel stepByStep = singleModel.getStepByStep();
        if (stepByStep != null) {
            z2 = z;
            fVarH = h(stepByStep, z2);
        } else {
            z2 = z;
            fVarH = null;
        }
        ActionModel action = singleModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        ActionModel actionModelA = a(action);
        ActionModel action2 = singleModel.getAction2();
        return new SinglePermissionModel(gradient, imageDefinition, text2, cVar, fVarH, actionModelA, action2 != null ? a(action2) : null, z2);
    }

    public static final HalfStackModel e(HalfModel halfModel, boolean z) {
        boolean z2;
        StepByStepHalfModel stepByStepHalfModelG;
        Intrinsics.checkNotNullParameter(halfModel, "dto");
        String text = halfModel.getClose().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        ImageDefinition imageDefinition = new ImageDefinition(halfModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text2 = halfModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        Text text3 = new Text(text2, halfModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text4 = halfModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
        c cVar = new c(new Text(text4, halfModel.getDescription().getAccessibility(), null, null, null, null, 60, null), halfModel.getDescription().getIcon(), halfModel.getDescription().getUrl(), halfModel.getDescription().getAnalytics(), null, 16, null);
        com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel stepByStep = halfModel.getStepByStep();
        if (stepByStep != null) {
            z2 = z;
            stepByStepHalfModelG = g(stepByStep, z2);
        } else {
            z2 = z;
            stepByStepHalfModelG = null;
        }
        StepByStepHalfModel stepByStepHalfModel = stepByStepHalfModelG;
        ActionModel action = halfModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return new HalfStackModel(text, imageDefinition, text3, cVar, stepByStepHalfModel, a(action), z2);
    }

    public static final StepByStepItemModel f(StepModel stepModel) {
        Intrinsics.checkNotNullParameter(stepModel, "dto");
        ImageDefinition imageDefinition = new ImageDefinition(stepModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = stepModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return new StepByStepItemModel(imageDefinition, new Text(text, stepModel.getTitle().getAccessibility(), null, null, null, null, 60, null));
    }

    public static final StepByStepHalfModel g(com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel stepByStepHalfModel, boolean z) {
        Intrinsics.checkNotNullParameter(stepByStepHalfModel, "dto");
        String text = stepByStepHalfModel.getClose().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        ImageDefinition imageDefinition = new ImageDefinition(stepByStepHalfModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text2 = stepByStepHalfModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        Text text3 = new Text(text2, stepByStepHalfModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text4 = stepByStepHalfModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
        c cVar = new c(new Text(text4, stepByStepHalfModel.getDescription().getAccessibility(), null, null, null, null, 60, null), stepByStepHalfModel.getDescription().getIcon(), stepByStepHalfModel.getDescription().getUrl(), stepByStepHalfModel.getDescription().getAnalytics(), null, 16, null);
        List steps = stepByStepHalfModel.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "getSteps(...)");
        List<StepModel> list = steps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StepModel stepModel : list) {
            Intrinsics.checkNotNull(stepModel);
            arrayList.add(f(stepModel));
        }
        ActionModel action = stepByStepHalfModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return new StepByStepHalfModel(text, imageDefinition, text3, cVar, arrayList, a(action), z);
    }

    public static final m80.f h(StepByStepSingleModel stepByStepSingleModel, boolean z) {
        Intrinsics.checkNotNullParameter(stepByStepSingleModel, "dto");
        GradientModel gradient = stepByStepSingleModel.getGradient();
        Intrinsics.checkNotNullExpressionValue(gradient, "getGradient(...)");
        ImageDefinition imageDefinition = new ImageDefinition(stepByStepSingleModel.getImage(), null, null, null, null, null, null, null, null, 0, null, null, 4094, null);
        String text = stepByStepSingleModel.getTitle().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Text text2 = new Text(text, stepByStepSingleModel.getTitle().getAccessibility(), null, null, null, null, 60, null);
        String text3 = stepByStepSingleModel.getDescription().getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        c cVar = new c(new Text(text3, stepByStepSingleModel.getDescription().getAccessibility(), null, null, null, null, 60, null), stepByStepSingleModel.getDescription().getIcon(), stepByStepSingleModel.getDescription().getUrl(), stepByStepSingleModel.getDescription().getAnalytics(), null, 16, null);
        List steps = stepByStepSingleModel.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "getSteps(...)");
        List<StepModel> list = steps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StepModel stepModel : list) {
            Intrinsics.checkNotNull(stepModel, "null cannot be cast to non-null type com.disney.wdpro.facility.feature.permissions.model.StepModel");
            arrayList.add(f(stepModel));
        }
        ActionModel action = stepByStepSingleModel.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return new m80.f(gradient, imageDefinition, text2, cVar, arrayList, a(action), z);
    }
}
