package com.disney.wdpro.smed_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.service.model.Experience;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawMagicPrizeDetail;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.service.model.PartyGuest;
import com.disney.wdpro.smed_ui.service.model.PartyMemberBean;
import com.disney.wdpro.smed_ui.service.model.PrizeAndPartyData;
import com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J&\u0010\u001d\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J<\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+H\u0002J&\u0010,\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\bH\u0002J$\u0010-\u001a\u00020\"2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J&\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\"0\b2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J \u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020 2\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020\"H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/PastPrizeHistoryAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "luckDrawPastListener", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment$PastFragmentListener;", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment$PastFragmentListener;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getContext", "()Landroid/content/Context;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "showMagicPassThumbnailList", "prizeResults", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "thumbnailRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "showThumbnailList", "setPrizeText", "prizesTextView", "Landroid/widget/TextView;", "getGuestNameThroughPartyGuest", "", "prizes", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "partyMembers", "", "Lcom/disney/wdpro/smed_ui/service/model/PartyMemberBean;", "partyGuests", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/smed_ui/service/model/PartyGuest;", "Lkotlin/collections/ArrayList;", "getNoDuplicateGuests", "getGuestNameThroughTicket", "showThumbnails", "recycleView", "imageUrls", "setDateFormat", "title", "subtitle", RtspHeaders.DATE, "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PastPrizeHistoryAdapter extends BaseAdapter<PrizeAndPartyData> {
    private final ACPUtils acpUtils;
    private final Context context;
    private final FacilityDAO facilityDao;
    private final LuckyDrawPastFragment.PastFragmentListener luckDrawPastListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastPrizeHistoryAdapter(Context context, int i, List<PrizeAndPartyData> data, LuckyDrawPastFragment.PastFragmentListener luckDrawPastListener, FacilityDAO facilityDao, ACPUtils acpUtils) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(luckDrawPastListener, "luckDrawPastListener");
        Intrinsics.checkNotNullParameter(facilityDao, "facilityDao");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.luckDrawPastListener = luckDrawPastListener;
        this.facilityDao = facilityDao;
        this.acpUtils = acpUtils;
    }

    private final String getGuestNameThroughPartyGuest(List<LuckyDrawMagicPrizeDetail> prizes, List<PartyMemberBean> partyMembers, ArrayList<PartyGuest> partyGuests) {
        Object next;
        String name;
        int size = prizes.size();
        for (int i = 0; i < size; i++) {
            int size2 = prizes.get(i).getPartyGuests().size();
            for (int i2 = 0; i2 < size2; i2++) {
                Iterator<T> it = partyMembers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(prizes.get(i).getPartyGuests().get(i2).getGuestId(), ((PartyMemberBean) next).getId()));
                PartyMemberBean partyMemberBean = (PartyMemberBean) next;
                PartyGuest partyGuest = prizes.get(i).getPartyGuests().get(i2);
                if (partyMemberBean == null || (name = partyMemberBean.getName()) == null) {
                    name = "";
                }
                partyGuest.setTicketName(name);
            }
        }
        StringBuilder sb = new StringBuilder();
        int size3 = partyGuests.size();
        for (int i3 = 0; i3 < size3; i3++) {
            sb.append(Utils.INSTANCE.getDisplayName(this.context, partyGuests.get(i3).getTicketName(), partyGuests.get(i3).getGuestId()));
            if (i3 != partyGuests.size() - 1) {
                sb.append(",");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String getGuestNameThroughTicket(List<LuckyDrawPrizeBean> prizeResults, List<PartyMemberBean> partyMembers) {
        Object next;
        String name;
        StringBuilder sb = new StringBuilder();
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
            sb.append(Utils.INSTANCE.getDisplayName(this.context, prizeResults.get(i).getTicketName(), prizeResults.get(i).getVid()));
            if (i != prizeResults.size() - 1) {
                sb.append(",");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final ArrayList<PartyGuest> getNoDuplicateGuests(List<LuckyDrawMagicPrizeDetail> prizes) {
        ArrayList<PartyGuest> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        int size = prizes.size();
        for (int i = 0; i < size; i++) {
            int size2 = prizes.get(i).getPartyGuests().size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!arrayList2.contains(prizes.get(i).getPartyGuests().get(i2).getGuestId())) {
                    arrayList2.add(prizes.get(i).getPartyGuests().get(i2).getGuestId());
                    arrayList.add(prizes.get(i).getPartyGuests().get(i2));
                }
            }
        }
        return arrayList;
    }

    private final void setDateFormat(TextView title, TextView subtitle, String date) {
        Utils utils = Utils.INSTANCE;
        title.setText(utils.getWeek(this.context, date));
        subtitle.setText(utils.getMonth(this.context, date));
    }

    private final void setPrizeText(TextView prizesTextView, int position) {
        ViewGroup.LayoutParams layoutParams = prizesTextView.getLayoutParams();
        Utils utils = Utils.INSTANCE;
        layoutParams.height = utils.dipToPx(this.context, 16.0f);
        layoutParams.width = utils.dipToPx(this.context, 92.0f);
        prizesTextView.setLayoutParams(layoutParams);
        prizesTextView.setText(this.context.getString(R.string.harmony_past_prizes));
    }

    private final void showMagicPassThumbnailList(LuckyDrawPrizeBean prizeResults, RecyclerView thumbnailRecyclerView, int position) {
        ArrayList arrayList = new ArrayList();
        int size = prizeResults.getLuckyDrawMagicPrizeDetails().size();
        for (int i = 0; i < size; i++) {
            Iterator<Experience> it = prizeResults.getLuckyDrawMagicPrizeDetails().get(i).getExperiences().iterator();
            while (it.hasNext()) {
                Experience next = it.next();
                Facility facilityFuzzyFindWithId = this.facilityDao.fuzzyFindWithId(next != null ? next.getFacility() : null);
                if (facilityFuzzyFindWithId != null) {
                    arrayList.add(facilityFuzzyFindWithId.getListImageUrl());
                }
            }
        }
        showThumbnails(thumbnailRecyclerView, arrayList, position);
    }

    private final void showThumbnailList(List<LuckyDrawPrizeBean> prizeResults, RecyclerView thumbnailRecyclerView, int position) {
        String prizeCategory;
        ArrayList arrayList = new ArrayList();
        Iterator<LuckyDrawPrizeBean> it = prizeResults.iterator();
        while (it.hasNext()) {
            LuckyDrawPrizeBean next = it.next();
            if (next == null || (prizeCategory = next.getPrizeCategory()) == null) {
                prizeCategory = "";
            }
            if (Intrinsics.areEqual(prizeCategory, HarmonyConstantsKt.LUCKY_RESULT_GENERAL)) {
                if (StringsKt.equals(HarmonyConstantsKt.LUCKYHISTORYTYPE, next != null ? next.getPrizeType() : null, true)) {
                    arrayList.add(HarmonyConstantsKt.LUCKY_RESULT_WALLPAPER);
                }
            } else {
                arrayList.add(next.getIconUrl());
            }
        }
        showThumbnails(thumbnailRecyclerView, arrayList, position);
    }

    private final void showThumbnails(RecyclerView recycleView, List<String> imageUrls, final int position) {
        ThumbnailAdapter thumbnailAdapter = new ThumbnailAdapter(this.context, R.layout.item_lucky_draw_past_thumbnail, imageUrls, this.acpUtils);
        recycleView.setHasFixedSize(true);
        recycleView.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        recycleView.setLayoutManager(linearLayoutManager);
        recycleView.setAdapter(thumbnailAdapter);
        thumbnailAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.adapter.PastPrizeHistoryAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PastPrizeHistoryAdapter.showThumbnails$lambda$3(this.f$0, position, ((Integer) obj).intValue());
            }
        });
        thumbnailAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.smed_ui.adapter.PastPrizeHistoryAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PastPrizeHistoryAdapter.showThumbnails$lambda$4(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showThumbnails$lambda$3(PastPrizeHistoryAdapter pastPrizeHistoryAdapter, int i, int i2) {
        if (Utils.INSTANCE.isEffectiveClick()) {
            pastPrizeHistoryAdapter.luckDrawPastListener.navigateToPastDetailPage(pastPrizeHistoryAdapter.getData().get(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showThumbnails$lambda$4(int i) {
        return true;
    }

    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.getView(R.id.title_linear_layout);
        TextView textView = (TextView) holder.getView(R.id.title_text_view);
        TextView textView2 = (TextView) holder.getView(R.id.data_text_view);
        LinearLayout linearLayout2 = (LinearLayout) holder.getView(R.id.group_size_linear_layout);
        TextView textView3 = (TextView) holder.getView(R.id.group_size_text_view);
        TextView textView4 = (TextView) holder.getView(R.id.guests_text_view);
        TextView textView5 = (TextView) holder.getView(R.id.past_prize_text);
        RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.thumbnail_recycle_view);
        PrizeAndPartyData prizeAndPartyData = getData().get(position);
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_GENERAL, prizeAndPartyData.getPrizeCode(), true)) {
            linearLayout2.setVisibility(0);
            textView4.setText(getGuestNameThroughTicket(prizeAndPartyData.getPrizeResults(), prizeAndPartyData.getPartyMembers()));
            showThumbnailList(prizeAndPartyData.getPrizeResults(), recyclerView, position);
            setPrizeText(textView5, position);
            textView3.setText(String.valueOf(prizeAndPartyData.getPrizeResults().size()));
        } else {
            linearLayout2.setVisibility(0);
            List<LuckyDrawMagicPrizeDetail> luckyDrawMagicPrizeDetails = prizeAndPartyData.getPrizeResults().get(0).getLuckyDrawMagicPrizeDetails();
            if (!luckyDrawMagicPrizeDetails.isEmpty()) {
                ArrayList<PartyGuest> noDuplicateGuests = getNoDuplicateGuests(luckyDrawMagicPrizeDetails);
                textView4.setText(getGuestNameThroughPartyGuest(luckyDrawMagicPrizeDetails, prizeAndPartyData.getPartyMembers(), noDuplicateGuests));
                textView3.setText(String.valueOf(noDuplicateGuests.size()));
            }
            showMagicPassThumbnailList(prizeAndPartyData.getPrizeResults().get(0), recyclerView, position);
            textView5.setText(this.context.getString(R.string.harmony_past_prizes));
        }
        if (!prizeAndPartyData.isTitle()) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            setDateFormat(textView, textView2, prizeAndPartyData.getCreateTime());
        }
    }

    public final Context getContext() {
        return this.context;
    }
}
