package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterActivity;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelper;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelperImpl;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules.OrionDeepLinkReporter;
import com.disney.wdpro.ma.orion.ui.pam.MAFlutterActivityIntentFactory;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterExperienceDetailsActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperienceTrackerActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperiencesSelectionActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleExperienceActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleProductActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchaseAllActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePricingActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierModifyActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierPassPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierRedeemActivity;
import java.util.Iterator;
import java.util.Objects;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionPamDeepLinkingModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getPamNavigationEntry", "(Landroid/content/Context;Landroid/net/Uri;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImpl;", "impl", "Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelper;", "providesOrionBeforeWeGetStartedHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImpl;)Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelper;", "providesOrionBeforeWeGetStartedHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;", "newRelicDeeplinkReporter", "Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkHelper;", "orionDeepLinkHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepository", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideFacilityExperienceDeepLinks$orion_ui_release", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/event_modules/OrionDeepLinkReporter;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/di/OrionDeepLinkHelper;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)Lcom/disney/wdpro/commons/deeplink/a0;", "provideFacilityExperienceDeepLinks", "provideOrionPamDeepLinks$orion_ui_release", "provideOrionPamDeepLinks", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamDeepLinkingModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamDeepLinkingModule.kt\ncom/disney/wdpro/ma/orion/ui/di/OrionPamDeepLinkingModule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n1869#2,2:236\n1869#2,2:238\n*S KotlinDebug\n*F\n+ 1 OrionPamDeepLinkingModule.kt\ncom/disney/wdpro/ma/orion/ui/di/OrionPamDeepLinkingModule\n*L\n79#1:236,2\n127#1:238,2\n*E\n"})
public final class OrionPamDeepLinkingModule {
    public static final int $stable = 0;

