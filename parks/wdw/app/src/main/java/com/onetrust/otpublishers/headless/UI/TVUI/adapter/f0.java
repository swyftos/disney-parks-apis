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
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.b3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends RecyclerView.h<RecyclerView.g0> {
    public final Context a;
    public JSONObject b;
    public final com.onetrust.otpublishers.headless.UI.TVUI.datautils.d c = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
    public final b3 d;

    public class a extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
        }
    }

    public class b extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
        }
    }

    public class c extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
            jVar.E0(true);
        }
    }

    public class d extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
        }
    }

    public static class e extends RecyclerView.g0 {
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
            this.a = (TextView) view.findViewById(mi0.d.disclosure_id_label);
            this.b = (TextView) view.findViewById(mi0.d.disclosure_type_label);
            this.c = (TextView) view.findViewById(mi0.d.disclosure_ls_label);
            this.d = (TextView) view.findViewById(mi0.d.disclosure_domain_label);
            this.e = (TextView) view.findViewById(mi0.d.disclosure_purpose_label);
            this.f = (TextView) view.findViewById(mi0.d.disclosure_id_val);
            this.g = (TextView) view.findViewById(mi0.d.disclosure_type_val);
            this.h = (TextView) view.findViewById(mi0.d.disclosure_ls_val);
            this.i = (TextView) view.findViewById(mi0.d.disclosure_domain_val);
            this.j = view.findViewById(mi0.d.disclosure_purpose_listview);
            this.k = (LinearLayout) view.findViewById(mi0.d.disclosure_id_lyt);
            this.l = (LinearLayout) view.findViewById(mi0.d.disclosure_type_lyt);
            this.m = (LinearLayout) view.findViewById(mi0.d.disclosure_ls_lyt);
            this.n = (LinearLayout) view.findViewById(mi0.d.disclosure_domain_lyt);
            this.o = (LinearLayout) view.findViewById(mi0.d.disclosure_purpose_lyt);
        }
    }

    public static class f extends RecyclerView.g0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        public f(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.domain_label);
            this.b = (TextView) view.findViewById(mi0.d.domain_value);
            this.c = (TextView) view.findViewById(mi0.d.used_label);
            this.d = (TextView) view.findViewById(mi0.d.used_val);
        }
    }

    public static class g extends RecyclerView.g0 {
        public final TextView a;

        public g(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.tv_vd_purpose_item);
        }
    }

    public static class h extends RecyclerView.g0 {
        public final TextView a;

        public h(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.tv_vd_purpose_title);
        }
    }

    public f0(JSONObject jSONObject, b3 b3Var, Context context) {
        this.b = jSONObject;
        this.d = b3Var;
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0300 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0308 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0323 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x033d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0343 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x034a A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0364 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0371 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x0376 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0378  */
    /* JADX WARN: Code duplicated, block: B:119:0x037a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0389 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x038f  */
    /* JADX WARN: Code duplicated, block: B:127:0x039f A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x03a8 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00fa A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0115 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0134  */
    /* JADX WARN: Code duplicated, block: B:39:0x013b A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0142 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x015c A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0169 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0170  */
    /* JADX WARN: Code duplicated, block: B:50:0x0173  */
    /* JADX WARN: Code duplicated, block: B:53:0x0181 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x018c A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0191  */
    /* JADX WARN: Code duplicated, block: B:59:0x019c A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e2 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0201 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0208 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0221 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0228 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0241 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0248 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x025f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0265 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0272 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0274 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x027a A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0293 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02b4 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02be A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02c5 A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02df A[Catch: JSONException -> 0x040b, TryCatch #0 {JSONException -> 0x040b, blocks: (B:6:0x0031, B:11:0x0063, B:13:0x0072, B:15:0x0086, B:27:0x00e1, B:30:0x00f2, B:32:0x0101, B:34:0x0115, B:44:0x0165, B:51:0x0175, B:53:0x0181, B:55:0x018c, B:57:0x0192, B:59:0x019c, B:61:0x01a2, B:64:0x01ed, B:66:0x0201, B:68:0x020d, B:70:0x0221, B:72:0x022d, B:74:0x0241, B:76:0x024d, B:125:0x0393, B:127:0x039f, B:129:0x03ad, B:128:0x03a8, B:80:0x0265, B:83:0x0274, B:85:0x027f, B:87:0x0293, B:97:0x02ef, B:100:0x0300, B:102:0x030f, B:104:0x0323, B:113:0x036d, B:120:0x037c, B:122:0x0389, B:106:0x033f, B:108:0x0343, B:110:0x0350, B:112:0x0364, B:109:0x034a, B:101:0x0308, B:84:0x027a, B:89:0x02b4, B:91:0x02be, B:93:0x02cb, B:95:0x02df, B:92:0x02c5, B:75:0x0248, B:71:0x0228, B:67:0x0208, B:63:0x01e2, B:37:0x0137, B:39:0x013b, B:41:0x0148, B:43:0x015c, B:40:0x0142, B:31:0x00fa, B:18:0x00ac, B:20:0x00b0, B:22:0x00bd, B:24:0x00d1, B:21:0x00b7, B:12:0x006a), top: B:134:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fe A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0323, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0115, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0293, please report this as an issue */
    public final void b0(e eVar, int i) {
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        boolean z2;
        SharedPreferences sharedPreferences2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences3;
        String string;
        final e eVar3;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar4;
        TextView textView;
        String str;
        TextView textView2;
        String strB;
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
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences5;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        SharedPreferences sharedPreferences6;
        String string2;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        String strE;
        LinearLayout linearLayout4;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONArray jSONArrayOptJSONArray;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString3 = jSONArrayNames.optString(i);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVarA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
        String str6 = this.c.b;
        ((RecyclerView.g0) eVar).itemView.setFocusable(true);
        r0.n0(((RecyclerView.g0) eVar).itemView, new b());
        try {
            JSONObject jSONObject5 = new JSONObject(strOptString3);
            long jOptLong = jSONObject5.optLong("maxAgeSeconds");
            Context context2 = eVar.j.getContext();
            SharedPreferences sharedPreferences7 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z6) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string3 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences7, string3);
                    hVar = null;
                    z = true;
                }
                hVar2 = hVar;
                sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (z2) {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        sharedPreferences2 = sharedPreferences7;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string4);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences3 = aVar;
                    } else if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences2;
                    }
                    string = sharedPreferences3.getString("OT_IAB_PURPOSES_TRANSLATED", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        eVar3 = eVar;
                        eVar4 = eVarA;
                        eVar3.o.setVisibility(8);
                    } else {
                        jSONObject3 = new JSONObject(string);
                        if (jSONObject3.has("purposes")) {
                            jSONObject4 = jSONObject3.getJSONObject("purposes");
                        } else {
                            jSONObject4 = null;
                        }
                        jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                        if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray) || com.onetrust.otpublishers.headless.Internal.a.d(jSONObject4)) {
                            eVar3 = eVar;
                            eVar4 = eVarA;
                        } else {
                            JSONArray jSONArray = new JSONArray();
                            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.e(jSONArrayOptJSONArray, jSONArray, jSONObject4);
                            a0 a0Var = new a0(this.a, str6, jSONArray);
                            eVar3 = eVar;
                            eVar4 = eVarA;
                            eVar3.e.setText(eVar4.v);
                            eVar3.e.setTextColor(Color.parseColor(str6));
                            RecyclerView recyclerView = eVar3.j;
                            str6 = str6;
                            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                            eVar3.j.setAdapter(a0Var);
                        }
                    }
                    textView = eVar3.a;
                    str = eVar4.r;
                    textView2 = eVar3.f;
                    strB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.b(jSONObject5);
                    linearLayout = eVar3.k;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                        linearLayout.setVisibility(8);
                    } else {
                        textView.setText(str);
                        textView2.setText(strB);
                    }
                    textView3 = eVar3.b;
                    str2 = eVar4.s;
                    textView4 = eVar3.g;
                    strOptString = jSONObject5.optString("type");
                    linearLayout2 = eVar3.l;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                        linearLayout2.setVisibility(8);
                    } else {
                        textView3.setText(str2);
                        textView4.setText(strOptString);
                    }
                    textView5 = eVar3.d;
                    str3 = eVar4.u;
                    textView6 = eVar3.i;
                    strOptString2 = jSONObject5.optString("domain");
                    linearLayout3 = eVar3.n;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        linearLayout3.setVisibility(8);
                    } else {
                        textView5.setText(str3);
                        textView6.setText(strOptString2);
                    }
                    textView7 = eVar3.c;
                    str4 = eVar4.t;
                    textView8 = eVar3.h;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar = this.c;
                    context = ((RecyclerView.g0) eVar3).itemView.getContext();
                    jSONObject = dVar.a;
                    if (jSONObject != null) {
                        textView9 = textView8;
                    } else {
                        sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                textView9 = textView8;
                                str5 = "OTCMP";
                                OTLogger.a(str5, 3, "activeprofileId = " + string5);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string5);
                                z4 = true;
                            } else {
                                textView9 = textView8;
                                str5 = "OTCMP";
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                        z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z5) {
                            if (z5) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a(str5, 3, "activeprofileId = " + string6);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string6);
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                                sharedPreferences6 = aVar3;
                            } else if (z4) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences4;
                            }
                            string2 = sharedPreferences6.getString("OTT_PC_DATA", null);
                            if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                jSONObject2 = null;
                            } else {
                                jSONObject2 = new JSONObject(string2);
                            }
                            jSONObject = jSONObject2;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        jSONObject = jSONObject2;
                    }
                    strE = com.onetrust.otpublishers.headless.UI.Helper.m.e(jOptLong, jSONObject);
                    linearLayout4 = eVar3.m;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                        linearLayout4.setVisibility(8);
                    } else {
                        textView7.setText(str4);
                        textView9.setText(strE);
                    }
                    eVar3.e.setTextColor(Color.parseColor(str6));
                    eVar3.a.setTextColor(Color.parseColor(str6));
                    eVar3.d.setTextColor(Color.parseColor(str6));
                    eVar3.c.setTextColor(Color.parseColor(str6));
                    eVar3.b.setTextColor(Color.parseColor(str6));
                    eVar3.f.setTextColor(Color.parseColor(str6));
                    eVar3.i.setTextColor(Color.parseColor(str6));
                    eVar3.h.setTextColor(Color.parseColor(str6));
                    eVar3.g.setTextColor(Color.parseColor(str6));
                    ((RecyclerView.g0) eVar3).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d0
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                            return this.a.f0(eVar3, view, i2, keyEvent);
                        }
                    });
                }
                z = z;
                sharedPreferences2 = sharedPreferences7;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject3 = new JSONObject(string);
                    if (jSONObject3.has("purposes")) {
                        jSONObject4 = jSONObject3.getJSONObject("purposes");
                    } else {
                        jSONObject4 = null;
                    }
                    jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                    if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                        eVar3 = eVar;
                        eVar4 = eVarA;
                    } else {
                        eVar3 = eVar;
                        eVar4 = eVarA;
                    }
                } else {
                    eVar3 = eVar;
                    eVar4 = eVarA;
                    eVar3.o.setVisibility(8);
                }
                textView = eVar3.a;
                str = eVar4.r;
                textView2 = eVar3.f;
                strB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.b(jSONObject5);
                linearLayout = eVar3.k;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                    textView.setText(str);
                    textView2.setText(strB);
                } else {
                    linearLayout.setVisibility(8);
                }
                textView3 = eVar3.b;
                str2 = eVar4.s;
                textView4 = eVar3.g;
                strOptString = jSONObject5.optString("type");
                linearLayout2 = eVar3.l;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    textView3.setText(str2);
                    textView4.setText(strOptString);
                } else {
                    linearLayout2.setVisibility(8);
                }
                textView5 = eVar3.d;
                str3 = eVar4.u;
                textView6 = eVar3.i;
                strOptString2 = jSONObject5.optString("domain");
                linearLayout3 = eVar3.n;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    textView5.setText(str3);
                    textView6.setText(strOptString2);
                } else {
                    linearLayout3.setVisibility(8);
                }
                textView7 = eVar3.c;
                str4 = eVar4.t;
                textView8 = eVar3.h;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar2 = this.c;
                context = ((RecyclerView.g0) eVar3).itemView.getContext();
                jSONObject = dVar2.a;
                if (jSONObject != null) {
                    textView9 = textView8;
                } else {
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        textView9 = textView8;
                        str5 = "OTCMP";
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                            hVar3 = null;
                        }
                    } else {
                        if (z3) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string7 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            textView9 = textView8;
                            str5 = "OTCMP";
                            OTLogger.a(str5, 3, "activeprofileId = " + string7);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string7);
                            z4 = true;
                        } else {
                            textView9 = textView8;
                            str5 = "OTCMP";
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z4 = true;
                            } else {
                                aVar2 = null;
                                z4 = false;
                            }
                        }
                        hVar3 = null;
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4 = aVar2;
                    sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z5) {
                        if (z5) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string8 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str5, 3, "activeprofileId = " + string8);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string8);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        jSONObject = jSONObject2;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObject = jSONObject2;
                }
                strE = com.onetrust.otpublishers.headless.UI.Helper.m.e(jOptLong, jSONObject);
                linearLayout4 = eVar3.m;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                    textView7.setText(str4);
                    textView9.setText(strE);
                } else {
                    linearLayout4.setVisibility(8);
                }
                eVar3.e.setTextColor(Color.parseColor(str6));
                eVar3.a.setTextColor(Color.parseColor(str6));
                eVar3.d.setTextColor(Color.parseColor(str6));
                eVar3.c.setTextColor(Color.parseColor(str6));
                eVar3.b.setTextColor(Color.parseColor(str6));
                eVar3.f.setTextColor(Color.parseColor(str6));
                eVar3.i.setTextColor(Color.parseColor(str6));
                eVar3.h.setTextColor(Color.parseColor(str6));
                eVar3.g.setTextColor(Color.parseColor(str6));
                ((RecyclerView.g0) eVar3).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d0
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                        return this.a.f0(eVar3, view, i2, keyEvent);
                    }
                });
            }
            eVarA = eVarA;
            if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                hVar = null;
                z = false;
            }
            aVar = null;
            hVar2 = hVar;
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (z2) {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    sharedPreferences2 = sharedPreferences7;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string9);
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject3 = new JSONObject(string);
                    if (jSONObject3.has("purposes")) {
                        jSONObject4 = jSONObject3.getJSONObject("purposes");
                    } else {
                        jSONObject4 = null;
                    }
                    jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                    if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                        eVar3 = eVar;
                        eVar4 = eVarA;
                    } else {
                        eVar3 = eVar;
                        eVar4 = eVarA;
                    }
                } else {
                    eVar3 = eVar;
                    eVar4 = eVarA;
                    eVar3.o.setVisibility(8);
                }
                textView = eVar3.a;
                str = eVar4.r;
                textView2 = eVar3.f;
                strB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.b(jSONObject5);
                linearLayout = eVar3.k;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                    textView.setText(str);
                    textView2.setText(strB);
                } else {
                    linearLayout.setVisibility(8);
                }
                textView3 = eVar3.b;
                str2 = eVar4.s;
                textView4 = eVar3.g;
                strOptString = jSONObject5.optString("type");
                linearLayout2 = eVar3.l;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    textView3.setText(str2);
                    textView4.setText(strOptString);
                } else {
                    linearLayout2.setVisibility(8);
                }
                textView5 = eVar3.d;
                str3 = eVar4.u;
                textView6 = eVar3.i;
                strOptString2 = jSONObject5.optString("domain");
                linearLayout3 = eVar3.n;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    textView5.setText(str3);
                    textView6.setText(strOptString2);
                } else {
                    linearLayout3.setVisibility(8);
                }
                textView7 = eVar3.c;
                str4 = eVar4.t;
                textView8 = eVar3.h;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar3 = this.c;
                context = ((RecyclerView.g0) eVar3).itemView.getContext();
                jSONObject = dVar3.a;
                if (jSONObject != null) {
                    textView9 = textView8;
                } else {
                    sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        textView9 = textView8;
                        str5 = "OTCMP";
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                            hVar3 = null;
                        }
                    } else {
                        if (z3) {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            textView9 = textView8;
                            str5 = "OTCMP";
                            OTLogger.a(str5, 3, "activeprofileId = " + string10);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string10);
                            z4 = true;
                        } else {
                            textView9 = textView8;
                            str5 = "OTCMP";
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z4 = true;
                            } else {
                                aVar2 = null;
                                z4 = false;
                            }
                        }
                        hVar3 = null;
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = aVar2;
                    sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z5) {
                        if (z5) {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string11 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a(str5, 3, "activeprofileId = " + string11);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string11);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        jSONObject = jSONObject2;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObject = jSONObject2;
                }
                strE = com.onetrust.otpublishers.headless.UI.Helper.m.e(jOptLong, jSONObject);
                linearLayout4 = eVar3.m;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                    textView7.setText(str4);
                    textView9.setText(strE);
                } else {
                    linearLayout4.setVisibility(8);
                }
                eVar3.e.setTextColor(Color.parseColor(str6));
                eVar3.a.setTextColor(Color.parseColor(str6));
                eVar3.d.setTextColor(Color.parseColor(str6));
                eVar3.c.setTextColor(Color.parseColor(str6));
                eVar3.b.setTextColor(Color.parseColor(str6));
                eVar3.f.setTextColor(Color.parseColor(str6));
                eVar3.i.setTextColor(Color.parseColor(str6));
                eVar3.h.setTextColor(Color.parseColor(str6));
                eVar3.g.setTextColor(Color.parseColor(str6));
                ((RecyclerView.g0) eVar3).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d0
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                        return this.a.f0(eVar3, view, i2, keyEvent);
                    }
                });
            }
            z = z;
            sharedPreferences2 = sharedPreferences7;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject3 = new JSONObject(string);
                if (jSONObject3.has("purposes")) {
                    jSONObject4 = jSONObject3.getJSONObject("purposes");
                } else {
                    jSONObject4 = null;
                }
                jSONArrayOptJSONArray = jSONObject5.optJSONArray("purposes");
                if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                    eVar3 = eVar;
                    eVar4 = eVarA;
                } else {
                    eVar3 = eVar;
                    eVar4 = eVarA;
                }
            } else {
                eVar3 = eVar;
                eVar4 = eVarA;
                eVar3.o.setVisibility(8);
            }
            textView = eVar3.a;
            str = eVar4.r;
            textView2 = eVar3.f;
            strB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.b(jSONObject5);
            linearLayout = eVar3.k;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strB)) {
                textView.setText(str);
                textView2.setText(strB);
            } else {
                linearLayout.setVisibility(8);
            }
            textView3 = eVar3.b;
            str2 = eVar4.s;
            textView4 = eVar3.g;
            strOptString = jSONObject5.optString("type");
            linearLayout2 = eVar3.l;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                textView3.setText(str2);
                textView4.setText(strOptString);
            } else {
                linearLayout2.setVisibility(8);
            }
            textView5 = eVar3.d;
            str3 = eVar4.u;
            textView6 = eVar3.i;
            strOptString2 = jSONObject5.optString("domain");
            linearLayout3 = eVar3.n;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                textView5.setText(str3);
                textView6.setText(strOptString2);
            } else {
                linearLayout3.setVisibility(8);
            }
            textView7 = eVar3.c;
            str4 = eVar4.t;
            textView8 = eVar3.h;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.d dVar4 = this.c;
            context = ((RecyclerView.g0) eVar3).itemView.getContext();
            jSONObject = dVar4.a;
            if (jSONObject != null) {
                textView9 = textView8;
            } else {
                sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    textView9 = textView8;
                    str5 = "OTCMP";
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z4 = true;
                    } else {
                        aVar2 = null;
                        z4 = false;
                        hVar3 = null;
                    }
                } else {
                    if (z3) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string12 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        textView9 = textView8;
                        str5 = "OTCMP";
                        OTLogger.a(str5, 3, "activeprofileId = " + string12);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string12);
                        z4 = true;
                    } else {
                        textView9 = textView8;
                        str5 = "OTCMP";
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                        }
                    }
                    hVar3 = null;
                }
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6 = aVar2;
                sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z5) {
                    if (z5) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string13 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a(str5, 3, "activeprofileId = " + string13);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string13);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    jSONObject = jSONObject2;
                } else {
                    sharedPreferences4 = sharedPreferences4;
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    jSONObject2 = new JSONObject(string2);
                } else {
                    jSONObject2 = null;
                }
                jSONObject = jSONObject2;
            }
            strE = com.onetrust.otpublishers.headless.UI.Helper.m.e(jOptLong, jSONObject);
            linearLayout4 = eVar3.m;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                textView7.setText(str4);
                textView9.setText(strE);
            } else {
                linearLayout4.setVisibility(8);
            }
            eVar3.e.setTextColor(Color.parseColor(str6));
            eVar3.a.setTextColor(Color.parseColor(str6));
            eVar3.d.setTextColor(Color.parseColor(str6));
            eVar3.c.setTextColor(Color.parseColor(str6));
            eVar3.b.setTextColor(Color.parseColor(str6));
            eVar3.f.setTextColor(Color.parseColor(str6));
            eVar3.i.setTextColor(Color.parseColor(str6));
            eVar3.h.setTextColor(Color.parseColor(str6));
            eVar3.g.setTextColor(Color.parseColor(str6));
            ((RecyclerView.g0) eVar3).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.d0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return this.a.f0(eVar3, view, i2, keyEvent);
                }
            });
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e2, new StringBuilder("exception thrown while populating disclosure items, err : "), 6, "OneTrust");
        }
    }

    public final void c0(final f fVar, int i) {
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jSONArrayNames.optString(i));
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVarA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
            r0.n0(((RecyclerView.g0) fVar).itemView, new a());
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                if (!jSONObject.has("domain") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("domain"))) {
                    fVar.a.setVisibility(8);
                    fVar.b.setVisibility(8);
                } else {
                    TextView textView = fVar.a;
                    String str = eVarA.u;
                    String str2 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                        textView.setText(str);
                    }
                    textView.setTextColor(Color.parseColor(str2));
                    TextView textView2 = fVar.b;
                    String strOptString = jSONObject.optString("domain");
                    String str3 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                        textView2.setText(strOptString);
                    }
                    textView2.setTextColor(Color.parseColor(str3));
                }
                if (!jSONObject.has("use") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("use"))) {
                    fVar.c.setVisibility(8);
                    fVar.d.setVisibility(8);
                } else {
                    TextView textView3 = fVar.c;
                    String str4 = eVarA.x;
                    String str5 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                        textView3.setText(str4);
                    }
                    textView3.setTextColor(Color.parseColor(str5));
                    TextView textView4 = fVar.d;
                    String strOptString2 = jSONObject.optString("use");
                    String str6 = this.c.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        textView4.setText(strOptString2);
                    }
                    textView4.setTextColor(Color.parseColor(str6));
                }
            }
            ((RecyclerView.g0) fVar).itemView.setFocusable(true);
            ((RecyclerView.g0) fVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.e0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return this.a.g0(fVar, view, i2, keyEvent);
                }
            });
        } catch (Exception e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e2, new StringBuilder("Error on populating disclosures, err : "), 6, "OneTrust");
        }
    }

    public final void d0(final g gVar, int i) {
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        gVar.a.setText(jSONArrayNames.optString(i));
        r0.n0(((RecyclerView.g0) gVar).itemView, new d());
        gVar.a.setTextColor(Color.parseColor(this.c.b));
        com.onetrust.otpublishers.headless.UI.Helper.j.d(gVar.a, this.c.b);
        ((RecyclerView.g0) gVar).itemView.setFocusable(true);
        ((RecyclerView.g0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.c0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.a.h0(gVar, view, i2, keyEvent);
            }
        });
    }

    public final void e0(final h hVar, int i) {
        JSONArray jSONArrayNames = this.b.names();
        if (jSONArrayNames == null) {
            return;
        }
        hVar.a.setText(jSONArrayNames.optString(i));
        r0.n0(((RecyclerView.g0) hVar).itemView, new c());
        hVar.a.setTextColor(Color.parseColor(this.c.b));
        ((RecyclerView.g0) hVar).itemView.setFocusable(true);
        ((RecyclerView.g0) hVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.b0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return this.a.i0(hVar, view, i2, keyEvent);
            }
        });
    }

    public final boolean f0(e eVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (eVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26) {
            ((RecyclerView.g0) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.g0) eVar).itemView.setFocusable(false);
        return true;
    }

    public final boolean g0(f fVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (fVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26) {
            ((RecyclerView.g0) fVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.g0) fVar).itemView.setFocusable(false);
        return true;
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
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e2, new StringBuilder("error while getting view type "), 6, "OneTrust");
            return 0;
        }
    }

    public final boolean h0(g gVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (gVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26) {
            ((RecyclerView.g0) gVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.g0) gVar).itemView.setFocusable(false);
        return true;
    }

    public final boolean i0(h hVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.d.u.a(22);
            return true;
        }
        if (hVar.getAdapterPosition() == getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26) {
            ((RecyclerView.g0) hVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        this.d.u.a(24);
        ((RecyclerView.g0) hVar).itemView.setFocusable(false);
        return true;
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            g0Var.itemView.setNextFocusRightId(mi0.d.tv_btn_vl_confirm);
            g0Var.itemView.setNextFocusLeftId(mi0.d.vl_focus_redirector);
            if (g0Var.getAdapterPosition() == getItemCount() - 1) {
                View view = g0Var.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = g0Var.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
        int itemViewType = g0Var.getItemViewType();
        if (itemViewType == 1) {
            e0((h) g0Var, i);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                b0((e) g0Var, i);
                return;
            } else if (itemViewType == 4) {
                c0((f) g0Var, i);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        d0((g) g0Var, i);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new h(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_purpose_title_item, viewGroup, false));
        }
        if (i == 2) {
            return new g(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_purpose_item, viewGroup, false));
        }
        if (i == 3) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_disclosure_item, viewGroup, false));
        }
        if (i == 4) {
            return new f(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_domains_used_item, viewGroup, false));
        }
        if (i == 5) {
            return new g(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_standard_retention_item, viewGroup, false));
        }
        throw new RuntimeException("Invalid view type found");
    }
}
