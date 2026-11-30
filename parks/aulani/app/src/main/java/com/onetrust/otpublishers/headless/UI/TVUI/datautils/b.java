package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.cmp.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public static b x;
    public JSONObject a;
    public boolean o;
    public boolean s;
    public boolean t;
    public String b = "On";
    public String c = "Off";
    public String d = "SUB-CATEGORIES";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";
    public String m = "";
    public String n = "";
    public String p = "";
    public String q = "";
    public boolean r = true;
    public String u = "";
    public C0202c v = new C0202c();
    public C0202c w = new C0202c();

    public static synchronized b b() {
        if (x == null) {
            x = new b();
        }
        return x;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00cc A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0114 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x011b A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0135 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x014d A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0153 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x016c A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0187 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x018b A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0192 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x01ac A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01c0 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01c6 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01df A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0206  */
    /* JADX WARN: Code duplicated, block: B:67:0x0207 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x021e A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0222 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0229 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0243 A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0259  */
    /* JADX WARN: Code duplicated, block: B:78:0x025a A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x027b  */
    /* JADX WARN: Code duplicated, block: B:86:0x027e  */
    /* JADX WARN: Code duplicated, block: B:89:0x028d A[Catch: JSONException -> 0x034c, TryCatch #0 {JSONException -> 0x034c, blocks: (B:3:0x0010, B:91:0x0293, B:94:0x029c, B:96:0x02a4, B:98:0x02ac, B:100:0x02b2, B:101:0x02f1, B:103:0x0312, B:104:0x0346, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:26:0x00bb, B:29:0x00cc, B:31:0x00db, B:33:0x00ef, B:42:0x013e, B:45:0x014d, B:47:0x0158, B:49:0x016c, B:57:0x01b5, B:60:0x01c0, B:62:0x01cb, B:64:0x01df, B:68:0x020b, B:80:0x0270, B:87:0x0280, B:89:0x028d, B:67:0x0207, B:61:0x01c6, B:69:0x021e, B:71:0x0222, B:73:0x022f, B:75:0x0243, B:79:0x025e, B:78:0x025a, B:72:0x0229, B:46:0x0153, B:50:0x0187, B:52:0x018b, B:54:0x0198, B:56:0x01ac, B:53:0x0192, B:35:0x010e, B:37:0x0114, B:39:0x0121, B:41:0x0135, B:38:0x011b, B:30:0x00d4, B:17:0x0085, B:19:0x008b, B:21:0x0098, B:23:0x00ac, B:20:0x0092, B:12:0x0042), top: B:109:0x0010 }] */
    public final void a(FragmentActivity fragmentActivity) {
        h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar2;
        SharedPreferences sharedPreferences;
        boolean z2;
        SharedPreferences sharedPreferences2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        SharedPreferences sharedPreferences3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences4;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        SharedPreferences sharedPreferences5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        JSONObject jSONObjectOptJSONObject;
        String str = "menu";
        String str2 = "purposeList";
        String str3 = "isInteractionChoiceIsConsent: ";
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                str = "menu";
                str2 = "purposeList";
                str3 = "isInteractionChoiceIsConsent: ";
            } else {
                SharedPreferences sharedPreferences6 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z5 = g.a;
                if (z5) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences6, string);
                        hVar = null;
                        z = true;
                    }
                    hVar2 = hVar;
                    sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z2 = g.a;
                    if (z2) {
                        if (z2) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            sharedPreferences2 = sharedPreferences6;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string2);
                        }
                        sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z3 = g.a;
                        if (z3) {
                            if (z3) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string3 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences3, string3);
                            } else {
                                if (g.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        } else {
                            if (g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                        sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = g.a;
                        if (z4) {
                            if (z4) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                                strD2 = dVar2.d(string4);
                                if (strD2 != null) {
                                    strD2 = dVar2.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb.append(strD2).toString(), 0));
                            } else {
                                if (g.a) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                                    strD = dVar.d(string5);
                                    if (strD != null) {
                                        strD = dVar.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb2.append(strD).toString(), 0));
                                }
                            }
                        } else {
                            if (g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                                strD = dVar.d(string6);
                                if (strD != null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb3.append(strD).toString(), 0));
                            }
                        }
                        if (!g.a && z) {
                            sharedPreferences5 = aVar;
                        } else if (z) {
                            sharedPreferences5 = hVar2;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                        String string7 = sharedPreferences5.getString("OT_OTT_DATA", null);
                        jSONObject = com.onetrust.otpublishers.headless.Internal.d.d(string7) ? null : new JSONObject(string7);
                    } else {
                        z = z;
                    }
                    sharedPreferences2 = sharedPreferences6;
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z3 = g.a;
                    if (z3) {
                        if (g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z3) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences3, string8);
                        } else {
                            if (g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = g.a;
                    if (z4) {
                        if (g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD = dVar.d(string9);
                            if (strD != null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb4.append(strD).toString(), 0));
                        }
                    } else {
                        if (z4) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD2 = dVar2.d(string10);
                            if (strD2 != null) {
                                strD2 = dVar2.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb5.append(strD2).toString(), 0));
                        } else {
                            if (g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string11 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                                strD = dVar.d(string11);
                                if (strD != null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb6.append(strD).toString(), 0));
                            }
                        }
                    }
                    if (!g.a) {
                        if (z) {
                            sharedPreferences5 = hVar2;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                    } else if (z) {
                        sharedPreferences5 = hVar2;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                    String string12 = sharedPreferences5.getString("OT_OTT_DATA", null);
                    jSONObject = com.onetrust.otpublishers.headless.Internal.d.d(string12) ? null : new JSONObject(string12);
                } else {
                    str = "menu";
                    str3 = "isInteractionChoiceIsConsent: ";
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b((g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new h(fragmentActivity, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    hVar = null;
                    z = false;
                }
                aVar = null;
                hVar2 = hVar;
                sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z2 = g.a;
                if (z2) {
                    if (z2) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        sharedPreferences2 = sharedPreferences6;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string13);
                    }
                    sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z3 = g.a;
                    if (z3) {
                        if (g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z3) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string14 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences3, string14);
                        } else {
                            if (g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = g.a;
                    if (z4) {
                        if (g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string15 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD = dVar.d(string15);
                            if (strD != null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb7.append(strD).toString(), 0));
                        }
                    } else {
                        if (z4) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string16 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string16);
                            StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD2 = dVar2.d(string16);
                            if (strD2 != null) {
                                strD2 = dVar2.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb8.append(strD2).toString(), 0));
                        } else {
                            if (g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string17 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                                strD = dVar.d(string17);
                                if (strD != null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb9.append(strD).toString(), 0));
                            }
                        }
                    }
                    if (!g.a) {
                        if (z) {
                            sharedPreferences5 = hVar2;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                    } else if (z) {
                        sharedPreferences5 = hVar2;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                    String string18 = sharedPreferences5.getString("OT_OTT_DATA", null);
                    jSONObject = com.onetrust.otpublishers.headless.Internal.d.d(string18) ? null : new JSONObject(string18);
                } else {
                    z = z;
                }
                sharedPreferences2 = sharedPreferences6;
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = g.a;
                if (z3) {
                    if (g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                } else {
                    if (z3) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string19 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string19);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences3, string19);
                    } else {
                        if (g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new h(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                }
                sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                z4 = g.a;
                if (z4) {
                    if (g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string110 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                        strD = dVar.d(string110);
                        if (strD != null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb10.append(strD).toString(), 0));
                    }
                } else {
                    if (z4) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string111 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111);
                        StringBuilder sb11 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                        strD2 = dVar2.d(string111);
                        if (strD2 != null) {
                            strD2 = dVar2.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb11.append(strD2).toString(), 0));
                    } else {
                        if (g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string112 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb12 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD = dVar.d(string112);
                            if (strD != null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, fragmentActivity.getSharedPreferences(sb12.append(strD).toString(), 0));
                        }
                    }
                }
                if (!g.a) {
                    if (z) {
                        sharedPreferences5 = hVar2;
                    } else {
                        sharedPreferences5 = sharedPreferences2;
                    }
                } else if (z) {
                    sharedPreferences5 = hVar2;
                } else {
                    sharedPreferences5 = sharedPreferences2;
                }
                String string113 = sharedPreferences5.getString("OT_OTT_DATA", null);
                jSONObject = com.onetrust.otpublishers.headless.Internal.d.d(string113) ? null : new JSONObject(string113);
            }
            this.a = jSONObject;
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = this.a.optJSONObject("preferenceCenterData");
            if (jSONObjectOptJSONObject2 != null) {
                String str4 = str2;
                if (jSONObjectOptJSONObject2.has(str4) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(str4)) != null) {
                    this.b = jSONObjectOptJSONObject.optString("ActiveText");
                    this.c = jSONObjectOptJSONObject.optString("InactiveText");
                    this.d = jSONObjectOptJSONObject.optString("SubCategoryHeaderText");
                    this.o = jSONObjectOptJSONObject.optBoolean("InteractionChoiceIsConsentShow");
                    OTLogger.a("OTTDataParser", 3, str3 + this.o);
                    this.p = jSONObjectOptJSONObject.optString("InteractionChoiceText");
                }
            }
            JSONObject jSONObject2 = this.a.getJSONObject("bannerData");
            a(jSONObject2, true);
            b(jSONObject2);
            JSONObject jSONObject3 = this.a.getJSONObject("preferenceCenterData");
            a(jSONObject3, false);
            String str5 = str;
            if (jSONObject3.has(str5)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(str5);
                this.i = jSONObject4.optString("color");
                this.j = jSONObject4.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                this.k = jSONObject4.optString("focusColor");
                this.l = jSONObject4.optString("focusTextColor");
                this.m = jSONObject4.optString("activeColor");
                this.n = jSONObject4.optString("activeTextColor");
            }
            a(this.a);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while parsing OTT data, error: "), 6, "OneTrust");
        }
    }

    public final void b(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("buttons")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("buttons");
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                C0202c c0202c = new C0202c();
                if (jSONObject3.has("color")) {
                    c0202c.b = jSONObject3.getString("color");
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                    c0202c.c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                }
                this.w = c0202c;
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                C0202c c0202c2 = new C0202c();
                if (jSONObject4.has("color")) {
                    c0202c2.b = jSONObject4.getString("color");
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                    c0202c2.c = jSONObject4.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                }
                this.v = c0202c2;
            }
        }
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("vendorListData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("vendorListData");
            if (jSONObject2.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(OTVendorListMode.GENERAL);
                if (jSONObject3.has("showFilterIcon")) {
                    this.r = jSONObject3.getBoolean("showFilterIcon");
                    this.u = jSONObject3.optString("searchNoResultsFoundText", "No Results Found");
                }
            }
        }
    }

    public final void a(JSONObject jSONObject, boolean z) throws JSONException {
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (z) {
                this.e = jSONObject2.optString("buttonFocusColor");
                this.f = jSONObject2.optString("buttonFocusTextColor");
                this.q = jSONObject2.optString(MessagingConstants.Inbox.UIKeys.LAYOUT, "right");
                this.s = jSONObject2.optBoolean("buttonBorderShow");
                return;
            }
            this.g = jSONObject2.optString("buttonFocusColor");
            this.h = jSONObject2.optString("buttonFocusTextColor");
            this.t = jSONObject2.optBoolean("buttonBorderShow");
        }
    }

    public final String a() {
        return this.u;
    }
}
