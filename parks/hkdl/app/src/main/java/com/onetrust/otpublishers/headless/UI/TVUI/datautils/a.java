package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.r;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.Helper.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.h;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class a {
    public static a h;
    public JSONObject a;
    public boolean c;
    public com.onetrust.otpublishers.headless.UI.Helper.d e;
    public w f;
    public String b = "";
    public String d = "";
    public h g = new h();

    public static void d(h hVar, String str, String str2, String str3) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.e())) {
            hVar.g = str;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.b)) {
            hVar.b = str2;
        }
        b bVarE = b.e();
        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
            hVar.c = str3;
        }
        if (bVarE.s) {
            hVar.d = str3;
            hVar.k = bVarE.f;
        } else {
            hVar.d = "";
            hVar.k = "";
        }
        hVar.b((!com.onetrust.otpublishers.headless.Internal.b.b(hVar.h) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.e())) ? 8 : 0);
        hVar.i = bVarE.e;
        hVar.j = bVarE.f;
    }

    public static synchronized a g() {
        try {
            if (h == null) {
                h = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return h;
    }

    public final String a() {
        return this.f.u;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0067 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x006b A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0072 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:22:0x008c A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x012e A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0134 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x014d A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0168 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x016c A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0173 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x018d A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a1 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a7 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e7 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fe A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0202 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0209 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0223 A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0239  */
    /* JADX WARN: Code duplicated, block: B:79:0x023a A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x025a  */
    /* JADX WARN: Code duplicated, block: B:87:0x025d  */
    /* JADX WARN: Code duplicated, block: B:90:0x026c A[Catch: JSONException -> 0x03fd, TryCatch #0 {JSONException -> 0x03fd, blocks: (B:3:0x000a, B:92:0x0273, B:94:0x031c, B:96:0x0348, B:98:0x034e, B:99:0x0350, B:101:0x0358, B:102:0x035a, B:104:0x0369, B:105:0x036d, B:107:0x0388, B:109:0x038e, B:113:0x0395, B:115:0x03a4, B:117:0x03aa, B:121:0x03b1, B:123:0x03ca, B:124:0x03ce, B:126:0x03d8, B:127:0x03e2, B:129:0x03f0, B:6:0x0012, B:10:0x002b, B:12:0x0036, B:14:0x004a, B:24:0x009b, B:27:0x00ac, B:29:0x00bb, B:31:0x00cf, B:41:0x011f, B:44:0x012e, B:46:0x0139, B:48:0x014d, B:57:0x0197, B:60:0x01a1, B:62:0x01ac, B:64:0x01c0, B:68:0x01eb, B:81:0x024f, B:88:0x025f, B:90:0x026c, B:67:0x01e7, B:61:0x01a7, B:70:0x01fe, B:72:0x0202, B:74:0x020f, B:76:0x0223, B:80:0x023e, B:79:0x023a, B:73:0x0209, B:45:0x0134, B:50:0x0168, B:52:0x016c, B:54:0x0179, B:56:0x018d, B:53:0x0173, B:34:0x00f1, B:36:0x00f5, B:38:0x0102, B:40:0x0116, B:37:0x00fc, B:28:0x00b4, B:11:0x0031, B:16:0x0067, B:18:0x006b, B:20:0x0078, B:22:0x008c, B:19:0x0072), top: B:134:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0272  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x014d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x01c0, please report this as an issue */
    public final void b(r rVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        SharedPreferences sharedPreferences;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        SharedPreferences sharedPreferences3;
        String string;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                SharedPreferences sharedPreferences4 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z4) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences4, string2);
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            hVar = null;
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                SharedPreferences sharedPreferences5 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z5) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar2 = hVar;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences5, string3);
                    }
                    sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (z2) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string4);
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                    sharedPreferences2 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (z3) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP2 = dVar2.p(string5);
                            if (strP2 != null) {
                                strP2 = dVar2.o();
                            }
                            sb.append(strP2);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar.getSharedPreferences(sb.toString(), 0));
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                                strP = dVar.p(string6);
                                if (strP != null) {
                                    strP = dVar.o();
                                }
                                sb2.append(strP);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar.getSharedPreferences(sb2.toString(), 0));
                            }
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP = dVar.p(string7);
                            if (strP != null) {
                                strP = dVar.o();
                            }
                            sb3.append(strP);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar.getSharedPreferences(sb3.toString(), 0));
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences3 = aVar;
                    } else if (z) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences4;
                    }
                    string = sharedPreferences3.getString("OTT_BANNER_DATA", null);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(string);
                    }
                } else {
                    aVar = aVar;
                }
                hVar2 = hVar;
                if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                } else {
                    if (z2) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string8);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                }
                sharedPreferences2 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                        strP = dVar.p(string9);
                        if (strP != null) {
                            strP = dVar.o();
                        }
                        sb4.append(strP);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar.getSharedPreferences(sb4.toString(), 0));
                    }
                } else {
                    if (z3) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                        StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                        strP2 = dVar2.p(string10);
                        if (strP2 != null) {
                            strP2 = dVar2.o();
                        }
                        sb5.append(strP2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar.getSharedPreferences(sb5.toString(), 0));
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string11 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP = dVar.p(string11);
                            if (strP != null) {
                                strP = dVar.o();
                            }
                            sb6.append(strP);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar.getSharedPreferences(sb6.toString(), 0));
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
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
            String strB = j.b(this.a.optString("BannerDPDDescription"));
            String strOptString13 = this.a.optString("OptanonLogo");
            String strOptString14 = this.a.optString("BannerAdditionalDescription");
            this.d = this.a.optString("BannerAdditionalDescPlacement");
            w wVarK = new t(rVar).k();
            this.f = wVarK;
            if (wVarK != null) {
                e(wVarK.h);
                d(this.f.i, strOptString4, strOptString7, strOptString10);
                d(this.f.j, strOptString5, strOptString8, strOptString10);
                d(this.f.k, strOptString6, strOptString9, strOptString11);
                b bVarE = b.e();
                h hVar3 = bVarE.w;
                String str = hVar3.c;
                h hVar4 = this.f.k;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                    hVar4.c = str;
                    if (bVarE.s) {
                        hVar4.d = str;
                    }
                }
                String str2 = hVar3.b;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                    hVar4.b = str2;
                }
                f(this.a);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f.a)) {
                    this.f.a = strOptString;
                }
                c(this.f.c, strOptString2);
                c(this.f.e, strOptString3);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.f.d;
                c(cVar, strOptString12);
                String str3 = cVar.e;
                cVar.f = (str3 == null || com.onetrust.otpublishers.headless.Internal.d.v(str3) || !this.c) ? 8 : 0;
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.f.f;
                c(cVar2, strB);
                String str4 = cVar2.e;
                cVar2.f = (str4 == null || com.onetrust.otpublishers.headless.Internal.d.v(str4) || !this.c) ? 8 : 0;
                c(this.f.g, strOptString14);
                com.onetrust.otpublishers.headless.UI.UIProperty.r rVar2 = this.f.n;
                if (com.onetrust.otpublishers.headless.Internal.d.v(rVar2.b())) {
                    rVar2.b = strOptString13;
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(rVar2.a())) {
                    rVar2.c = this.a.optString("BannerLogoAriaLabel");
                }
                q qVar = this.f.l;
                if (com.onetrust.otpublishers.headless.Internal.d.v(qVar.a.e)) {
                    qVar.a.e = this.a.optString("BannerLinkText");
                }
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while parsing Banner data, error: "), 6, "OneTrust");
        }
    }

    public final void c(com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            cVar.c = this.b;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.e)) {
            cVar.e = str;
        }
        cVar.f = com.onetrust.otpublishers.headless.Internal.d.v(cVar.e) ? 8 : cVar.f;
    }

    public final void e(i iVar) {
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.d();
        if (!com.onetrust.otpublishers.headless.Internal.b.b(iVar.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.e;
            dVar.o = 8;
            dVar.s = 8;
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.b(iVar.c) || com.onetrust.otpublishers.headless.Internal.d.v(iVar.i.e())) {
            h hVar = new h();
            hVar.i = b.e().e;
            hVar.j = b.e().f;
            com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = this.e;
            dVar2.r = hVar;
            dVar2.o = 0;
            dVar2.s = 8;
            dVar2.g = this.a.optString("BannerCloseButtonText");
            return;
        }
        this.e.g = iVar.i.e();
        String strOptString = iVar.a;
        JSONObject jSONObject = this.a;
        if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            this.e.c = strOptString;
        }
        h hVar2 = iVar.i;
        hVar2.i = b.e().e;
        hVar2.j = b.e().f;
        hVar2.c = strOptString;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar3 = this.e;
        dVar3.r = hVar2;
        dVar3.o = 8;
        dVar3.s = 0;
    }

    public final void f(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("BannerIABPartnersLink");
        q qVar = this.f.m;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = qVar.a;
        h hVar = new h();
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.e)) {
            cVar.e = strOptString;
        }
        hVar.g = cVar.e;
        if (com.onetrust.otpublishers.headless.Internal.b.b(qVar.d) && this.c) {
            qVar.c = 0;
        } else {
            qVar.c = 8;
        }
        hVar.l = qVar.c;
        b bVarE = b.e();
        h hVar2 = bVarE.v;
        String strOptString2 = hVar2.c;
        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
            strOptString2 = cVar.c;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString2 = jSONObject.optString("BannerLinksTextColor");
            }
        }
        hVar.c = strOptString2;
        String str = hVar2.b;
        h hVar3 = this.f.k;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            str = hVar3.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            hVar.b = str;
        }
        String str2 = hVar3.i;
        if (str2 != null) {
            hVar.i = str2;
        }
        String str3 = hVar3.j;
        if (str3 != null) {
            hVar.j = str3;
        }
        if (bVarE.s) {
            hVar.d = strOptString2;
            hVar.k = bVarE.f;
        } else {
            hVar.d = "";
            hVar.k = "";
        }
        this.g = hVar;
    }
}
