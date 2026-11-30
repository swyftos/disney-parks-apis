package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.google.common.base.y;
import com.google.common.collect.x0;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e extends RecyclerView.h<f> {
    private x0<String, x> ancestors;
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

    class a implements com.squareup.picasso.e {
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
            e.this.L(this.val$viewHolder, this.val$finderItem, com.disney.wdpro.facilityui.event.i.a.CONDITIONAL);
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
            e.this.L(this.val$viewHolder, this.val$finderItem, com.disney.wdpro.facilityui.event.i.a.UNAVAILABLE);
        }

        @Override // com.disney.wdpro.facilityui.event.i.b
        public void e() {
            e.this.L(this.val$viewHolder, this.val$finderItem, com.disney.wdpro.facilityui.event.i.a.AVAILABLE);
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
    public void L(f fVar, x xVar, com.disney.wdpro.facilityui.event.i.a aVar) {
        CharSequence charSequenceF;
        Context context = ((RecyclerView.g0) fVar).itemView.getContext();
        Map<String, String> map = this.fpListStrings;
        String string = (map == null || map.get("icon") == null) ? context.getString(n2.icon_old_fastpass) : new String(Character.toChars(Integer.parseInt(this.fpListStrings.get("icon"), 16)));
        int i = c.$SwitchMap$com$disney$wdpro$facilityui$event$WaitTimesEvent$FastPassAvailabilityStatus[aVar.ordinal()];
        if (i != 1) {
            charSequenceF = i != 2 ? com.disney.wdpro.commons.utils.u.a(this.fpListStrings, "subjectToAvailabilityList", this.glueTextUtil.c(context.getString(n2.cb_finder_list_fastpass_conditional_available))) : com.disney.wdpro.commons.utils.u.a(this.fpListStrings, "fastPassServiceUnavailable", this.glueTextUtil.c(context.getString(n2.cb_finder_list_fastpass_not_available)));
        } else {
            charSequenceF = this.waitTimesEvent.f(context, xVar, com.disney.wdpro.commons.utils.u.a(this.fpListStrings, "hoursSeparator", " - "));
        }
        com.disney.wdpro.facilityui.adapters.d.r(fVar.fastpassIcon, string);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.fastpassLabel, charSequenceF);
        ViewGroup viewGroup = fVar.fastpassInfo;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    private String O(f fVar) {
        ViewGroup viewGroup = fVar.fastpassInfo;
        return (viewGroup == null || viewGroup.getVisibility() != 0) ? "" : com.disney.wdpro.support.util.b.o(((RecyclerView.g0) fVar).itemView.getContext(), fVar.fastpassInfo);
    }

    private com.disney.wdpro.facilityui.event.i.b P(f fVar, x xVar) {
        return new b(fVar, xVar);
    }

    protected String M() {
        return this.glueTextUtil.c(this.resources.getString(n2.cb_accessibility_button_suffix));
    }

    public List<x> N() {
        return this.facilities;
    }

    protected com.disney.wdpro.facilityui.event.i Q() {
        return this.waitTimesEvent;
    }

    @Override // 
    /* JADX INFO: renamed from: R */
    public void onBindViewHolder(f fVar, int i) {
        Map availabilityTypesMap;
        Map mapStrings;
        fVar.title.getPaint().setFakeBoldText(true);
        x xVar = this.facilities.get(i);
        fVar.image.setVisibility(8);
        fVar.defaultImage.setVisibility(0);
        fVar.defaultImage.setText(xVar.E1(((RecyclerView.g0) fVar).itemView.getContext()));
        fVar.finderItem = xVar;
        if (!y.b(xVar.S0())) {
            com.squareup.picasso.v.h().l(xVar.S0()).k(fVar.image, new a(fVar));
        }
        String name = xVar.getName();
        String strC = this.facilityLocationRule.c(xVar, this.locationSource);
        x0<String, x> x0Var = this.ancestors;
        x xVar2 = (x0Var == null || x0Var.get(xVar.n1()) == null) ? null : (x) this.ancestors.get(xVar.n1());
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
        if (TextUtils.isEmpty(charSequenceG) || mapStrings == null || availabilityTypesMap == null || !xVar.H1((List) availabilityTypesMap.get("baseParty"))) {
            com.disney.wdpro.facilityui.adapters.d.r(fVar.partySize, null);
        } else {
            com.disney.wdpro.facilityui.adapters.d.r(fVar.partySize, (CharSequence) mapStrings.get("baseParty"));
        }
        CharSequence charSequenceD = this.facilityStatusRule.d(xVar, this.waitTimesEvent, this.schedulesEvent);
        CharSequence charSequenceE = this.facilityStatusRule.e(xVar, this.waitTimesEvent, this.schedulesEvent);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.facilityFlagIcon, charSequenceD);
        com.disney.wdpro.facilityui.adapters.d.r(fVar.facilityFlagLabel, charSequenceE);
        com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
        if (iVar != null) {
            iVar.c(xVar, this.facilityConfig, P(fVar, xVar));
        } else {
            P(fVar, xVar).c();
        }
        if (fVar.divider != null) {
            if (i == this.facilities.size() - 1) {
                fVar.divider.setVisibility(8);
            } else {
                fVar.divider.setVisibility(0);
            }
        }
        com.disney.wdpro.support.util.b.z(((RecyclerView.g0) fVar).itemView, new String[]{name, strC, charSequenceA.toString(), charSequenceG != null ? charSequenceG.toString() : "", charSequenceE.toString(), O(fVar), String.format(this.glueTextUtil.c(this.resources.getString(n2.cb_finder_list_adapter_position_in_list)), Integer.valueOf(i + 1), Integer.valueOf(this.facilities.size())), M()});
    }

    @Override // 
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_finder_list, viewGroup, false));
    }

    public void T(List<x> list) {
        U(list, x0.p());
    }

    public void U(List<x> list, x0<String, x> x0Var) {
        this.facilities = list;
        this.downloadImages.clear();
        this.ancestors = x0Var;
        notifyDataSetChanged();
    }

    public void V(d dVar) {
        this.imageDownloadListener = dVar;
    }

    protected void W(int i) {
        this.locationSource = i;
        notifyDataSetChanged();
    }

    public void X(com.disney.wdpro.facilityui.event.g gVar) {
        this.schedulesEvent = gVar;
        notifyDataSetChanged();
    }

    public void Y(com.disney.wdpro.facilityui.event.i iVar) {
        this.waitTimesEvent = iVar;
        notifyDataSetChanged();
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
}
