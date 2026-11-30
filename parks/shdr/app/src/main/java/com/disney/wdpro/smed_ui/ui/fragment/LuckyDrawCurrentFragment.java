package com.disney.wdpro.smed_ui.ui.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.adapter.CurrentPrizeHistoryAdapter;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.model.CurrentPrize;
import com.disney.wdpro.smed_ui.service.model.PartyGuest;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity;
import com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.OnActionClickListener;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.acp.model.HarmonyResultPage;
import com.disney.wdpro.support.acp.model.HarmonyShare;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u00106\u001a\u00020\"H\u0016J\u0012\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J&\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0010\u0010B\u001a\u0002082\u0006\u0010C\u001a\u00020=H\u0002J\u0010\u0010D\u001a\u0002082\u0006\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u000208H\u0002J\u001e\u0010H\u001a\u0002082\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bJ\b\u0010I\u001a\u000208H\u0002J\b\u0010J\u001a\u000208H\u0002J\b\u0010K\u001a\u000208H\u0002J\u0010\u0010L\u001a\u0002082\u0006\u0010M\u001a\u00020NH\u0002J\u001c\u0010O\u001a\u0002082\b\u0010P\u001a\u0004\u0018\u00010\"2\b\u0010Q\u001a\u0004\u0018\u00010\"H\u0016J\u001e\u0010R\u001a\u00020S2\u0006\u0010M\u001a\u00020N2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070UH\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawCurrentFragment;", "Lcom/disney/wdpro/smed_ui/adapter/CurrentPrizeHistoryAdapter$CurrentPrizeHistoryAdapterListener;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "currentPrizes", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/smed_ui/service/model/CurrentPrize;", "Lkotlin/collections/ArrayList;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "resultSharingDialog", "Lcom/disney/wdpro/smed_ui/ui/dialog/LuckyResultSharingDialog;", "getResultSharingDialog", "()Lcom/disney/wdpro/smed_ui/ui/dialog/LuckyResultSharingDialog;", "setResultSharingDialog", "(Lcom/disney/wdpro/smed_ui/ui/dialog/LuckyResultSharingDialog;)V", "ticketName", "", "endTime", "timeBasedReasonCodesList", "", "magicPassOnActionClickListener", "Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "currentFragmentListener", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawCurrentFragment$CurrentFragmentListener;", "content_view", "Landroid/widget/FrameLayout;", "history_root_view", "Landroid/widget/ImageView;", "lucky_history_recycle_view", "Landroidx/recyclerview/widget/RecyclerView;", "share_linear_layout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "sharing_title_text", "Landroid/widget/TextView;", "empty_view", "empty_retry", "getAnalyticsPageName", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initPageView", "root", "onAttach", "context", "Landroid/content/Context;", "setBackGroundPic", "setData", "setShareTitle", "setOnClickListener", "showNetworkErrorBanner", "cardJump", "it", "", "navigateToWallPaperActivity", "downloadUrl", "recordDate", "isClickable", "", "sourceData", "", "CurrentFragmentListener", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyDrawCurrentFragment extends BaseFragment implements CurrentPrizeHistoryAdapter.CurrentPrizeHistoryAdapterListener {

    @Inject
    public ACPUtils acpUtils;
    private FrameLayout content_view;
    private CurrentFragmentListener currentFragmentListener;
    private TextView empty_retry;
    private LinearLayoutCompat empty_view;

    @Inject
    public FacilityDAO facilityDAO;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;
    private ImageView history_root_view;
    private RecyclerView lucky_history_recycle_view;
    private OnActionClickListener magicPassOnActionClickListener;
    public LuckyResultSharingDialog resultSharingDialog;
    private LinearLayoutCompat share_linear_layout;
    private TextView sharing_title_text;
    private ArrayList<CurrentPrize> currentPrizes = new ArrayList<>();
    private String ticketName = "";
    private String endTime = "";
    private List<String> timeBasedReasonCodesList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawCurrentFragment$CurrentFragmentListener;", "", "onDialogShownState", "", "isShow", "", "navigateToWallPaperActivity", "downloadUrl", "", "recordDate", "navigateToSHDRPremiumLandingActivity", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface CurrentFragmentListener {
        void navigateToSHDRPremiumLandingActivity();

        void navigateToWallPaperActivity(String downloadUrl, String recordDate);

        void onDialogShownState(boolean isShow);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment$setOnClickListener$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/disney/wdpro/smed_ui/ui/fragment/LuckyDrawCurrentFragment$setOnClickListener$1", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "onDebouncedClick", "", "v", "Landroid/view/View;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 extends DebouncedOnClickListener {
        AnonymousClass1() {
            super(1500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDebouncedClick$lambda$0(LuckyDrawCurrentFragment luckyDrawCurrentFragment, DialogInterface dialogInterface) {
            CurrentFragmentListener currentFragmentListener = luckyDrawCurrentFragment.currentFragmentListener;
            if (currentFragmentListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragmentListener");
                currentFragmentListener = null;
            }
            currentFragmentListener.onDialogShownState(false);
        }

        @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
        public void onDebouncedClick(View v) {
            LuckyDrawCurrentFragment.this.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_HISTORY, HarmonyAnalyticsValue.CTA_SHARE_SMED);
            HarmonyResource.ResourceModel harmonyResFromDisk = LuckyDrawCurrentFragment.this.getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.SHARE_IMAGE.getKeyName());
            HarmonyShare harmonyShare = LuckyDrawCurrentFragment.this.getAcpUtils().getHarmonyShare();
            LuckyDrawCurrentFragment luckyDrawCurrentFragment = LuckyDrawCurrentFragment.this;
            Context contextRequireContext = LuckyDrawCurrentFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            CurrentFragmentListener currentFragmentListener = null;
            String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
            Intrinsics.checkNotNull(harmonyShare);
            luckyDrawCurrentFragment.setResultSharingDialog(new LuckyResultSharingDialog(contextRequireContext, localPath, harmonyShare, LuckyDrawCurrentFragment.this.getHarmonyAnalyticsHelper()));
            LuckyResultSharingDialog resultSharingDialog = LuckyDrawCurrentFragment.this.getResultSharingDialog();
            if (resultSharingDialog != null) {
                resultSharingDialog.show();
            }
            CurrentFragmentListener currentFragmentListener2 = LuckyDrawCurrentFragment.this.currentFragmentListener;
            if (currentFragmentListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragmentListener");
            } else {
                currentFragmentListener = currentFragmentListener2;
            }
            currentFragmentListener.onDialogShownState(true);
            LuckyResultSharingDialog resultSharingDialog2 = LuckyDrawCurrentFragment.this.getResultSharingDialog();
            final LuckyDrawCurrentFragment luckyDrawCurrentFragment2 = LuckyDrawCurrentFragment.this;
            resultSharingDialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment$setOnClickListener$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LuckyDrawCurrentFragment.AnonymousClass1.onDebouncedClick$lambda$0(luckyDrawCurrentFragment2, dialogInterface);
                }
            });
        }
    }

    private final void cardJump(int it) {
        CurrentPrize currentPrize = this.currentPrizes.get(it);
        OnActionClickListener onActionClickListener = null;
        if (!StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_SINGLE, currentPrize != null ? currentPrize.getPrizeCode() : null, true)) {
            CurrentPrize currentPrize2 = this.currentPrizes.get(it);
            if (!StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_BUNDLE, currentPrize2 != null ? currentPrize2.getPrizeCode() : null, true)) {
                CurrentPrize currentPrize3 = this.currentPrizes.get(it);
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, currentPrize3 != null ? currentPrize3.getPrizeCategory() : null, true)) {
                    CurrentPrize currentPrize4 = this.currentPrizes.get(it);
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, currentPrize4 != null ? currentPrize4.getPrizeType() : null, true)) {
                        CurrentFragmentListener currentFragmentListener = this.currentFragmentListener;
                        if (currentFragmentListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentListener");
                            currentFragmentListener = null;
                        }
                        CurrentPrize currentPrize5 = this.currentPrizes.get(it);
                        String downloadUrl = currentPrize5 != null ? currentPrize5.getDownloadUrl() : null;
                        CurrentPrize currentPrize6 = this.currentPrizes.get(it);
                        currentFragmentListener.navigateToWallPaperActivity(downloadUrl, currentPrize6 != null ? currentPrize6.getRecordDate() : null);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (isClickable(it, this.currentPrizes)) {
            OnActionClickListener onActionClickListener2 = this.magicPassOnActionClickListener;
            if (onActionClickListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("magicPassOnActionClickListener");
            } else {
                onActionClickListener = onActionClickListener2;
            }
            onActionClickListener.onRedeemClick(it);
        }
    }

    private final void initPageView(View root) {
        this.content_view = (FrameLayout) root.findViewById(R.id.content_view);
        this.history_root_view = (ImageView) root.findViewById(R.id.history_root_view);
        this.lucky_history_recycle_view = (RecyclerView) root.findViewById(R.id.lucky_history_recycle_view);
        this.share_linear_layout = (LinearLayoutCompat) root.findViewById(R.id.share_linear_layout);
        this.sharing_title_text = (TextView) root.findViewById(R.id.sharing_title_text);
        this.empty_view = (LinearLayoutCompat) root.findViewById(R.id.empty_view);
        this.empty_retry = (TextView) root.findViewById(R.id.empty_retry);
    }

    private final boolean isClickable(int it, List<CurrentPrize> sourceData) {
        List<PartyGuest> partyGuests;
        if (sourceData.get(it).getPartyGuests().size() <= 1) {
            return Utils.INSTANCE.isCanClick(sourceData.get(it).getPartyGuests().get(0).getStatus(), sourceData.get(it).getPartyGuests().get(0).getCanRedeem());
        }
        String status = sourceData.get(it).getPartyGuests().get(0).getStatus();
        boolean canRedeem = sourceData.get(it).getPartyGuests().get(0).getCanRedeem();
        CurrentPrize currentPrize = sourceData.get(it);
        if (currentPrize != null && (partyGuests = currentPrize.getPartyGuests()) != null) {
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setBackGroundPic() throws IOException {
        HarmonyResource.ResourceModel harmonyResFromDisk = getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.HISTORY_BACKGROUND_IMAGE.getKeyName());
        Utils utils = Utils.INSTANCE;
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        ImageView imageView = null;
        String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
        ImageView imageView2 = this.history_root_view;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("history_root_view");
        } else {
            imageView = imageView2;
        }
        utils.loadLocalImage(activity, localPath, imageView, R.drawable.history_page_bg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setData$lambda$1(LuckyDrawCurrentFragment luckyDrawCurrentFragment, int i) {
        if (Utils.INSTANCE.isEffectiveClick()) {
            luckyDrawCurrentFragment.cardJump(i);
            luckyDrawCurrentFragment.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_HISTORY, HarmonyAnalyticsValue.CTA_TODAY_DRAW_DETAIL);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setData$lambda$2(int i) {
        return true;
    }

    private final void setOnClickListener() {
        LinearLayoutCompat linearLayoutCompat = this.share_linear_layout;
        TextView textView = null;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("share_linear_layout");
            linearLayoutCompat = null;
        }
        linearLayoutCompat.setOnClickListener(new AnonymousClass1());
        TextView textView2 = this.empty_retry;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("empty_retry");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyDrawCurrentFragment.setOnClickListener$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$3(LuckyDrawCurrentFragment luckyDrawCurrentFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Utils utils = Utils.INSTANCE;
        ComponentActivity activity = luckyDrawCurrentFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        if (utils.isNetworkConnected(activity)) {
            CurrentFragmentListener currentFragmentListener = luckyDrawCurrentFragment.currentFragmentListener;
            if (currentFragmentListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragmentListener");
                currentFragmentListener = null;
            }
            currentFragmentListener.navigateToSHDRPremiumLandingActivity();
        } else {
            luckyDrawCurrentFragment.showNetworkErrorBanner();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setShareTitle() {
        Utils utils = Utils.INSTANCE;
        TextView textView = this.sharing_title_text;
        LinearLayoutCompat linearLayoutCompat = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharing_title_text");
            textView = null;
        }
        LinearLayoutCompat linearLayoutCompat2 = this.share_linear_layout;
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("share_linear_layout");
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        utils.setShareTitle(textView, linearLayoutCompat, getAcpUtils().getHarmonyShare());
    }

    private final void showNetworkErrorBanner() {
        MulanBanner.from(getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), "", getActivity()).show();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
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

    public final LuckyResultSharingDialog getResultSharingDialog() {
        LuckyResultSharingDialog luckyResultSharingDialog = this.resultSharingDialog;
        if (luckyResultSharingDialog != null) {
            return luckyResultSharingDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resultSharingDialog");
        return null;
    }

    @Override // com.disney.wdpro.smed_ui.adapter.CurrentPrizeHistoryAdapter.CurrentPrizeHistoryAdapterListener
    public void navigateToWallPaperActivity(String downloadUrl, String recordDate) {
        CurrentFragmentListener currentFragmentListener = this.currentFragmentListener;
        if (currentFragmentListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentListener");
            currentFragmentListener = null;
        }
        currentFragmentListener.navigateToWallPaperActivity(downloadUrl, recordDate);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws IOException {
        super.onActivityCreated(savedInstanceState);
        setBackGroundPic();
        setShareTitle();
        setOnClickListener();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(requireContext());
        if (getActivity() instanceof LuckyDrawHistoryActivity) {
            try {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity");
                this.magicPassOnActionClickListener = (LuckyDrawHistoryActivity) activity;
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity");
                this.currentFragmentListener = (LuckyDrawHistoryActivity) activity2;
            } catch (ClassCastException unused) {
                throw new ClassCastException(getActivity() + " must implement onActionClickListener.");
            }
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        HarmonyResultPage harmonyHarmonyResultPage;
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        List<String> reasonCodesShowTimeSlot = null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        ACPUtils acpUtils = getAcpUtils();
        if (acpUtils != null && (harmonyHarmonyResultPage = acpUtils.getHarmonyHarmonyResultPage()) != null) {
            reasonCodesShowTimeSlot = harmonyHarmonyResultPage.getReasonCodesShowTimeSlot();
        }
        this.timeBasedReasonCodesList = reasonCodesShowTimeSlot;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_lucky_draw_current, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initPageView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setData(ArrayList<CurrentPrize> currentPrizes) {
        Intrinsics.checkNotNullParameter(currentPrizes, "currentPrizes");
        LinearLayoutCompat linearLayoutCompat = null;
        RecyclerView recyclerView = null;
        if (currentPrizes.isEmpty()) {
            FrameLayout frameLayout = this.content_view;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content_view");
                frameLayout = null;
            }
            frameLayout.setVisibility(8);
            LinearLayoutCompat linearLayoutCompat2 = this.empty_view;
            if (linearLayoutCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("empty_view");
            } else {
                linearLayoutCompat = linearLayoutCompat2;
            }
            linearLayoutCompat.setVisibility(0);
        } else {
            FrameLayout frameLayout2 = this.content_view;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content_view");
                frameLayout2 = null;
            }
            frameLayout2.setVisibility(0);
            LinearLayoutCompat linearLayoutCompat3 = this.empty_view;
            if (linearLayoutCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("empty_view");
                linearLayoutCompat3 = null;
            }
            linearLayoutCompat3.setVisibility(8);
            ComponentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            int i = R.layout.item_lucky_history_current;
            FacilityDAO facilityDAO = getFacilityDAO();
            List<String> list = this.timeBasedReasonCodesList;
            OnActionClickListener onActionClickListener = this.magicPassOnActionClickListener;
            if (onActionClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("magicPassOnActionClickListener");
                onActionClickListener = null;
            }
            CurrentPrizeHistoryAdapter currentPrizeHistoryAdapter = new CurrentPrizeHistoryAdapter(activity, i, currentPrizes, facilityDAO, list, this, onActionClickListener, getAcpUtils());
            RecyclerView recyclerView2 = this.lucky_history_recycle_view;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_history_recycle_view");
                recyclerView2 = null;
            }
            recyclerView2.setHasFixedSize(true);
            RecyclerView recyclerView3 = this.lucky_history_recycle_view;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_history_recycle_view");
                recyclerView3 = null;
            }
            recyclerView3.setNestedScrollingEnabled(false);
            RecyclerView recyclerView4 = this.lucky_history_recycle_view;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_history_recycle_view");
                recyclerView4 = null;
            }
            ComponentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.content.Context");
            recyclerView4.setLayoutManager(new LinearLayoutManager(activity2));
            RecyclerView recyclerView5 = this.lucky_history_recycle_view;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_history_recycle_view");
            } else {
                recyclerView = recyclerView5;
            }
            recyclerView.setAdapter(currentPrizeHistoryAdapter);
            currentPrizeHistoryAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LuckyDrawCurrentFragment.setData$lambda$1(this.f$0, ((Integer) obj).intValue());
                }
            });
            currentPrizeHistoryAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LuckyDrawCurrentFragment.setData$lambda$2(((Integer) obj).intValue()));
                }
            });
        }
        this.currentPrizes = currentPrizes;
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public final void setResultSharingDialog(LuckyResultSharingDialog luckyResultSharingDialog) {
        Intrinsics.checkNotNullParameter(luckyResultSharingDialog, "<set-?>");
        this.resultSharingDialog = luckyResultSharingDialog;
    }
}
