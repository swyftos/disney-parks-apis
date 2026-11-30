package com.disney.wdpro.dash.dao;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.dto.AndroidDTO;
import com.disney.wdpro.facility.feature.permissions.dto.FlowDTO;
import com.disney.wdpro.facility.feature.permissions.dto.MultiDTO;
import com.disney.wdpro.facility.feature.permissions.dto.OverridesDTO;
import com.disney.wdpro.facility.feature.permissions.dto.PermissionDTO;
import com.disney.wdpro.facility.feature.permissions.dto.PermissionItemDTO;
import com.disney.wdpro.facility.feature.permissions.dto.PermissionsDTO;
import com.disney.wdpro.facility.feature.permissions.dto.StepDTO;
import com.disney.wdpro.facility.feature.permissions.dto.StepsDTO;
import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.GradientDirection;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.facility.feature.permissions.model.HalfModel;
import com.disney.wdpro.facility.feature.permissions.model.IconTextModel;
import com.disney.wdpro.facility.feature.permissions.model.MultiModel;
import com.disney.wdpro.facility.feature.permissions.model.PermissionItemModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepHalfModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepModel;
import com.disney.wdpro.facility.feature.permissions.model.StepByStepSingleModel;
import com.disney.wdpro.facility.feature.permissions.model.StepModel;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u0001:\u0001AB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJc\u0010%\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122<\u0010$\u001a8\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020#0\u001dH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020)2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020,2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u0002012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J#\u00105\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b7\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001e0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dash/dao/r0;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "Lcom/disney/wdpro/dash/couchbase/z;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/z;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionsDTO;", "t", "()Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionsDTO;", "", "lob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "r", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "action", "url", "Lcom/disney/wdpro/facility/feature/permissions/dto/OverridesDTO;", "overrides", "Lcom/disney/wdpro/facility/feature/permissions/model/ActionModel;", "p", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/feature/permissions/dto/OverridesDTO;)Lcom/disney/wdpro/facility/feature/permissions/model/ActionModel;", "id", "", "Lcom/disney/wdpro/facility/feature/permissions/model/StepModel;", "o", "(Ljava/lang/String;)Ljava/util/List;", "stepByStep", "Lkotlin/Function2;", "Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionDTO;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "permission", "stepsModel", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepModel;", "lambda", "n", "(Ljava/lang/String;Lcom/disney/wdpro/facility/feature/permissions/dto/OverridesDTO;Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepModel;", "Lcom/disney/wdpro/facility/feature/permissions/dto/FlowDTO;", AdmissionOverviewConstants.ANALYTICS_FLOW, "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "f", "(Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionDTO;Lcom/disney/wdpro/facility/feature/permissions/dto/FlowDTO;)Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "l", "(Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionDTO;Lcom/disney/wdpro/facility/feature/permissions/dto/FlowDTO;)Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "Lcom/disney/wdpro/facility/feature/permissions/dto/MultiDTO;", "multiDto", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "h", "(Ljava/lang/String;Lcom/disney/wdpro/facility/feature/permissions/dto/MultiDTO;)Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "key", "s", "(Ljava/lang/String;Lcom/disney/wdpro/facility/feature/permissions/dto/OverridesDTO;)Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionDTO;", "getLOB", "Lcom/disney/wdpro/dash/couchbase/z;", "Lcom/disney/wdpro/dash/couchbase/i;", "", "defaults", "Ljava/util/Map;", "Lcom/disney/wdpro/facility/feature/permissions/dto/AndroidDTO;", "android", "Lcom/disney/wdpro/facility/feature/permissions/dto/AndroidDTO;", "Companion", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBPermissionsDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBPermissionsDAO.kt\ncom/disney/wdpro/dash/dao/CBPermissionsDAO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1869#2,2:308\n230#2,2:310\n230#2,2:312\n295#2,2:315\n1563#2:317\n1634#2,3:318\n1563#2:321\n1634#2,3:322\n1#3:314\n*S KotlinDebug\n*F\n+ 1 CBPermissionsDAO.kt\ncom/disney/wdpro/dash/dao/CBPermissionsDAO\n*L\n74#1:308,2\n80#1:310,2\n112#1:312,2\n125#1:315,2\n126#1:317\n126#1:318,3\n252#1:321\n252#1:322,3\n*E\n"})
public final class r0 implements PermissionsRepository {

    @NotNull
    public static final String DOC_PERMISSIONS_ID = "permissions";
    private AndroidDTO android;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.z database;

    @NotNull
    private final Map<String, PermissionDTO> defaults;

