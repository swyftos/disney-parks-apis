package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.google.common.base.y;
import com.google.common.collect.a1;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import gp.x;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class e extends RecyclerView.h<f> {
    private a1<String, x> ancestors;
    protected List<x> facilities;
    private final y0 facilityConfig;
    private final u facilityLocationRule;
    private final v facilityStatusRule;
    private Map<String, String> fpListStrings;
    protected l glueTextUtil;
    private d imageDownloadListener;
    protected final LiveConfigurations liveConfigurations;
    private final Resources resources;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;
    private final Set<Integer> downloadImages = new HashSet();
    private int locationSource = 1;

    class a implements Callback {
        final /* synthetic */ f val$viewHolder;

        a(f fVar) {
            this.val$viewHolder = fVar;
        }

        public void onError(Exception exc) {
        }

        public void onSuccess() {
            this.val$viewHolder.defaultImage.setVisibility(8);
            this.val$viewHolder.image.setVisibility(0);
            int adapterPosition = this.val$viewHolder.getAdapterPosition();
            if (e.this.imageDownloadListener == null || e.this.downloadImages.contains(Integer.valueOf(adapterPosition))) {
                return;
            }
            e.this.downloadImages.add(Integer.valueOf(adapterPosition));
            e.this.imageDownloadListener.a(adapterPosition);
        }
    }

    class b implements com.disney.wdpro.facilityui.event.i.b {
        final /* synthetic */ x val$finderItem;
        final /* synthetic */ f val$viewHolder;

        b(f fVar, x xVar) {
            this.val$viewHolder = fVar;
            this.val$finderItem = xVar;
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void a() {
            e.this.e0(this.val$viewHolder, this.val$finderItem, com.disney.wdpro.facilityui.event.i.a.CONDITIONAL);
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void b() {
            this.val$viewHolder.fastpassInfo.setVisibility(8);
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void c() {
            ViewGroup viewGroup = this.val$viewHolder.fastpassInfo;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void d() {
            e.this.e0(this.val$viewHolder, this.val$finderItem, com.disney.wdpro.facilityui.event.i.a.UNAVAILABLE);
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void e() {
            e.this.e0(this.val$viewHolder, this.val$finderItem, com.disney.wdpro.facilityui.event.i.a.AVAILABLE);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$event$WaitTimesEvent$FastPassAvailabilityStatus;

        static {
            int[] iArr = new int[com.disney.wdpro.facilityui.event.i.a.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$event$WaitTimesEvent$FastPassAvailabilityStatus = iArr;
            try {
                iArr[com.disney.wdpro.facilityui.event.i.a.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$event$WaitTimesEvent$FastPassAvailabilityStatus[com.disney.wdpro.facilityui.event.i.a.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface d {
        void a(int i);
    }

    @Inject
    public e(Context context, u uVar, v vVar, y0 y0Var, LiveConfigurations liveConfigurations, l lVar) {
        this.fpListStrings = null;
        this.facilityLocationRule = uVar;
        this.resources = context.getResources();
        this.facilityStatusRule = vVar;
        this.facilityConfig = y0Var;
        this.liveConfigurations = liveConfigurations;
        this.glueTextUtil = lVar;
        try {
            this.fpListStrings = liveConfigurations.getFinderConfiguration().getStrings().getListStrings();
        } catch (NullPointerException unused) {
        }
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(f fVar, x xVar, com.disney.wdpro.facilityui.event.i.a aVar) {
        CharSequence charSequenceF;
        Context context = ((RecyclerView.g0) fVar).itemView.getContext();
        Map<String, String> map = this.fpListStrings;
        String string = (map == null || map.get("icon") == null) ? context.getString(o2.icon_old_fastpass) : new String(Character.toChars(Integer.parseInt(this.fpListStrings.get("icon"), 16)));
        int i = c.$SwitchMap$com$disney$wdpro$facilityui$event$WaitTimesEvent$FastPassAvailabilityStatus[aVar.ordinal()];
        if (i != 1) {
            charSequenceF = i != 2 ? com.disney.wdpro.commons.utils.u.a(this.fpListStrings, FinderConfigurationModel.SUBJECT_TO_AVAILABILITY_LIST_KEY, this.glueTextUtil.c(context.getString(o2.cb_finder_list_fastpass_conditional_available))) : com.disney.wdpro.commons.utils.u.a(this.fpListStrings, FinderConfigurationModel.FASTPASS_SERVICE_UNAVAILABLE_KEY, this.glueTextUtil.c(context.getString(o2.cb_finder_list_fastpass_not_available)));
        } else {
            charSequenceF = this.waitTimesEvent.f(context, xVar, com.disney.wdpro.commons.utils.u.a(this.fpListStrings, FinderConfigurationModel.HOURS_SEPARATOR_KEY, " - "));
        }
        com.disney.wdpro.facilityui.adapters.d.r(fVar.fastpassIcon, string);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.fastpassLabel, charSequenceF);
        ViewGroup viewGroup = fVar.fastpassInfo;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    private String h0(f fVar) {
        ViewGroup viewGroup = fVar.fastpassInfo;
        return (viewGroup == null || viewGroup.getVisibility() != 0) ? "" : com.disney.wdpro.support.util.b.r(((RecyclerView.g0) fVar).itemView.getContext(), fVar.fastpassInfo);
    }

    private com.disney.wdpro.facilityui.event.i.b i0(f fVar, x xVar) {
        return new b(fVar, xVar);
    }

    protected String f0() {
        return this.glueTextUtil.c(this.resources.getString(o2.cb_accessibility_button_suffix));
    }

    public List<x> g0() {
        return this.facilities;
    }

    public int getItemCount() {
        List<x> list = this.facilities;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i) {
        return this.facilities.get(i).getId().hashCode();
    }

    protected com.disney.wdpro.facilityui.event.i j0() {
        return this.waitTimesEvent;
    }

    @Override // 
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(f fVar, int i) {
        Map<String, List<Facility.FacilityDataType>> availabilityTypesMap;
        Map<String, String> mapStrings;
        fVar.title.getPaint().setFakeBoldText(true);
        x xVar = this.facilities.get(i);
        fVar.image.setVisibility(8);
        fVar.defaultImage.setVisibility(0);
        fVar.defaultImage.setText(xVar.getFinderIcon(((RecyclerView.g0) fVar).itemView.getContext()));
        fVar.finderItem = xVar;
        if (!y.b(xVar.getSmallImageUrl())) {
            Picasso.get().load(xVar.getSmallImageUrl()).into(fVar.image, new a(fVar));
        }
        String name = xVar.getName();
        String strC = this.facilityLocationRule.c(xVar, this.locationSource);
        a1<String, x> a1Var = this.ancestors;
        x xVar2 = (a1Var == null || a1Var.get(xVar.getAncestorFacilityId()) == null) ? null : (x) this.ancestors.get(xVar.getAncestorFacilityId());
        com.disney.wdpro.facilityui.adapters.d.r(fVar.title, name);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.location, strC);
        CharSequence charSequenceF = this.facilityStatusRule.f(xVar2 != null ? xVar2 : xVar, this.waitTimesEvent, this.schedulesEvent);
        v vVar = this.facilityStatusRule;
        if (xVar2 == null) {
            xVar2 = xVar;
        }
        CharSequence charSequenceA = vVar.a(xVar2, this.waitTimesEvent, this.schedulesEvent);
        CharSequence charSequenceG = this.facilityStatusRule.g(xVar, this.waitTimesEvent, this.schedulesEvent);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.status, charSequenceF);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.waitTime, charSequenceG);
        try {
            availabilityTypesMap = this.liveConfigurations.getFinderConfiguration().getConfig().getAvailabilityTypesMap();
            try {
                mapStrings = this.liveConfigurations.getFinderConfiguration().getStrings().getMapStrings();
            } catch (NullPointerException unused) {
                mapStrings = null;
            }
        } catch (NullPointerException unused2) {
            availabilityTypesMap = null;
        }
        if (TextUtils.isEmpty(charSequenceG) || mapStrings == null || availabilityTypesMap == null || !xVar.isFacilityTypeContains(availabilityTypesMap.get(FinderConfigurationModel.BASE_PARTY_KEY))) {
            com.disney.wdpro.facilityui.adapters.d.r(fVar.partySize, null);
        } else {
            com.disney.wdpro.facilityui.adapters.d.r(fVar.partySize, mapStrings.get(FinderConfigurationModel.BASE_PARTY_KEY));
        }
        CharSequence charSequenceD = this.facilityStatusRule.d(xVar, this.waitTimesEvent, this.schedulesEvent);
        CharSequence charSequenceE = this.facilityStatusRule.e(xVar, this.waitTimesEvent, this.schedulesEvent);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.facilityFlagIcon, charSequenceD);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.facilityFlagLabel, charSequenceE);
        com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
        if (iVar != null) {
            iVar.c(xVar, this.facilityConfig, i0(fVar, xVar));
        } else {
            i0(fVar, xVar).c();
        }
        if (fVar.divider != null) {
            if (i == this.facilities.size() - 1) {
                fVar.divider.setVisibility(8);
            } else {
                fVar.divider.setVisibility(0);
            }
        }
        com.disney.wdpro.support.util.b.C(((RecyclerView.g0) fVar).itemView, new String[]{name, strC, charSequenceA.toString(), charSequenceG != null ? charSequenceG.toString() : "", charSequenceE.toString(), h0(fVar), String.format(this.glueTextUtil.c(this.resources.getString(o2.cb_finder_list_adapter_position_in_list)), Integer.valueOf(i + 1), Integer.valueOf(this.facilities.size())), f0()});
    }

    @Override // 
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(m2.cell_finder_list, viewGroup, false));
    }

    public void m0(List<x> list) {
        n0(list, a1.p());
    }

    public void n0(List<x> list, a1<String, x> a1Var) {
        this.facilities = list;
        this.downloadImages.clear();
        this.ancestors = a1Var;
        notifyDataSetChanged();
    }

    public void o0(d dVar) {
        this.imageDownloadListener = dVar;
    }

    protected void p0(int i) {
        this.locationSource = i;
        notifyDataSetChanged();
    }

    public void q0(com.disney.wdpro.facilityui.event.g gVar) {
        this.schedulesEvent = gVar;
        notifyDataSetChanged();
    }

    public void r0(com.disney.wdpro.facilityui.event.i iVar) {
        this.waitTimesEvent = iVar;
        notifyDataSetChanged();
    }
}
