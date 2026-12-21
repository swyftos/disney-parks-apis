package com.disney.wdpro.dash.dao;

import com.braze.Constants;
import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dlog.DLog;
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
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CBPermissionsDAO.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u0001:\u00012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\\\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2<\u0010\u001e\u001a8\u0012\u0013\u0012\u00110\f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020#0\"¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u001a0\u001fH\u0002J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010&\u001a\u00020\u000bH\u0002J$\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0014\u0010+\u001a\u0004\u0018\u00010,2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\n\u00100\u001a\u0004\u0018\u000101H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/dash/dao/CBPermissionsDAO;", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "database", "Lcom/disney/wdpro/dash/couchbase/Database;", "channel", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "(Lcom/disney/wdpro/dash/couchbase/Database;Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;)V", "android", "Lcom/disney/wdpro/facility/feature/permissions/dto/AndroidDTO;", "defaults", "", "", "Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionDTO;", "buildHalfModel", "Lcom/disney/wdpro/facility/feature/permissions/model/HalfModel;", "permission", "flow", "Lcom/disney/wdpro/facility/feature/permissions/dto/FlowDTO;", "buildMultiModel", "Lcom/disney/wdpro/facility/feature/permissions/model/MultiModel;", "lob", "multiDto", "Lcom/disney/wdpro/facility/feature/permissions/dto/MultiDTO;", "buildSingleModel", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "buildStepByStepModel", "Lcom/disney/wdpro/facility/feature/permissions/model/StepByStepModel;", "stepByStep", "overrides", "Lcom/disney/wdpro/facility/feature/permissions/dto/OverridesDTO;", "lambda", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "Lcom/disney/wdpro/facility/feature/permissions/model/StepModel;", "stepsModel", "buildStepsModel", FeatureFlag.ID, "getActionModel", "Lcom/disney/wdpro/facility/feature/permissions/model/ActionModel;", "action", Constants.BRAZE_WEBVIEW_URL_EXTRA, "getLOB", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "getLOBEntry", "getPermissionDto", "key", "getPermissionsResult", "Lcom/disney/wdpro/facility/feature/permissions/dto/PermissionsDTO;", "Companion", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCBPermissionsDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBPermissionsDAO.kt\ncom/disney/wdpro/dash/dao/CBPermissionsDAO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1855#2,2:308\n223#2,2:310\n223#2,2:312\n288#2,2:315\n1549#2:317\n1620#2,3:318\n1549#2:321\n1620#2,3:322\n1#3:314\n*S KotlinDebug\n*F\n+ 1 CBPermissionsDAO.kt\ncom/disney/wdpro/dash/dao/CBPermissionsDAO\n*L\n74#1:308,2\n80#1:310,2\n112#1:312,2\n125#1:315,2\n126#1:317\n126#1:318,3\n252#1:321\n252#1:322,3\n*E\n"})
public final class CBPermissionsDAO implements PermissionsRepository {
    private static final Set<String> PERMISSIONS = SetsKt.setOf(new String[]{"location", "bluetooth", "camera", "microphone", "photos", "override"});
    private AndroidDTO android;
    private final CouchBaseChannel channel;
    private final Database database;
    private final Map<String, PermissionDTO> defaults;