    @NotNull
    private static final Set<String> PERMISSIONS = SetsKt.setOf(new String[]{"location", "bluetooth", "camera", "microphone", "photos", "override"});

    public r0(@NotNull com.disney.wdpro.dash.couchbase.z zVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(zVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = zVar;
        this.channel = iVar;
        this.defaults = new LinkedHashMap();
    }

    private final HalfModel f(PermissionDTO permission, final FlowDTO flow) {
        StepByStepHalfModel stepByStepHalfModelN = n(permission.getStepByStep(), flow.getOverrides(), new Function2() { // from class: com.disney.wdpro.dash.dao.m0
            public final Object invoke(Object obj, Object obj2) {
                return r0.g(this.a, flow, (PermissionDTO) obj, (List) obj2);
            }
        });
        String id = flow.getId();
        String permissionType = permission.getPermissionType();
        TextModel dismiss = permission.getDismiss();
        String url = permission.getMedia().getUrl();
        TextModel title = permission.getTitle();
        IconTextModel description = permission.getDescription();
        StepByStepHalfModel stepByStepHalfModel = stepByStepHalfModelN instanceof StepByStepHalfModel ? stepByStepHalfModelN : null;
        String action = permission.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        String permissionType2 = permission.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "getPermissionType(...)");
        return new HalfModel(id, permissionType, dismiss, url, title, description, stepByStepHalfModel, p(action, permissionType2, flow.getOverrides()), permission.getStateAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepByStepModel g(r0 r0Var, FlowDTO flowDTO, PermissionDTO permissionDTO, List list) {
        Intrinsics.checkNotNullParameter(permissionDTO, "stepByStepDto");
        Intrinsics.checkNotNullParameter(list, "stepsModel");
        TextModel dismiss = permissionDTO.getDismiss();
        String permissionType = permissionDTO.getPermissionType();
        String url = permissionDTO.getMedia().getUrl();
        TextModel title = permissionDTO.getTitle();
        IconTextModel description = permissionDTO.getDescription();
        String action = permissionDTO.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        String permissionType2 = permissionDTO.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "getPermissionType(...)");
        return new StepByStepHalfModel(dismiss, permissionType, url, title, description, list, r0Var.p(action, permissionType2, flowDTO.getOverrides()), permissionDTO.getStateAnalytics());
    }

    private final MultiModel h(String lob, MultiDTO multiDto) {
        List permissions = multiDto.getPermissions();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.dash.dao.o0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(r0.i((PermissionItemDTO) obj));
            }
        };
        permissions.removeIf(new Predicate() { // from class: com.disney.wdpro.dash.dao.p0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return r0.j(function1, obj);
            }
        });
        String url = multiDto.getMedia().getUrl();
        GradientModel gradientModel = new GradientModel(multiDto.getGradient().getStartColor(), multiDto.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
        TextModel title = multiDto.getTitle();
        IconTextModel description = multiDto.getDescription();
        List permissions2 = multiDto.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions2, "getPermissions(...)");
        List<PermissionItemDTO> list = permissions2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PermissionItemDTO permissionItemDTO : list) {
            StepByStepSingleModel stepByStepSingleModel = null;
            StepByStepModel stepByStepModelN = n(permissionItemDTO.getStepByStep(), null, new Function2() { // from class: com.disney.wdpro.dash.dao.q0
                public final Object invoke(Object obj, Object obj2) {
                    return r0.k(this.a, (PermissionDTO) obj, (List) obj2);
                }
            });
            boolean required = permissionItemDTO.getRequired();
            String permissionType = permissionItemDTO.getPermissionType();
            IconTextModel title2 = permissionItemDTO.getTitle();
            TextModel description2 = permissionItemDTO.getDescription();
            if (stepByStepModelN instanceof StepByStepSingleModel) {
                stepByStepSingleModel = (StepByStepSingleModel) stepByStepModelN;
            }
            arrayList.add(new PermissionItemModel(required, permissionType, title2, description2, stepByStepSingleModel, new ActionModel("", new TextModel(), new TextModel(), permissionItemDTO.getPermissionType(), permissionItemDTO.getActionAnalytics())));
        }
        return new MultiModel(lob, url, gradientModel, title, description, arrayList, multiDto.getAction(), multiDto.getStateAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(PermissionItemDTO permissionItemDTO) {
        return (Intrinsics.areEqual(permissionItemDTO.getOsEnabled(), "Android") || Intrinsics.areEqual(permissionItemDTO.getOsEnabled(), "All")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepByStepModel k(r0 r0Var, PermissionDTO permissionDTO, List list) {
        Intrinsics.checkNotNullParameter(permissionDTO, "stepByStepDto");
        Intrinsics.checkNotNullParameter(list, "stepsModel");
        GradientModel gradientModel = new GradientModel(permissionDTO.getGradient().getStartColor(), permissionDTO.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
        String permissionType = permissionDTO.getPermissionType();
        String url = permissionDTO.getMedia().getUrl();
        TextModel title = permissionDTO.getTitle();
        IconTextModel description = permissionDTO.getDescription();
        String action = permissionDTO.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        String permissionType2 = permissionDTO.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "getPermissionType(...)");
        return new StepByStepSingleModel(gradientModel, permissionType, url, title, description, list, q(r0Var, action, permissionType2, null, 4, null), permissionDTO.getStateAnalytics());
    }

    private final SingleModel l(PermissionDTO permission, final FlowDTO flow) {
        StepByStepSingleModel stepByStepSingleModelN = n(permission.getStepByStep(), flow.getOverrides(), new Function2() { // from class: com.disney.wdpro.dash.dao.n0
            public final Object invoke(Object obj, Object obj2) {
                return r0.m(this.a, flow, (PermissionDTO) obj, (List) obj2);
            }
        });
        String id = flow.getId();
        String permissionType = permission.getPermissionType();
        GradientModel gradientModel = new GradientModel(permission.getGradient().getStartColor(), permission.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
        String url = permission.getMedia().getUrl();
        TextModel title = permission.getTitle();
        IconTextModel description = permission.getDescription();
        ActionModel actionModelP = null;
        StepByStepSingleModel stepByStepSingleModel = stepByStepSingleModelN instanceof StepByStepSingleModel ? stepByStepSingleModelN : null;
        String action = permission.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        String permissionType2 = permission.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "getPermissionType(...)");
        ActionModel actionModelP2 = p(action, permissionType2, flow.getOverrides());
        if (permission.getAction2() != null) {
            String action2 = permission.getAction2();
            Intrinsics.checkNotNullExpressionValue(action2, "getAction2(...)");
            String permissionType3 = permission.getPermissionType();
            Intrinsics.checkNotNullExpressionValue(permissionType3, "getPermissionType(...)");
            actionModelP = p(action2, permissionType3, flow.getOverrides());
        }
        return new SingleModel(id, permissionType, gradientModel, url, title, description, stepByStepSingleModel, actionModelP2, actionModelP, permission.getStateAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepByStepModel m(r0 r0Var, FlowDTO flowDTO, PermissionDTO permissionDTO, List list) {
        Intrinsics.checkNotNullParameter(permissionDTO, "stepByStepDto");
        Intrinsics.checkNotNullParameter(list, "stepsModel");
        GradientModel gradientModel = new GradientModel(permissionDTO.getGradient().getStartColor(), permissionDTO.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
        String permissionType = permissionDTO.getPermissionType();
        String url = permissionDTO.getMedia().getUrl();
        TextModel title = permissionDTO.getTitle();
        IconTextModel description = permissionDTO.getDescription();
        String action = permissionDTO.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        String permissionType2 = permissionDTO.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "getPermissionType(...)");
        return new StepByStepSingleModel(gradientModel, permissionType, url, title, description, list, r0Var.p(action, permissionType2, flowDTO.getOverrides()), permissionDTO.getStateAnalytics());
    }

    private final StepByStepModel n(String stepByStep, OverridesDTO overrides, Function2<? super PermissionDTO, ? super List<? extends StepModel>, ? extends StepByStepModel> lambda) {
        PermissionDTO permissionDTO;
        PermissionDTO permissionDTOOverride;
        if (stepByStep == null || (permissionDTO = this.defaults.get(stepByStep)) == null) {
            return null;
        }
        if (overrides != null) {
            permissionDTOOverride = permissionDTO.override(overrides);
            Intrinsics.checkNotNullExpressionValue(permissionDTOOverride, "override(...)");
        } else {
            permissionDTOOverride = permissionDTO;
        }
        String id = permissionDTO.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        List<StepModel> listO = o(id);
        if (listO != null) {
            return (StepByStepModel) lambda.invoke(permissionDTOOverride, listO);
        }
        PERMISSIONS.contains(permissionDTO.getPermissionType());
        return null;
    }

    private final List<StepModel> o(String id) {
        Object next;
        AndroidDTO androidDTO = this.android;
        if (androidDTO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("android");
            androidDTO = null;
        }
        List steps = androidDTO.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "getSteps(...)");
        Iterator it = steps.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(id, ((StepsDTO) next).getId()));
        StepsDTO stepsDTO = (StepsDTO) next;
        if (stepsDTO == null) {
            return null;
        }
        List steps2 = stepsDTO.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps2, "getSteps(...)");
        List<StepDTO> list = steps2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StepDTO stepDTO : list) {
            arrayList.add(new StepModel(stepDTO.getTitle(), stepDTO.getMedia().getUrl()));
        }
        return arrayList;
    }

    private final ActionModel p(String action, String url, OverridesDTO overrides) {
        DynamicAnalytics analytics;
        AndroidDTO androidDTO = this.android;
        if (androidDTO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("android");
            androidDTO = null;
        }
        List<ActionModel> actions = androidDTO.getActions();
        Intrinsics.checkNotNullExpressionValue(actions, "getActions(...)");
        for (ActionModel actionModelOverride : actions) {
            if (Intrinsics.areEqual(action, actionModelOverride.getId())) {
                if (overrides != null && (analytics = overrides.getAnalytics()) != null) {
                    actionModelOverride = actionModelOverride.override(analytics);
                }
                actionModelOverride.setUrl(url);
                Intrinsics.checkNotNullExpressionValue(actionModelOverride, "element");
                return actionModelOverride;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static /* synthetic */ ActionModel q(r0 r0Var, String str, String str2, OverridesDTO overridesDTO, int i, Object obj) {
        if ((i & 4) != 0) {
            overridesDTO = null;
        }
        return r0Var.p(str, str2, overridesDTO);
    }

    private final FlowModel r(String lob) throws IllegalStateException {
        PermissionsDTO permissionsDTOT = t();
        if (permissionsDTOT == null) {
            return null;
        }
        List<PermissionDTO> defaults = permissionsDTOT.getDefaults();
        Intrinsics.checkNotNullExpressionValue(defaults, "getDefaults(...)");
        for (PermissionDTO permissionDTO : defaults) {
            Map<String, PermissionDTO> map = this.defaults;
            String id = permissionDTO.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            Intrinsics.checkNotNull(permissionDTO);
            map.put(id, permissionDTO);
        }
        AndroidDTO android = permissionsDTOT.getAndroid();
        Intrinsics.checkNotNullExpressionValue(android, "getAndroid(...)");
        this.android = android;
        List<FlowDTO> lobs = permissionsDTOT.getLobs();
        Intrinsics.checkNotNullExpressionValue(lobs, "getLobs(...)");
        for (FlowDTO flowDTO : lobs) {
            if (Intrinsics.areEqual(flowDTO.getId(), lob)) {
                if (flowDTO == null) {
                    return null;
                }
                if (flowDTO.getHalf() != null) {
                    String half = flowDTO.getHalf();
                    Intrinsics.checkNotNull(half);
                    return f(s(half, flowDTO.getOverrides()), flowDTO);
                }
                if (flowDTO.getSingle() != null) {
                    String single = flowDTO.getSingle();
                    Intrinsics.checkNotNull(single);
                    return l(s(single, flowDTO.getOverrides()), flowDTO);
                }
                if (flowDTO.getMulti() == null) {
                    throw new IllegalStateException("no flow type defined");
                }
                String id2 = flowDTO.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                MultiDTO multi = flowDTO.getMulti();
                Intrinsics.checkNotNull(multi);
                return h(id2, multi);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final PermissionDTO s(String key, OverridesDTO overrides) {
        PermissionDTO permissionDTO = this.defaults.get(key);
        if (permissionDTO == null) {
            throw new IllegalStateException("Defaults permission not found: " + key);
        }
        if (overrides == null) {
            return permissionDTO;
        }
        PermissionDTO permissionDTOOverride = permissionDTO.override(overrides);
        Intrinsics.checkNotNullExpressionValue(permissionDTOOverride, "override(...)");
        return permissionDTOOverride;
    }

    private final PermissionsDTO t() throws IllegalStateException {
        com.disney.wdpro.dash.couchbase.z zVar = this.database;
        PermissionsDTO permissionsDTO = (PermissionsDTO) CollectionsKt.firstOrNull(zVar.getDocument(zVar.getDocumentMetaId(DOC_PERMISSIONS_ID, this.channel), PermissionsDTO.class, null));
        if (permissionsDTO != null) {
            return permissionsDTO;
        }
        try {
            throw new IllegalStateException("FTUE_DEBUG: No document found for: permissions in channel: " + this.channel);
        } catch (Exception unused) {
            Objects.toString(permissionsDTO);
            return null;
        }
    }

    @Nullable
    public FlowModel getLOB(@Nullable String lob) {
        try {
            return r(lob);
        } catch (Exception unused) {
            return null;
        }
    }
}