    private final IntentNavigationEntry getPamNavigationEntry(Context context, Uri uri, com.disney.wdpro.analytics.o crashHelper) {
        MAFlutterActivityIntentFactory mAFlutterActivityIntentFactory;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        OrionFlutterActivityConfig orionFlutterActivityConfig = new OrionFlutterActivityConfig(string, null, null, 6, null);
        String string2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (StringsKt.contains$default(string2, OrionDeepLinkConstants.PAM_PURCHASE_ALL_REGISTER, false, 2, (Object) null)) {
            mAFlutterActivityIntentFactory = OrionFlutterPamPurchaseAllActivity.INSTANCE;
        } else {
            String string3 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            if (StringsKt.contains$default(string3, OrionDeepLinkConstants.PAM_PURCHASE_PASS_REGISTER, false, 2, (Object) null)) {
                mAFlutterActivityIntentFactory = OrionFlutterPamPurchasePassActivity.INSTANCE;
            } else {
                String string4 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                if (StringsKt.contains$default(string4, OrionDeepLinkConstants.PAM_PURCHASE_PRICING_REGISTER, false, 2, (Object) null)) {
                    mAFlutterActivityIntentFactory = OrionFlutterPamPurchasePricingActivity.INSTANCE;
                } else {
                    String string5 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                    if (StringsKt.contains$default(string5, OrionDeepLinkConstants.PAM_EXPERIENCES_SELECTION_REGISTER, false, 2, (Object) null)) {
                        mAFlutterActivityIntentFactory = OrionFlutterPamExperiencesSelectionActivity.INSTANCE;
                    } else {
                        String string6 = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                        if (StringsKt.contains$default(string6, OrionDeepLinkConstants.PAM_MODIFY_PRODUCT_REGISTER, false, 2, (Object) null)) {
                            mAFlutterActivityIntentFactory = OrionFlutterPamModifyBundleProductActivity.INSTANCE;
                        } else {
                            String string7 = uri.toString();
                            Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                            if (StringsKt.contains$default(string7, OrionDeepLinkConstants.PAM_MODIFY_EXPERIENCE_REGISTER, false, 2, (Object) null)) {
                                mAFlutterActivityIntentFactory = OrionFlutterPamModifyBundleExperienceActivity.INSTANCE;
                            } else {
                                String string8 = uri.toString();
                                Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                                if (StringsKt.contains$default(string8, OrionDeepLinkConstants.PAM_MODIFY_PASS_REGISTER, false, 2, (Object) null)) {
                                    mAFlutterActivityIntentFactory = OrionFlutterPamModifySinglePassActivity.INSTANCE;
                                } else {
                                    String string9 = uri.toString();
                                    Intrinsics.checkNotNullExpressionValue(string9, "toString(...)");
                                    if (StringsKt.contains$default(string9, OrionDeepLinkConstants.PAM_HUB_REGISTER, false, 2, (Object) null)) {
                                        mAFlutterActivityIntentFactory = OrionFlutterPamHubActivity.INSTANCE;
                                    } else {
                                        String string10 = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(string10, "toString(...)");
                                        if (StringsKt.contains$default(string10, OrionDeepLinkConstants.PAM_PREMIER_PASS_PURCHASE_REGISTER, false, 2, (Object) null)) {
                                            mAFlutterActivityIntentFactory = OrionFlutterPremierPassPurchaseActivity.INSTANCE;
                                        } else {
                                            String string11 = uri.toString();
                                            Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
                                            if (StringsKt.contains$default(string11, OrionDeepLinkConstants.PAM_PREMIER_PASS_MODIFY_REGISTER, false, 2, (Object) null)) {
                                                mAFlutterActivityIntentFactory = OrionFlutterPremierModifyActivity.INSTANCE;
                                            } else {
                                                String string12 = uri.toString();
                                                Intrinsics.checkNotNullExpressionValue(string12, "toString(...)");
                                                if (StringsKt.contains$default(string12, OrionDeepLinkConstants.PAM_EXPERIENCE_TRACKER_REGISTER, false, 2, (Object) null)) {
                                                    mAFlutterActivityIntentFactory = OrionFlutterPamExperienceTrackerActivity.INSTANCE;
                                                } else {
                                                    String string13 = uri.toString();
                                                    Intrinsics.checkNotNullExpressionValue(string13, "toString(...)");
                                                    if (StringsKt.contains$default(string13, "magicaccess/redeem", false, 2, (Object) null)) {
                                                        mAFlutterActivityIntentFactory = OrionFlutterPremierRedeemActivity.INSTANCE;
                                                    } else {
                                                        String string14 = uri.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string14, "toString(...)");
                                                        if (!StringsKt.contains$default(string14, OrionDeepLinkConstants.NON_STANDARD_DETAIL, false, 2, (Object) null)) {
                                                            uri.toString();
                                                            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("MAFlutter: DL: Unknown deep link " + uri);
                                                            crashHelper.recordHandledException(illegalArgumentException);
                                                            throw illegalArgumentException;
                                                        }
                                                        mAFlutterActivityIntentFactory = OrionFlutterExperienceDetailsActivity.INSTANCE;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Intent intentNewIntent = mAFlutterActivityIntentFactory.newIntent(context, new OrionFlutterActivityConfig(orionFlutterActivityConfig.getInitialRoute(), null, null, 6, null));
        Objects.toString(intentNewIntent);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intentNewIntent).w(mAFlutterActivityIntentFactory.isFoundationActivity() ? com.disney.wdpro.aligator.d.FOUNDATION : com.disney.wdpro.aligator.d.STACK).o().q().withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideFacilityExperienceDeepLinks$lambda$0$0$0(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, com.disney.wdpro.analytics.o oVar, final PamFlowTypeRepository pamFlowTypeRepository, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return OrionDeepLinkHelper.parseAndRegisterWithReporting$default(orionDeepLinkHelper, orionDeepLinkReporter, uri, null, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.t
            public final Object invoke() {
                return OrionPamDeepLinkingModule.provideFacilityExperienceDeepLinks$lambda$0$0$0$0(pamFlowTypeRepository, uri, context);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideFacilityExperienceDeepLinks$lambda$0$0$0$0(PamFlowTypeRepository pamFlowTypeRepository, Uri uri, Context context) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        pamFlowTypeRepository.setInitialRoute(string);
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(OrionPamBWGSRouterActivity.INSTANCE.createIntent(context, uri)).w(com.disney.wdpro.aligator.d.STACK).o().q().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionPamDeepLinks$lambda$0$0$0(OrionDeepLinkHelper orionDeepLinkHelper, OrionDeepLinkReporter orionDeepLinkReporter, final com.disney.wdpro.analytics.o oVar, final PamFlowTypeRepository pamFlowTypeRepository, final OrionPamDeepLinkingModule orionPamDeepLinkingModule, final Context context, final Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return OrionDeepLinkHelper.parseAndRegisterWithReporting$default(orionDeepLinkHelper, orionDeepLinkReporter, uri, null, oVar, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.di.u
            public final Object invoke() {
                return OrionPamDeepLinkingModule.provideOrionPamDeepLinks$lambda$0$0$0$0(pamFlowTypeRepository, uri, orionPamDeepLinkingModule, context, oVar);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideOrionPamDeepLinks$lambda$0$0$0$0(PamFlowTypeRepository pamFlowTypeRepository, Uri uri, OrionPamDeepLinkingModule orionPamDeepLinkingModule, Context context, com.disney.wdpro.analytics.o oVar) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        pamFlowTypeRepository.setInitialRoute(string);
        return orionPamDeepLinkingModule.getPamNavigationEntry(context, uri, oVar);
    }

    @Singleton
    @NotNull
    public final a0 provideFacilityExperienceDeepLinks$orion_ui_release(@NotNull final Context context, @NotNull final OrionDeepLinkReporter newRelicDeeplinkReporter, @NotNull final com.disney.wdpro.analytics.o crashHelper, @NotNull final OrionDeepLinkHelper orionDeepLinkHelper, @NotNull final PamFlowTypeRepository pamFlowTypeRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newRelicDeeplinkReporter, "newRelicDeeplinkReporter");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(orionDeepLinkHelper, "orionDeepLinkHelper");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        Iterator it = CollectionsKt.listOf(OrionDeepLinkConstants.PAM_MODIFY_FACILITY_EXPERIENCE_REGISTER).iterator();
        while (it.hasNext()) {
            bVar.register((String) it.next(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.s
                public final Object invoke(Object obj) {
                    return OrionPamDeepLinkingModule.provideFacilityExperienceDeepLinks$lambda$0$0$0(orionDeepLinkHelper, newRelicDeeplinkReporter, crashHelper, pamFlowTypeRepository, context, (Uri) obj);
                }
            });
        }
        return bVar;
    }

    @Singleton
    @NotNull
    public final a0 provideOrionPamDeepLinks$orion_ui_release(@NotNull Context context, @NotNull OrionDeepLinkReporter newRelicDeeplinkReporter, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull OrionDeepLinkHelper orionDeepLinkHelper, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        final Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        final OrionDeepLinkReporter orionDeepLinkReporter = newRelicDeeplinkReporter;
        Intrinsics.checkNotNullParameter(orionDeepLinkReporter, "newRelicDeeplinkReporter");
        final com.disney.wdpro.analytics.o oVar = crashHelper;
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        final OrionDeepLinkHelper orionDeepLinkHelper2 = orionDeepLinkHelper;
        Intrinsics.checkNotNullParameter(orionDeepLinkHelper2, "orionDeepLinkHelper");
        final PamFlowTypeRepository pamFlowTypeRepository2 = pamFlowTypeRepository;
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository2, "pamFlowTypeRepository");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        Iterator it = CollectionsKt.listOf(new String[]{OrionDeepLinkConstants.PAM_PURCHASE_ALL_REGISTER, OrionDeepLinkConstants.PAM_PURCHASE_PASS_REGISTER, OrionDeepLinkConstants.PAM_PURCHASE_PRICING_REGISTER, OrionDeepLinkConstants.PAM_EXPERIENCES_SELECTION_REGISTER, OrionDeepLinkConstants.PAM_MODIFY_PRODUCT_REGISTER, OrionDeepLinkConstants.PAM_MODIFY_EXPERIENCE_REGISTER, OrionDeepLinkConstants.PAM_MODIFY_PASS_REGISTER, OrionDeepLinkConstants.PAM_HUB_REGISTER, OrionDeepLinkConstants.PAM_PREMIER_PASS_PURCHASE_REGISTER, OrionDeepLinkConstants.PAM_PREMIER_PASS_MODIFY_REGISTER, OrionDeepLinkConstants.PAM_EXPERIENCE_TRACKER_REGISTER, "magicaccess/redeem"}).iterator();
        while (it.hasNext()) {
            bVar.register((String) it.next(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.di.r
                public final Object invoke(Object obj) {
                    return OrionPamDeepLinkingModule.provideOrionPamDeepLinks$lambda$0$0$0(orionDeepLinkHelper2, orionDeepLinkReporter, oVar, pamFlowTypeRepository2, this, context2, (Uri) obj);
                }
            });
            context2 = context;
            orionDeepLinkReporter = newRelicDeeplinkReporter;
            oVar = crashHelper;
            orionDeepLinkHelper2 = orionDeepLinkHelper;
            pamFlowTypeRepository2 = pamFlowTypeRepository;
        }
        return bVar;
    }

    @Singleton
    @NotNull
    public final OrionBeforeWeGetStartedHelper providesOrionBeforeWeGetStartedHelper$orion_ui_release(@NotNull OrionBeforeWeGetStartedHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
