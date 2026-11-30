package at;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.support.views.GlueTextView;
import ft.CharacterAppearancesItem;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a implements com.disney.wdpro.commons.adapter.c<C0001a, CharacterAppearancesItem> {
    private final Context context;
    private final bp.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    /* JADX INFO: renamed from: at.a$a, reason: collision with other inner class name */
    public class C0001a extends RecyclerView.f0 {
        TextView header;
        GlueTextView nextHeader;
        TextView nextValue;
        TextView value;

        public C0001a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet_characters, viewGroup, false));
            this.header = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_facet_header);
            this.value = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_facet_value);
            this.nextHeader = ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_next_facet_heading);
            this.nextValue = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_next_facet_text);
        }
    }

    @Inject
    public a(Context context, com.disney.wdpro.commons.x xVar, bp.l lVar) {
        this.context = context;
        this.time = xVar;
        this.glueTextUtil = lVar;
    }

    private boolean c(SimpleDateFormat simpleDateFormat, String str, Date date) {
        try {
            return date.before(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return false;
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0001a c0001a, CharacterAppearancesItem characterAppearancesItem) {
        String str;
        String str2;
        List<Appearance> listA = ((au.d) characterAppearancesItem.getFinderItem()).a();
        SimpleDateFormat simpleDateFormatU = this.time.u();
        simpleDateFormatU.setTimeZone(TimeZone.getTimeZone("GMT"));
        SimpleDateFormat simpleDateFormatE = gu.g.e(this.context, this.time);
        String strC = this.glueTextUtil.c(this.context.getString(listA.size() > 1 ? n2.cb_finder_detail_today_appearances_other : n2.cb_finder_detail_today_appearances_one));
        c0001a.header.setText(strC);
        k70.d dVar = new k70.d(this.context);
        dVar.l(strC);
        String[] strArr = new String[listA.size()];
        String[] strArr2 = new String[listA.size()];
        Date dateN = com.disney.wdpro.commons.x.n();
        String str3 = null;
        int i = 0;
        boolean z = false;
        while (i < listA.size()) {
            Appearance appearance = listA.get(i);
            String strF = com.disney.wdpro.commons.x.f(appearance.getStartDateTime(), simpleDateFormatU, simpleDateFormatE);
            String strF2 = com.disney.wdpro.commons.x.f(appearance.getEndDateTime(), simpleDateFormatU, simpleDateFormatE);
            List<Appearance> list = listA;
            SimpleDateFormat simpleDateFormat = simpleDateFormatE;
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_events_dates_subtext_display_format));
            if (strF.equals(strF2)) {
                if (z) {
                    str2 = ns.d.j() + strF;
                } else {
                    str2 = strF;
                }
                strArr[i] = str2;
                z = false;
            } else {
                if (strArr[i] == null) {
                    str = String.format(strC2, strF, strF2);
                } else {
                    str = ns.d.j() + String.format(strC2, strF, strF2);
                }
                strArr[i] = str;
                z = true;
            }
            strArr2[i] = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), strF, strF2);
            if (TextUtils.isEmpty(str3) && c(simpleDateFormatU, appearance.getEndDateTime(), dateN)) {
                str3 = strArr[i];
            }
            i++;
            listA = list;
            simpleDateFormatE = simpleDateFormat;
        }
        List<Appearance> list2 = listA;
        dVar.l(ns.d.n(strArr2));
        c0001a.value.setText(ns.d.n(strArr));
        ((RecyclerView.f0) c0001a).itemView.setContentDescription(dVar.toString());
        if (list2.size() <= 1 || TextUtils.isEmpty(str3)) {
            c0001a.nextHeader.setVisibility(8);
            c0001a.nextValue.setVisibility(8);
        } else {
            c0001a.nextHeader.setVisibility(0);
            c0001a.nextValue.setVisibility(0);
            c0001a.nextValue.setText(str3);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0001a onCreateViewHolder(ViewGroup viewGroup) {
        return new C0001a(viewGroup);
    }
}
