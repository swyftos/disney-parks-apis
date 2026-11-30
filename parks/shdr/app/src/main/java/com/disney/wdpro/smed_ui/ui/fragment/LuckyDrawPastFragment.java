package com.disney.wdpro.smed_ui.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.adapter.PastPrizeHistoryAdapter;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawHistoryData;
import com.disney.wdpro.smed_ui.service.model.PastHistoryData;
import com.disney.wdpro.smed_ui.service.model.PrizeAndPartyData;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010-\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J&\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u000207H\u0002J\b\u0010>\u001a\u00020'H\u0016J\b\u0010?\u001a\u00020'H\u0002J\b\u0010@\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020'H\u0002J\u0006\u0010B\u001a\u00020'J\u0010\u0010C\u001a\u00020'2\u0006\u0010D\u001a\u00020EH\u0007J\u0018\u0010F\u001a\u00020'2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0002R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "pastPrizes", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "Lkotlin/collections/ArrayList;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "harmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "getHarmonyManager", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "setHarmonyManager", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "luckDrawPastListener", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment$PastFragmentListener;", "needFresh", "", "getAnalyticsPageName", "", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "content_view", "Landroid/widget/FrameLayout;", "past_root_view", "Landroid/widget/ImageView;", "lucky_past_recycle_view", "Landroidx/recyclerview/widget/RecyclerView;", "empty_view", "Landroidx/appcompat/widget/LinearLayoutCompat;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initPageView", "root", "onResume", "setBackGroundPic", "setData", "setEmptyView", "fetchHistoryData", "getLuckyDrawHistory", "event", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager$LuckyDrawHistoryEvent;", "initData", "pastPartList", "", "Lcom/disney/wdpro/smed_ui/service/model/PastHistoryData;", "PastFragmentListener", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyDrawPastFragment extends BaseFragment {

    @Inject
    public ACPUtils acpUtils;
    private FrameLayout content_view;
    private LinearLayoutCompat empty_view;

    @Inject
    public FacilityDAO facilityDAO;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;

    @Inject
    public HarmonyManager harmonyManager;
    private PastFragmentListener luckDrawPastListener;
    private RecyclerView lucky_past_recycle_view;
    private ImageView past_root_view;
    private ArrayList<PrizeAndPartyData> pastPrizes = new ArrayList<>();
    private boolean needFresh = true;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment$PastFragmentListener;", "", "navigateToPastDetailPage", "", "partyData", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "showDialog", "dismissDialog", "showErrorBanner", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface PastFragmentListener {
        void dismissDialog();

        void navigateToPastDetailPage(PrizeAndPartyData partyData);

        void showDialog();

        void showErrorBanner();
    }

    private final void initData(List<PastHistoryData> pastPartList) {
        List<PastHistoryData> list = pastPartList;
        if (list == null || list.isEmpty()) {
            setEmptyView();
            return;
        }
        if (!this.pastPrizes.isEmpty()) {
            this.pastPrizes.clear();
        }
        Iterator<T> it = pastPartList.iterator();
        while (it.hasNext()) {
            int i = 0;
            for (Object obj : ((PastHistoryData) it.next()).getParties()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PrizeAndPartyData prizeAndPartyData = (PrizeAndPartyData) obj;
                prizeAndPartyData.setTitle(i == 0);
                this.pastPrizes.add(prizeAndPartyData);
                i = i2;
            }
        }
        setData();
    }

    private final void initPageView(View root) {
        this.content_view = (FrameLayout) root.findViewById(R.id.content_view);
        this.past_root_view = (ImageView) root.findViewById(R.id.past_root_view);
        this.lucky_past_recycle_view = (RecyclerView) root.findViewById(R.id.lucky_past_recycle_view);
        this.empty_view = (LinearLayoutCompat) root.findViewById(R.id.empty_view);
    }

    private final void setBackGroundPic() throws IOException {
        HarmonyResource.ResourceModel harmonyResFromDisk = getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.HISTORY_BACKGROUND_IMAGE.getKeyName());
        Utils utils = Utils.INSTANCE;
        Context context = getContext();
        ImageView imageView = null;
        String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
        ImageView imageView2 = this.past_root_view;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("past_root_view");
        } else {
            imageView = imageView2;
        }
        utils.loadLocalImage(context, localPath, imageView, R.drawable.history_page_bg);
    }

    private final void setData() {
        PastFragmentListener pastFragmentListener;
        PastFragmentListener pastFragmentListener2 = null;
        if (this.pastPrizes.isEmpty()) {
            setEmptyView();
        } else {
            FrameLayout frameLayout = this.content_view;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content_view");
                frameLayout = null;
            }
            frameLayout.setVisibility(0);
            LinearLayoutCompat linearLayoutCompat = this.empty_view;
            if (linearLayoutCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("empty_view");
                linearLayoutCompat = null;
            }
            linearLayoutCompat.setVisibility(8);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            int i = R.layout.item_lucky_history_past;
            ArrayList<PrizeAndPartyData> arrayList = this.pastPrizes;
            PastFragmentListener pastFragmentListener3 = this.luckDrawPastListener;
            if (pastFragmentListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
                pastFragmentListener = null;
            } else {
                pastFragmentListener = pastFragmentListener3;
            }
            PastPrizeHistoryAdapter pastPrizeHistoryAdapter = new PastPrizeHistoryAdapter(contextRequireContext, i, arrayList, pastFragmentListener, getFacilityDAO(), getAcpUtils());
            RecyclerView recyclerView = this.lucky_past_recycle_view;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_past_recycle_view");
                recyclerView = null;
            }
            recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
            RecyclerView recyclerView2 = this.lucky_past_recycle_view;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lucky_past_recycle_view");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(pastPrizeHistoryAdapter);
            pastPrizeHistoryAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LuckyDrawPastFragment.setData$lambda$1(this.f$0, ((Integer) obj).intValue());
                }
            });
            pastPrizeHistoryAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LuckyDrawPastFragment.setData$lambda$2(((Integer) obj).intValue()));
                }
            });
        }
        PastFragmentListener pastFragmentListener4 = this.luckDrawPastListener;
        if (pastFragmentListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
        } else {
            pastFragmentListener2 = pastFragmentListener4;
        }
        pastFragmentListener2.dismissDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setData$lambda$1(LuckyDrawPastFragment luckyDrawPastFragment, int i) {
        if (Utils.INSTANCE.isEffectiveClick() && !luckyDrawPastFragment.pastPrizes.isEmpty()) {
            luckyDrawPastFragment.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_HISTORY, HarmonyAnalyticsValue.CTA_PAST_DRAW_DETAIL);
            PastFragmentListener pastFragmentListener = luckyDrawPastFragment.luckDrawPastListener;
            if (pastFragmentListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
                pastFragmentListener = null;
            }
            PrizeAndPartyData prizeAndPartyData = luckyDrawPastFragment.pastPrizes.get(i);
            Intrinsics.checkNotNullExpressionValue(prizeAndPartyData, "get(...)");
            pastFragmentListener.navigateToPastDetailPage(prizeAndPartyData);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setData$lambda$2(int i) {
        return true;
    }

    private final void setEmptyView() {
        PastFragmentListener pastFragmentListener = this.luckDrawPastListener;
        LinearLayoutCompat linearLayoutCompat = null;
        if (pastFragmentListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
            pastFragmentListener = null;
        }
        pastFragmentListener.dismissDialog();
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
    }

    public final void fetchHistoryData() {
        PastFragmentListener pastFragmentListener = this.luckDrawPastListener;
        if (pastFragmentListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
            pastFragmentListener = null;
        }
        pastFragmentListener.showDialog();
        getHarmonyManager().getLuckyDrawHistory(this.authenticationManager.getUserSwid());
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

    public final HarmonyManager getHarmonyManager() {
        HarmonyManager harmonyManager = this.harmonyManager;
        if (harmonyManager != null) {
            return harmonyManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyManager");
        return null;
    }

    @Subscribe
    public final void getLuckyDrawHistory(HarmonyManager.LuckyDrawHistoryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.needFresh = false;
        PastFragmentListener pastFragmentListener = null;
        if (event.isSuccess() && event.getPayload() != null) {
            LuckyDrawHistoryData data = event.getPayload().getData();
            initData(data != null ? data.getPast() : null);
            return;
        }
        PastFragmentListener pastFragmentListener2 = this.luckDrawPastListener;
        if (pastFragmentListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
            pastFragmentListener2 = null;
        }
        pastFragmentListener2.dismissDialog();
        PastFragmentListener pastFragmentListener3 = this.luckDrawPastListener;
        if (pastFragmentListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckDrawPastListener");
        } else {
            pastFragmentListener = pastFragmentListener3;
        }
        pastFragmentListener.showErrorBanner();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws IOException {
        super.onActivityCreated(savedInstanceState);
        setBackGroundPic();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(requireContext());
        if (getActivity() instanceof LuckyDrawHistoryActivity) {
            try {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity");
                this.luckDrawPastListener = (LuckyDrawHistoryActivity) activity;
            } catch (ClassCastException unused) {
                throw new ClassCastException(getActivity() + " must implement onActionClickListener.");
            }
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_lucky_draw_past, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initPageView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.needFresh) {
            fetchHistoryData();
        }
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
}
