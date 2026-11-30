package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.views.GlueTextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import jo.CharacterAppearancesItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a implements com.disney.wdpro.commons.adapter.c<C0009a, CharacterAppearancesItem> {
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final com.disney.wdpro.commons.x time;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a$a, reason: collision with other inner class name */
    public class C0009a extends RecyclerView.g0 {
        TextView header;
        GlueTextView nextHeader;
        TextView nextValue;
        TextView value;

        public C0009a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet_characters, viewGroup, false));
            this.header = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_facet_header);
            this.value = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_facet_value);
            this.nextHeader = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_next_facet_heading);
            this.nextValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_next_facet_text);
        }
    }

    @Inject
    public a(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.time = xVar;
        this.glueTextUtil = lVar;
    }

    private boolean a(SimpleDateFormat simpleDateFormat, String str, Date date) {
        try {
            return date.before(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0009a c0009a, CharacterAppearancesItem characterAppearancesItem) {
        String str;
        String str2;
        List<Appearance> listA = ((ro.d) characterAppearancesItem.getFinderItem()).a();
        SimpleDateFormat simpleDateFormatG = this.time.G();
        simpleDateFormatG.setTimeZone(TimeZone.getTimeZone("GMT"));
        SimpleDateFormat simpleDateFormatE = com.disney.wdpro.facilityui.util.g.e(this.context, this.time);
        String strC = this.glueTextUtil.c(this.context.getString(listA.size() > 1 ? n2.cb_finder_detail_today_appearances_other : n2.cb_finder_detail_today_appearances_one));
        c0009a.header.setText(strC);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.m(strC);
        String[] strArr = new String[listA.size()];
        String[] strArr2 = new String[listA.size()];
        Date dateV = com.disney.wdpro.commons.x.v();
        String str3 = null;
        int i = 0;
        boolean z = false;
        while (i < listA.size()) {
            Appearance appearance = listA.get(i);
            String strG = com.disney.wdpro.commons.x.g(appearance.getStartDateTime(), simpleDateFormatG, simpleDateFormatE);
            String strG2 = com.disney.wdpro.commons.x.g(appearance.getEndDateTime(), simpleDateFormatG, simpleDateFormatE);
            List<Appearance> list = listA;
            SimpleDateFormat simpleDateFormat = simpleDateFormatE;
            String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_events_dates_subtext_display_format));
            if (strG.equals(strG2)) {
                if (z) {
                    str2 = com.disney.wdpro.facilityui.adapters.d.j() + strG;
                } else {
                    str2 = strG;
                }
                strArr[i] = str2;
                z = false;
            } else {
                if (strArr[i] == null) {
                    str = String.format(strC2, strG, strG2);
                } else {
                    str = com.disney.wdpro.facilityui.adapters.d.j() + String.format(strC2, strG, strG2);
                }
                strArr[i] = str;
                z = true;
            }
            strArr2[i] = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_hours_opens_closes)), strG, strG2);
            if (TextUtils.isEmpty(str3) && a(simpleDateFormatG, appearance.getEndDateTime(), dateV)) {
                str3 = strArr[i];
            }
            i++;
            listA = list;
            simpleDateFormatE = simpleDateFormat;
        }
        List<Appearance> list2 = listA;
        dVar.m(com.disney.wdpro.facilityui.adapters.d.n(strArr2));
        c0009a.value.setText(com.disney.wdpro.facilityui.adapters.d.n(strArr));
        ((RecyclerView.g0) c0009a).itemView.setContentDescription(dVar.toString());
        if (list2.size() <= 1 || TextUtils.isEmpty(str3)) {
            c0009a.nextHeader.setVisibility(8);
            c0009a.nextValue.setVisibility(8);
        } else {
            c0009a.nextHeader.setVisibility(0);
            c0009a.nextValue.setVisibility(0);
            c0009a.nextValue.setText(str3);
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0009a onCreateViewHolder(ViewGroup viewGroup) {
        return new C0009a(viewGroup);
    }
}
