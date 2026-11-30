package com.disney.wdpro.ma.orion.ui.before_we_get_started.helper;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.exceptions.OrionDeepLinkNotHandledException;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.exceptions.OrionDeepLinkNullUriException;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleExperienceActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.support.anim.c;
import com.google.common.base.t;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ4\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImpl;", "Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelper;", "<init>", "()V", "handleDeepLink", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "maItinerary", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "(Landroid/content/Context;Landroid/net/Uri;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlans", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", OrionDeepLinkConstants.PLAN_ID_KEY, "", "facilityId", "forceRefresh", "", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBeforeWeGetStartedHelperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBeforeWeGetStartedHelperImpl.kt\ncom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n774#2:179\n865#2,2:180\n*S KotlinDebug\n*F\n+ 1 OrionBeforeWeGetStartedHelperImpl.kt\ncom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImpl\n*L\n60#1:179\n60#1:180,2\n*E\n"})
public final class OrionBeforeWeGetStartedHelperImpl implements OrionBeforeWeGetStartedHelper {
    public static final int $stable = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModifyState.values().length];
            try {
                iArr[ModifyState.MULTI_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModifyState.SINGLE_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelperImpl$getPlans$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelperImpl", f = "OrionBeforeWeGetStartedHelperImpl.kt", i = {0, 0, 0, 0}, l = {122}, m = "getPlans", n = {OrionDeepLinkConstants.PLAN_ID_KEY, "facilityId", "maItinerary", "forceRefresh"}, s = {"L$0", "L$1", "L$2", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionBeforeWeGetStartedHelperImpl.this.getPlans(null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelperImpl$handleDeepLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelperImpl", f = "OrionBeforeWeGetStartedHelperImpl.kt", i = {0, 0, 0, 0, 0}, l = {46}, m = "handleDeepLink", n = {"context", "uri", "maItinerary", "facilityId", OrionDeepLinkConstants.PLAN_ID_KEY}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C00791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00791(Continuation<? super C00791> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionBeforeWeGetStartedHelperImpl.this.handleDeepLink(null, null, null, this);
        }
    }

    @Inject
    public OrionBeforeWeGetStartedHelperImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getPlans(final String str, String str2, boolean z, MAItinerary mAItinerary, Continuation<? super List<OrderDetails>> continuation) {
        AnonymousClass1 anonymousClass1;
        Map facilityIdToPlans;
        MAItinerary.MAPlans mAPlans;
        List individualPlans;
        List<MAItinerary.MAEntitlementPlan.MALineEntitlementPlan> listPlansToPlansByOrderId;
        List<OrderDetails> listPlanToOrderDetailsMapper;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object plansByFacilityIds$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(plansByFacilityIds$default);
            t tVar = new t() { // from class: com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.a
                public final boolean apply(Object obj) {
                    return OrionBeforeWeGetStartedHelperImpl.getPlans$lambda$0(str, (ItineraryItem) obj);
                }
            };
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$1 = str2;
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(mAItinerary);
            anonymousClass2.Z$0 = z;
            anonymousClass2.label = 1;
            plansByFacilityIds$default = MAItinerary.getPlansByFacilityIds$default(mAItinerary, z, (Set) null, tVar, anonymousClass2, 2, (Object) null);
            if (plansByFacilityIds$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$1;
            ResultKt.throwOnFailure(plansByFacilityIds$default);
        }
        MAItinerary.MAItineraryResponse mAItineraryResponse = (MAItinerary.MAItineraryResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) plansByFacilityIds$default);
        return (mAItineraryResponse == null || (facilityIdToPlans = mAItineraryResponse.getFacilityIdToPlans()) == null || (mAPlans = (MAItinerary.MAPlans) facilityIdToPlans.get(str2)) == null || (individualPlans = mAPlans.getIndividualPlans()) == null || (listPlansToPlansByOrderId = OrionBeforeWeGetStartedHelperImplKt.plansToPlansByOrderId(individualPlans)) == null || (listPlanToOrderDetailsMapper = OrionBeforeWeGetStartedHelperImplKt.planToOrderDetailsMapper(listPlansToPlansByOrderId, str2)) == null) ? CollectionsKt.emptyList() : listPlanToOrderDetailsMapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getPlans$lambda$0(String str, ItineraryItem itineraryItem) {
        return Intrinsics.areEqual(itineraryItem.getId(), str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelper
    @Nullable
    public Object handleDeepLink(@NotNull Context context, @Nullable Uri uri, @NotNull MAItinerary mAItinerary, @NotNull Continuation<? super Result<? extends IntentNavigationEntry>> continuation) {
        C00791 c00791;
        OrionBeforeWeGetStartedHelperImpl orionBeforeWeGetStartedHelperImpl;
        String str;
        Context context2;
        Object plans;
        String str2;
        Intent intentNewIntent;
        Uri uri2 = uri;
        if (continuation instanceof C00791) {
            c00791 = (C00791) continuation;
            int i = c00791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00791.label = i - Integer.MIN_VALUE;
                orionBeforeWeGetStartedHelperImpl = this;
            } else {
                orionBeforeWeGetStartedHelperImpl = this;
                c00791 = orionBeforeWeGetStartedHelperImpl.new C00791(continuation);
            }
        } else {
            orionBeforeWeGetStartedHelperImpl = this;
            c00791 = orionBeforeWeGetStartedHelperImpl.new C00791(continuation);
        }
        C00791 c00792 = c00791;
        Object obj = c00792.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00792.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (uri2 == null) {
                return new Result.Failure(new OrionDeepLinkNullUriException());
            }
            String string = uri2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!StringsKt.contains$default(string, OrionDeepLinkConstants.PAM_MODIFY_FACILITY_EXPERIENCE_REGISTER, false, 2, (Object) null)) {
                return new Result.Failure(new OrionDeepLinkNotHandledException(uri2));
            }
            String queryParameter = uri2.getQueryParameter("facilityId");
            String str3 = queryParameter == null ? "" : queryParameter;
            String queryParameter2 = uri2.getQueryParameter(OrionDeepLinkConstants.PLAN_ID_KEY);
            str = queryParameter2 != null ? queryParameter2 : "";
            context2 = context;
            c00792.L$0 = context2;
            c00792.L$1 = uri2;
            c00792.L$2 = SpillingKt.nullOutSpilledVariable(mAItinerary);
            c00792.L$3 = str3;
            c00792.L$4 = str;
            c00792.label = 1;
            plans = orionBeforeWeGetStartedHelperImpl.getPlans(str, str3, true, mAItinerary, c00792);
            if (plans == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) c00792.L$4;
            str2 = (String) c00792.L$3;
            Uri uri3 = (Uri) c00792.L$1;
            Context context3 = (Context) c00792.L$0;
            ResultKt.throwOnFailure(obj);
            str = str4;
            uri2 = uri3;
            plans = obj;
            context2 = context3;
        }
        List list = (List) plans;
        String string2 = uri2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String lowerCase = string2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ModifyState modifyState = StringsKt.contains$default(lowerCase, "modifytype=flex", false, 2, (Object) null) ? ModifyState.MULTI_PASS : ModifyState.SINGLE_PASS;
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                List<JamModifiableGuests> jamModifiableGuests = ((OrderDetails) obj2).getJamModifiableGuests();
                if (jamModifiableGuests != null && (!jamModifiableGuests.isEmpty())) {
                    arrayList.add(obj2);
                }
            }
            return new Result.Success(new IntentNavigationEntry.b(OrionPamJamPurchaseActivity.INSTANCE.createNavigationEntry(context2, new OrionPamJamPurchaseNavData(modifyState, arrayList))).w(d.STACK).withAnimations(new c()).m());
        }
        Uri.Builder builderAppendPath = new Uri.Builder().scheme(uri2.getScheme()).authority(uri2.getAuthority()).appendPath("planning").appendPath(OrionDeepLinkConstants.PAM_MODIFY);
        int i3 = WhenMappings.$EnumSwitchMapping$0[modifyState.ordinal()];
        if (i3 == 1) {
            builderAppendPath.appendPath(OrionDeepLinkConstants.PAM_MODIFY_BUNDLE).appendPath("experience").appendQueryParameter(OrionDeepLinkConstants.PLAN_ID_KEY, str);
            OrionFlutterPamModifyBundleExperienceActivity.Companion companion = OrionFlutterPamModifyBundleExperienceActivity.INSTANCE;
            String string3 = builderAppendPath.build().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            intentNewIntent = companion.newIntent(context2, new OrionFlutterActivityConfig(string3, null, null, 6, null));
        } else if (i3 != 2) {
            OrionFlutterPamHubActivity.Companion companion2 = OrionFlutterPamHubActivity.INSTANCE;
            String string4 = builderAppendPath.build().toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            intentNewIntent = companion2.newIntent(context2, new OrionFlutterActivityConfig(string4, null, null, 6, null));
        } else {
            Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(OrionDeepLinkConstants.PAM_MODIFY_PASS);
            OrderDetails orderDetails = (OrderDetails) CollectionsKt.firstOrNull(list);
            Uri.Builder builderAppendQueryParameter = builderAppendPath2.appendQueryParameter(OrionDeepLinkConstants.ORDER_ID_KEY, orderDetails != null ? orderDetails.getOrderId() : null);
            OrderDetails orderDetails2 = (OrderDetails) CollectionsKt.firstOrNull(list);
            builderAppendQueryParameter.appendQueryParameter(OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, orderDetails2 != null ? orderDetails2.getOrderItemId() : null).appendQueryParameter("facilityId", str2).appendQueryParameter(OrionDeepLinkConstants.SELECTED_DATE_KEY, uri2.getQueryParameter(OrionDeepLinkConstants.SELECTED_DATE_KEY));
            OrionFlutterPamModifySinglePassActivity.Companion companion3 = OrionFlutterPamModifySinglePassActivity.INSTANCE;
            String string5 = builderAppendPath.build().toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            intentNewIntent = companion3.newIntent(context2, new OrionFlutterActivityConfig(string5, null, null, 6, null));
        }
        return new Result.Success(new IntentNavigationEntry.b(intentNewIntent).w(d.STACK).o().q().m());
    }
}
