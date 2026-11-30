package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.smed_ui.adapter.GeneralPrizeAdapter;
import com.disney.wdpro.smed_ui.adapter.MagicPassAdapter;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.create_party.common.SafeLinkMovementMethod;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.Experience;
import com.disney.wdpro.smed_ui.service.model.HarmonyImportantInformationData;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawMagicPrizeDetail;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawResultResponse;
import com.disney.wdpro.smed_ui.service.model.LuckyResultData;
import com.disney.wdpro.smed_ui.service.model.PartyGuest;
import com.disney.wdpro.smed_ui.service.model.PartyMemberBean;
import com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.OnActionClickListener;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.acp.model.HarmonyResultPage;
import com.disney.wdpro.support.acp.model.HarmonyShare;
import com.disney.wdpro.support.acp.model.HarmonyVoucherSetting;
import com.disney.wdpro.support.acp.model.HarmonyWallpaper;
import com.disney.wdpro.support.dialog.DisneyProgressDialog;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 m2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001mB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010NH\u0014J\b\u0010O\u001a\u00020LH\u0014J\b\u0010P\u001a\u00020LH\u0002J\b\u0010Q\u001a\u00020LH\u0002J\b\u0010R\u001a\u00020LH\u0002J\b\u0010S\u001a\u00020LH\u0002J\b\u0010T\u001a\u00020LH\u0002J\b\u0010U\u001a\u00020LH\u0002J\b\u0010V\u001a\u00020LH\u0002J\u0010\u0010W\u001a\u00020L2\u0006\u0010X\u001a\u00020YH\u0007J\u0010\u0010Z\u001a\u00020L2\u0006\u0010[\u001a\u000203H\u0002J\u0018\u0010\\\u001a\u00020L2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u000207H\u0002J\u0010\u0010`\u001a\u00020L2\u0006\u0010]\u001a\u00020^H\u0002J\u001c\u0010a\u001a\u00020L2\b\u0010b\u001a\u0004\u0018\u0001072\b\u0010c\u001a\u0004\u0018\u000107H\u0016J\u0010\u0010d\u001a\u00020L2\u0006\u0010e\u001a\u00020^H\u0016J\u001e\u0010f\u001a\u0002092\u0006\u0010g\u001a\u00020^2\f\u0010h\u001a\b\u0012\u0004\u0012\u0002010iH\u0002J\b\u0010j\u001a\u00020LH\u0002J\b\u0010k\u001a\u00020LH\u0002J\b\u0010l\u001a\u00020LH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010/\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010;\u001a\"\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020=\u0018\u00010<j\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020=\u0018\u0001`>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010?\u001a\n\u0012\u0004\u0012\u000207\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020CX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020FX\u0082.¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawResultActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/smed_ui/adapter/GeneralPrizeAdapter$GeneralPrizeAdapterListener;", "Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "<init>", "()V", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "harmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "getHarmonyManager", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "setHarmonyManager", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;)V", "magicPassOnActionClickListener", "resultSharingDialog", "Lcom/disney/wdpro/smed_ui/ui/dialog/LuckyResultSharingDialog;", "dialog", "Lcom/disney/wdpro/support/dialog/DisneyProgressDialog;", "luckyDrawMagicPrizeDetailList", "", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "luckyDrawResultResponse", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawResultResponse;", "luckyData", "Lcom/disney/wdpro/smed_ui/service/model/LuckyResultData;", "runLuckyDrawSession", "", "isFirstLoad", "", "isShareDialogShow", "magicPassImportantInformation", "Ljava/util/HashMap;", "Lcom/disney/wdpro/smed_ui/service/model/HarmonyImportantInformationData;", "Lkotlin/collections/HashMap;", "timeBasedReasonCodesList", "titleBackLinearLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "result_root_view", "Landroid/widget/ImageView;", "lucky_result_image", "result_statement", "Landroid/widget/TextView;", "lucky_result_recycle_view", "Landroidx/recyclerview/widget/RecyclerView;", "shareLinearLayout", "sharingTitleText", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "setShareTitle", "setOnClickListener", "fetchResult", "initLoadingDialog", "showDialog", "dismissDialog", "setBackGroundPic", "getLuckyDrawResult", "event", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager$LuckyDrawResultEvent;", "parseLuckyDrawResult", "luckyDrawResponse", "showStatementContent", "prizeSize", "", "facilityId", "setStateNotice", "navigateToWallPaperActivity", "downloadUrl", "recordDate", "onRedeemClick", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "isClickable", "it", "sourceData", "", "showWallpaperReminder", "showNetworkErrorBanner", "finish", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyDrawResultActivity extends BaseActivity implements GeneralPrizeAdapter.GeneralPrizeAdapterListener, OnActionClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LUCKY_DRAW_RESULT_RESPONSE = "LUCKY_DRAW_RESULT_RESPONSE";

    @Inject
    public ACPUtils acpUtils;
    private DisneyProgressDialog dialog;

    @Inject
    public FacilityDAO facilityDAO;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;

    @Inject
    public HarmonyManager harmonyManager;
    private boolean isShareDialogShow;
    private LuckyResultData luckyData;
    private List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetailList;
    private LuckyDrawResultResponse luckyDrawResultResponse;
    private ImageView lucky_result_image;
    private RecyclerView lucky_result_recycle_view;
    private HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation;
    private OnActionClickListener magicPassOnActionClickListener;

    @Inject
    public HarmonyNavigationEntriesProvider navigationEntriesProvider;
    private LuckyResultSharingDialog resultSharingDialog;
    private ImageView result_root_view;
    private TextView result_statement;
    private String runLuckyDrawSession;
    private LinearLayoutCompat shareLinearLayout;
    private TextView sharingTitleText;

    @Inject
    public Time time;
    private LinearLayoutCompat titleBackLinearLayout;
    private boolean isFirstLoad = true;
    private List<String> timeBasedReasonCodesList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawResultActivity$Companion;", "", "<init>", "()V", LuckyDrawResultActivity.LUCKY_DRAW_RESULT_RESPONSE, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "resultResponse", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawResultResponse;", "requestPartyId", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, LuckyDrawResultResponse resultResponse, String requestPartyId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) LuckyDrawResultActivity.class);
            intent.putExtra(LuckyDrawResultActivity.LUCKY_DRAW_RESULT_RESPONSE, resultResponse);
            intent.putExtra(HarmonyConstantsKt.REALLY_SESSION, requestPartyId);
            return intent;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$setOnClickListener$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/disney/wdpro/smed_ui/ui/activities/LuckyDrawResultActivity$setOnClickListener$2", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "onDebouncedClick", "", "v", "Landroid/view/View;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass2 extends DebouncedOnClickListener {
        AnonymousClass2() {
            super(1500L);
        }

        @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
        public void onDebouncedClick(View v) {
            LuckyDrawResultActivity.this.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_DRAW_RESULT, HarmonyAnalyticsValue.CTA_SHARE_SMED);
            HarmonyResource.ResourceModel harmonyResFromDisk = LuckyDrawResultActivity.this.getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.SHARE_IMAGE.getKeyName());
            HarmonyShare harmonyShare = LuckyDrawResultActivity.this.getAcpUtils().getHarmonyShare();
            LuckyDrawResultActivity luckyDrawResultActivity = LuckyDrawResultActivity.this;
            ComponentActivity componentActivity = LuckyDrawResultActivity.this;
            LuckyResultSharingDialog luckyResultSharingDialog = null;
            String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
            Intrinsics.checkNotNull(harmonyShare);
            luckyDrawResultActivity.resultSharingDialog = new LuckyResultSharingDialog(componentActivity, localPath, harmonyShare, LuckyDrawResultActivity.this.getHarmonyAnalyticsHelper());
            LuckyResultSharingDialog luckyResultSharingDialog2 = LuckyDrawResultActivity.this.resultSharingDialog;
            if (luckyResultSharingDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultSharingDialog");
                luckyResultSharingDialog2 = null;
            }
            luckyResultSharingDialog2.show();
            LuckyDrawResultActivity.this.isShareDialogShow = true;
            LuckyResultSharingDialog luckyResultSharingDialog3 = LuckyDrawResultActivity.this.resultSharingDialog;
            if (luckyResultSharingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultSharingDialog");
            } else {
                luckyResultSharingDialog = luckyResultSharingDialog3;
            }
            final LuckyDrawResultActivity luckyDrawResultActivity2 = LuckyDrawResultActivity.this;
            luckyResultSharingDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$setOnClickListener$2$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LuckyDrawResultActivity.access$setShareDialogShow$p(luckyDrawResultActivity2, false);
                }
            });
        }
    }

    public static final /* synthetic */ void access$setShareDialogShow$p(LuckyDrawResultActivity luckyDrawResultActivity, boolean z) {
        luckyDrawResultActivity.isShareDialogShow = z;
    }

    private final void dismissDialog() {
        DisneyProgressDialog disneyProgressDialog = this.dialog;
        DisneyProgressDialog disneyProgressDialog2 = null;
        if (disneyProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog = null;
        }
        if (disneyProgressDialog.isShowing()) {
            DisneyProgressDialog disneyProgressDialog3 = this.dialog;
            if (disneyProgressDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                disneyProgressDialog2 = disneyProgressDialog3;
            }
            disneyProgressDialog2.dismiss();
        }
    }

    private final void fetchResult() {
        showDialog();
        if (isUserLoggedIn()) {
            getHarmonyManager().getLuckyDrawResult(this.authenticationManager.getUserSwid(), this.runLuckyDrawSession);
        } else {
            this.navigator.navigateTo((NavigationEntry) getNavigationEntriesProvider().getHybridLoginNavigationEntry());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        DisneyProgressDialog disneyProgressDialog = new DisneyProgressDialog(this, R.style.StyledDialog);
        this.dialog = disneyProgressDialog;
        disneyProgressDialog.setCancelable(true);
        DisneyProgressDialog disneyProgressDialog2 = this.dialog;
        if (disneyProgressDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog2 = null;
        }
        disneyProgressDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.finish();
            }
        });
    }

    private final boolean isClickable(int it, List<LuckyDrawMagicPrizeDetail> sourceData) {
        List<PartyGuest> partyGuests;
        if (sourceData.get(it).getPartyGuests().size() <= 1) {
            return Utils.INSTANCE.isCanClick(sourceData.get(it).getPartyGuests().get(0).getStatus(), sourceData.get(it).getPartyGuests().get(0).getCanRedeem());
        }
        String status = sourceData.get(it).getPartyGuests().get(0).getStatus();
        boolean canRedeem = sourceData.get(it).getPartyGuests().get(0).getCanRedeem();
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail = sourceData.get(it);
        if (luckyDrawMagicPrizeDetail != null && (partyGuests = luckyDrawMagicPrizeDetail.getPartyGuests()) != null) {
            for (PartyGuest partyGuest : partyGuests) {
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, partyGuest.getStatus(), true)) {
                    status = HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED;
                }
                if (partyGuest.getCanRedeem()) {
                    canRedeem = true;
                }
            }
        }
        return Utils.INSTANCE.isCanClick(status, canRedeem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity] */
    /* JADX WARN: Type inference failed for: r1v4 */
    private final void parseLuckyDrawResult(LuckyDrawResultResponse luckyDrawResponse) {
        final ?? r1;
        PartyMemberBean partyMemberBean;
        String name;
        Object next;
        PartyMemberBean partyMemberBean2;
        String name2;
        Object next2;
        LuckyResultData data = luckyDrawResponse.getData();
        if (data == null) {
            return;
        }
        List<LuckyDrawPrizeBean> prizeResults = data.getPrizeResults();
        List<PartyMemberBean> partyMembers = data.getPartyMembers();
        List<LuckyDrawPrizeBean> list = prizeResults;
        if (list == null || list.isEmpty()) {
            return;
        }
        TextView textView = null;
        RecyclerView recyclerView = null;
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_GENERAL, data.getPrizeCode(), true)) {
            List<LuckyDrawPrizeBean> list2 = prizeResults;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (StringsKt.equals(((LuckyDrawPrizeBean) it.next()).getPrizeCategory(), HarmonyConstantsKt.LUCKY_DRAW_RESULT_SINGLE, true)) {
                        return;
                    }
                }
            }
            getHarmonyAnalyticsHelper().trackPageViewForResult(HarmonyAnalyticsValue.PAGE_DRAW_RESULT, HarmonyAnalyticsValue.CTA_DOWNLOAD_WALLPAPER);
            showWallpaperReminder();
            for (LuckyDrawPrizeBean luckyDrawPrizeBean : list2) {
                if (partyMembers != null) {
                    Iterator<T> it2 = partyMembers.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.areEqual(((PartyMemberBean) next2).getId(), luckyDrawPrizeBean.getVid()));
                    partyMemberBean2 = (PartyMemberBean) next2;
                } else {
                    partyMemberBean2 = null;
                }
                if (partyMemberBean2 == null || (name2 = partyMemberBean2.getName()) == null) {
                    name2 = "";
                }
                luckyDrawPrizeBean.setTicketName(name2);
            }
            final List<LuckyDrawPrizeBean> prizeResults2 = data.getPrizeResults();
            if (prizeResults2 == null) {
                return;
            }
            GeneralPrizeAdapter generalPrizeAdapter = new GeneralPrizeAdapter(this, com.disney.wdpro.smed_ui.R.layout.item_lucky_general_result, prizeResults2, this, getAcpUtils());
            RecyclerView recyclerView2 = this.lucky_result_recycle_view;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
                recyclerView2 = null;
            }
            recyclerView2.setHasFixedSize(true);
            RecyclerView recyclerView3 = this.lucky_result_recycle_view;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
                recyclerView3 = null;
            }
            recyclerView3.setNestedScrollingEnabled(false);
            RecyclerView recyclerView4 = this.lucky_result_recycle_view;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
                recyclerView4 = null;
            }
            recyclerView4.setLayoutManager(new LinearLayoutManager(this));
            RecyclerView recyclerView5 = this.lucky_result_recycle_view;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
            } else {
                recyclerView = recyclerView5;
            }
            recyclerView.setAdapter(generalPrizeAdapter);
            generalPrizeAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LuckyDrawResultActivity.parseLuckyDrawResult$lambda$5(prizeResults2, this, ((Integer) obj).intValue());
                }
            });
            generalPrizeAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LuckyDrawResultActivity.parseLuckyDrawResult$lambda$6(((Integer) obj).intValue()));
                }
            });
            return;
        }
        LuckyDrawPrizeBean luckyDrawPrizeBean2 = (LuckyDrawPrizeBean) CollectionsKt.firstOrNull((List) prizeResults);
        List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetails = luckyDrawPrizeBean2 != null ? luckyDrawPrizeBean2.getLuckyDrawMagicPrizeDetails() : null;
        List<LuckyDrawMagicPrizeDetail> list3 = luckyDrawMagicPrizeDetails;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        getHarmonyAnalyticsHelper().trackPageViewForResult(HarmonyAnalyticsValue.PAGE_DRAW_RESULT, HarmonyAnalyticsValue.CTA_VIEW_REDEEM_DETAIL);
        this.luckyData = luckyDrawResponse.getData();
        this.magicPassImportantInformation = data.getMagicPassImportantInformation();
        for (LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail : luckyDrawMagicPrizeDetails) {
            PartyGuest partyGuest = (PartyGuest) CollectionsKt.firstOrNull((List) luckyDrawMagicPrizeDetail.getPartyGuests());
            if (partyGuest != null) {
                if (partyMembers != null) {
                    Iterator<T> it3 = partyMembers.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (!Intrinsics.areEqual(((PartyMemberBean) next).getId(), partyGuest.getGuestId()));
                    partyMemberBean = (PartyMemberBean) next;
                } else {
                    partyMemberBean = null;
                }
                if (partyMemberBean == null || (name = partyMemberBean.getName()) == null) {
                    name = "";
                }
                luckyDrawMagicPrizeDetail.setTicketName(name);
            }
        }
        int i = com.disney.wdpro.smed_ui.R.layout.item_lucky_draw_magical_round;
        List<String> list4 = this.timeBasedReasonCodesList;
        final List<LuckyDrawMagicPrizeDetail> list5 = luckyDrawMagicPrizeDetails;
        FacilityDAO facilityDAO = getFacilityDAO();
        OnActionClickListener onActionClickListener = this.magicPassOnActionClickListener;
        if (onActionClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicPassOnActionClickListener");
            r1 = this;
            onActionClickListener = null;
        } else {
            r1 = this;
        }
        MagicPassAdapter magicPassAdapter = new MagicPassAdapter(r1, i, list5, list4, facilityDAO, onActionClickListener);
        RecyclerView recyclerView6 = r1.lucky_result_recycle_view;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
            recyclerView6 = null;
        }
        recyclerView6.setHasFixedSize(true);
        RecyclerView recyclerView7 = r1.lucky_result_recycle_view;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
            recyclerView7 = null;
        }
        recyclerView7.setNestedScrollingEnabled(false);
        RecyclerView recyclerView8 = r1.lucky_result_recycle_view;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
            recyclerView8 = null;
        }
        recyclerView8.setLayoutManager(new LinearLayoutManager(r1));
        RecyclerView recyclerView9 = r1.lucky_result_recycle_view;
        if (recyclerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lucky_result_recycle_view");
            recyclerView9 = null;
        }
        recyclerView9.setAdapter(magicPassAdapter);
        magicPassAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LuckyDrawResultActivity.parseLuckyDrawResult$lambda$10(this.f$0, list5, ((Integer) obj).intValue());
            }
        });
        magicPassAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LuckyDrawResultActivity.parseLuckyDrawResult$lambda$11(((Integer) obj).intValue()));
            }
        });
        TextView textView2 = r1.result_statement;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_statement");
        } else {
            textView = textView2;
        }
        textView.setVisibility(0);
        r1.showStatementContent(list5.size(), list5.get(0).getExperiences().get(0).getFacility());
        r1.luckyDrawMagicPrizeDetailList = prizeResults.get(0).getLuckyDrawMagicPrizeDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseLuckyDrawResult$lambda$10(LuckyDrawResultActivity luckyDrawResultActivity, List list, int i) {
        boolean zIsClickable = luckyDrawResultActivity.isClickable(i, list);
        if (Utils.INSTANCE.isEffectiveClick() && zIsClickable) {
            luckyDrawResultActivity.onRedeemClick(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseLuckyDrawResult$lambda$11(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit parseLuckyDrawResult$lambda$5(List list, LuckyDrawResultActivity luckyDrawResultActivity, int i) {
        LuckyDrawPrizeBean luckyDrawPrizeBean = (LuckyDrawPrizeBean) list.get(i);
        if (Utils.INSTANCE.isEffectiveClick() && StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, luckyDrawPrizeBean.getPrizeCategory(), true) && StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, luckyDrawPrizeBean.getPrizeType(), true)) {
            luckyDrawResultActivity.navigateToWallPaperActivity(luckyDrawPrizeBean.getDownloadUrl(), luckyDrawPrizeBean.getRecordDate());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseLuckyDrawResult$lambda$6(int i) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBackGroundPic() throws IOException {
        HarmonyResource.ResourceModel harmonyResFromDisk = getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.RESULT_HEADER_IMAGE.getKeyName());
        HarmonyResource.ResourceModel harmonyResFromDisk2 = getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.RESULT_BACKGROUND_IMAGE.getKeyName());
        Utils utils = Utils.INSTANCE;
        ImageView imageView = null;
        String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
        ImageView imageView2 = this.lucky_result_image;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lucky_result_image");
            imageView2 = null;
        }
        utils.loadLocalHeaderImage(this, localPath, imageView2, com.disney.wdpro.smed_ui.R.drawable.result_header_image);
        String localPath2 = harmonyResFromDisk2 != null ? harmonyResFromDisk2.getLocalPath() : null;
        ImageView imageView3 = this.result_root_view;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_root_view");
        } else {
            imageView = imageView3;
        }
        utils.loadLocalImage(this, localPath2, imageView, com.disney.wdpro.smed_ui.R.drawable.result_bg_image);
    }

    private final void setOnClickListener() {
        LinearLayoutCompat linearLayoutCompat = this.titleBackLinearLayout;
        LinearLayoutCompat linearLayoutCompat2 = null;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBackLinearLayout");
            linearLayoutCompat = null;
        }
        linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyDrawResultActivity.setOnClickListener$lambda$0(this.f$0, view);
            }
        });
        LinearLayoutCompat linearLayoutCompat3 = this.shareLinearLayout;
        if (linearLayoutCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareLinearLayout");
        } else {
            linearLayoutCompat2 = linearLayoutCompat3;
        }
        linearLayoutCompat2.setOnClickListener(new AnonymousClass2());
        this.magicPassOnActionClickListener = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$0(LuckyDrawResultActivity luckyDrawResultActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyDrawResultActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setShareTitle() {
        Utils utils = Utils.INSTANCE;
        TextView textView = this.sharingTitleText;
        LinearLayoutCompat linearLayoutCompat = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharingTitleText");
            textView = null;
        }
        LinearLayoutCompat linearLayoutCompat2 = this.shareLinearLayout;
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareLinearLayout");
            linearLayoutCompat2 = null;
        }
        utils.setShareTitle(textView, linearLayoutCompat2, getAcpUtils().getHarmonyShare());
        Boolean enableShare = getAcpUtils().getHarmonyShare().getEnableShare();
        Intrinsics.checkNotNull(enableShare);
        if (enableShare.booleanValue()) {
            LinearLayoutCompat linearLayoutCompat3 = this.shareLinearLayout;
            if (linearLayoutCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareLinearLayout");
            } else {
                linearLayoutCompat = linearLayoutCompat3;
            }
            linearLayoutCompat.setVisibility(0);
            return;
        }
        LinearLayoutCompat linearLayoutCompat4 = this.shareLinearLayout;
        if (linearLayoutCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareLinearLayout");
        } else {
            linearLayoutCompat = linearLayoutCompat4;
        }
        linearLayoutCompat.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setStateNotice(int prizeSize) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StyleSpan styleSpan = new StyleSpan(R.font.avenir_heavy);
        TextView textView = null;
        if (prizeSize == 1) {
            spannableStringBuilder.append((CharSequence) getString(com.disney.wdpro.smed_ui.R.string.harmony_single_text));
            String string = getString(com.disney.wdpro.smed_ui.R.string.harmony_font_start_index);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            spannableStringBuilder.setSpan(styleSpan, Integer.parseInt(string), getString(com.disney.wdpro.smed_ui.R.string.harmony_single_text).length(), 34);
        } else {
            TextView textView2 = this.result_statement;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("result_statement");
                textView2 = null;
            }
            textView2.setVisibility(4);
        }
        TextView textView3 = this.result_statement;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_statement");
        } else {
            textView = textView3;
        }
        textView.setText(spannableStringBuilder);
    }

    private final void showDialog() {
        DisneyProgressDialog disneyProgressDialog = this.dialog;
        DisneyProgressDialog disneyProgressDialog2 = null;
        if (disneyProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog = null;
        }
        if (disneyProgressDialog.isShowing()) {
            return;
        }
        DisneyProgressDialog disneyProgressDialog3 = this.dialog;
        if (disneyProgressDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            disneyProgressDialog2 = disneyProgressDialog3;
        }
        disneyProgressDialog2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showNetworkErrorBanner() {
        MulanBanner.from(getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), this).setBannerType(MulanBanner.BannerType.SUCCESS).cancelable().show();
    }

    private final void showStatementContent(int prizeSize, String facilityId) {
        HarmonyVoucherSetting harmonyVoucherSetting = getAcpUtils().getHarmonyVoucherSetting();
        List<String> storeFacilityIDs = harmonyVoucherSetting != null ? harmonyVoucherSetting.getStoreFacilityIDs() : null;
        if (storeFacilityIDs == null || facilityId == null || !storeFacilityIDs.contains(facilityId)) {
            setStateNotice(prizeSize);
            return;
        }
        TextView textView = this.result_statement;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_statement");
            textView = null;
        }
        HarmonyVoucherSetting harmonyVoucherSetting2 = getAcpUtils().getHarmonyVoucherSetting();
        textView.setText(harmonyVoucherSetting2 != null ? harmonyVoucherSetting2.getResultPageCopy() : null);
    }

    private final void showWallpaperReminder() {
        HarmonyWallpaper harmonyWallPaper = getAcpUtils().getHarmonyWallPaper();
        TextView textView = null;
        if (TextUtils.isEmpty(harmonyWallPaper != null ? harmonyWallPaper.getJumpableReminder() : null)) {
            TextView textView2 = this.result_statement;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("result_statement");
            } else {
                textView = textView2;
            }
            textView.setVisibility(4);
            return;
        }
        TextView textView3 = this.result_statement;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_statement");
            textView3 = null;
        }
        textView3.setVisibility(0);
        HarmonyWallpaper harmonyWallPaper2 = getAcpUtils().getHarmonyWallPaper();
        String jumpableReminder = harmonyWallPaper2 != null ? harmonyWallPaper2.getJumpableReminder() : null;
        HarmonyWallpaper harmonyWallPaper3 = getAcpUtils().getHarmonyWallPaper();
        String reminderJumpContent = harmonyWallPaper3 != null ? harmonyWallPaper3.getReminderJumpContent() : null;
        HarmonyWallpaper harmonyWallPaper4 = getAcpUtils().getHarmonyWallPaper();
        final String reminderJumpLink = harmonyWallPaper4 != null ? harmonyWallPaper4.getReminderJumpLink() : null;
        if (TextUtils.isEmpty(jumpableReminder) || TextUtils.isEmpty(reminderJumpContent) || TextUtils.isEmpty(reminderJumpLink)) {
            TextView textView4 = this.result_statement;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("result_statement");
            } else {
                textView = textView4;
            }
            textView.setText(jumpableReminder);
            return;
        }
        SpannableString spannableString = new SpannableString(jumpableReminder);
        Intrinsics.checkNotNull(jumpableReminder);
        Intrinsics.checkNotNull(reminderJumpContent);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) jumpableReminder, reminderJumpContent, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity.showWallpaperReminder.1
                @Override // android.text.style.ClickableSpan
                @SensorsDataInstrumented
                public void onClick(View widget) {
                    NBSActionInstrumentation.onClickEventEnter(widget);
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    LuckyDrawResultActivity.this.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_DRAW_RESULT, HarmonyAnalyticsValue.CTA_GO_TO_TMALL);
                    Intent intent = new Intent(LuckyDrawResultActivity.this.getApplicationContext(), (Class<?>) DeepLinkDispatcherActivity.class);
                    intent.setData(Uri.parse(reminderJumpLink));
                    intent.addFlags(268435456);
                    LuckyDrawResultActivity.this.startActivity(intent);
                    SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(LuckyDrawResultActivity.this.getResources().getColor(R.color.shdr_mulan_text_color));
                    ds.setUnderlineText(true);
                }
            }, iIndexOf$default, reminderJumpContent.length() + iIndexOf$default, 33);
        }
        TextView textView5 = this.result_statement;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_statement");
            textView5 = null;
        }
        textView5.setText(spannableString);
        TextView textView6 = this.result_statement;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result_statement");
        } else {
            textView = textView6;
        }
        textView.setMovementMethod(SafeLinkMovementMethod.getInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final FacilityDAO getFacilityDAO() {
        FacilityDAO facilityDAO = this.facilityDAO;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
        return null;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = this.harmonyAnalyticsHelper;
        if (harmonyAnalyticsHelper != null) {
            return harmonyAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyAnalyticsHelper");
        return null;
    }

    public final HarmonyManager getHarmonyManager() {
        HarmonyManager harmonyManager = this.harmonyManager;
        if (harmonyManager != null) {
            return harmonyManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyManager");
        return null;
    }

    @Subscribe
    public final void getLuckyDrawResult(HarmonyManager.LuckyDrawResultEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissDialog();
        if (event.getPayload() != null) {
            LuckyDrawResultResponse payload = event.getPayload();
            if ((payload != null ? payload.getData() : null) == null || event.getPayload() == null) {
                return;
            }
            LuckyDrawResultResponse payload2 = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
            parseLuckyDrawResult(payload2);
        }
    }

    public final HarmonyNavigationEntriesProvider getNavigationEntriesProvider() {
        HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider = this.navigationEntriesProvider;
        if (harmonyNavigationEntriesProvider != null) {
            return harmonyNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.smed_ui.adapter.GeneralPrizeAdapter.GeneralPrizeAdapterListener
    public void navigateToWallPaperActivity(String downloadUrl, String recordDate) {
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_DRAW_RESULT, HarmonyAnalyticsValue.CTA_DOWNLOAD_WALLPAPER);
        this.navigator.to(WallPaperActivity.INSTANCE.createIntent(this, downloadUrl, recordDate)).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        super.onCreate(savedInstanceState);
        setContentView(com.disney.wdpro.smed_ui.R.layout.activity_lucky_draw_result);
        View viewFindViewById = findViewById(com.disney.wdpro.smed_ui.R.id.titleBackLinearLayout);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        this.titleBackLinearLayout = (LinearLayoutCompat) viewFindViewById;
        View viewFindViewById2 = findViewById(com.disney.wdpro.smed_ui.R.id.result_root_view);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        this.result_root_view = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.disney.wdpro.smed_ui.R.id.lucky_result_image);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        this.lucky_result_image = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(com.disney.wdpro.smed_ui.R.id.result_statement);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.result_statement = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(com.disney.wdpro.smed_ui.R.id.lucky_result_recycle_view);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.lucky_result_recycle_view = (RecyclerView) viewFindViewById5;
        View viewFindViewById6 = findViewById(com.disney.wdpro.smed_ui.R.id.shareLinearLayout);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        this.shareLinearLayout = (LinearLayoutCompat) viewFindViewById6;
        View viewFindViewById7 = findViewById(com.disney.wdpro.smed_ui.R.id.sharingTitleText);
        Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.TextView");
        this.sharingTitleText = (TextView) viewFindViewById7;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            Intrinsics.checkNotNull(extras);
            if (extras.containsKey(LUCKY_DRAW_RESULT_RESPONSE)) {
                Bundle extras2 = getIntent().getExtras();
                this.luckyDrawResultResponse = (LuckyDrawResultResponse) (extras2 != null ? extras2.get(LUCKY_DRAW_RESULT_RESPONSE) : null);
                Intent intent = getIntent();
                this.runLuckyDrawSession = intent != null ? intent.getStringExtra(HarmonyConstantsKt.REALLY_SESSION) : null;
            }
        }
        HarmonyResultPage harmonyHarmonyResultPage = getAcpUtils().getHarmonyHarmonyResultPage();
        this.timeBasedReasonCodesList = harmonyHarmonyResultPage != null ? harmonyHarmonyResultPage.getReasonCodesShowTimeSlot() : null;
        initLoadingDialog();
        setBackGroundPic();
        setShareTitle();
        setOnClickListener();
    }

    @Override // com.disney.wdpro.smed_ui.utils.OnActionClickListener
    public void onRedeemClick(int position) {
        List<LuckyDrawPrizeBean> prizeResults;
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail;
        List<Experience> experiences;
        Experience experience;
        String facility;
        LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail2;
        List<PartyGuest> partyGuests;
        Facility facilityFuzzyFindWithId;
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_DRAW_RESULT, HarmonyAnalyticsValue.CTA_VIEW_REDEEM_DETAIL);
        LuckyResultData luckyResultData = this.luckyData;
        if (luckyResultData == null || (prizeResults = luckyResultData.getPrizeResults()) == null) {
            return;
        }
        LuckyDrawPrizeBean luckyDrawPrizeBean = (LuckyDrawPrizeBean) CollectionsKt.firstOrNull((List) prizeResults);
        List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetails = luckyDrawPrizeBean != null ? luckyDrawPrizeBean.getLuckyDrawMagicPrizeDetails() : null;
        if (luckyDrawMagicPrizeDetails == null || (luckyDrawMagicPrizeDetail = luckyDrawMagicPrizeDetails.get(position)) == null || (experiences = luckyDrawMagicPrizeDetail.getExperiences()) == null || (experience = (Experience) CollectionsKt.firstOrNull((List) experiences)) == null || (facility = experience.getFacility()) == null || (luckyDrawMagicPrizeDetail2 = luckyDrawMagicPrizeDetails.get(position)) == null || (partyGuests = luckyDrawMagicPrizeDetail2.getPartyGuests()) == null || (facilityFuzzyFindWithId = getFacilityDAO().fuzzyFindWithId(facility)) == null) {
            return;
        }
        List<PartyGuest> list = partyGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PartyGuest) it.next()).getEntitlementId());
        }
        this.navigator.navigateTo((NavigationEntry) getNavigationEntriesProvider().getSmedToMyPlanDetailNavigationEntry(facilityFuzzyFindWithId.getId(), arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        LuckyDrawResultResponse luckyDrawResultResponse = this.luckyDrawResultResponse;
        if (luckyDrawResultResponse != null && this.isFirstLoad) {
            this.isFirstLoad = false;
            Intrinsics.checkNotNull(luckyDrawResultResponse);
            parseLuckyDrawResult(luckyDrawResultResponse);
            return;
        }
        Utils utils = Utils.INSTANCE;
        if (utils.isNetworkConnected(this) && !this.isShareDialogShow) {
            fetchResult();
        } else {
            if (utils.isNetworkConnected(this)) {
                return;
            }
            showNetworkErrorBanner();
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public final void setHarmonyManager(HarmonyManager harmonyManager) {
        Intrinsics.checkNotNullParameter(harmonyManager, "<set-?>");
        this.harmonyManager = harmonyManager;
    }

    public final void setNavigationEntriesProvider(HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(harmonyNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }
}
