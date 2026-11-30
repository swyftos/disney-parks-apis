package com.onetrust.otpublishers.headless.UI.TVUI.datautils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.r;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.UIProperty.h;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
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
    public h v = new h();
    public h w = new h();

    public static synchronized b e() {
        try {
            if (x == null) {
                x = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return x;
    }

    public final String a() {
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f1 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0110  */
    /* JADX WARN: Code duplicated, block: B:39:0x0117 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x011e A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0138 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0150 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0156 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x016f A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x018a A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x018e A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0195 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01af A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c3 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c9 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01e2 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0208  */
    /* JADX WARN: Code duplicated, block: B:70:0x0209 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x021f A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0223 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x022a A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0244 A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x025a  */
    /* JADX WARN: Code duplicated, block: B:81:0x025b A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x027b  */
    /* JADX WARN: Code duplicated, block: B:89:0x027e  */
    /* JADX WARN: Code duplicated, block: B:92:0x028d A[Catch: JSONException -> 0x034b, TryCatch #0 {JSONException -> 0x034b, blocks: (B:3:0x0010, B:94:0x0293, B:97:0x029c, B:99:0x02a4, B:101:0x02ac, B:103:0x02b2, B:104:0x02f0, B:106:0x0311, B:107:0x0345, B:6:0x001d, B:11:0x0039, B:13:0x004c, B:15:0x0060, B:27:0x00bd, B:30:0x00ce, B:32:0x00dd, B:34:0x00f1, B:44:0x0141, B:47:0x0150, B:49:0x015b, B:51:0x016f, B:60:0x01b9, B:63:0x01c3, B:65:0x01ce, B:67:0x01e2, B:71:0x020d, B:83:0x0270, B:90:0x0280, B:92:0x028d, B:70:0x0209, B:64:0x01c9, B:72:0x021f, B:74:0x0223, B:76:0x0230, B:78:0x0244, B:82:0x025f, B:81:0x025b, B:75:0x022a, B:48:0x0156, B:53:0x018a, B:55:0x018e, B:57:0x019b, B:59:0x01af, B:56:0x0195, B:37:0x0113, B:39:0x0117, B:41:0x0124, B:43:0x0138, B:40:0x011e, B:31:0x00d6, B:18:0x0088, B:20:0x008c, B:22:0x0099, B:24:0x00ad, B:21:0x0093, B:12:0x0042), top: B:112:0x0010 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x016f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01e2, please report this as an issue */
    public final void b(r rVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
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
        String strP;
        SharedPreferences sharedPreferences5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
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
                SharedPreferences sharedPreferences6 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z5) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences6, string);
                        hVar = null;
                        z = true;
                    }
                    hVar2 = hVar;
                    sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (z2) {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            sharedPreferences2 = sharedPreferences6;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string2);
                        }
                        sharedPreferences3 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                        z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z3) {
                            if (z3) {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string3 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences3, string3);
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                        sharedPreferences4 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z4) {
                            if (z4) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string4 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                                strP2 = dVar2.p(string4);
                                if (strP2 != null) {
                                    strP2 = dVar2.o();
                                }
                                sb.append(strP2);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb.toString(), 0));
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                                    strP = dVar.p(string5);
                                    if (strP != null) {
                                        strP = dVar.o();
                                    }
                                    sb2.append(strP);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb2.toString(), 0));
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                                strP = dVar.p(string6);
                                if (strP != null) {
                                    strP = dVar.o();
                                }
                                sb3.append(strP);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb3.toString(), 0));
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                            sharedPreferences5 = aVar;
                        } else if (z) {
                            sharedPreferences5 = hVar2;
                        } else {
                            sharedPreferences5 = sharedPreferences2;
                        }
                        String string7 = sharedPreferences5.getString("OT_OTT_DATA", null);
                        jSONObject = com.onetrust.otpublishers.headless.Internal.d.v(string7) ? null : new JSONObject(string7);
                    } else {
                        z = z;
                    }
                    sharedPreferences2 = sharedPreferences6;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    sharedPreferences3 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z3) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences3, string8);
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    sharedPreferences4 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z4) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP = dVar.p(string9);
                            if (strP != null) {
                                strP = dVar.o();
                            }
                            sb4.append(strP);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb4.toString(), 0));
                        }
                    } else {
                        if (z4) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP2 = dVar2.p(string10);
                            if (strP2 != null) {
                                strP2 = dVar2.o();
                            }
                            sb5.append(strP2);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb5.toString(), 0));
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string11 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                                strP = dVar.p(string11);
                                if (strP != null) {
                                    strP = dVar.o();
                                }
                                sb6.append(strP);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb6.toString(), 0));
                            }
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    jSONObject = com.onetrust.otpublishers.headless.Internal.d.v(string12) ? null : new JSONObject(string12);
                } else {
                    str = "menu";
                    str3 = "isInteractionChoiceIsConsent: ";
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b((com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    hVar = null;
                    z = false;
                }
                aVar = null;
                hVar2 = hVar;
                sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (z2) {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        sharedPreferences2 = sharedPreferences6;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string13);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string13);
                    }
                    sharedPreferences3 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    } else {
                        if (z3) {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string14 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences3, string14);
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            }
                        }
                    }
                    sharedPreferences4 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z4) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string15 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP = dVar.p(string15);
                            if (strP != null) {
                                strP = dVar.o();
                            }
                            sb7.append(strP);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb7.toString(), 0));
                        }
                    } else {
                        if (z4) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string16 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string16);
                            StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP2 = dVar2.p(string16);
                            if (strP2 != null) {
                                strP2 = dVar2.o();
                            }
                            sb8.append(strP2);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb8.toString(), 0));
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string17 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                                strP = dVar.p(string17);
                                if (strP != null) {
                                    strP = dVar.o();
                                }
                                sb9.append(strP);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb9.toString(), 0));
                            }
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    jSONObject = com.onetrust.otpublishers.headless.Internal.d.v(string18) ? null : new JSONObject(string18);
                } else {
                    z = z;
                }
                sharedPreferences2 = sharedPreferences6;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                sharedPreferences3 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                } else {
                    if (z3) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string19 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string19);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences3, string19);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                }
                sharedPreferences4 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z4) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string110 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                        strP = dVar.p(string110);
                        if (strP != null) {
                            strP = dVar.o();
                        }
                        sb10.append(strP);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb10.toString(), 0));
                    }
                } else {
                    if (z4) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string111 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111);
                        StringBuilder sb11 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                        strP2 = dVar2.p(string111);
                        if (strP2 != null) {
                            strP2 = dVar2.o();
                        }
                        sb11.append(strP2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb11.toString(), 0));
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string112 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb12 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP = dVar.p(string112);
                            if (strP != null) {
                                strP = dVar.o();
                            }
                            sb12.append(strP);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, rVar.getSharedPreferences(sb12.toString(), 0));
                        }
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
                jSONObject = com.onetrust.otpublishers.headless.Internal.d.v(string113) ? null : new JSONObject(string113);
            }
            this.a = jSONObject;
            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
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
            d(jSONObject2, true);
            f(jSONObject2);
            JSONObject jSONObject3 = this.a.getJSONObject("preferenceCenterData");
            d(jSONObject3, false);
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
            c(this.a);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while parsing OTT data, error: "), 6, "OneTrust");
        }
    }

    public final void c(JSONObject jSONObject) throws JSONException {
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

    public final void d(JSONObject jSONObject, boolean z) throws JSONException {
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (!z) {
                this.g = jSONObject2.optString("buttonFocusColor");
                this.h = jSONObject2.optString("buttonFocusTextColor");
                this.t = jSONObject2.optBoolean("buttonBorderShow");
            } else {
                this.e = jSONObject2.optString("buttonFocusColor");
                this.f = jSONObject2.optString("buttonFocusTextColor");
                this.q = jSONObject2.optString("layout", ComposeSessionReplayConstants.CSS.RIGHT);
                this.s = jSONObject2.optBoolean("buttonBorderShow");
            }
        }
    }

    public final void f(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                h hVar = new h();
                if (jSONObject3.has("color")) {
                    hVar.b = jSONObject3.getString("color");
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                    hVar.c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                }
                this.w = hVar;
            }
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                h hVar2 = new h();
                if (jSONObject4.has("color")) {
                    hVar2.b = jSONObject4.getString("color");
                }
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                    hVar2.c = jSONObject4.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                }
                this.v = hVar2;
            }
        }
    }
}