    public CBPermissionsDAO(Database database, CouchBaseChannel couchBaseChannel) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(couchBaseChannel, "channel");
        this.database = database;
        this.channel = couchBaseChannel;
        this.defaults = new LinkedHashMap();
    }

    @Override // com.disney.wdpro.facility.feature.permissions.PermissionsRepository
    public FlowModel getLOB(String lob) {
        try {
            return getLOBEntry(lob);
        } catch (Exception e) {
            DLog.e(e, "FTUE_DEBUG: Failed to retrieve flow for: " + lob, new Object[0]);
            return null;
        }
    }

    private final PermissionsDTO getPermissionsResult() throws IllegalStateException {
        Database database = this.database;
        Result document = database.getDocument(database.getDocumentMetaId("permissions", this.channel), PermissionsDTO.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "database.getDocument(dat…onsDTO::class.java, null)");
        PermissionsDTO permissionsDTO = (PermissionsDTO) CollectionsKt.firstOrNull(document);
        if (permissionsDTO != null) {
            return permissionsDTO;
        }
        try {
            throw new IllegalStateException("FTUE_DEBUG: No document found for: permissions in channel: " + this.channel);
        } catch (Exception e) {
            DLog.e(e, "FTUE_DEBUG: Failed to parse document: " + permissionsDTO, new Object[0]);
            return null;
        }
    }

    private final FlowModel getLOBEntry(String lob) throws IllegalStateException {
        PermissionsDTO permissionsResult = getPermissionsResult();
        if (permissionsResult == null) {
            return null;
        }
        List<PermissionDTO> defaults = permissionsResult.getDefaults();
        Intrinsics.checkNotNullExpressionValue(defaults, "result.defaults");
        for (PermissionDTO permissionDTO : defaults) {
            Map<String, PermissionDTO> map = this.defaults;
            String id = permissionDTO.getId();
            Intrinsics.checkNotNullExpressionValue(id, "it.id");
            Intrinsics.checkNotNullExpressionValue(permissionDTO, "it");
            map.put(id, permissionDTO);
        }
        AndroidDTO android = permissionsResult.getAndroid();
        Intrinsics.checkNotNullExpressionValue(android, "result.android");
        this.android = android;
        List<FlowDTO> lobs = permissionsResult.getLobs();
        Intrinsics.checkNotNullExpressionValue(lobs, "result.lobs");
        for (FlowDTO flowDTO : lobs) {
            if (Intrinsics.areEqual(flowDTO.getId(), lob)) {
                if (flowDTO == null) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(flowDTO, "entry");
                if (flowDTO.getHalf() != null) {
                    String half = flowDTO.getHalf();
                    Intrinsics.checkNotNull(half);
                    return buildHalfModel(getPermissionDto(half, flowDTO.getOverrides()), flowDTO);
                }
                if (flowDTO.getSingle() != null) {
                    String single = flowDTO.getSingle();
                    Intrinsics.checkNotNull(single);
                    return buildSingleModel(getPermissionDto(single, flowDTO.getOverrides()), flowDTO);
                }
                if (flowDTO.getMulti() != null) {
                    String id2 = flowDTO.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "it.id");
                    MultiDTO multi = flowDTO.getMulti();
                    Intrinsics.checkNotNull(multi);
                    return buildMultiModel(id2, multi);
                }
                throw new IllegalStateException("no flow type defined");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static /* synthetic */ ActionModel getActionModel$default(CBPermissionsDAO cBPermissionsDAO, String str, String str2, OverridesDTO overridesDTO, int i, Object obj) {
        if ((i & 4) != 0) {
            overridesDTO = null;
        }
        return cBPermissionsDAO.getActionModel(str, str2, overridesDTO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionModel getActionModel(String action, String url, OverridesDTO overrides) {
        DynamicAnalytics analytics;
        AndroidDTO androidDTO = this.android;
        if (androidDTO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("android");
            androidDTO = null;
        }
        List<ActionModel> actions = androidDTO.getActions();
        Intrinsics.checkNotNullExpressionValue(actions, "android.actions");
        for (ActionModel actionModelOverride : actions) {
            if (Intrinsics.areEqual(action, actionModelOverride.getId())) {
                if (overrides != null && (analytics = overrides.getAnalytics()) != null) {
                    Intrinsics.checkNotNullExpressionValue(analytics, "analytics");
                    actionModelOverride = actionModelOverride.override(analytics);
                }
                actionModelOverride.setUrl(url);
                Intrinsics.checkNotNullExpressionValue(actionModelOverride, "oAction");
                return actionModelOverride;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final List<StepModel> buildStepsModel(String id) {
        Object next;
        AndroidDTO androidDTO = this.android;
        if (androidDTO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("android");
            androidDTO = null;
        }
        List<StepsDTO> steps = androidDTO.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "android.steps");
        Iterator<T> it = steps.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(id, ((StepsDTO) next).getId()));
        StepsDTO stepsDTO = (StepsDTO) next;
        if (stepsDTO != null) {
            List<StepDTO> steps2 = stepsDTO.getSteps();
            Intrinsics.checkNotNullExpressionValue(steps2, "stepsDto.steps");
            List<StepDTO> list = steps2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (StepDTO stepDTO : list) {
                arrayList.add(new StepModel(stepDTO.getTitle(), stepDTO.getMedia().getUrl()));
            }
            return arrayList;
        }
        DLog.e("Missing android.steps: " + id, new Object[0]);
        return null;
    }

    private final StepByStepModel buildStepByStepModel(String stepByStep, OverridesDTO overrides, Function2<? super PermissionDTO, ? super List<? extends StepModel>, ? extends StepByStepModel> lambda) {
        PermissionDTO permissionDTO;
        PermissionDTO permissionDTOOverride;
        if (stepByStep == null || (permissionDTO = this.defaults.get(stepByStep)) == null) {
            return null;
        }
        if (overrides != null) {
            permissionDTOOverride = permissionDTO.override(overrides);
            Intrinsics.checkNotNullExpressionValue(permissionDTOOverride, "stepByStepDto.override(overrides)");
        } else {
            permissionDTOOverride = permissionDTO;
        }
        String id = permissionDTO.getId();
        Intrinsics.checkNotNullExpressionValue(id, "stepByStepDto.id");
        List<StepModel> listBuildStepsModel = buildStepsModel(id);
        if (listBuildStepsModel != null) {
            return (StepByStepModel) lambda.invoke(permissionDTOOverride, listBuildStepsModel);
        }
        if (!PERMISSIONS.contains(permissionDTO.getPermissionType())) {
            return null;
        }
        DLog.e("Missing StepByStep: " + stepByStep, new Object[0]);
        return null;
    }

    private final HalfModel buildHalfModel(PermissionDTO permission, final FlowDTO flow) {
        StepByStepModel stepByStepModelBuildStepByStepModel = buildStepByStepModel(permission.getStepByStep(), flow.getOverrides(), new Function2<PermissionDTO, List<? extends StepModel>, StepByStepModel>() { // from class: com.disney.wdpro.dash.dao.CBPermissionsDAO$buildHalfModel$stepByStepModel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final StepByStepModel invoke(PermissionDTO permissionDTO, List<? extends StepModel> list) {
                Intrinsics.checkNotNullParameter(permissionDTO, "stepByStepDto");
                Intrinsics.checkNotNullParameter(list, "stepsModel");
                CBPermissionsDAO cBPermissionsDAO = this.this$0;
                FlowDTO flowDTO = flow;
                TextModel dismiss = permissionDTO.getDismiss();
                String permissionType = permissionDTO.getPermissionType();
                String url = permissionDTO.getMedia().getUrl();
                TextModel title = permissionDTO.getTitle();
                IconTextModel description = permissionDTO.getDescription();
                String action = permissionDTO.getAction();
                Intrinsics.checkNotNullExpressionValue(action, "action");
                String permissionType2 = permissionDTO.getPermissionType();
                Intrinsics.checkNotNullExpressionValue(permissionType2, "permissionType");
                return new StepByStepHalfModel(dismiss, permissionType, url, title, description, list, cBPermissionsDAO.getActionModel(action, permissionType2, flowDTO.getOverrides()), permissionDTO.getStateAnalytics());
            }
        });
        String id = flow.getId();
        String permissionType = permission.getPermissionType();
        TextModel dismiss = permission.getDismiss();
        String url = permission.getMedia().getUrl();
        TextModel title = permission.getTitle();
        IconTextModel description = permission.getDescription();
        StepByStepHalfModel stepByStepHalfModel = stepByStepModelBuildStepByStepModel instanceof StepByStepHalfModel ? (StepByStepHalfModel) stepByStepModelBuildStepByStepModel : null;
        String action = permission.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "action");
        String permissionType2 = permission.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "permissionType");
        return new HalfModel(id, permissionType, dismiss, url, title, description, stepByStepHalfModel, getActionModel(action, permissionType2, flow.getOverrides()), permission.getStateAnalytics());
    }

    private final SingleModel buildSingleModel(PermissionDTO permission, final FlowDTO flow) {
        StepByStepModel stepByStepModelBuildStepByStepModel = buildStepByStepModel(permission.getStepByStep(), flow.getOverrides(), new Function2<PermissionDTO, List<? extends StepModel>, StepByStepModel>() { // from class: com.disney.wdpro.dash.dao.CBPermissionsDAO$buildSingleModel$stepByStepModel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final StepByStepModel invoke(PermissionDTO permissionDTO, List<? extends StepModel> list) {
                Intrinsics.checkNotNullParameter(permissionDTO, "stepByStepDto");
                Intrinsics.checkNotNullParameter(list, "stepsModel");
                CBPermissionsDAO cBPermissionsDAO = this.this$0;
                FlowDTO flowDTO = flow;
                GradientModel gradientModel = new GradientModel(permissionDTO.getGradient().getStartColor(), permissionDTO.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
                String permissionType = permissionDTO.getPermissionType();
                String url = permissionDTO.getMedia().getUrl();
                TextModel title = permissionDTO.getTitle();
                IconTextModel description = permissionDTO.getDescription();
                String action = permissionDTO.getAction();
                Intrinsics.checkNotNullExpressionValue(action, "action");
                String permissionType2 = permissionDTO.getPermissionType();
                Intrinsics.checkNotNullExpressionValue(permissionType2, "permissionType");
                return new StepByStepSingleModel(gradientModel, permissionType, url, title, description, list, cBPermissionsDAO.getActionModel(action, permissionType2, flowDTO.getOverrides()), permissionDTO.getStateAnalytics());
            }
        });
        String id = flow.getId();
        String permissionType = permission.getPermissionType();
        GradientModel gradientModel = new GradientModel(permission.getGradient().getStartColor(), permission.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
        String url = permission.getMedia().getUrl();
        TextModel title = permission.getTitle();
        IconTextModel description = permission.getDescription();
        ActionModel actionModel = null;
        StepByStepSingleModel stepByStepSingleModel = stepByStepModelBuildStepByStepModel instanceof StepByStepSingleModel ? (StepByStepSingleModel) stepByStepModelBuildStepByStepModel : null;
        String action = permission.getAction();
        Intrinsics.checkNotNullExpressionValue(action, "action");
        String permissionType2 = permission.getPermissionType();
        Intrinsics.checkNotNullExpressionValue(permissionType2, "permissionType");
        ActionModel actionModel2 = getActionModel(action, permissionType2, flow.getOverrides());
        String action2 = permission.getAction2();
        if (action2 != null) {
            Intrinsics.checkNotNullExpressionValue(action2, "action2");
            String action3 = permission.getAction2();
            Intrinsics.checkNotNullExpressionValue(action3, "action2");
            String permissionType3 = permission.getPermissionType();
            Intrinsics.checkNotNullExpressionValue(permissionType3, "permissionType");
            actionModel = getActionModel(action3, permissionType3, flow.getOverrides());
        }
        return new SingleModel(id, permissionType, gradientModel, url, title, description, stepByStepSingleModel, actionModel2, actionModel, permission.getStateAnalytics());
    }

    private final MultiModel buildMultiModel(String lob, MultiDTO multiDto) {
        List<PermissionItemDTO> permissions = multiDto.getPermissions();
        final AnonymousClass1 anonymousClass1 = new Function1<PermissionItemDTO, Boolean>() { // from class: com.disney.wdpro.dash.dao.CBPermissionsDAO.buildMultiModel.1
            public final Boolean invoke(PermissionItemDTO permissionItemDTO) {
                return Boolean.valueOf((Intrinsics.areEqual(permissionItemDTO.getOsEnabled(), "Android") || Intrinsics.areEqual(permissionItemDTO.getOsEnabled(), "All")) ? false : true);
            }
        };
        permissions.removeIf(new Predicate() { // from class: com.disney.wdpro.dash.dao.CBPermissionsDAO$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CBPermissionsDAO.buildMultiModel$lambda$17(anonymousClass1, obj);
            }
        });
        String url = multiDto.getMedia().getUrl();
        GradientModel gradientModel = new GradientModel(multiDto.getGradient().getStartColor(), multiDto.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
        TextModel title = multiDto.getTitle();
        IconTextModel description = multiDto.getDescription();
        List<PermissionItemDTO> permissions2 = multiDto.getPermissions();
        Intrinsics.checkNotNullExpressionValue(permissions2, "multiDto.permissions");
        List<PermissionItemDTO> list = permissions2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PermissionItemDTO permissionItemDTO : list) {
            StepByStepSingleModel stepByStepSingleModel = null;
            StepByStepModel stepByStepModelBuildStepByStepModel = buildStepByStepModel(permissionItemDTO.getStepByStep(), null, new Function2<PermissionDTO, List<? extends StepModel>, StepByStepModel>() { // from class: com.disney.wdpro.dash.dao.CBPermissionsDAO$buildMultiModel$2$1$stepByStepModel$1
                {
                    super(2);
                }

                public final StepByStepModel invoke(PermissionDTO permissionDTO, List<? extends StepModel> list2) {
                    Intrinsics.checkNotNullParameter(permissionDTO, "stepByStepDto");
                    Intrinsics.checkNotNullParameter(list2, "stepsModel");
                    CBPermissionsDAO cBPermissionsDAO = this.this$0;
                    GradientModel gradientModel2 = new GradientModel(permissionDTO.getGradient().getStartColor(), permissionDTO.getGradient().getEndColor(), GradientDirection.TOP_TO_BOTTOM);
                    String permissionType = permissionDTO.getPermissionType();
                    String url2 = permissionDTO.getMedia().getUrl();
                    TextModel title2 = permissionDTO.getTitle();
                    IconTextModel description2 = permissionDTO.getDescription();
                    String action = permissionDTO.getAction();
                    Intrinsics.checkNotNullExpressionValue(action, "action");
                    String permissionType2 = permissionDTO.getPermissionType();
                    Intrinsics.checkNotNullExpressionValue(permissionType2, "permissionType");
                    return new StepByStepSingleModel(gradientModel2, permissionType, url2, title2, description2, list2, CBPermissionsDAO.getActionModel$default(cBPermissionsDAO, action, permissionType2, null, 4, null), permissionDTO.getStateAnalytics());
                }
            });
            boolean required = permissionItemDTO.getRequired();
            String permissionType = permissionItemDTO.getPermissionType();
            IconTextModel title2 = permissionItemDTO.getTitle();
            TextModel description2 = permissionItemDTO.getDescription();
            if (stepByStepModelBuildStepByStepModel instanceof StepByStepSingleModel) {
                stepByStepSingleModel = (StepByStepSingleModel) stepByStepModelBuildStepByStepModel;
            }
            arrayList.add(new PermissionItemModel(required, permissionType, title2, description2, stepByStepSingleModel, new ActionModel("", new TextModel(), new TextModel(), permissionItemDTO.getPermissionType(), permissionItemDTO.getActionAnalytics())));
        }
        return new MultiModel(lob, url, gradientModel, title, description, arrayList, multiDto.getAction(), multiDto.getStateAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildMultiModel$lambda$17(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final PermissionDTO getPermissionDto(String key, OverridesDTO overrides) {
        PermissionDTO permissionDTO = this.defaults.get(key);
        if (permissionDTO == null) {
            throw new IllegalStateException("Defaults permission not found: " + key);
        }
        if (overrides == null) {
            return permissionDTO;
        }
        PermissionDTO permissionDTOOverride = permissionDTO.override(overrides);
        Intrinsics.checkNotNullExpressionValue(permissionDTOOverride, "permission.override(overrides)");
        return permissionDTOOverride;
    }
}
