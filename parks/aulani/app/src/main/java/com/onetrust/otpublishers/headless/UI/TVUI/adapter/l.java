package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0161k;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.j0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class l extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public JSONObject b;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.d c = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
    public final j0 d;

    public class a extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public class b extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public class c extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
            accessibilityNodeInfoCompat.setHeading(true);
        }
    }

    public class d extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public static class e extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final TextView f;
        public final TextView g;
        public final TextView h;
        public final TextView i;
        public final RecyclerView j;
        public final LinearLayout k;
        public final LinearLayout l;
        public final LinearLayout m;
        public final LinearLayout n;
        public final LinearLayout o;

        public e(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.disclosure_id_label);
            this.b = (TextView) view.findViewById(R.id.disclosure_type_label);
            this.c = (TextView) view.findViewById(R.id.disclosure_ls_label);
            this.d = (TextView) view.findViewById(R.id.disclosure_domain_label);
            this.e = (TextView) view.findViewById(R.id.disclosure_purpose_label);
            this.f = (TextView) view.findViewById(R.id.disclosure_id_val);
            this.g = (TextView) view.findViewById(R.id.disclosure_type_val);
            this.h = (TextView) view.findViewById(R.id.disclosure_ls_val);
            this.i = (TextView) view.findViewById(R.id.disclosure_domain_val);
            this.j = view.findViewById(R.id.disclosure_purpose_listview);
            this.k = (LinearLayout) view.findViewById(R.id.disclosure_id_lyt);
            this.l = (LinearLayout) view.findViewById(R.id.disclosure_type_lyt);
            this.m = (LinearLayout) view.findViewById(R.id.disclosure_ls_lyt);
            this.n = (LinearLayout) view.findViewById(R.id.disclosure_domain_lyt);
            this.o = (LinearLayout) view.findViewById(R.id.disclosure_purpose_lyt);
        }
    }

    public static class f extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        public f(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.domain_label);
            this.b = (TextView) view.findViewById(R.id.domain_value);
            this.c = (TextView) view.findViewById(R.id.used_label);
            this.d = (TextView) view.findViewById(R.id.used_val);
        }
    }

    public static class g extends RecyclerView.ViewHolder {
        public final TextView a;

        public g(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_vd_purpose_item);
        }
    }

    public static class h extends RecyclerView.ViewHolder {
        public final TextView a;

        public h(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_vd_purpose_title);
        }
    }

    public l(JSONObject jSONObject, j0 j0Var, Context context) {
        this.b = jSONObject;
        this.d = j0Var;
        this.a = context;
    }

    public final void a(final f fVar, int i) {
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jSONArrayNames.optString(i));
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVarA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
            ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) fVar).itemView, new a());
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                if (!jSONObject.has("domain") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("domain"))) {
                    fVar.a.setVisibility(8);
                    fVar.b.setVisibility(8);
                } else {
                    TextView textView = fVar.a;
                    String str = eVarA.u;
                    String str2 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                        textView.setText(str);
                    }
                    textView.setTextColor(Color.parseColor(str2));
                    TextView textView2 = fVar.b;
                    String strOptString = jSONObject.optString("domain");
                    String str3 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                        textView2.setText(strOptString);
                    }
                    textView2.setTextColor(Color.parseColor(str3));
                }
                if (!jSONObject.has("use") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("use"))) {
                    fVar.c.setVisibility(8);
                    fVar.d.setVisibility(8);
                } else {
                    TextView textView3 = fVar.c;
                    String str4 = eVarA.x;
                    String str5 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                        textView3.setText(str4);
                    }
                    textView3.setTextColor(Color.parseColor(str5));
                    TextView textView4 = fVar.d;
                    String strOptString2 = jSONObject.optString("use");
                    String str6 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                        textView4.setText(strOptString2);
                    }
                    textView4.setTextColor(Color.parseColor(str6));
                }
            }
            ((RecyclerView.ViewHolder) fVar).itemView.setFocusable(true);
            ((RecyclerView.ViewHolder) fVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda3
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return this.f$0.a(fVar, view, i2, keyEvent);
                }
            });
        } catch (Exception e2) {
            C0160j.a(e2, new StringBuilder("Error on populating disclosures, err : "), 6, "OneTrust");
        }
    }

    public final int getItemCount() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    public final int getItemViewType(int i) {
        try {
            JSONArray jSONArrayNames = this.b.names();
            if (jSONArrayNames != null) {
                return this.b.getInt(jSONArrayNames.get(i).toString());
            }
            return 0;
        } catch (Exception e2) {
            C0160j.a(e2, new StringBuilder("error while getting view type "), 6, "OneTrust");
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            viewHolder.itemView.setNextFocusRightId(R.id.tv_btn_vl_confirm);
            viewHolder.itemView.setNextFocusLeftId(R.id.vl_focus_redirector);
            if (viewHolder.getAdapterPosition() == getItemCount() - 1) {
                View view = viewHolder.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = viewHolder.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == 1) {
            a((h) viewHolder, i);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                a((e) viewHolder, i);
                return;
            } else if (itemViewType == 4) {
                a((f) viewHolder, i);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        a((g) viewHolder, i);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new h(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_purpose_title_item, viewGroup, false));
        }
        if (i == 2) {
            return new g(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_purpose_item, viewGroup, false));
        }
        if (i == 3) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_disclosure_item, viewGroup, false));
        }
        if (i == 4) {
            return new f(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_domains_used_item, viewGroup, false));
        }
        if (i == 5) {
            return new g(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_standard_retention_item, viewGroup, false));
        }
        throw new RuntimeException("Invalid view type found");
    }

    public final boolean a(f fVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (fVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) fVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.ViewHolder) fVar).itemView.setFocusable(false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0323 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x033e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0344 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x034b A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0365 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0372 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x0377 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0379  */
    /* JADX WARN: Code duplicated, block: B:117:0x037b  */
    /* JADX WARN: Code duplicated, block: B:120:0x038a A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0390  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a0 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03a9 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f0 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f8 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0113 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0130  */
    /* JADX WARN: Code duplicated, block: B:37:0x0138 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x013f A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0159 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0166 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x016d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0170  */
    /* JADX WARN: Code duplicated, block: B:51:0x017e A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0189 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x018e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0199 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e1 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0200 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0207 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0221 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0228 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0241 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0248 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x025f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0265 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0272 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0274 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x027a A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0293 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02b4 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02be A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02c5 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02df A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0300 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0308 A[Catch: JSONException -> 0x040c, TryCatch #0 {JSONException -> 0x040c, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:26:0x00df, B:29:0x00f0, B:31:0x00ff, B:33:0x0113, B:42:0x0162, B:49:0x0172, B:51:0x017e, B:53:0x0189, B:55:0x018f, B:57:0x0199, B:59:0x019f, B:62:0x01ec, B:64:0x0200, B:66:0x020c, B:68:0x0221, B:70:0x022d, B:72:0x0241, B:74:0x024d, B:123:0x0394, B:125:0x03a0, B:127:0x03ae, B:126:0x03a9, B:78:0x0265, B:81:0x0274, B:83:0x027f, B:85:0x0293, B:95:0x02ef, B:98:0x0300, B:100:0x030f, B:102:0x0323, B:111:0x036e, B:118:0x037d, B:120:0x038a, B:104:0x0340, B:106:0x0344, B:108:0x0351, B:110:0x0365, B:107:0x034b, B:99:0x0308, B:82:0x027a, B:86:0x02b4, B:88:0x02be, B:90:0x02cb, B:92:0x02df, B:89:0x02c5, B:73:0x0248, B:69:0x0228, B:65:0x0207, B:61:0x01e1, B:35:0x0132, B:37:0x0138, B:39:0x0145, B:41:0x0159, B:38:0x013f, B:30:0x00f8, B:17:0x00a9, B:19:0x00af, B:21:0x00bc, B:23:0x00d0, B:20:0x00b6, B:12:0x006a), top: B:132:0x0031 }] */
    public final void a(e eVar, int i) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        boolean z2;
        SharedPreferences sharedPreferences2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        SharedPreferences sharedPreferences3;
        String string;
        final e eVar4;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar5;
        TextView textView;
        String str;
        TextView textView2;
        String strA;
        LinearLayout linearLayout;
        TextView textView3;
        String str2;
        TextView textView4;
        String strOptString;
        LinearLayout linearLayout2;
        TextView textView5;
        String str3;
        TextView textView6;
        String strOptString2;
        LinearLayout linearLayout3;
        TextView textView7;
        String str4;
        TextView textView8;
        Context context;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences4;
        boolean z3;
        TextView textView9;
        String str5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences5;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        SharedPreferences sharedPreferences6;
        String string2;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        String strA2;
        LinearLayout linearLayout4;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONArray jSONArrayOptJSONArray;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString3 = jSONArrayNames.optString(i);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVarA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
        String str6 = this.c.b;
        ((RecyclerView.ViewHolder) eVar).itemView.setFocusable(true);
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) eVar).itemView, new b());
        try {
            JSONObject jSONObject5 = new JSONObject(strOptString3);
            long jOptLong = jSONObject5.optLong("maxAgeSeconds");
            Context context2 = eVar.j.getContext();
            SharedPreferences sharedPreferences7 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z6 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z6) {
                if (z6) {
                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string3 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences7, string3);
                    hVar = null;
                    z = true;
                }
                hVar2 = hVar;
                sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z2) {
                    if (z2) {
                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        sharedPreferences2 = sharedPreferences7;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string4);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                        sharedPreferences3 = aVar;
                    } else if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                    string = sharedPreferences3.getString("OT_IAB_PURPOSES_TRANSLATED", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        jSONObject3 = new JSONObject(string);
                        if (jSONObject3.has("purposes")) {
                            jSONObject4 = jSONObject3.getJSONObject("purposes");
                        } else {
                            jSONObject4 = null;
                        }
                        jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) || com.onetrust.otpublishers.headless.Internal.a.a(jSONObject4)) {
                            eVar4 = eVar;
                            eVar5 = eVarA;
                        } else {
                            JSONArray jSONArray = new JSONArray();
                            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONArrayOptJSONArray, jSONArray, jSONObject4);
                            k kVar = new k(this.a, str6, jSONArray);
                            eVar4 = eVar;
                            eVar5 = eVarA;
                            eVar4.e.setText(eVar5.v);
                            eVar4.e.setTextColor(Color.parseColor(str6));
                            str6 = str6;
                            eVar4.j.setLayoutManager(new LinearLayoutManager(eVar4.j.getContext()));
                            eVar4.j.setAdapter(kVar);
                        }
                    } else {
                        eVar4 = eVar;
                        eVar5 = eVarA;
                        eVar4.o.setVisibility(8);
                    }
                    textView = eVar4.a;
                    str = eVar5.r;
                    textView2 = eVar4.f;
                    strA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONObject5);
                    linearLayout = eVar4.k;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                        textView.setText(str);
                        textView2.setText(strA);
                    } else {
                        linearLayout.setVisibility(8);
                    }
                    textView3 = eVar4.b;
                    str2 = eVar5.s;
                    textView4 = eVar4.g;
                    strOptString = jSONObject5.optString("type");
                    linearLayout2 = eVar4.l;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                        textView3.setText(str2);
                        textView4.setText(strOptString);
                    } else {
                        linearLayout2.setVisibility(8);
                    }
                    textView5 = eVar4.d;
                    str3 = eVar5.u;
                    textView6 = eVar4.i;
                    strOptString2 = jSONObject5.optString("domain");
                    linearLayout3 = eVar4.n;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                        textView5.setText(str3);
                        textView6.setText(strOptString2);
                    } else {
                        linearLayout3.setVisibility(8);
                    }
                    textView7 = eVar4.c;
                    str4 = eVar5.t;
                    textView8 = eVar4.h;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar = this.c;
                    context = ((RecyclerView.ViewHolder) eVar4).itemView.getContext();
                    jSONObject = dVar.a;
                    if (jSONObject != null) {
                        textView9 = textView8;
                    } else {
                        sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (!z3) {
                            if (z3) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                textView9 = textView8;
                                str5 = "OTCMP";
                                OTLogger.a(str5, 3, "activeprofileId = " + string5);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string5);
                                z4 = true;
                            } else {
                                textView9 = textView8;
                                str5 = "OTCMP";
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z4 = true;
                                } else {
                                    aVar2 = null;
                                    z4 = false;
                                }
                            }
                            hVar3 = null;
                        } else {
                            textView9 = textView8;
                            str5 = "OTCMP";
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z4 = true;
                            } else {
                                aVar2 = null;
                                z4 = false;
                                hVar3 = null;
                            }
                        }
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar2;
                        sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z5) {
                            if (z5) {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str5, 3, "activeprofileId = " + string6);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string6);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a && z4) {
                                sharedPreferences6 = aVar3;
                            } else if (z4) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                            string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                jSONObject2 = null;
                            } else {
                                jSONObject2 = new JSONObject(string2);
                            }
                            jSONObject = jSONObject2;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z4) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                        } else if (z4) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                        string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        jSONObject = jSONObject2;
                    }
                    strA2 = n.a(jOptLong, jSONObject);
                    linearLayout4 = eVar4.m;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strA2)) {
                        textView7.setText(str4);
                        textView9.setText(strA2);
                    } else {
                        linearLayout4.setVisibility(8);
                    }
                    eVar4.e.setTextColor(Color.parseColor(str6));
                    eVar4.a.setTextColor(Color.parseColor(str6));
                    eVar4.d.setTextColor(Color.parseColor(str6));
                    eVar4.c.setTextColor(Color.parseColor(str6));
                    eVar4.b.setTextColor(Color.parseColor(str6));
                    eVar4.f.setTextColor(Color.parseColor(str6));
                    eVar4.i.setTextColor(Color.parseColor(str6));
                    eVar4.h.setTextColor(Color.parseColor(str6));
                    eVar4.g.setTextColor(Color.parseColor(str6));
                    ((RecyclerView.ViewHolder) eVar4).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                            return this.f$0.a(eVar4, view, i2, keyEvent);
                        }
                    });
                }
                z = z;
                sharedPreferences2 = sharedPreferences7;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                } else if (z) {
                    sharedPreferences3 = hVar2;
                } else {
                    sharedPreferences3 = sharedPreferences2;
                }
                string = sharedPreferences3.getString("OT_IAB_PURPOSES_TRANSLATED", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject3 = new JSONObject(string);
                    if (jSONObject3.has("purposes")) {
                        jSONObject4 = jSONObject3.getJSONObject("purposes");
                    } else {
                        jSONObject4 = null;
                    }
                    jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                        eVar4 = eVar;
                        eVar5 = eVarA;
                    } else {
                        eVar4 = eVar;
                        eVar5 = eVarA;
                    }
                } else {
                    eVar4 = eVar;
                    eVar5 = eVarA;
                    eVar4.o.setVisibility(8);
                }
                textView = eVar4.a;
                str = eVar5.r;
                textView2 = eVar4.f;
                strA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONObject5);
                linearLayout = eVar4.k;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                    textView.setText(str);
                    textView2.setText(strA);
                } else {
                    linearLayout.setVisibility(8);
                }
                textView3 = eVar4.b;
                str2 = eVar5.s;
                textView4 = eVar4.g;
                strOptString = jSONObject5.optString("type");
                linearLayout2 = eVar4.l;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    textView3.setText(str2);
                    textView4.setText(strOptString);
                } else {
                    linearLayout2.setVisibility(8);
                }
                textView5 = eVar4.d;
                str3 = eVar5.u;
                textView6 = eVar4.i;
                strOptString2 = jSONObject5.optString("domain");
                linearLayout3 = eVar4.n;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    textView5.setText(str3);
                    textView6.setText(strOptString2);
                } else {
                    linearLayout3.setVisibility(8);
                }
                textView7 = eVar4.c;
                str4 = eVar5.t;
                textView8 = eVar4.h;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar2 = this.c;
                context = ((RecyclerView.ViewHolder) eVar4).itemView.getContext();
                jSONObject = dVar2.a;
                if (jSONObject != null) {
                    textView9 = textView8;
                } else {
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (!z3) {
                        if (z3) {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string7 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            textView9 = textView8;
                            str5 = "OTCMP";
                            OTLogger.a(str5, 3, "activeprofileId = " + string7);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string7);
                            z4 = true;
                        } else {
                            textView9 = textView8;
                            str5 = "OTCMP";
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z4 = true;
                            } else {
                                aVar2 = null;
                                z4 = false;
                            }
                        }
                        hVar3 = null;
                    } else {
                        textView9 = textView8;
                        str5 = "OTCMP";
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                            hVar3 = null;
                        }
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4 = aVar2;
                    sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z5) {
                        if (z5) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string8 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str5, 3, "activeprofileId = " + string8);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string8);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z4) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                        } else if (z4) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                        string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        jSONObject = jSONObject2;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (z4) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                    } else if (z4) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences4;
                    }
                    string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObject = jSONObject2;
                }
                strA2 = n.a(jOptLong, jSONObject);
                linearLayout4 = eVar4.m;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA2)) {
                    textView7.setText(str4);
                    textView9.setText(strA2);
                } else {
                    linearLayout4.setVisibility(8);
                }
                eVar4.e.setTextColor(Color.parseColor(str6));
                eVar4.a.setTextColor(Color.parseColor(str6));
                eVar4.d.setTextColor(Color.parseColor(str6));
                eVar4.c.setTextColor(Color.parseColor(str6));
                eVar4.b.setTextColor(Color.parseColor(str6));
                eVar4.f.setTextColor(Color.parseColor(str6));
                eVar4.i.setTextColor(Color.parseColor(str6));
                eVar4.h.setTextColor(Color.parseColor(str6));
                eVar4.g.setTextColor(Color.parseColor(str6));
                ((RecyclerView.ViewHolder) eVar4).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                        return this.f$0.a(eVar4, view, i2, keyEvent);
                    }
                });
            }
            eVarA = eVarA;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                hVar = null;
                z = false;
            }
            aVar = null;
            hVar2 = hVar;
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z2) {
                if (z2) {
                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar10 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar10.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    sharedPreferences2 = sharedPreferences7;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string9);
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                } else if (z) {
                    sharedPreferences3 = hVar2;
                } else {
                    sharedPreferences3 = sharedPreferences2;
                }
                string = sharedPreferences3.getString("OT_IAB_PURPOSES_TRANSLATED", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject3 = new JSONObject(string);
                    if (jSONObject3.has("purposes")) {
                        jSONObject4 = jSONObject3.getJSONObject("purposes");
                    } else {
                        jSONObject4 = null;
                    }
                    jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                        eVar4 = eVar;
                        eVar5 = eVarA;
                    } else {
                        eVar4 = eVar;
                        eVar5 = eVarA;
                    }
                } else {
                    eVar4 = eVar;
                    eVar5 = eVarA;
                    eVar4.o.setVisibility(8);
                }
                textView = eVar4.a;
                str = eVar5.r;
                textView2 = eVar4.f;
                strA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONObject5);
                linearLayout = eVar4.k;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                    textView.setText(str);
                    textView2.setText(strA);
                } else {
                    linearLayout.setVisibility(8);
                }
                textView3 = eVar4.b;
                str2 = eVar5.s;
                textView4 = eVar4.g;
                strOptString = jSONObject5.optString("type");
                linearLayout2 = eVar4.l;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    textView3.setText(str2);
                    textView4.setText(strOptString);
                } else {
                    linearLayout2.setVisibility(8);
                }
                textView5 = eVar4.d;
                str3 = eVar5.u;
                textView6 = eVar4.i;
                strOptString2 = jSONObject5.optString("domain");
                linearLayout3 = eVar4.n;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    textView5.setText(str3);
                    textView6.setText(strOptString2);
                } else {
                    linearLayout3.setVisibility(8);
                }
                textView7 = eVar4.c;
                str4 = eVar5.t;
                textView8 = eVar4.h;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar3 = this.c;
                context = ((RecyclerView.ViewHolder) eVar4).itemView.getContext();
                jSONObject = dVar3.a;
                if (jSONObject != null) {
                    textView9 = textView8;
                } else {
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (!z3) {
                        if (z3) {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            textView9 = textView8;
                            str5 = "OTCMP";
                            OTLogger.a(str5, 3, "activeprofileId = " + string10);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string10);
                            z4 = true;
                        } else {
                            textView9 = textView8;
                            str5 = "OTCMP";
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z4 = true;
                            } else {
                                aVar2 = null;
                                z4 = false;
                            }
                        }
                        hVar3 = null;
                    } else {
                        textView9 = textView8;
                        str5 = "OTCMP";
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                            hVar3 = null;
                        }
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = aVar2;
                    sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z5) {
                        if (z5) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string11 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str5, 3, "activeprofileId = " + string11);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string11);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (z4) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                        } else if (z4) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                        string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        jSONObject = jSONObject2;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (z4) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                    } else if (z4) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences4;
                    }
                    string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObject = jSONObject2;
                }
                strA2 = n.a(jOptLong, jSONObject);
                linearLayout4 = eVar4.m;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA2)) {
                    textView7.setText(str4);
                    textView9.setText(strA2);
                } else {
                    linearLayout4.setVisibility(8);
                }
                eVar4.e.setTextColor(Color.parseColor(str6));
                eVar4.a.setTextColor(Color.parseColor(str6));
                eVar4.d.setTextColor(Color.parseColor(str6));
                eVar4.c.setTextColor(Color.parseColor(str6));
                eVar4.b.setTextColor(Color.parseColor(str6));
                eVar4.f.setTextColor(Color.parseColor(str6));
                eVar4.i.setTextColor(Color.parseColor(str6));
                eVar4.h.setTextColor(Color.parseColor(str6));
                eVar4.g.setTextColor(Color.parseColor(str6));
                ((RecyclerView.ViewHolder) eVar4).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                        return this.f$0.a(eVar4, view, i2, keyEvent);
                    }
                });
            }
            z = z;
            sharedPreferences2 = sharedPreferences7;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z) {
                    sharedPreferences3 = hVar2;
                } else {
                    sharedPreferences3 = sharedPreferences2;
                }
            } else if (z) {
                sharedPreferences3 = hVar2;
            } else {
                sharedPreferences3 = sharedPreferences2;
            }
            string = sharedPreferences3.getString("OT_IAB_PURPOSES_TRANSLATED", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject3 = new JSONObject(string);
                if (jSONObject3.has("purposes")) {
                    jSONObject4 = jSONObject3.getJSONObject("purposes");
                } else {
                    jSONObject4 = null;
                }
                jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                    eVar4 = eVar;
                    eVar5 = eVarA;
                } else {
                    eVar4 = eVar;
                    eVar5 = eVarA;
                }
            } else {
                eVar4 = eVar;
                eVar5 = eVarA;
                eVar4.o.setVisibility(8);
            }
            textView = eVar4.a;
            str = eVar5.r;
            textView2 = eVar4.f;
            strA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONObject5);
            linearLayout = eVar4.k;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                textView.setText(str);
                textView2.setText(strA);
            } else {
                linearLayout.setVisibility(8);
            }
            textView3 = eVar4.b;
            str2 = eVar5.s;
            textView4 = eVar4.g;
            strOptString = jSONObject5.optString("type");
            linearLayout2 = eVar4.l;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                textView3.setText(str2);
                textView4.setText(strOptString);
            } else {
                linearLayout2.setVisibility(8);
            }
            textView5 = eVar4.d;
            str3 = eVar5.u;
            textView6 = eVar4.i;
            strOptString2 = jSONObject5.optString("domain");
            linearLayout3 = eVar4.n;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                textView5.setText(str3);
                textView6.setText(strOptString2);
            } else {
                linearLayout3.setVisibility(8);
            }
            textView7 = eVar4.c;
            str4 = eVar5.t;
            textView8 = eVar4.h;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar4 = this.c;
            context = ((RecyclerView.ViewHolder) eVar4).itemView.getContext();
            jSONObject = dVar4.a;
            if (jSONObject != null) {
                textView9 = textView8;
            } else {
                sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (!z3) {
                    if (z3) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string12 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        textView9 = textView8;
                        str5 = "OTCMP";
                        OTLogger.a(str5, 3, "activeprofileId = " + string12);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string12);
                        z4 = true;
                    } else {
                        textView9 = textView8;
                        str5 = "OTCMP";
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                        }
                    }
                    hVar3 = null;
                } else {
                    textView9 = textView8;
                    str5 = "OTCMP";
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z4 = true;
                    } else {
                        aVar2 = null;
                        z4 = false;
                        hVar3 = null;
                    }
                }
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6 = aVar2;
                sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z5 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z5) {
                    if (z5) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string13 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a(str5, 3, "activeprofileId = " + string13);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string13);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (z4) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences4;
                        }
                    } else if (z4) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences4;
                    }
                    string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObject = jSONObject2;
                } else {
                    sharedPreferences4 = sharedPreferences4;
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z4) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences4;
                    }
                } else if (z4) {
                    sharedPreferences6 = hVar3;
                } else {
                    sharedPreferences6 = sharedPreferences4;
                }
                string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    jSONObject2 = new JSONObject(string2);
                } else {
                    jSONObject2 = null;
                }
                jSONObject = jSONObject2;
            }
            strA2 = n.a(jOptLong, jSONObject);
            linearLayout4 = eVar4.m;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strA2)) {
                textView7.setText(str4);
                textView9.setText(strA2);
            } else {
                linearLayout4.setVisibility(8);
            }
            eVar4.e.setTextColor(Color.parseColor(str6));
            eVar4.a.setTextColor(Color.parseColor(str6));
            eVar4.d.setTextColor(Color.parseColor(str6));
            eVar4.c.setTextColor(Color.parseColor(str6));
            eVar4.b.setTextColor(Color.parseColor(str6));
            eVar4.f.setTextColor(Color.parseColor(str6));
            eVar4.i.setTextColor(Color.parseColor(str6));
            eVar4.h.setTextColor(Color.parseColor(str6));
            eVar4.g.setTextColor(Color.parseColor(str6));
            ((RecyclerView.ViewHolder) eVar4).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return this.f$0.a(eVar4, view, i2, keyEvent);
                }
            });
        } catch (JSONException e2) {
            C0161k.a(e2, new StringBuilder("exception thrown while populating disclosure items, err : "), 6, "OneTrust");
        }
    }

    public final boolean a(e eVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (eVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.ViewHolder) eVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(final h hVar, int i) {
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        hVar.a.setText(jSONArrayNames.optString(i));
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) hVar).itemView, new c());
        hVar.a.setTextColor(Color.parseColor(this.c.b));
        ((RecyclerView.ViewHolder) hVar).itemView.setFocusable(true);
        ((RecyclerView.ViewHolder) hVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.f$0.a(hVar, view, i2, keyEvent);
            }
        });
    }

    public final boolean a(h hVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (hVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) hVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.ViewHolder) hVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(final g gVar, int i) {
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        gVar.a.setText(jSONArrayNames.optString(i));
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) gVar).itemView, new d());
        gVar.a.setTextColor(Color.parseColor(this.c.b));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(gVar.a, this.c.b);
        ((RecyclerView.ViewHolder) gVar).itemView.setFocusable(true);
        ((RecyclerView.ViewHolder) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.l$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.f$0.a(gVar, view, i2, keyEvent);
            }
        });
    }

    public final boolean a(g gVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (gVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) gVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.ViewHolder) gVar).itemView.setFocusable(false);
        return true;
    }
}
