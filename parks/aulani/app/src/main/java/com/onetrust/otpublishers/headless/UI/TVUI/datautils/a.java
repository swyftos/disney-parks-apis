package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.UI.Helper.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import com.onetrust.otpublishers.headless.cmp.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static a h;
    public JSONObject a;
    public boolean c;
    public com.onetrust.otpublishers.headless.UI.Helper.c e;
    public r f;
    public String b = "";
    public String d = "";
    public C0202c g = new C0202c();

    public static synchronized a b() {
        if (h == null) {
            h = new a();
        }
        return h;
    }

    public final void a(C c, String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            c.c = this.b;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.e)) {
            c.e = str;
        }
        c.f = com.onetrust.otpublishers.headless.Internal.d.d(c.e) ? 8 : c.f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0066 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:17:0x006a A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0071 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008b A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x012e A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0134 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:47:0x014d A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0168 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x016c A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0173 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x018d A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01c0 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e8 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01ff A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0203 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x020a A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0224 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x023a  */
    /* JADX WARN: Code duplicated, block: B:76:0x023b A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0252  */
    /* JADX WARN: Code duplicated, block: B:83:0x025c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x025e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0261  */
    /* JADX WARN: Code duplicated, block: B:88:0x0270 A[Catch: JSONException -> 0x0403, TryCatch #0 {JSONException -> 0x0403, blocks: (B:3:0x000a, B:90:0x0277, B:92:0x0322, B:94:0x034e, B:96:0x0354, B:97:0x0356, B:99:0x035e, B:100:0x0360, B:102:0x036f, B:103:0x0373, B:105:0x038e, B:107:0x0394, B:111:0x039b, B:113:0x03aa, B:115:0x03b0, B:119:0x03b7, B:121:0x03d0, B:122:0x03d4, B:124:0x03de, B:125:0x03e8, B:127:0x03f6, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009c, B:27:0x00ad, B:29:0x00bc, B:31:0x00d0, B:40:0x011f, B:43:0x012e, B:45:0x0139, B:47:0x014d, B:55:0x0196, B:58:0x01a1, B:60:0x01ac, B:62:0x01c0, B:66:0x01ec, B:79:0x0253, B:86:0x0263, B:88:0x0270, B:65:0x01e8, B:59:0x01a7, B:67:0x01ff, B:69:0x0203, B:71:0x0210, B:73:0x0224, B:77:0x023f, B:76:0x023b, B:70:0x020a, B:44:0x0134, B:48:0x0168, B:50:0x016c, B:52:0x0179, B:54:0x018d, B:51:0x0173, B:33:0x00ef, B:35:0x00f5, B:37:0x0102, B:39:0x0116, B:36:0x00fc, B:28:0x00b5, B:11:0x0031, B:15:0x0066, B:17:0x006a, B:19:0x0077, B:21:0x008b, B:18:0x0071), top: B:132:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0276  */
    public final void a(FragmentActivity fragmentActivity) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z;
        h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        SharedPreferences sharedPreferences3;
        String string;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                SharedPreferences sharedPreferences4 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z4 = g.a;
                if (z4) {
                    if (z4) {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences4, string2);
                        hVar = null;
                    } else {
                        if (g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new h(fragmentActivity, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            hVar = null;
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new h(fragmentActivity, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                SharedPreferences sharedPreferences5 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z5 = g.a;
                if (z5) {
                    if (z5) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar2 = hVar;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences5, string3);
                    }
                    sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z2 = g.a;
                    if (!z2) {
                        if (z2) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string4);
                        } else {
                            if (g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    } else {
                        if (g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                    sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z3 = g.a;
                    if (!z3) {
                        if (z3) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD2 = dVar2.d(string5);
                            if (strD2 != null) {
                                strD2 = dVar2.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity.getSharedPreferences(sb.append(strD2).toString(), 0));
                        } else {
                            if (g.a) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                                strD = dVar.d(string6);
                                if (strD != null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity.getSharedPreferences(sb2.append(strD).toString(), 0));
                            }
                        }
                    } else {
                        if (g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD = dVar.d(string7);
                            if (strD != null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity.getSharedPreferences(sb3.append(strD).toString(), 0));
                        }
                    }
                    if (!g.a && z) {
                        sharedPreferences3 = aVar;
                    } else if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences4;
                    }
                    string = sharedPreferences3.getString("OTT_BANNER_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(string);
                    }
                } else {
                    aVar = aVar;
                }
                hVar2 = hVar;
                if (g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new h(fragmentActivity, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z2 = g.a;
                if (!z2) {
                    if (z2) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string8);
                    } else {
                        if (g.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (g.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                z3 = g.a;
                if (!z3) {
                    if (z3) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                        StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                        strD2 = dVar2.d(string9);
                        if (strD2 != null) {
                            strD2 = dVar2.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity.getSharedPreferences(sb4.append(strD2).toString(), 0));
                    } else {
                        if (g.a) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD = dVar.d(string10);
                            if (strD != null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity.getSharedPreferences(sb5.append(strD).toString(), 0));
                        }
                    }
                } else {
                    if (g.a) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string11 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                        strD = dVar.d(string11);
                        if (strD != null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, fragmentActivity.getSharedPreferences(sb6.append(strD).toString(), 0));
                    }
                }
                if (!g.a) {
                    if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences4;
                    }
                } else if (z) {
                    sharedPreferences3 = hVar2;
                } else {
                    sharedPreferences3 = sharedPreferences4;
                }
                string = sharedPreferences3.getString("OTT_BANNER_DATA", null);
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
            }
            this.a = jSONObject;
            String strOptString = jSONObject.optString("BackgroundColor");
            this.b = this.a.optString("TextColor");
            String strOptString2 = this.a.optString("BannerTitle");
            String strOptString3 = this.a.optString("AlertNoticeText");
            String strOptString4 = this.a.optString("AlertAllowCookiesText");
            String strOptString5 = this.a.optString("BannerRejectAllButtonText");
            String strOptString6 = this.a.optString("AlertMoreInfoText");
            String strOptString7 = this.a.optString("ButtonColor");
            String strOptString8 = this.a.optString("ButtonColor");
            String strOptString9 = this.a.optString("BannerMPButtonColor");
            String strOptString10 = this.a.optString("ButtonTextColor");
            String strOptString11 = this.a.optString("BannerMPButtonTextColor");
            this.c = this.a.optBoolean("IsIabEnabled");
            String strOptString12 = this.a.optString("BannerDPDTitle");
            String strA = i.a(this.a.optString("BannerDPDDescription"));
            String strOptString13 = this.a.optString("OptanonLogo");
            String strOptString14 = this.a.optString("BannerAdditionalDescription");
            this.d = this.a.optString("BannerAdditionalDescPlacement");
            r rVarB = new o(fragmentActivity).b();
            this.f = rVarB;
            if (rVarB != null) {
                a(rVarB.h);
                a(this.f.i, strOptString4, strOptString7, strOptString10);
                a(this.f.j, strOptString5, strOptString8, strOptString10);
                a(this.f.k, strOptString6, strOptString9, strOptString11);
                b bVarB = b.b();
                C0202c c0202c = bVarB.w;
                String str = c0202c.c;
                C0202c c0202c2 = this.f.k;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                    c0202c2.c = str;
                    if (bVarB.s) {
                        c0202c2.d = str;
                    }
                }
                String str2 = c0202c.b;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                    c0202c2.b = str2;
                }
                a(this.a);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.f.a)) {
                    this.f.a = strOptString;
                }
                a(this.f.c, strOptString2);
                a(this.f.e, strOptString3);
                C c = this.f.d;
                a(c, strOptString12);
                String str3 = c.e;
                c.f = (str3 == null || com.onetrust.otpublishers.headless.Internal.d.d(str3) || !this.c) ? 8 : 0;
                C c2 = this.f.f;
                a(c2, strA);
                String str4 = c2.e;
                c2.f = (str4 == null || com.onetrust.otpublishers.headless.Internal.d.d(str4) || !this.c) ? 8 : 0;
                a(this.f.g, strOptString14);
                m mVar = this.f.n;
                if (com.onetrust.otpublishers.headless.Internal.d.d(mVar.b())) {
                    mVar.b = strOptString13;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(mVar.a())) {
                    mVar.c = this.a.optString("BannerLogoAriaLabel");
                }
                l lVar = this.f.l;
                if (com.onetrust.otpublishers.headless.Internal.d.d(lVar.a.e)) {
                    lVar.a.e = this.a.optString("BannerLinkText");
                }
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while parsing Banner data, error: "), 6, "OneTrust");
        }
    }

    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("BannerIABPartnersLink");
        l lVar = this.f.m;
        C c = lVar.a;
        C0202c c0202c = new C0202c();
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.e)) {
            c.e = strOptString;
        }
        c0202c.g = c.e;
        if (com.onetrust.otpublishers.headless.Internal.b.b(lVar.d) && this.c) {
            lVar.c = 0;
        } else {
            lVar.c = 8;
        }
        c0202c.l = lVar.c;
        b bVarB = b.b();
        C0202c c0202c2 = bVarB.v;
        String strOptString2 = c0202c2.c;
        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
            strOptString2 = c.c;
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString2 = jSONObject.optString("BannerLinksTextColor");
            }
        }
        c0202c.c = strOptString2;
        String str = c0202c2.b;
        C0202c c0202c3 = this.f.k;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            str = c0202c3.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            c0202c.b = str;
        }
        String str2 = c0202c3.i;
        if (str2 != null) {
            c0202c.i = str2;
        }
        String str3 = c0202c3.j;
        if (str3 != null) {
            c0202c.j = str3;
        }
        if (bVarB.s) {
            c0202c.d = strOptString2;
            c0202c.k = bVarB.f;
        } else {
            c0202c.d = "";
            c0202c.k = "";
        }
        this.g = c0202c;
    }

    public static void a(C0202c c0202c, String str, String str2, String str3) {
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d())) {
            c0202c.g = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.b)) {
            c0202c.b = str2;
        }
        b bVarB = b.b();
        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
            c0202c.c = str3;
        }
        if (bVarB.s) {
            c0202c.d = str3;
            c0202c.k = bVarB.f;
        } else {
            c0202c.d = "";
            c0202c.k = "";
        }
        c0202c.a((!com.onetrust.otpublishers.headless.Internal.b.b(c0202c.h) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d())) ? 8 : 0);
        c0202c.i = bVarB.e;
        c0202c.j = bVarB.f;
    }

    public final void a(C0203d c0203d) {
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.c();
        if (!com.onetrust.otpublishers.headless.Internal.b.b(c0203d.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.e;
            cVar.o = 8;
            cVar.s = 8;
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.b.b(c0203d.c) && !com.onetrust.otpublishers.headless.Internal.d.d(c0203d.i.d())) {
            this.e.g = c0203d.i.d();
            String strOptString = c0203d.a;
            JSONObject jSONObject = this.a;
            if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                this.e.c = strOptString;
            }
            C0202c c0202c = c0203d.i;
            c0202c.i = b.b().e;
            c0202c.j = b.b().f;
            c0202c.c = strOptString;
            com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = this.e;
            cVar2.r = c0202c;
            cVar2.o = 8;
            cVar2.s = 0;
            return;
        }
        C0202c c0202c2 = new C0202c();
        c0202c2.i = b.b().e;
        c0202c2.j = b.b().f;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar3 = this.e;
        cVar3.r = c0202c2;
        cVar3.o = 0;
        cVar3.s = 8;
        cVar3.g = this.a.optString("BannerCloseButtonText");
    }

    public final String a() {
        return this.f.u;
    }
}
