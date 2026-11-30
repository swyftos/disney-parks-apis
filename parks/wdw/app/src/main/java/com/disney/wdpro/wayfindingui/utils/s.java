package com.disney.wdpro.wayfindingui.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public final class s {

    class a implements DialogInterface.OnClickListener {
        final /* synthetic */ Intent val$intent;
        final /* synthetic */ Context val$myContext;
        final /* synthetic */ DialogInterface.OnClickListener val$positiveClick;

        a(Intent intent, DialogInterface.OnClickListener onClickListener, Context context) {
            this.val$intent = intent;
            this.val$positiveClick = onClickListener;
            this.val$myContext = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.val$intent != null) {
                DialogInterface.OnClickListener onClickListener = this.val$positiveClick;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, i);
                }
                this.val$myContext.startActivity(this.val$intent);
            }
        }
    }

    class b implements DialogInterface.OnClickListener {
        final /* synthetic */ DialogInterface.OnClickListener val$negativeClick;

        b(DialogInterface.OnClickListener onClickListener) {
            this.val$negativeClick = onClickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface.OnClickListener onClickListener = this.val$negativeClick;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i);
            }
        }
    }

    class c implements DialogInterface.OnShowListener {
        final /* synthetic */ Context val$context;

        c(Context context) {
            this.val$context = context;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Typeface typefaceG = com.disney.wdpro.support.font.a.g(this.val$context);
            androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) dialogInterface;
            cVar.getButton(-2).setTypeface(typefaceG);
            cVar.getButton(-1).setTypeface(typefaceG);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ ViewGroup val$alertHeader;

        d(ViewGroup viewGroup) {
            this.val$alertHeader = viewGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$alertHeader.setVisibility(8);
        }
    }

    public static ViewGroup c(ViewGroup viewGroup) {
        ((ImageView) viewGroup.findViewById(r90.f.dismiss_icon)).setOnClickListener(new d(viewGroup));
        return viewGroup;
    }

    public static void d(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, Intent intent) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(context);
        View viewInflate = LayoutInflater.from(context).inflate(r90.h.location_services_dialog, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(r90.f.dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(r90.f.dialog_message);
        textView.setText(str);
        textView2.setText(str2);
        textView.setTypeface(com.disney.wdpro.support.font.a.g(context));
        textView2.setTypeface(com.disney.wdpro.support.font.a.g(context));
        aVar.setView(viewInflate);
        aVar.o(str3, new a(intent, onClickListener, context));
        aVar.j(str4, new b(onClickListener2));
        androidx.appcompat.app.c cVarCreate = aVar.create();
        cVarCreate.setOnShowListener(new c(context));
        cVarCreate.show();
    }

    public static String e(Facility facility) {
        return (String) com.disney.wdpro.facilityui.adapters.d.c(new String[]{facility.getAncestorThemeParkId(), facility.getAncestorResortId(), facility.getAncestorEntertainmentVenueId(), facility.getAncestorWaterParkId(), facility.getAncestorResortAreaId(), ""});
    }

    public static HashSet<String> f() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("American Adventure".toLowerCase());
        hashSet.add("Avenue of the Stars".toLowerCase());
        hashSet.add("Backstage Ln".toLowerCase());
        hashSet.add("Bear Island Rd".toLowerCase());
        hashSet.add("Black Lake Rd".toLowerCase());
        hashSet.add("Bonnet Creek Pkwy".toLowerCase());
        hashSet.add("Buena Vista Dr".toLowerCase());
        hashSet.add("Caribbean Way".toLowerCase());
        hashSet.add("Chelonia Pkwy".toLowerCase());
        hashSet.add("Conservation Way".toLowerCase());
        hashSet.add("Cypress Dr".toLowerCase());
        hashSet.add("Dinoland Dr".toLowerCase());
        hashSet.add("Disney Vacation Club Way".toLowerCase());
        hashSet.add("E Savannah Cir".toLowerCase());
        hashSet.add("Epcot Center Dr".toLowerCase());
        hashSet.add("Floridian Way".toLowerCase());
        hashSet.add("France Service Rd".toLowerCase());
        hashSet.add("Germany Service Rd".toLowerCase());
        hashSet.add("Japan Service Rd".toLowerCase());
        hashSet.add("Marina Alley".toLowerCase());
        hashSet.add("Morocco Service Rd".toLowerCase());
        hashSet.add("New York St".toLowerCase());
        hashSet.add("Osceola Pkwy".toLowerCase());
        hashSet.add("Overpass Rd".toLowerCase());
        hashSet.add("Perimeter Rd".toLowerCase());
        hashSet.add("Rain Forest Rd".toLowerCase());
        hashSet.add("Reams Rd".toLowerCase());
        hashSet.add("Residential St".toLowerCase());
        hashSet.add("Restaurantosaurus Rd".toLowerCase());
        hashSet.add("S Studio Dr".toLowerCase());
        hashSet.add("Seven Seas Drive".toLowerCase());
        hashSet.add("Stage Ln".toLowerCase());
        hashSet.add("Studio Dr N".toLowerCase());
        hashSet.add("Tatooine Alley".toLowerCase());
        hashSet.add("Theatre of the Stars Dr".toLowerCase());
        hashSet.add("Timberline Drive".toLowerCase());
        hashSet.add("Victory Way".toLowerCase());
        hashSet.add("Vista Blvd".toLowerCase());
        hashSet.add("W Irlo Bronson Memorial Hwy".toLowerCase());
        hashSet.add("W Osceola Pkwy".toLowerCase());
        hashSet.add("W Savannah Cir".toLowerCase());
        hashSet.add("Western Way".toLowerCase());
        hashSet.add("World Dr".toLowerCase());
        return hashSet;
    }

    public static boolean g(List list) {
        return list == null || list.isEmpty();
    }

    public static void h(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        viewGroup.setOnClickListener(onClickListener);
    }

    public static void i(ViewGroup viewGroup, CharSequence charSequence) {
        ((TextView) viewGroup.findViewById(r90.f.message)).setText(charSequence);
    }

    public static void j(final com.disney.wdpro.analytics.k kVar, Context context, com.disney.wdpro.commons.utils.l lVar) {
        d(context, lVar.c(context.getResources().getString(r90.i.cb_enable_location_dialog_header)), lVar.c(context.getResources().getString(r90.i.cb_enable_location_dialog_message)), lVar.c(context.getResources().getString(r90.i.cb_settings_button)), lVar.c(context.getResources().getString(r90.i.cb_not_now_button)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.wayfindingui.utils.q
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                a.g(kVar, true);
            }
        }, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.wayfindingui.utils.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                a.g(kVar, false);
            }
        }, new Intent(VirtualQueueFoundationActivity.APP_LOCATION_SETTINGS));
    }

    public static void k(Context context, ViewGroup viewGroup, com.disney.wdpro.commons.utils.l lVar) {
        if (i.a(context)) {
            return;
        }
        i(viewGroup, new SpannableStringBuilder(TextUtils.concat(p.a(lVar.c(context.getResources().getString(r90.i.cb_gps_turn_on1)), context.getResources().getColor(r90.c.disney_blue)), VirtualQueueConstants.SPACE, p.a(lVar.c(context.getResources().getString(r90.i.cb_gps_turn_on2)), context.getResources().getColor(r90.c.white)))));
        viewGroup.setVisibility(0);
    }
}
