package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.adapter.GeneralPastAdapter;
import com.disney.wdpro.smed_ui.adapter.MagicPastAdapter;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawMagicPrizeDetail;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.service.model.PartyMemberBean;
import com.disney.wdpro.smed_ui.service.model.PrizeAndPartyData;
import com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.acp.model.HarmonyResultPage;
import com.disney.wdpro.support.acp.model.HarmonyShare;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.IOException;
import java.io.Serializable;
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
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020-H\u0014J\b\u00101\u001a\u00020-H\u0002J\b\u00102\u001a\u00020-H\u0002J\b\u00103\u001a\u00020-H\u0002J\u0010\u00104\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u00105\u001a\u00020-H\u0002J\b\u00106\u001a\u00020-H\u0002J\b\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020-H\u0016J\b\u0010:\u001a\u00020-H\u0016J\u001c\u0010;\u001a\u00020-2\b\u0010<\u001a\u0004\u0018\u00010!2\b\u0010=\u001a\u0004\u0018\u00010!H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawPastDetailActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/smed_ui/adapter/GeneralPastAdapter$GeneralPastAdapterListener;", "<init>", "()V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "partyData", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "getPartyData", "()Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "setPartyData", "(Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;)V", "resultSharingDialog", "Lcom/disney/wdpro/smed_ui/ui/dialog/LuckyResultSharingDialog;", "timeBasedReasonCodesList", "", "", "titleBackImageView", "Landroid/widget/ImageView;", "titleCenterTextView", "Landroid/widget/TextView;", "pastRootView", "luckyPastDetailRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "shareLinearLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "sharingTitleText", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "setShareTitle", "setOnClickListener", "setBackGroundPic", "setData", "setGeneralTicketName", "setMagicalTicketName", "isMagicPass", "", "onBackPressed", "finish", "navigateToWallPaperActivity", "downloadUrl", "recordDate", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyDrawPastDetailActivity extends BaseActivity implements GeneralPastAdapter.GeneralPastAdapterListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public FacilityDAO facilityDAO;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;
    private RecyclerView luckyPastDetailRecycleView;
    public PrizeAndPartyData partyData;
    private ImageView pastRootView;
    private LuckyResultSharingDialog resultSharingDialog;
    private LinearLayoutCompat shareLinearLayout;
    private TextView sharingTitleText;
    private List<String> timeBasedReasonCodesList = CollectionsKt.emptyList();
    private ImageView titleBackImageView;
    private TextView titleCenterTextView;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawPastDetailActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "partyData", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, PrizeAndPartyData partyData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(partyData, "partyData");
            Intent intentPutExtra = new Intent(context, (Class<?>) LuckyDrawPastDetailActivity.class).putExtra(HarmonyConstantsKt.PASTDETAILDATA, partyData);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }

    private final boolean isMagicPass() {
        PrizeAndPartyData partyData = getPartyData();
        return StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_SINGLE, partyData != null ? partyData.getPrizeCode() : null, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBackGroundPic() throws IOException {
        HarmonyResource.ResourceModel harmonyResFromDisk = getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.HISTORY_BACKGROUND_IMAGE.getKeyName());
        Utils utils = Utils.INSTANCE;
        ImageView imageView = null;
        String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
        ImageView imageView2 = this.pastRootView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pastRootView");
        } else {
            imageView = imageView2;
        }
        utils.loadLocalImage(this, localPath, imageView, R.drawable.result_bg_image);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setData(PrizeAndPartyData partyData) {
        RecyclerView recyclerView = null;
        if (!StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_GENERAL, partyData.getPrizeCode(), true)) {
            setMagicalTicketName();
            MagicPastAdapter magicPastAdapter = new MagicPastAdapter(this, R.layout.item_lucky_draw_past_magic, partyData.getPrizeResults().get(0).getLuckyDrawMagicPrizeDetails(), this.timeBasedReasonCodesList, getFacilityDAO());
            RecyclerView recyclerView2 = this.luckyPastDetailRecycleView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
                recyclerView2 = null;
            }
            recyclerView2.setHasFixedSize(true);
            RecyclerView recyclerView3 = this.luckyPastDetailRecycleView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
                recyclerView3 = null;
            }
            recyclerView3.setNestedScrollingEnabled(false);
            RecyclerView recyclerView4 = this.luckyPastDetailRecycleView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
                recyclerView4 = null;
            }
            recyclerView4.setLayoutManager(new LinearLayoutManager(this));
            RecyclerView recyclerView5 = this.luckyPastDetailRecycleView;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
            } else {
                recyclerView = recyclerView5;
            }
            recyclerView.setAdapter(magicPastAdapter);
            magicPastAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LuckyDrawPastDetailActivity.setData$lambda$3(((Integer) obj).intValue());
                }
            });
            magicPastAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LuckyDrawPastDetailActivity.setData$lambda$4(((Integer) obj).intValue()));
                }
            });
            return;
        }
        setGeneralTicketName();
        final List<LuckyDrawPrizeBean> prizeResults = partyData.getPrizeResults();
        int i = R.layout.item_lucky_draw_past_detail;
        Navigator navigator = this.navigator;
        Intrinsics.checkNotNullExpressionValue(navigator, "navigator");
        GeneralPastAdapter generalPastAdapter = new GeneralPastAdapter(this, this, i, prizeResults, navigator, getAcpUtils());
        RecyclerView recyclerView6 = this.luckyPastDetailRecycleView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
            recyclerView6 = null;
        }
        recyclerView6.setHasFixedSize(true);
        RecyclerView recyclerView7 = this.luckyPastDetailRecycleView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
            recyclerView7 = null;
        }
        recyclerView7.setNestedScrollingEnabled(false);
        RecyclerView recyclerView8 = this.luckyPastDetailRecycleView;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
            recyclerView8 = null;
        }
        recyclerView8.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView9 = this.luckyPastDetailRecycleView;
        if (recyclerView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyPastDetailRecycleView");
        } else {
            recyclerView = recyclerView9;
        }
        recyclerView.setAdapter(generalPastAdapter);
        generalPastAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LuckyDrawPastDetailActivity.setData$lambda$1(prizeResults, this, ((Integer) obj).intValue());
            }
        });
        generalPastAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LuckyDrawPastDetailActivity.setData$lambda$2(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    public static final Unit setData$lambda$1(List list, LuckyDrawPastDetailActivity luckyDrawPastDetailActivity, int i) {
        LuckyDrawPrizeBean luckyDrawPrizeBean;
        String status;
        LuckyDrawPrizeBean luckyDrawPrizeBean2;
        String prizeCategory;
        LuckyDrawPrizeBean luckyDrawPrizeBean3;
        String prizeType;
        LuckyDrawPrizeBean luckyDrawPrizeBean4;
        String downloadUrl;
        if (Utils.INSTANCE.isEffectiveClick()) {
            LuckyDrawPrizeBean luckyDrawPrizeBean5 = (LuckyDrawPrizeBean) list.get(i);
            if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, luckyDrawPrizeBean5 != null ? luckyDrawPrizeBean5.getPrizeCategory() : null, true)) {
                LuckyDrawPrizeBean luckyDrawPrizeBean6 = (LuckyDrawPrizeBean) list.get(i);
                if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, luckyDrawPrizeBean6 != null ? luckyDrawPrizeBean6.getPrizeType() : null, true)) {
                    luckyDrawPrizeBean2 = (LuckyDrawPrizeBean) list.get(i);
                    if (luckyDrawPrizeBean2 != null) {
                        prizeCategory = luckyDrawPrizeBean2.getPrizeCategory();
                    } else {
                        prizeCategory = null;
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, prizeCategory, true)) {
                        luckyDrawPrizeBean3 = (LuckyDrawPrizeBean) list.get(i);
                        if (luckyDrawPrizeBean3 != null) {
                            prizeType = luckyDrawPrizeBean3.getPrizeType();
                        } else {
                            prizeType = null;
                        }
                        if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, prizeType, true)) {
                            luckyDrawPrizeBean4 = (LuckyDrawPrizeBean) list.get(i);
                            if (luckyDrawPrizeBean4 != null) {
                                downloadUrl = luckyDrawPrizeBean4.getDownloadUrl();
                            } else {
                                downloadUrl = null;
                            }
                            LuckyDrawPrizeBean luckyDrawPrizeBean7 = (LuckyDrawPrizeBean) list.get(i);
                            luckyDrawPastDetailActivity.navigateToWallPaperActivity(downloadUrl, luckyDrawPrizeBean7 != null ? luckyDrawPrizeBean7.getRecordDate() : null);
                        }
                    }
                } else {
                    luckyDrawPrizeBean = (LuckyDrawPrizeBean) list.get(i);
                    if (luckyDrawPrizeBean != null) {
                        status = luckyDrawPrizeBean.getStatus();
                    } else {
                        status = null;
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true)) {
                        luckyDrawPrizeBean2 = (LuckyDrawPrizeBean) list.get(i);
                        if (luckyDrawPrizeBean2 != null) {
                            prizeCategory = luckyDrawPrizeBean2.getPrizeCategory();
                        } else {
                            prizeCategory = null;
                        }
                        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, prizeCategory, true)) {
                            luckyDrawPrizeBean3 = (LuckyDrawPrizeBean) list.get(i);
                            if (luckyDrawPrizeBean3 != null) {
                                prizeType = luckyDrawPrizeBean3.getPrizeType();
                            } else {
                                prizeType = null;
                            }
                            if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, prizeType, true)) {
                                luckyDrawPrizeBean4 = (LuckyDrawPrizeBean) list.get(i);
                                if (luckyDrawPrizeBean4 != null) {
                                    downloadUrl = luckyDrawPrizeBean4.getDownloadUrl();
                                } else {
                                    downloadUrl = null;
                                }
                                LuckyDrawPrizeBean luckyDrawPrizeBean8 = (LuckyDrawPrizeBean) list.get(i);
                                luckyDrawPastDetailActivity.navigateToWallPaperActivity(downloadUrl, luckyDrawPrizeBean8 != null ? luckyDrawPrizeBean8.getRecordDate() : null);
                            }
                        }
                    }
                }
            } else {
                luckyDrawPrizeBean = (LuckyDrawPrizeBean) list.get(i);
                if (luckyDrawPrizeBean != null) {
                    status = luckyDrawPrizeBean.getStatus();
                } else {
                    status = null;
                }
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true)) {
                    luckyDrawPrizeBean2 = (LuckyDrawPrizeBean) list.get(i);
                    if (luckyDrawPrizeBean2 != null) {
                        prizeCategory = luckyDrawPrizeBean2.getPrizeCategory();
                    } else {
                        prizeCategory = null;
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, prizeCategory, true)) {
                        luckyDrawPrizeBean3 = (LuckyDrawPrizeBean) list.get(i);
                        if (luckyDrawPrizeBean3 != null) {
                            prizeType = luckyDrawPrizeBean3.getPrizeType();
                        } else {
                            prizeType = null;
                        }
                        if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, prizeType, true)) {
                            luckyDrawPrizeBean4 = (LuckyDrawPrizeBean) list.get(i);
                            if (luckyDrawPrizeBean4 != null) {
                                downloadUrl = luckyDrawPrizeBean4.getDownloadUrl();
                            } else {
                                downloadUrl = null;
                            }
                            LuckyDrawPrizeBean luckyDrawPrizeBean9 = (LuckyDrawPrizeBean) list.get(i);
                            luckyDrawPastDetailActivity.navigateToWallPaperActivity(downloadUrl, luckyDrawPrizeBean9 != null ? luckyDrawPrizeBean9.getRecordDate() : null);
                        }
                    }
                }
            }
        } else {
            luckyDrawPrizeBean = (LuckyDrawPrizeBean) list.get(i);
            if (luckyDrawPrizeBean != null) {
                status = luckyDrawPrizeBean.getStatus();
            } else {
                status = null;
            }
            if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true)) {
                luckyDrawPrizeBean2 = (LuckyDrawPrizeBean) list.get(i);
                if (luckyDrawPrizeBean2 != null) {
                    prizeCategory = luckyDrawPrizeBean2.getPrizeCategory();
                } else {
                    prizeCategory = null;
                }
                if (StringsKt.equals(HarmonyConstantsKt.LUCKY_RESULT_GENERAL, prizeCategory, true)) {
                    luckyDrawPrizeBean3 = (LuckyDrawPrizeBean) list.get(i);
                    if (luckyDrawPrizeBean3 != null) {
                        prizeType = luckyDrawPrizeBean3.getPrizeType();
                    } else {
                        prizeType = null;
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, prizeType, true)) {
                        luckyDrawPrizeBean4 = (LuckyDrawPrizeBean) list.get(i);
                        if (luckyDrawPrizeBean4 != null) {
                            downloadUrl = luckyDrawPrizeBean4.getDownloadUrl();
                        } else {
                            downloadUrl = null;
                        }
                        LuckyDrawPrizeBean luckyDrawPrizeBean10 = (LuckyDrawPrizeBean) list.get(i);
                        luckyDrawPastDetailActivity.navigateToWallPaperActivity(downloadUrl, luckyDrawPrizeBean10 != null ? luckyDrawPrizeBean10.getRecordDate() : null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setData$lambda$2(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setData$lambda$3(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setData$lambda$4(int i) {
        return true;
    }

    private final void setGeneralTicketName() {
        Object next;
        String name;
        List<LuckyDrawPrizeBean> prizeResults = getPartyData().getPrizeResults();
        List<PartyMemberBean> partyMembers = getPartyData().getPartyMembers();
        int size = prizeResults.size();
        for (int i = 0; i < size; i++) {
            Iterator<T> it = partyMembers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(prizeResults.get(i).getVid(), ((PartyMemberBean) next).getId()));
            PartyMemberBean partyMemberBean = (PartyMemberBean) next;
            LuckyDrawPrizeBean luckyDrawPrizeBean = prizeResults.get(i);
            if (partyMemberBean == null || (name = partyMemberBean.getName()) == null) {
                name = "";
            }
            luckyDrawPrizeBean.setTicketName(name);
        }
    }

    private final void setMagicalTicketName() {
        Object next;
        String name;
        List<LuckyDrawPrizeBean> prizeResults = getPartyData().getPrizeResults();
        List<PartyMemberBean> partyMembers = getPartyData().getPartyMembers();
        int size = prizeResults.size();
        for (int i = 0; i < size; i++) {
            int size2 = prizeResults.get(i).getLuckyDrawMagicPrizeDetails().size();
            for (int i2 = 0; i2 < size2; i2++) {
                Iterator<T> it = partyMembers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(prizeResults.get(i).getLuckyDrawMagicPrizeDetails().get(i2).getPartyGuests().get(0).getGuestId(), ((PartyMemberBean) next).getId()));
                PartyMemberBean partyMemberBean = (PartyMemberBean) next;
                LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail = prizeResults.get(i).getLuckyDrawMagicPrizeDetails().get(i2);
                if (partyMemberBean == null || (name = partyMemberBean.getName()) == null) {
                    name = "";
                }
                luckyDrawMagicPrizeDetail.setTicketName(name);
            }
        }
    }

    private final void setOnClickListener() {
        ImageView imageView = this.titleBackImageView;
        LinearLayoutCompat linearLayoutCompat = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBackImageView");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyDrawPastDetailActivity.setOnClickListener$lambda$0(this.f$0, view);
            }
        });
        LinearLayoutCompat linearLayoutCompat2 = this.shareLinearLayout;
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareLinearLayout");
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        linearLayoutCompat.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity.setOnClickListener.2
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                LuckyDrawPastDetailActivity.this.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_DETAIL, HarmonyAnalyticsValue.CTA_SHARE_SMED);
                HarmonyResource.ResourceModel harmonyResFromDisk = LuckyDrawPastDetailActivity.this.getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.SHARE_IMAGE.getKeyName());
                HarmonyShare harmonyShare = LuckyDrawPastDetailActivity.this.getAcpUtils().getHarmonyShare();
                LuckyDrawPastDetailActivity luckyDrawPastDetailActivity = LuckyDrawPastDetailActivity.this;
                ComponentActivity componentActivity = LuckyDrawPastDetailActivity.this;
                LuckyResultSharingDialog luckyResultSharingDialog = null;
                String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
                Intrinsics.checkNotNull(harmonyShare);
                luckyDrawPastDetailActivity.resultSharingDialog = new LuckyResultSharingDialog(componentActivity, localPath, harmonyShare, LuckyDrawPastDetailActivity.this.getHarmonyAnalyticsHelper());
                LuckyResultSharingDialog luckyResultSharingDialog2 = LuckyDrawPastDetailActivity.this.resultSharingDialog;
                if (luckyResultSharingDialog2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resultSharingDialog");
                } else {
                    luckyResultSharingDialog = luckyResultSharingDialog2;
                }
                luckyResultSharingDialog.show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$0(LuckyDrawPastDetailActivity luckyDrawPastDetailActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyDrawPastDetailActivity.finish();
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
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        utils.setShareTitle(textView, linearLayoutCompat, getAcpUtils().getHarmonyShare());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(com.disney.wdpro.support.R.anim.do_nothing, com.disney.wdpro.support.R.anim.slide_out_to_right);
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

    public final PrizeAndPartyData getPartyData() {
        PrizeAndPartyData prizeAndPartyData = this.partyData;
        if (prizeAndPartyData != null) {
            return prizeAndPartyData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partyData");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.smed_ui.adapter.GeneralPastAdapter.GeneralPastAdapterListener
    public void navigateToWallPaperActivity(String downloadUrl, String recordDate) {
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_DETAIL, HarmonyAnalyticsValue.CTA_DOWNLOAD_WALLPAPER);
        this.navigator.to(WallPaperActivity.INSTANCE.createIntent(this, downloadUrl, recordDate)).navigate();
    }

    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        HarmonyResultPage harmonyHarmonyResultPage;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lucky_draw_past_detail);
        View viewFindViewById = findViewById(R.id.titleBackImageView);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.titleBackImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(com.disney.wdpro.support.R.id.titleCenterTextView);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.titleCenterTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.pastRootView);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        this.pastRootView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.luckyPastDetailRecycleView);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.luckyPastDetailRecycleView = (RecyclerView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.shareLinearLayout);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        this.shareLinearLayout = (LinearLayoutCompat) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.sharingTitleText);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
        this.sharingTitleText = (TextView) viewFindViewById6;
        TextView textView = this.titleCenterTextView;
        List<String> reasonCodesShowTimeSlot = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleCenterTextView");
            textView = null;
        }
        textView.setText(getString(R.string.harmony_past_detail_title));
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        Serializable serializableExtra = getIntent().getSerializableExtra(HarmonyConstantsKt.PASTDETAILDATA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.service.model.PrizeAndPartyData");
        setPartyData((PrizeAndPartyData) serializableExtra);
        if (getPartyData() == null) {
            finish();
        }
        ACPUtils acpUtils = getAcpUtils();
        if (acpUtils != null && (harmonyHarmonyResultPage = acpUtils.getHarmonyHarmonyResultPage()) != null) {
            reasonCodesShowTimeSlot = harmonyHarmonyResultPage.getReasonCodesShowTimeSlot();
        }
        this.timeBasedReasonCodesList = reasonCodesShowTimeSlot;
        setBackGroundPic();
        setData(getPartyData());
        setShareTitle();
        setOnClickListener();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        if (isMagicPass()) {
            getHarmonyAnalyticsHelper().trackPageView(HarmonyAnalyticsValue.PAGE_DETAIL_VOUCHER);
        } else {
            getHarmonyAnalyticsHelper().trackPageView(HarmonyAnalyticsValue.PAGE_DETAIL_WALLPAPER);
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

    public final void setPartyData(PrizeAndPartyData prizeAndPartyData) {
        Intrinsics.checkNotNullParameter(prizeAndPartyData, "<set-?>");
        this.partyData = prizeAndPartyData;
    }
}
